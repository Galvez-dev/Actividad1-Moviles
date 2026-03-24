package com.example.appprincipal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalculadoraActivity extends AppCompatActivity {

    private EditText caja;
    private String cadena = "";
    private String operacion = "";
    private double num1 = 0;
    private double num2 = 0;
    private String operador = "";
    private double memoria = 0;
    private boolean operacionRealizada = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);
        caja = findViewById(R.id.caja);
    }

    public void agregar(View v) {
        // No permitir dos puntos en el mismo número
        if (cadena.contains(".")) return;
        // No permitir punto sin número antes
        if (cadena.equals("")) {
            cadena = "0.";
            operacion = operacion + "0.";
        } else {
            cadena = cadena + ".";
            operacion = operacion + ".";
        }
        visualizar();
    }

    public void borrar(View v) {
        int l = operacion.length();
        if (l > 0) {
            String ultimo = String.valueOf(operacion.charAt(l - 1));
            if (ultimo.equals("+") || ultimo.equals("-") || ultimo.equals("*") || ultimo.equals("/")) {
                operador = "";
            }
            operacion = operacion.substring(0, l - 1);
            cadena = operacion;
            visualizar();
        }
    }

    public void borrarTodo(View v) {
        cadena = "";
        operacion = "";
        num1 = 0;
        num2 = 0;
        operador = "";
        operacionRealizada = false;
        visualizar();
    }

    private void agregarNumero(String num) {
        // Si se acaba de realizar una operacion empieza de nuevo
        if (operacionRealizada) {
            cadena = "";
            operacion = "";
            operacionRealizada = false;
        }
        cadena = cadena + num;
        operacion = operacion + num;
        visualizar();
    }

    public void t0(View v) { agregarNumero("0"); }
    public void t1(View v) { agregarNumero("1"); }
    public void t2(View v) { agregarNumero("2"); }
    public void t3(View v) { agregarNumero("3"); }
    public void t4(View v) { agregarNumero("4"); }
    public void t5(View v) { agregarNumero("5"); }
    public void t6(View v) { agregarNumero("6"); }
    public void t7(View v) { agregarNumero("7"); }
    public void t8(View v) { agregarNumero("8"); }
    public void t9(View v) { agregarNumero("9"); }

    private void aplicarOperador(String op) {
        // No permitir operador si no hay numero
        if (cadena.equals("")) return;
        // No permitir dos operadores seguidos
        if (!operador.equals("")) {
            calcularParcial();
        }
        num1 = Double.parseDouble(cadena);
        operador = op;
        operacion = operacion + op;
        cadena = "";
        visualizar();
    }

    private void calcularParcial() {
        if (!cadena.equals("") && !operador.equals("")) {
            num2 = Double.parseDouble(cadena);
            double resultado = 0;
            switch (operador) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        caja.setText("Error: división por cero");
                        cadena = "";
                        operacion = "";
                        operador = "";
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }
            num1 = resultado;
            cadena = formatearResultado(resultado);
        }
    }

    public void suma(View v) { aplicarOperador("+"); }
    public void resta(View v) { aplicarOperador("-"); }
    public void multiplicacion(View v) { aplicarOperador("*"); }
    public void division(View v) { aplicarOperador("/"); }

    public void igual(View v) {
        if (!cadena.equals("") && !operador.equals("")) {
            calcularParcial();
            operacion = cadena;
            operador = "";
            operacionRealizada = true;
            visualizar();
        }
    }

    private String formatearResultado(double resultado) {
        // Si el resultado es entero mostrar sin decimales
        if (resultado == (long) resultado) {
            return String.valueOf((long) resultado);
        } else {
            return String.valueOf(resultado);
        }
    }

    public void guardarMemoria(View v) {
        if (!cadena.equals("")) {
            memoria = Double.parseDouble(cadena);
            Toast.makeText(this, "Guardado en memoria: " + formatearResultado(memoria), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No hay número para guardar", Toast.LENGTH_SHORT).show();
        }
    }

    public void recuperarMemoria(View v) {
        if (memoria != 0) {
            cadena = formatearResultado(memoria);
            operacion = operacion + cadena;
            visualizar();
        } else {
            Toast.makeText(this, "La memoria está vacía", Toast.LENGTH_SHORT).show();
        }
    }

    public void regresarMenu(View v) {
        Intent intent = new Intent(CalculadoraActivity.this, MenuActivity.class);
        startActivity(intent);
    }

    public void visualizar() {
        caja.setText(operacion);
    }
}