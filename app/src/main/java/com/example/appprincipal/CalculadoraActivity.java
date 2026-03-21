package com.example.appprincipal;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class CalculadoraActivity extends AppCompatActivity {

    private EditText caja;

    private String cadena = "";
    private String operacion = "";

    private double num1 = 0;
    private double num2 = 0;
    private String operador = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);

        caja = findViewById(R.id.caja);
    }

    public void agregar(View v){
        int pos = cadena.indexOf(".");
        if(pos == -1){
            cadena = cadena + ".";
            operacion = operacion + ".";
            visualizar();
        }
    }

    public void borrar(View v){
        int l = operacion.length();
        if(l > 0){
            operacion = operacion.substring(0,l-1);
            cadena = operacion;
            visualizar();
        }
    }

    public void borrarTodo(View v){
        cadena = "";
        operacion = "";
        num1 = 0;
        num2 = 0;
        operador = "";
        visualizar();
    }

    public void t0(View v){
        cadena = cadena + "0";
        operacion = operacion + "0";
        visualizar();
    }

    public void t1(View v){
        cadena = cadena + "1";
        operacion = operacion + "1";
        visualizar();
    }

    public void t2(View v){
        cadena = cadena + "2";
        operacion = operacion + "2";
        visualizar();
    }

    public void t3(View v){
        cadena = cadena + "3";
        operacion = operacion + "3";
        visualizar();
    }

    public void t4(View v){
        cadena = cadena + "4";
        operacion = operacion + "4";
        visualizar();
    }

    public void t5(View v){
        cadena = cadena + "5";
        operacion = operacion + "5";
        visualizar();
    }

    public void t6(View v){
        cadena = cadena + "6";
        operacion = operacion + "6";
        visualizar();
    }

    public void t7(View v){
        cadena = cadena + "7";
        operacion = operacion + "7";
        visualizar();
    }

    public void t8(View v){
        cadena = cadena + "8";
        operacion = operacion + "8";
        visualizar();
    }

    public void t9(View v){
        cadena = cadena + "9";
        operacion = operacion + "9";
        visualizar();
    }

    public void suma(View v){
        if(!cadena.equals("")){
            num1 = Double.parseDouble(cadena);
            operador = "+";
            operacion = operacion + "+";
            cadena = "";
            visualizar();
        }
    }

    public void resta(View v){
        if(!cadena.equals("")){
            num1 = Double.parseDouble(cadena);
            operador = "-";
            operacion = operacion + "-";
            cadena = "";
            visualizar();
        }
    }

    public void multiplicacion(View v){
        if(!cadena.equals("")){
            num1 = Double.parseDouble(cadena);
            operador = "*";
            operacion = operacion + "*";
            cadena = "";
            visualizar();
        }
    }

    public void division(View v){
        if(!cadena.equals("")){
            num1 = Double.parseDouble(cadena);
            operador = "/";
            operacion = operacion + "/";
            cadena = "";
            visualizar();
        }
    }

    public void igual(View v){
        if(!cadena.equals("")){
            num2 = Double.parseDouble(cadena);
            double resultado = 0;

            if(operador.equals("+")){
                resultado = num1 + num2;
            }

            if(operador.equals("-")){
                resultado = num1 - num2;
            }

            if(operador.equals("*")){
                resultado = num1 * num2;
            }

            if(operador.equals("/")){
                if(num2 != 0){
                    resultado = num1 / num2;
                }else{
                    caja.setText("Error");
                    return;
                }
            }

            cadena = String.valueOf(resultado);
            operacion = cadena;
            visualizar();
        }
    }

    public void visualizar(){
        caja.setText(operacion);
    }
    public void regresar(View v) {
        finish();
    }
}