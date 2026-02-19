package mx.itson.edu.practicaa3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        var btnAntojitos: Button = findViewById(R.id.btnAntojitos) as Button
        var btnEspecialidades: Button = findViewById(R.id.btnEspecialidades) as Button
        var btnCombinaciones: Button = findViewById(R.id.btnCombinaciones) as Button
        var btnTortas: Button = findViewById(R.id.btnTortas) as Button
        var btnSopas: Button = findViewById(R.id.btnSopas) as Button
        var btnDrinks: Button = findViewById(R.id.btnDrinks) as Button




        btnAntojitos.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "antojitos")
            startActivity(intent)
        }
        btnEspecialidades.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "especialidades")
            startActivity(intent)
        }
        btnCombinaciones.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "combinaciones")
            startActivity(intent)
        }
btnSopas.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "sopas")
    startActivity(intent)
        }
        btnTortas.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "tortas")
            startActivity(intent)

        }
        btnDrinks.setOnClickListener {
            val intent: Intent = Intent(this, ProductosActivity::class.java)
            intent.putExtra("menuType", "drinks")
            startActivity(intent)
        }





    }
}