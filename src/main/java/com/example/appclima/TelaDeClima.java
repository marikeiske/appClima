package com.example.appclima;

import static java.lang.Math.*;

import androidx.annotation.NonNull;
import androidx.car.app.CarContext;
import androidx.car.app.Screen;
import androidx.car.app.model.Action;
import androidx.car.app.model.ActionStrip;
import androidx.car.app.model.Pane;
import androidx.car.app.model.PaneTemplate;
import androidx.car.app.model.Row;
import androidx.car.app.model.Template;


public class TelaDeClima extends Screen {
    public TelaDeClima(@NonNull CarContext carContext){
        super(carContext);
    }

    @NonNull
    @Override
    public Template onGetTemplate() {
        Pane painel = new Pane.Builder()
                .addRow(new Row.Builder().setTitle("Taubaté").addText("Dia de sol").build())
                .addRow(new Row.Builder().setTitle(String.format("%.2f °C", random() * 30)).addText("Sensação de calor").build())
                .addRow(new Row.Builder().setTitle("Vento a 5 km/h").build())
                .build();
//declarar biblioteca
        ActionStrip faixaDeAcoes = new ActionStrip.Builder()
                .addAction(new Action.Builder()
                        .setTitle("Atualizar")
                        .setOnClickListener(this::invalidate)
                        .build())
                .build();
        return new PaneTemplate.Builder(painel)
                .setTitle("Meu App de Clima")
                .setActionStrip(faixaDeAcoes)
                .build();

    }

}
