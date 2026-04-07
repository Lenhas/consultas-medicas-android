package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Menu_paciente extends AppCompatActivity {
    Button adicionar_consulta, voltar, desmarcar;
    String username_paciente;
    RecyclerView recyclerView;

    DataBaseHelper db;

    ArrayList<String> medico_username_consulta, dia_consulta, mes_consulta, ano_consulta, hora_consulta, id_consulta;

    CustomAdaptar_Paciente customAdaptar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_menu_paciente);

        username_paciente = getIntent().getStringExtra("key_paciente");

        adicionar_consulta = (Button) findViewById(R.id.fab_paciente);
        voltar = (Button) findViewById(R.id.butao_voltar_menu_paciente);
        desmarcar = (Button) findViewById(R.id.butao_desmarcar);

        db = new DataBaseHelper(this);

        recyclerView = findViewById(R.id.recycle_view_pacientes);

        medico_username_consulta = new ArrayList<>();
        dia_consulta = new ArrayList<>();
        mes_consulta = new ArrayList<>();
        ano_consulta = new ArrayList<>();
        hora_consulta = new ArrayList<>();
        id_consulta = new ArrayList<>();

        VerDataConsulta(username_paciente);

        customAdaptar = new CustomAdaptar_Paciente(Menu_paciente.this, medico_username_consulta, dia_consulta, mes_consulta, ano_consulta, hora_consulta, id_consulta);
        recyclerView.setAdapter(customAdaptar);
        recyclerView.setLayoutManager(new LinearLayoutManager(Menu_paciente.this));

        adicionar_consulta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Menu_paciente.this, adicionar_consulta.class);
                intent.putExtra("key_paciente", username_paciente);
                startActivity(intent);
            }
        });
        voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Menu_paciente.this, MainActivity.class);
                startActivity(intent);
            }
        });

        desmarcar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Menu_paciente.this, Remover_consulta.class);
                intent.putExtra("key_paciente", username_paciente);
                startActivity(intent);
            }
        });

    }

    public void VerDataConsulta(String username_paciente) {
        Cursor cursor = db.LerCompromissos(username_paciente);
        if (cursor.getCount() == 0) {
            Toast.makeText(Menu_paciente.this, "Não tens consultas!!Estas saudável!!", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                medico_username_consulta.add(cursor.getString(2));
                dia_consulta.add(cursor.getString(3));
                mes_consulta.add(cursor.getString(4));
                ano_consulta.add(cursor.getString(5));
                hora_consulta.add(cursor.getString(6));
                id_consulta.add(cursor.getString(0));
            }
        }

    }
}