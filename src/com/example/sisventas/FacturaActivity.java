package com.example.sisventas;

import java.util.ArrayList;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

public class FacturaActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_factura);

        TableLayout tabla = (TableLayout) findViewById(R.id.tablaFactura);

        ArrayList<String> platos = getIntent().getStringArrayListExtra("PLATOS");
        ArrayList<Integer> cantidades = getIntent().getIntegerArrayListExtra("CANTIDADES");
        ArrayList<Integer> subtotales = getIntent().getIntegerArrayListExtra("SUBTOTALES");
        int total = getIntent().getIntExtra("TOTALPAGAR", 0);

        // Encabezados
        TableRow header = new TableRow(this);
        header.addView(crearCelda("Plato", true));
        header.addView(crearCelda("Cantidad", true));
        header.addView(crearCelda("Subtotal", true));
        tabla.addView(header);

        // Filas dinámicas
        for (int i = 0; i < platos.size(); i++) {
            TableRow fila = new TableRow(this);
            fila.addView(crearCelda(platos.get(i), false));
            fila.addView(crearCelda(String.valueOf(cantidades.get(i)), false));
            fila.addView(crearCelda(subtotales.get(i) + " Bs.", false));
            tabla.addView(fila);
        }

        // Fila TOTAL
        TableRow filaTotal = new TableRow(this);
        filaTotal.addView(crearCelda("TOTAL", true));
        filaTotal.addView(crearCelda("", true));
        filaTotal.addView(crearCelda(total + " Bs.", true));
        tabla.addView(filaTotal);
    }

    private TextView crearCelda(String texto, boolean esHeader) {
        TextView tv = new TextView(this);
        tv.setText(texto);
        tv.setPadding(4, 4, 4, 4);
        if (esHeader) {
            tv.setTypeface(null, Typeface.BOLD);
        }
        return tv;
    }

    public void retornar(View vista){
        finish();
    }
}
