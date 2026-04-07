package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
//IMPORTANTE!!! A Base de dados esta vazia inicialmemnte e necessario registar utilizadores para testar a app
public class MainActivity extends AppCompatActivity {

    Calendar data;
    DataBaseHelper db;
    private Button paciente, medico;
    private int dia_data, mes_data, ano_data, hora_data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DataBaseHelper(this);
        data = Calendar.getInstance();
        int dia_data = data.get(Calendar.DAY_OF_MONTH);
        int mes_data = data.get(Calendar.MONTH) + 1;
        int ano_data = data.get(Calendar.YEAR);
        int hora_data = data.get(Calendar.HOUR_OF_DAY) + 2;

        //remove as consultas já realizadas no inicio da aplicaçao
        db.RemoverCOnsultasExpiradas(dia_data, mes_data, ano_data, hora_data);

        paciente = findViewById(R.id.paciente);
        medico = findViewById(R.id.medico);

        paciente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Paciente.class);
                startActivity(intent);
            }
        });

        medico.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Medico.class);
                startActivity(intent);
            }
        });


    }


}