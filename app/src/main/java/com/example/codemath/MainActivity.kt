package com.example.codemath

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.codemath.ui.theme.CodeMathTheme
import androidx.compose.runtime.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculator)
        var moneyInput=findViewById<EditText>(R.id.money)
        var percentInput=findViewById<EditText>(R.id.percent)
        var button=findViewById<Button>(R.id.button)
        var tipAmnt=findViewById<TextView>(R.id.tip)
        var totalAmnt=findViewById<TextView>(R.id.total)
        button.setOnClickListener {
            var input1=moneyInput.text;
            var input2=percentInput.text
            if(!input1.isEmpty()&&!input2.isEmpty())
            {
                val base=input1.toString().toDoubleOrNull()
                val tip=input2.toString().toDoubleOrNull()
                if(base!=null&&tip!=null)
                {
                    val tip2=base*(tip/100)
                    val total=base+tip2
                    tipAmnt.setText("Tip: $${"%.2f".format(tip2)}")
                    totalAmnt.setText("Total: $${"%.2f".format(total)}")
                }
            }
        }
        /*
        enableEdgeToEdge()
        setContent {
            CodeMathTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Greeting(
                        name = "Tip Calculator",
                        modifier = Modifier.padding(innerPadding)
                    )
                    Calculator()
                    //Number("name",Modifier.fillMaxSize());
                }
            }
        }
        */

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Welcome to $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CodeMathTheme {
        Greeting("Android")
    }
}
@Composable
fun Calculator()
{
    //
}

