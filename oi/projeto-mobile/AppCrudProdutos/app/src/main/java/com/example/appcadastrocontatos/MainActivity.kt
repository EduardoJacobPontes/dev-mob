package com.example.appcadastrocontatos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appcadastrocontatos.adapter.ContatoAdapter
import com.example.appcadastrocontatos.model.Contato
import com.example.appcadastrocontatos.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etId: EditText
    private lateinit var etNome: EditText
    private lateinit var etTelefone: EditText
    private lateinit var etEmail: EditText
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        etId = findViewById(R.id.etId)
        etNome = findViewById(R.id.etNome)
        etTelefone = findViewById(R.id.etTelefone)
        etEmail = findViewById(R.id.etEmail)
        tvStatus = findViewById(R.id.tvStatus)

        recyclerView.layoutManager = LinearLayoutManager(this)

        findViewById<Button>(R.id.btnSalvar).setOnClickListener { criarContato() }
        findViewById<Button>(R.id.btnAtualizar).setOnClickListener { atualizarContato() }
        findViewById<Button>(R.id.btnDeletar).setOnClickListener { deletarContato() }
        findViewById<Button>(R.id.btnListar).setOnClickListener { carregarContatos() }

        carregarContatos()
    }

    private fun mostrarStatus(mensagem: String) {
        tvStatus.text = mensagem
    }

    private fun validarCampos(): Contato? {
        val nome = etNome.text.toString().trim()
        val telefone = etTelefone.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (nome.isBlank() || telefone.isBlank() || email.isBlank()) {
            mostrarStatus("Preencha nome, telefone e e-mail.")
            return null
        }

        return Contato(nome = nome, telefone = telefone, email = email)
    }

    private fun carregarContatos() {
        RetrofitClient.api.listar().enqueue(object : Callback<List<Contato>> {
            override fun onResponse(
                call: Call<List<Contato>>,
                response: Response<List<Contato>>
            ) {
                recyclerView.adapter = ContatoAdapter(response.body() ?: emptyList())
                mostrarStatus("Lista atualizada com sucesso.")
            }

            override fun onFailure(call: Call<List<Contato>>, t: Throwable) {
                mostrarStatus("Falha ao listar contatos.")
                Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun criarContato() {
        val contato = validarCampos() ?: return

        RetrofitClient.api.criar(contato).enqueue(object : Callback<Contato> {
            override fun onResponse(call: Call<Contato>, response: Response<Contato>) {
                mostrarStatus("Contato salvo com sucesso.")
                limparCampos()
                carregarContatos()
            }

            override fun onFailure(call: Call<Contato>, t: Throwable) {
                mostrarStatus("Falha ao salvar contato.")
                Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun atualizarContato() {
        val id = etId.text.toString().trim().toLongOrNull()
        val contato = validarCampos() ?: return

        if (id == null) {
            mostrarStatus("Informe um ID válido para atualizar.")
            return
        }

        RetrofitClient.api.atualizar(id, contato).enqueue(object : Callback<Contato> {
            override fun onResponse(call: Call<Contato>, response: Response<Contato>) {
                mostrarStatus("Contato atualizado com sucesso.")
                limparCampos()
                carregarContatos()
            }

            override fun onFailure(call: Call<Contato>, t: Throwable) {
                mostrarStatus("Falha ao atualizar contato.")
                Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun deletarContato() {
        val id = etId.text.toString().trim().toLongOrNull()

        if (id == null) {
            mostrarStatus("Informe um ID válido para excluir.")
            return
        }

        RetrofitClient.api.deletar(id).enqueue(object : Callback<Map<String, String>> {
            override fun onResponse(
                call: Call<Map<String, String>>,
                response: Response<Map<String, String>>
            ) {
                mostrarStatus("Contato removido com sucesso.")
                limparCampos()
                carregarContatos()
            }

            override fun onFailure(call: Call<Map<String, String>>, t: Throwable) {
                mostrarStatus("Falha ao excluir contato.")
                Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun limparCampos() {
        etId.text.clear()
        etNome.text.clear()
        etTelefone.text.clear()
        etEmail.text.clear()
    }
}