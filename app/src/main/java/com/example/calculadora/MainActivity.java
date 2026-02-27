package com.example.calculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etNumero1, etNumero2;

    TextView tvResultado;

    Button btnSumar, btnRestar, btnMultiplicar, btnDividir, btnLimpiar, btnTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    //Vincular elementos de la interfaz
        etNumero1 = findViewById(R.id.num1);
        etNumero2 = findViewById(R.id.num2);
        tvResultado =findViewById(R.id.resul);

        btnSumar = findViewById(R.id.btnAdd);
        btnRestar = findViewById(R.id.btnSustract);
        btnMultiplicar = findViewById(R.id.btnMultiply);
        btnDividir = findViewById(R.id.btnDivide);
        btnLimpiar = findViewById(R.id.btnClear);
        btnTest = findViewById(R.id.btnTest);

        //Listeners para los botones
        btnSumar.setOnClickListener(v -> operar("+"));
        btnRestar.setOnClickListener(v -> operar("-"));
        btnMultiplicar.setOnClickListener(v -> operar("*"));
        btnDividir.setOnClickListener(v -> operar("/"));
        btnLimpiar.setOnClickListener(v -> limpiar());
        btnTest.setOnClickListener(v -> test());

    }

    //Método que realiza la operación
    private void operar(String operacion){
        String num1Str = etNumero1.getText().toString().trim();
        String num2Str = etNumero2.getText().toString().trim();

        //Validaciones
        if (num1Str.isEmpty() || num2Str.isEmpty()){
            Toast.makeText(this,"Ingrese ambos números", Toast.LENGTH_LONG).show();
            return;

        }

        double num1, num2;

                try{
                    num1 = Double.parseDouble(num1Str);
                    num2 = Double.parseDouble(num2Str);

                }catch (NumberFormatException e){
                    Toast.makeText(this,"Ingrese números válidos", Toast.LENGTH_LONG).show();
                    return;
                }

                double resultado = 0;

                switch (operacion){
                    case "+": resultado = num1 + num2;
                    break;

                    case "-": resultado = num1 - num2;
                    break;

                    case "*": resultado = num1 * num2;
                    break;

                    case "/":
                        if(num2==0){
                            Toast.makeText(this,"Error: No se puede dividir por cero", Toast.LENGTH_LONG).show();
                            return;
                        }
                        resultado = num1 / num2;
                    break;

                }

        tvResultado.setText(Double.toString(resultado));

    }

    //Método para limpiar
    private void limpiar(){
        etNumero1.setText("");
        etNumero2.setText("");
        tvResultado.setText("");
        etNumero1.requestFocus();
    }

    //Método para test
    private void test(){
        Toast.makeText(this, "Probando nueva funcionalidad", Toast.LENGTH_LONG).show();
    }

}