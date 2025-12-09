package com.example.p3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioButton rbHombre, rbMujer, rbOtros;
    CheckBox cbCasa, cbOficina, cbPublico;
    Button btnRevisarRB, btnRevisarCB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Vincular componentes
        rbHombre = findViewById(R.id.rbHombre);
        rbMujer = findViewById(R.id.rbMujer);
        rbOtros = findViewById(R.id.rbOtros);

        cbCasa = findViewById(R.id.cbCasa);
        cbOficina = findViewById(R.id.cbOficina);
        cbPublico = findViewById(R.id.cbPublico);

        btnRevisarRB = findViewById(R.id.btnRevisarRB);
        btnRevisarCB = findViewById(R.id.btnRevisarCB);

        // 2. Listener para RadioButtons (Sexo)
        btnRevisarRB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                verificarSexo();
            }
        });

        // 3. Listener para CheckBoxes (Internet)
        btnRevisarCB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                verificarConexion();
            }
        });
    }

    private void verificarSexo() {
        if (rbHombre.isChecked()) {
            mensaje("Seleccionó: Hombre");
        } else if (rbMujer.isChecked()) {
            mensaje("Seleccionó: Mujer");
        } else if (rbOtros.isChecked()) {
            mensaje("Seleccionó: Otros");
        } else {
            mensaje("No ha seleccionado sexo");
        }
    }

    private void verificarConexion() {
        // Usamos StringBuilder para juntar todas las opciones seleccionadas
        StringBuilder resultados = new StringBuilder();
        resultados.append("Conexiones: ");

        if (cbCasa.isChecked()) resultados.append(" [Casa] ");
        if (cbOficina.isChecked()) resultados.append(" [Oficina] ");
        if (cbPublico.isChecked()) resultados.append(" [Público] ");

        mensaje(resultados.toString());
    }

    // Método auxiliar para no escribir Toast.makeText a cada rato
    private void mensaje(String texto) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show();
    }
}