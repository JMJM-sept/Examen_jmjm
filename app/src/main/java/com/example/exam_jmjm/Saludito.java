package com.example.exam_jmjm;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class Saludito extends Fragment implements View.OnClickListener {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View vistita = inflater.inflate(R.layout.fragment_saludito, container, false);
        // Inflate the layout for this fragment
        Button saludillo = vistita.findViewById(R.id.saludobtn);
        saludillo.setOnClickListener(this);

        return vistita;
    }

    @Override
    public void onClick(View v) {
        Toast.makeText(getContext(), "Hola JMJM", Toast.LENGTH_SHORT).show();
    }
}