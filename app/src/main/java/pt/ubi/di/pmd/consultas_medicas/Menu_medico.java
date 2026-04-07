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

public class Menu_medico extends AppCompatActivity {
    String username_medico;
    Button mail, voltar;
    RecyclerView recyclerView;

    DataBaseHelper db;

    //id_consulta vai conter o email do paciente neste contexto
    ArrayList<String> paciente_username_consulta, dia_consulta, mes_consulta, ano_consulta, hora_consulta, id_consulta;

    CustomAdaptar_Medico customAdaptar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_medico);

        username_medico = getIntent().getStringExtra("key_medico");

        voltar = (Button) findViewById(R.id.butao_voltar_menu_medico);
        mail = (Button) findViewById(R.id.mail_medico);

        db = new DataBaseHelper(this);

        recyclerView = findViewById(R.id.recycle_view_medico);

        paciente_username_consulta = new ArrayList<>();
        dia_consulta = new ArrayList<>();
        mes_consulta = new ArrayList<>();
        ano_consulta = new ArrayList<>();
        hora_consulta = new ArrayList<>();
        id_consulta = new ArrayList<>();

        VerDataConsulta(username_medico);

        customAdaptar = new CustomAdaptar_Medico(Menu_medico.this, paciente_username_consulta, dia_consulta, mes_consulta, ano_consulta, hora_consulta, id_consulta);
        recyclerView.setAdapter(customAdaptar);
        recyclerView.setLayoutManager(new LinearLayoutManager(Menu_medico.this));


        voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Menu_medico.this, MainActivity.class);
                startActivity(intent);
            }
        });

        mail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Menu_medico.this, Email.class);
                startActivity(intent);
            }
        });


    }


    private void VerDataConsulta(String username_medico) {
        Cursor cursor = db.LerCompromissosMedico(username_medico);
        if (cursor.getCount() == 0) {
            Toast.makeText(Menu_medico.this, "Não tens consultas!!Estas saudável!!", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                paciente_username_consulta.add(cursor.getString(1));
                dia_consulta.add(cursor.getString(3));
                mes_consulta.add(cursor.getString(4));
                ano_consulta.add(cursor.getString(5));
                hora_consulta.add(cursor.getString(6));
                id_consulta.add(cursor.getString(9));
            }
        }
    }
}