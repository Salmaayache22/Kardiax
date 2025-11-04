# 🫀 Kardiax — Intelligent ECG Classification Platform

Kardiax is a lightweight AI-driven web application that analyzes **ECG (Electrocardiogram) signals** using a **deep learning model (CNN + MLP)** trained on the **PTB-XL dataset** from PhysioNet.  
It allows users to fill in a short personal information form, upload ECG files (`.dat` and `.hea`), and instantly get diagnostic predictions from a trained model through a FastAPI microservice.


## Main Features

- 🧍 **Form for personal information + ECG upload**
  - The user enters their age, gender, and other simple details.
  - Uploads ECG signal files (`.dat` + `.hea`).
- ⚡ **Instant prediction**
  - The files are sent to the FastAPI microservice for inference.
  - The AI model (CNN + MLP) returns the diagnostic prediction immediately.
- 🔗 **Simple architecture**
  - No authentication, no database — just direct interaction.
- 🧠 **Deep learning model**
  - Pretrained on the **PTB-XL ECG dataset** (must be downloaded manually from [PhysioNet](https://physionet.org/content/ptb-xl/1.0.1/)).

---

## Project Structure

Kardiax/
│
├── Kardiax_Backend/ # Spring Boot backend (connects frontend to FastAPI)
│ └── demo/ # Spring Boot application folder
│
├── Kardiax_fastapi/ # FastAPI microservice (prediction endpoint)
│ ├── model/ # Trained CNN + MLP model (.h5)
│ ├── routes/ # /predict route logic
│ ├── uploads/ # Temporary ECG uploads
│ ├── main.py # Main FastAPI entry point
│ ├── requirements.txt # Python dependencies for FastAPI
│ └── ...
│
├── Kardiax_frontend/ # Angular frontend
│ ├── src/app/ # Components, forms, and services
│ └── ...
│
├── ECG_ML/ # Jupyter notebooks for training & preprocessing
│ ├── ptb-xl-model-CNN1D+MLP.ipynb
│ ├── ptb-xl_Visualisation.ipynb
│ ├── requirements.txt # Dependencies for model training

##  Tech Stack

| Layer | Technology |
|-------|-------------|
| Frontend | Angular + 
| Backend | Spring Boot (Java 17, Maven) |
| AI Microservice | FastAPI (Python 3.11, TensorFlow / Keras) |
| Modeling | Jupyter Notebook |
| IDEs | IntelliJ IDEA (Spring Boot), VS Code (Angular + FastAPI), Jupyter Lab/Notebook (Modeling) |

## How It Works

1. The user opens the **Angular frontend**.
2. Fills in personal informations and uploads ECG signal files (`.dat`, `.hea`).
3. The **Spring Boot backend** receives the request and forwards it to the **FastAPI microservice**.
4. FastAPI loads the trained CNN + MLP model from the `model/` folder.
5. The prediction is returned as a JSON response and displayed on the frontend.

## Model Overview

- **Architecture:** CNN1D + MLP  
- **Dataset:** [PTB-XL ECG Database](https://physionet.org/content/ptb-xl/1.0.1/)  
- **Framework:** TensorFlow / Keras  
  **Performance:** ~83% accuracy on multi-class classific
  
## Source Dataset to train

To retrain or reproduce the model:
1. Download PTB-XL dataset from PhysioNet.  
2. Install dependencies from `ECG_ML/requirements.txt`.  
3. Open and run `ptb-xl-model-CNN1D+MLP.ipynb` in Jupyter Notebook.-

setup_instructions:
  - step: "1️Clone the project"
    commands:
      - git clone https://github.com/<your-username>/Kardiax.git
      - cd Kardiax

  - step: "2️Install Dependencies"
    sections:

      - name: "FastAPI Microservice"
        commands:
          - cd Kardiax_fastapi
          - pip install -r requirements.txt
          - uvicorn main:app --reload
        runs_at: "http://localhost:8000/docs"

      - name: "Machine Learning Notebooks"
        commands:
          - cd ECG_ML
          - pip install -r requirements.txt
          - jupyter notebook

      - name: "🧩 Spring Boot Backend (IntelliJ IDEA)"
        instructions:
          - Open "Kardiax_Backend/demo" in IntelliJ IDEA
          - Run the main class "DemoApplication.java"
        runs_at: "http://localhost:8080"

      - name: "💻 Angular Frontend (VS Code)"
        commands:
          - cd Kardiax_frontend
          - npm install
          - ng serve
        runs_at: "http://localhost:4200"

  - step: " Example Usage"
    description:
      - Open http://localhost:4200
      - Fill in the form (personal information + ECG files `.dat` and `.hea`)
      - Click Predict
      - View the diagnostic result instantly on the same page

author:
  name: "Salma Ayache"
  title: " Student Engineer — ENSA Oujda"
  role: " Software & AI Developer"
  
license:
  type: "Academic & Research use only"
  copyright: "© 2025 Salma Ayache — All rights reserved"




