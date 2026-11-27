package com.example.motosapi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MotoAdaptador extends RecyclerView.Adapter<MotoAdaptador.ViewHolder> {

    private List<Moto> datos;

    public MotoAdaptador(List<Moto> datos) {
        this.datos = datos;
    }

    @NonNull
    @Override
    public MotoAdaptador.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_moto, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MotoAdaptador.ViewHolder holder, int position) {

        Moto dato = datos.get(position);
        holder.bind(dato);
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txt_marca, txt_modelo, txt_anio, txt_tipo, txt_motor;
        ImageView img_moto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txt_marca = itemView.findViewById(R.id.txt_marca);
            txt_modelo = itemView.findViewById(R.id.txt_modelo);
            txt_anio = itemView.findViewById(R.id.txt_anio);
            txt_tipo = itemView.findViewById(R.id.txt_tipo);
            txt_motor = itemView.findViewById(R.id.txt_motor);
            img_moto = itemView.findViewById(R.id.img_moto);
        }

        public void bind(Moto dato) {

            txt_marca.setText(dato.getMarca());
            txt_modelo.setText(dato.getModelo());
            txt_anio.setText("Año: " + dato.getAnio());
            txt_tipo.setText("Tipo: " + dato.getTipo());
            txt_motor.setText("Motor: " + dato.getMotor());

            img_moto.setImageResource(R.drawable.moto);
        }
    }
}
