package com.tecsup.applab13

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import com.tecsup.applab13.model.Book

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private val bookList = ArrayList<Book>()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        recyclerView = findViewById(R.id.rvBooks)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadBooks()
    }

    private fun loadBooks() {
        db.collection("books")
            .get()
            .addOnSuccessListener { result ->
                bookList.clear()
                for (doc in result) {
                    val book = doc.toObject(Book::class.java)
                    bookList.add(book)
                }
                recyclerView.adapter = BookAdapter(bookList)
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al cargar libros", Toast.LENGTH_SHORT).show()
            }
    }
}