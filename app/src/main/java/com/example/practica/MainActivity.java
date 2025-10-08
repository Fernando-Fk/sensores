package com.example.practica;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.badge.BadgeUtils;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private SensorManager gestorSensores;
    private Button btnActualizar;
    private RecyclerView listaSensores;
    private List<String> nombresSensores = new ArrayList<>();
    private SensorAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listaSensores = findViewById(R.id.listaSensores);
        btnActualizar = findViewById(R.id.btnActualizar);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarSensores();
                Toast.makeText(MainActivity.this,"Lista actualizada", Toast.LENGTH_SHORT);
            }
        });
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this, 2);
        listaSensores.setLayoutManager(layoutManager);

        adaptador = new SensorAdapter(nombresSensores);
        listaSensores.setAdapter(adaptador);

        btnActualizar.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(MainActivity.this, "Lista actualizada", Toast.LENGTH_SHORT).show();
        });



    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        nombresSensores.clear();
        for (Sensor sensor : lista) {
            nombresSensores.add(sensor.getName());
        }
        adaptador = new SensorAdapter(nombresSensores);
        listaSensores.setAdapter(adaptador);
    }



}