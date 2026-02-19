package mx.itson.edu.practicaa3

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductosActivity : AppCompatActivity() {
    var menu : ArrayList<Product> = ArrayList<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_productos)
        var menuOpcion: String? = intent.getStringExtra("menuType")

        agregarProductos(menuOpcion)
        var listview: ListView = findViewById(R.id.listView) as ListView
        var adaptador: AdaptadorProductos = AdaptadorProductos(this, menu)
        listview.adapter = adaptador

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }

    fun agregarProductos(option: String?){
        when(option){
            "antojitos" ->{
                menu.add(Product("Tostadas", R.drawable.tostadas, "Tostadas crujientes cubiertas con frijoles, carne y guarniciones frescas.", 5.50))
                menu.add(Product("Huaraches", R.drawable.cinco, "Tortilla gruesa con frijoles, tu carne favorita, lechuga, queso fresco y crema - Big thick tortilla with beans, your choice of meat, fresh cheese, and sour cream.", 11.49));
                menu.add(Product("Sincronizada", R.drawable.sincronizadas, "Tortilla de harina rellena con queso y jamón. Acompañada de lechuga, crema y guacamole. Two four tortillas filled with ham and cheese. Served with lettuce, sour cream, and guacamole.", 7.99));
                menu.add(Product("Grigas", R.drawable.gringas, "Tortilla de harina con queso, carne al pastor y piña. Flour tortilla filled with cheese, marinated pork and pineapple.", 8.39));
                menu.add(Product("Fajita Quesadilla", R.drawable.fajitaquesadilla, "Quesadilla extra grande (10 inches), rellena con tu carne favorita, cebolla asada, chile morron. Servida con arroz, frijoles, lechuga, crema y pico de gallo. 10 inches quesadilla filled with your choice of meat, cooked with grilled onions, banana peppers and tomatoes. Served with rice, beas, lettuce, sour cream and pico de gallo.", 14.59));
                menu.add(Product("Quesadillas", R.drawable.quesadillas, "Rellenas con su carne favorita, servidas con ensalada", 6.29));
                menu.add(Product("Sopes", R.drawable.sopes, "Tortilla gruesa cubierta de frijoles, tu carne favorita, lechuga, queso fresco y crema.", 3.99));
                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.antojitos)

            };
            "especialidades" ->{
                menu.add(Product("Botana de Camarones", R.drawable.botanacamarones, "Camarones preparados al gusto (Mojo de Ajo o a la Diabla).", 19.99));
                menu.add(Product("Tacos", R.drawable.taco, "Tacos tradicionales de tortilla de maíz con su carne preferida.", 2.99));
                menu.add(Product("Burrito Pepe", R.drawable.burritopepe, "Flour tortilla filled with your choice of meat with beans, lettuce, sour cream, guacamole and pico de gallo. Served with a side of rice.", 10.99));
                menu.add(Product("COCTEL DE CAMARON", R.drawable.coctel, "shrimp, pico de gallo, avocado, lime and coctel sauce. served cold.", 17.99));
                menu.add(Product("COCTEL MIXTO", R.drawable.coctel, "shrimp, octopus, pico de gallo, avocado, lime and coctel sauce. served cold..", 21.99));
                menu.add(Product("Mojarra Frita", R.drawable.mojarra, "Tilapia frita servida con lechuga, cebolla, jitomate, aguacate y tortillas.", 17.99));
                menu.add(Product("Ceviche", R.drawable.ceviche, "Tilapia, camarones, aguacate y pico de gallo servido con chips. Tilapia, shrimp, avocado and pico de gallo, served with chips.", 6.99));

                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.especialidades)
            }
            "combinaciones" ->{
                menu.add(Product("Los Portales Burrito", R.drawable.burritosportales, "Large flour tortilla filled with grilled cactus, steak, pastor (seasoned pork), grilled onions, rice and beans. Served with a side of lettuce salad, tomatoes, sour cream and guacamole.", 14.59));
                menu.add(Product("Combo tacos", R.drawable.cinco, "Cinco tacos de su carne preferida.", 12.99));
                menu.add(Product("Combinacion tacos", R.drawable.combinationtaco, "Dos tacos de su carne preferida con acompañados de frijol y arroz.", 10.99));
                menu.add(Product("Combinacion burros", R.drawable.cominationburros, "Dos burros de su carne preferida con acompañados de frijol y arroz.", 10.99));
                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.combinations)
            }
            "tortas" ->{
                menu.add(Product("Torta Normal", R.drawable.torta, "All tortas come with lettuce, onions, tomatoes, avocado, sour cream, jalapeno pepper and your choice of meat.", 13.39));
                menu.add(Product("Torta Cubana", R.drawable.tortacubana, "Chorizo, asada, jamon, pastor y queso. Mexican sausage, steak, marinated pork, ham, and cheese.", 14.99));
                menu.add(Product("Torta Milanesa", R.drawable.tortamilanesa, "Breaded steak.", 13.99));
                menu.add(Product("Torta Mixta", R.drawable.tortamixta, "Chorizo, asada y pastor.", 13.99));
                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.tortas)
            }
            "sopas" ->{
                menu.add(Product("Caldo de Camarón", R.drawable.caldocamaron, "Shrimp soup.", 13.99));
                menu.add(Product("Caldo De Res", R.drawable.caldores, "Beef ribs and chuck stew with corn, potato, chayote (squash family), cabage, cilantro, onion, zuccini, carrots, lime, and tortillas..", 8.39));
                menu.add(Product("Menudo", R.drawable.menudo, "Tradicional caldo de pancita de res, acompañado de tortillas.", 7.99));
                menu.add(Product("Pozole", R.drawable.pozole, "WEDNSDAY - SUNDAY Pork ribs and bonston butt stew with homminy and oregano. DO NOT FORGET OUR SALSA BAR TO MAKE IT MORE FLAVORFULL.", 7.99));
                menu.add(Product("Sopa mariscos", R.drawable.sopamariscos, "Seafood soup", 21.99));
                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.sopas)
            }
            "drinks" ->{
                menu.add(Product("Caguama", R.drawable.caguama, "Caguama de tu cerveza preferida.", 9.99));
                menu.add(Product("Charoloza", R.drawable.charolazo, "cerveza con camarones.", 10.99));
                menu.add(Product("Jarritos", R.drawable.jarritos, "", 2.75));
                menu.add(Product("Caguama Michelada", R.drawable.caguamamichelada, "Caguama de tu cerveza preferida michelada.", 12.99));
                menu.add(Product("CubetazoSix", R.drawable.cubetasix, "Cubeta con 6 con su cerbeza preferida.", 11.99));
                menu.add(Product("Cubetazo", R.drawable.cubetasix, "Cubeta  con su cerbeza preferida.", 15.99));
                menu.add(Product("Cerveza Mexicana", R.drawable.mexicanbeer, "", 2.99));
                menu.add(Product("Michelada", R.drawable.michelada, "vaso con clamato y saslsas negras", 3.99));
                menu.add(Product("Sodas", R.drawable.sodas, "", 2.75));
                var imagen: ImageView = findViewById(R.id.imageView)
                imagen.setImageResource(R.drawable.drinks)
            }

        }








    }
    private class AdaptadorProductos: BaseAdapter{
        var producto = ArrayList<Product>()
        var contexto: Context? = null

        constructor(contexto: Context, productos: ArrayList<Product>){
            this.producto = productos
            this.contexto = contexto
        }

        override fun getCount(): Int {
            return producto.size
        }

        override fun getItem(position: Int): Any? {
            return producto[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View? {
            var prod=producto[position]
            var inflador = LayoutInflater.from(contexto)
            var vista = inflador.inflate(R.layout.producto_view, null)

            var imagen = vista.findViewById(R.id.producto_img) as ImageView
            var nombre = vista.findViewById(R.id.producto_nombre) as TextView
            var descripcion = vista.findViewById(R.id.producto_descripcion) as TextView
            var precio = vista.findViewById(R.id.producto_precio) as TextView

            imagen.setImageResource(prod.image)
            nombre.setText(prod.name)
            descripcion.setText(prod.description)
            precio.setText("$${prod.price}")

            return vista
        }
    }
}