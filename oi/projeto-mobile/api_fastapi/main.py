from fastapi import FastAPI, Depends, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from sqlalchemy.orm import Session

from database import Base, engine, get_db
import crud
import models
import schemas


Base.metadata.create_all(bind=engine)

app = FastAPI(
    title="Cadastro de Contatos API",
    version="1.0.0",
    description="API REST CRUD para consumo por aplicativo Android.",
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


@app.get("/")
def raiz():
    return {"mensagem": "API de contatos em funcionamento"}


@app.get("/contatos", response_model=list[schemas.ContatoResponse])
def listar_contatos(db: Session = Depends(get_db)):
    return crud.listar_contatos(db)


@app.get("/contatos/{contato_id}", response_model=schemas.ContatoResponse)
def buscar_contato(contato_id: int, db: Session = Depends(get_db)):
    contato = crud.buscar_contato(db, contato_id)
    if contato is None:
        raise HTTPException(status_code=404, detail="Contato não encontrado")
    return contato


@app.post("/contatos", response_model=schemas.ContatoResponse, status_code=201)
def criar_contato(contato: schemas.ContatoCreate, db: Session = Depends(get_db)):
    return crud.criar_contato(db, contato)


@app.put("/contatos/{contato_id}", response_model=schemas.ContatoResponse)
def atualizar_contato(
    contato_id: int,
    contato: schemas.ContatoUpdate,
    db: Session = Depends(get_db),
):
    registro = crud.atualizar_contato(db, contato_id, contato)
    if registro is None:
        raise HTTPException(status_code=404, detail="Contato não encontrado")
    return registro


@app.delete("/contatos/{contato_id}")
def deletar_contato(contato_id: int, db: Session = Depends(get_db)):
    registro = crud.deletar_contato(db, contato_id)
    if registro is None:
        raise HTTPException(status_code=404, detail="Contato não encontrado")
    return {"mensagem": "Contato removido"}