from pydantic import BaseModel

class AssureModel(BaseModel):
    age:int
    sex: bool
    height:float
    weight:float
    infarctionStadium1: str
    infarctionStadium2: str
    pacemaker: bool