from pydantic import BaseModel, ConfigDict


class ContatoBase(BaseModel):
    nome: str
    telefone: str
    email: str


class ContatoCreate(ContatoBase):
    pass


class ContatoUpdate(ContatoBase):
    pass


class ContatoResponse(ContatoBase):
    id: int

    model_config = ConfigDict(from_attributes=True)