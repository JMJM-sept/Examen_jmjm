package com.example.exam_jmjm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class Adaptador extends BaseAdapter {

    Context contexto;
    String numeroImg[];
    String nombreimg[];
    int idImg[];
    LayoutInflater inflater;


    public Adaptador(Context contexto, String[] numeroImg, String[] nombreimg, int[] idImg) {
        this.contexto = contexto;
        this.numeroImg = numeroImg;
        this.nombreimg = nombreimg;
        this.idImg = idImg;
        this.inflater = LayoutInflater.from(contexto);
    }

    @Override
    public int getCount() {
        return numeroImg.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView = inflater.inflate(R.layout.basurita, null);

        TextView texto1 = convertView.findViewById(R.id.textview);
        TextView texto2 = convertView.findViewById(R.id.textview2);
        ImageView imgg = convertView.findViewById(R.id.imagencitas);

        texto1.setText(numeroImg[position]);
        texto2.setText(nombreimg[position]);
        imgg.setImageResource(idImg[position]);

        return convertView;
    }
}
