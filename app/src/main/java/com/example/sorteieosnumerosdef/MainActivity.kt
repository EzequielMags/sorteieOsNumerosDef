package com.example.sorteionumerosdef // Mantenha o nome do seu pacote

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // 1. Declarações tardias dos componentes de UI
    //    NOTA: O nome da variável é 'textViewNumero'
    private lateinit var textViewNumero: TextView
    private lateinit var buttonSortear: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 2. Inicializa as variáveis com os IDs do XML
        //    CORREÇÃO: Use 'textViewNumero' (t minúsculo)
        textViewNumero = findViewById(R.id.textView_numero)
        buttonSortear = findViewById(R.id.button_sortear)

        // 3. Configura a ação ao clicar no botão
        buttonSortear.setOnClickListener {
            sortearNumero()
        }
    }

    /**
     * Gera um número aleatório e o exibe no TextView.
     */
    private fun sortearNumero() {
        // Define o intervalo para o sorteio
        val min = 1
        val max = 100

        // Gera um número aleatório dentro do intervalo [min, max]
        val numeroSorteado = (min..max).random()

        // Atualiza o TextView com o novo número
        // O .toString() é essencial, pois o TextView.text espera um String
        textViewNumero.text = numeroSorteado.toString()
    }
}