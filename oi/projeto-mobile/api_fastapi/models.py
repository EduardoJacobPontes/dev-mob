from sqlalchemy import Column, Integer, String

from database import Base


class Contato(Base):
    __tablename__ = "contatos"

    id = Column(Integer, primary_key=True, index=True)
    nome = Column(String(120), nullable=False)
    telefone = Column(String(30), nullable=False)
    email = Column(String(120), nullable=False)