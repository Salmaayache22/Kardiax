from fastapi import APIRouter
from app.models.AssureModel import AssureModel

datarouter= APIRouter()

@datarouter.post("/receive_info")
def receive_info(assure:AssureModel):
    return {
        "message": "données bien recues",
        "data" : assure

    }