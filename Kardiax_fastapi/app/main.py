from fastapi import FastAPI
from app.routes.Assure_route import datarouter
from app.routes.ecgfile_route import ecgRouter
from app.routes.Predict_route import predictrouter


app= FastAPI()
app.include_router(datarouter, prefix="/api", tags=["Assuré"])
app.include_router(ecgRouter, prefix="/api", tags=["Ecgfile"])
app.include_router(predictrouter, prefix="/api", tags=["Predict"])