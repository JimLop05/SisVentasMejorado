package com.example.sisventas;

import java.util.ArrayList;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends Activity {

    int platos[] = {
            R.drawable.p01, R.drawable.p02,R.drawable.p03,R.drawable.p04,R.drawable.p05, 
            R.drawable.p06,R.drawable.p07,R.drawable.p08,R.drawable.p09,R.drawable.p10,
            R.drawable.p11,R.drawable.p12,R.drawable.p13,R.drawable.p14,R.drawable.p15 ,
            R.drawable.p16,R.drawable.p17,R.drawable.p18,R.drawable.p19,R.drawable.p20 ,
            R.drawable.p21,R.drawable.p22,R.drawable.p23,R.drawable.p24,R.drawable.p25,
            R.drawable.p26 };

    String titulos[] = {"CHARQUECAN", "PAPAS A LA HUANCAINA", "MAJADITO", "PIQUE MACHO","HAMBURGUESA",
            "SILPANCHO", "PLATO PACEÑO", "SAJTA", "MILANESA", "RAMEN", "POLLO AL HORNO", "SALCHIPAPA",
            "CALAMAR", "CHICHARRON POLLO", "ASADO", "CHICHARRON CERDO", "ISPI", "CHAIRO", "PURE DE PAPAS",
            "AJI DE FIDEO", "SUSHI 1", "SUSHI 2","AJI DE RACACHA", "BIFFE", "SALMON", "SILPANCHO COCHABAMBINO"};

    int precios[] = {35,20,25,40,18,28,30,27,32,45,33,15,60,28,55,40,22,18,12,20,55,75,15,45,70,35};

    int Indice = 0;
    int totalPagar = 0;
    int cantidadesCompradas[] = new int[platos.length];

    ImageView imageView1;
    TextView textView2;
    EditText editText1, editText2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView1 = (ImageView) findViewById(R.id.imageView1);
        textView2 = (TextView) findViewById(R.id.textView2);
        editText1 = (EditText) findViewById(R.id.editText1);
        editText2 = (EditText) findViewById(R.id.editText2);

        actualizarPlato();
    }

    private void actualizarPlato() {
        imageView1.setImageResource(platos[Indice]);
        textView2.setText(titulos[Indice] + " " + precios[Indice] + " Bs.");
        editText1.setText(String.valueOf(cantidadesCompradas[Indice]));
        editText2.setText(String.valueOf(totalPagar));
    }

    public void anterior(View vista){
        Indice--;
        if(Indice < 0) Indice = platos.length - 1;
        actualizarPlato();
    }

    public void siguiente(View vista){
        Indice++;
        if(Indice >= platos.length) Indice = 0;
        actualizarPlato();
    }

    public void comprar(View vista){
        cantidadesCompradas[Indice]++;
        totalPagar += precios[Indice];
        actualizarPlato();
    }

    public void devolver(View vista){
        if(cantidadesCompradas[Indice] > 0){
            cantidadesCompradas[Indice]--;
            totalPagar -= precios[Indice];
        }
        actualizarPlato();
    }

    public void facturar(View vista) {
        ArrayList<String> listaPlatos = new ArrayList<String>();
        ArrayList<Integer> listaCantidades = new ArrayList<Integer>();
        ArrayList<Integer> listaSubtotales = new ArrayList<Integer>();

        for (int i = 0; i < platos.length; i++) {
            if (cantidadesCompradas[i] > 0) {
                listaPlatos.add(titulos[i]);
                listaCantidades.add(cantidadesCompradas[i]);
                listaSubtotales.add(cantidadesCompradas[i] * precios[i]);
            }
        }

        Intent vf = new Intent(this, FacturaActivity.class);
        vf.putStringArrayListExtra("PLATOS", listaPlatos);
        vf.putIntegerArrayListExtra("CANTIDADES", listaCantidades);
        vf.putIntegerArrayListExtra("SUBTOTALES", listaSubtotales);
        vf.putExtra("TOTALPAGAR", totalPagar);
        startActivity(vf);
    }
}
