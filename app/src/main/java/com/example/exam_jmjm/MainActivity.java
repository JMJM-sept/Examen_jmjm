package com.example.exam_jmjm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

    String numeroImg[] = {"uno","dos","tres"};
    String nombreImg[] = {"Tennis","Soccer","Hockey"};
    int imgs[] = {R.drawable.tennis, R.drawable.soccer, R.drawable.hockey};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView listitaa = findViewById(R.id.listita);
        listitaa.setOnItemClickListener(this);

        Adaptador adaptador = new Adaptador(this, numeroImg, nombreImg,imgs);
        listitaa.setAdapter(adaptador);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

        if (position == 0) {
            Intent intent = new Intent(this, MenuPuntitos.class);
            startActivity(intent);
        }
        else if (position == 1) {
            Toast.makeText(this, "Hola Jeremy", Toast.LENGTH_SHORT).show();
        }
        else if (position == 2) {
            Toast.makeText(this, "hola de nuevo", Toast.LENGTH_SHORT).show();

        }
    }
}