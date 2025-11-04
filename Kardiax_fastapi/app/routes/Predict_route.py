# predict.py

from fastapi import APIRouter, Form

from fastapi import FastAPI, UploadFile, File, Form
from fastapi.responses import JSONResponse
import numpy as np
import tensorflow as tf
import uvicorn
import json
import wfdb
import tempfile
import os

predictrouter = APIRouter()



MODEL_PATH = r"C:\Users\Lenovo\Desktop\ECG ML\Dataset\model01.h5"
model = tf.keras.models.load_model(MODEL_PATH)

COLUMNS = ['NORM', 'MI', 'STTC', 'CD', 'HYP']

@predictrouter.post("/predict")
async def predict(
    clinical_data: str = Form(...),
    file_dat: UploadFile = File(...),
    file_hea: UploadFile = File(...)
):
    """
    clinical_data : JSON string -> {"age":60,"sex":1,"height":170,"weight":80,"infarction_stadium1":0,"infarction_stadium2":0,"pacemaker":0}
    file_dat : fichier .dat
    file_hea : fichier .hea
    """

    # === 1. Mapping noms complets ===
    full_names = {
        "NORM": "Normal",
        "MI": "Infarctus du myocarde",
        "STTC": "Trouble de la repolarisation",
        "CD": "Dilatation des cavités cardiaques",
        "HYP": "Hypertrophie"
    }

    # === 2. Lire données cliniques ===
    clinical_dict = json.loads(clinical_data)
    X_input = np.array([[clinical_dict[k] for k in clinical_dict.keys()]], dtype=np.float32)

    # === 3. Sauvegarde fichiers .dat/.hea ===
    with tempfile.TemporaryDirectory() as tmpdir:
        dat_path = os.path.join(tmpdir, file_dat.filename)
        hea_path = os.path.join(tmpdir, file_hea.filename)

        with open(dat_path, "wb") as f:
            f.write(await file_dat.read())
        with open(hea_path, "wb") as f:
            f.write(await file_hea.read())

        # === 4. Lire le signal ECG ===
        record_name = hea_path.replace(".hea", "")
        record = wfdb.rdrecord(record_name)
        Y_input = record.p_signal.astype(np.float32)

    if Y_input.shape[1] != 12:
        return JSONResponse(status_code=400, content={"error": f"ECG must have 12 leads, got {Y_input.shape[1]}"})

    # === 5. Mise en forme ===
    X_input = np.expand_dims(X_input[0], axis=0)
    Y_input = np.expand_dims(Y_input, axis=0)

    # === 6. Prédiction ===
    preds = model.predict([X_input, Y_input], verbose=0)[0]
    raw_results = {COLUMNS[i]: float(preds[i]) for i in range(len(COLUMNS))}

    # === 7. Filtrer les prédictions > 0.4 ===
   # === 7. Filtrer uniquement les diagnostics > 0.4 ===
    seuil = 0.5
    filtered_names = [full_names[COLUMNS[i]] for i in range(len(COLUMNS)) if preds[i] > seuil]

    # === 8. Retourner uniquement les noms retenus
    return {"diagnostic_probable": filtered_names}

    
