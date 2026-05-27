package com.example.appcadastrocontatos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appcadastrocontatos.model.Contato

class ContatoAdapter(private val lista: List<Contato>) :
    RecyclerView.Adapter<ContatoAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(android.R.id.text1)
        val descricao: TextView = itemView.findViewById(android.R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val contato = lista[position]
        holder.titulo.text = contato.nome
        holder.descricao.text = "${contato.telefone} | ${contato.email}"
    }

    override fun getItemCount() = lista.size
}