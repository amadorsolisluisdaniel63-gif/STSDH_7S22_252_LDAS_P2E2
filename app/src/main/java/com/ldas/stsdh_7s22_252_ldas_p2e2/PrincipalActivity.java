package com.ldas.stsdh_7s22_252_ldas_p2e2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class PrincipalActivity extends AppCompatActivity {
    Spinner spestados;
    String[] strestados;
    List<String> ListEstados;
    ArrayAdapter<String> adapatador;

    TextView lblestado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        strestados = new String[]{"Nuevo leon","CDMX","Hidalgo","Guanajuato","Estado de Mexico"};
        spestados = findViewById(R.id.spEstados);
        lblestado = findViewById(R.id.lblEstado);
        ListEstados = new ArrayList<>();
        Collections.addAll(ListEstados,strestados);
        adapatador = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,ListEstados);
        spestados.setAdapter(adapatador);
        spestados.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                lblestado.setText("estado seleccionados es: "+spestados.getSelectedItem().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });



    }
}
