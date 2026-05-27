from sqlalchemy.orm import Session

from models import Contato
from schemas import ContatoCreate, ContatoUpdate


def listar_contatos(db: Session):
    return db.query(Contato).order_by(Contato.id).all()


def buscar_contato(db: Session, contato_id: int):
    return db.query(Contato).filter(Contato.id == contato_id).first()


def criar_contato(db: Session, contato: ContatoCreate):
    registro = Contato(
        nome=contato.nome,
        telefone=contato.telefone,
        email=contato.email,
    )
    db.add(registro)
    db.commit()
    db.refresh(registro)
    return registro


def atualizar_contato(db: Session, contato_id: int, contato: ContatoUpdate):
    registro = buscar_contato(db, contato_id)
    if registro is None:
        return None

    registro.nome = contato.nome
    registro.telefone = contato.telefone
    registro.email = contato.email
    db.commit()
    db.refresh(registro)
    return registro


def deletar_contato(db: Session, contato_id: int):
    registro = buscar_contato(db, contato_id)
    if registro is None:
        return None

    db.delete(registro)
    db.commit()
    return registro