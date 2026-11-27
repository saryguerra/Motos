package com.example.motosapi;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rcvMotos;
    private TextView txtEstado;

    private List<Moto> listaMotos;
    private MotoAdaptador adaptador;

    private static final String URL =
            "https://vpic.nhtsa.dot.gov/api/vehicles/GetMakesForVehicleType/motorcycle?format=json";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvMotos = findViewById(R.id.rcv_motos);
        txtEstado = findViewById(R.id.txt_estado);

        rcvMotos.setLayoutManager(new LinearLayoutManager(this));

        listaMotos = new ArrayList<>();
        adaptador = new MotoAdaptador(listaMotos);
        rcvMotos.setAdapter(adaptador);

        cargarMotos();
    }

    private void cargarMotos() {

        txtEstado.setText("Cargando motocicletas...");

        RequestQueue cola = Volley.newRequestQueue(this);

        JsonObjectRequest solicitud = new JsonObjectRequest(
                Request.Method.GET,
                URL,
                null,

                respuesta -> {

                    try {
                        listaMotos.clear();

                        JSONArray resultados =
                                respuesta.getJSONArray("Results");

                        for (int i = 0; i < resultados.length(); i++) {

                            JSONObject motoJson =
                                    resultados.getJSONObject(i);

                            String marca = motoJson.optString(
                                    "MakeName", "Sin marca");

                            String modelo = "Modelo no especificado";
                            String anio = "No especificado";
                            String tipo = "Motocicleta";
                            String motor = "No disponible";

                            Moto moto = new Moto(
                                    marca,
                                    modelo,
                                    anio,
                                    tipo,
                                    motor
                            );

                            listaMotos.add(moto);
                        }

                        adaptador.notifyDataSetChanged();

                        txtEstado.setText(
                                "Marcas encontradas: " + listaMotos.size()
                        );

                    } catch (Exception e) {

                        txtEstado.setText(
                                "Error al procesar los datos: "
                                        + e.getMessage()
                        );
                    }
                },

                error -> {

                    if (error.networkResponse != null) {

                        txtEstado.setText(
                                "Error HTTP: "
                                        + error.networkResponse.statusCode
                        );

                    } else {

                        txtEstado.setText(
                                "Error de conexión. Verifica tu internet."
                        );
                    }
                }
        );

        cola.add(solicitud);
    }
}
