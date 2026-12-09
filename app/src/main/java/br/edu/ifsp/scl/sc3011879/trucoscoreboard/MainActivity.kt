package br.edu.ifsp.scl.sc3011879.trucoscoreboard

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.ifsp.scl.sc3011879.trucoscoreboard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var pontosA = 0
    private var pontosB = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.umPontoABt.setOnClickListener {
            pontosA++

            binding.pontosATv.text = "Equipe A: $pontosA"
            verificarPartida()
        }

        binding.tresPontosABt.setOnClickListener {
            pontosA += 3

            binding.pontosATv.text = "Equipe A: $pontosA"
            verificarPartida()
        }

        binding.umPontoBBt.setOnClickListener {
            pontosB++

            binding.pontosBTv.text = "Equipe B: $pontosB"
            verificarPartida()
        }

        binding.tresPontosBBt.setOnClickListener {
            pontosB += 3

            binding.pontosBTv.text = "Equipe B: $pontosB"
            verificarPartida()
        }

        binding.reiniciarBt.setOnClickListener {
            pontosA = 0
            pontosB = 0

            binding.pontosATv.text = "Equipe A: 0"
            binding.pontosBTv.text = "Equipe B: 0"
            binding.mensagemTv.text = ""
            binding.umPontoABt.isEnabled = true

            binding.tresPontosABt.isEnabled = true
            binding.umPontoBBt.isEnabled = true
            binding.tresPontosBBt.isEnabled = true
        }
    }

    private fun verificarPartida() {
        if (pontosA >= 12) {
            binding.mensagemTv.text = "Equipe A venceu!"
        } else if (pontosB >= 12) {
            binding.mensagemTv.text = "Equipe B venceu!"
        } else if (pontosA == 11 && pontosB == 11) {
            binding.mensagemTv.text = "As duas equipes estão na mão de 11"
        } else if (pontosA == 11) {
            binding.mensagemTv.text = "Equipe A está na mão de 11"
        } else if (pontosB == 11) {
            binding.mensagemTv.text = "Equipe B está na mão de 11"
        } else {
            binding.mensagemTv.text = ""
        }

        if (pontosA >= 12 || pontosB >= 12) {
            binding.umPontoABt.isEnabled = false

            binding.tresPontosABt.isEnabled = false

            binding.umPontoBBt.isEnabled = false


            binding.tresPontosBBt.isEnabled = false
        }
    }
}
