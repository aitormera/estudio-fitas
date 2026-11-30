package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonReiniciar: Button = findViewById(R.id.buttonReiniciar)
        val casillas: Array<Button> = arrayOf<Button>(
            findViewById(R.id.b1), findViewById(R.id.b2), findViewById(R.id.b3),
            findViewById(R.id.b4), findViewById(R.id.b5), findViewById(R.id.b6),
            findViewById(R.id.b7), findViewById(R.id.b8), findViewById(R.id.b9)
        )
        var turno: String = "X"

        for (b in casillas) {
            b.setOnClickListener {
                if (b.text.toString() == "") {
                    b.text = turno
                    if (turno == "X") {
                        turno = "O"
                    } else {
                        turno = "X"
                    }
                }
            }
        }

        buttonReiniciar.setOnClickListener {
            for (b in casillas) {
                b.text = ""
            }
            turno = "X"
        }
    }
}
