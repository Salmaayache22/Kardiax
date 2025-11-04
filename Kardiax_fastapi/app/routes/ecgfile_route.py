from fastapi import APIRouter, File, UploadFile
import shutil
import os

ecgRouter= APIRouter()

UPLOAD_DIR = "uploads"
os.makedirs(UPLOAD_DIR, exist_ok=True)

@ecgRouter.post("/upload_ecg")
async def upload_file(file: UploadFile = File(...)):
    file_path = os.path.join(UPLOAD_DIR, file.filename)

    with open(file_path, "wb") as buffer:
        shutil.copyfileobj(file.file, buffer)

    return {"message": "Fichier bien reçu par FastAPI", "filename": file.filename}
