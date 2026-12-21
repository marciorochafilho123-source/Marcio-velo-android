package com.marciovelo.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout tela = new LinearLayout(this);
        tela.setOrientation(LinearLayout.VERTICAL);
        tela.setGravity(Gravity.CENTER);
        tela.setPadding(24, 24, 24, 24);
        tela.setBackgroundColor(Color.rgb(5, 8, 20));

        TextView titulo = new TextView(this);
        titulo.setText("MARCIO VELO");
        titulo.setTextColor(Color.CYAN);
        titulo.setTextSize(32);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setGravity(Gravity.CENTER);

        TextView slogan = new TextView(this);
        slogan.setText("Sua conexão com o futuro!");
        slogan.setTextColor(Color.WHITE);
        slogan.setTextSize(18);
        slogan.setGravity(Gravity.CENTER);

        TextView planos = new TextView(this);
        planos.setText(
            "\nPLANOS MARCIO VELO\n\n" +
            "ULTRA — 100 GB\n\n" +
            "PLUS — 65 GB\n\n" +
            "FREE — 5 GB por dia\n\n" +
            "Internet para o futuro!"
        );
        planos.setTextColor(Color.WHITE);
        planos.setTextSize(20);
        planos.setGravity(Gravity.CENTER);

        tela.addView(titulo);
        tela.addView(slogan);
        tela.addView(planos);

        setContentView(tela);
    }
}
