package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Escolher_medico extends AppCompatActivity {
    int hora, dia, mes, ano;
    String especialidade, username_paciente;

    DataBaseHelper db;

    ListView lista_medicos;

    ArrayList<String> listmedico;
    ArrayAdapter adapter;

    EditText username_medico;

    Button marcar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_escolher_medico);

        hora = Integer.parseInt(getIntent().getStringExtra("key_hora"));
        dia = Integer.parseInt(getIntent().getStringExtra("key_dia"));
        mes = Integer.parseInt(getIntent().getStringExtra("key_mes"));
        ano = Integer.parseInt(getIntent().getStringExtra("key_ano"));
        especialidade = getIntent().getStringExtra("key_especialidade");
        username_paciente = getIntent().getStringExtra("key_paciente");

        username_medico = (EditText) findViewById(R.id.text_escolher_medico);

        db = new DataBaseHelper(this);


        listmedico = new ArrayList<>();
        lista_medicos = (ListView) findViewById(R.id.listview_medicos);


        marcar = (Button) findViewById(R.id.marcar_consulta);

        marcar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Compromisso_tabela compromisso = new Compromisso_tabela(dia, mes, ano, hora, username_medico.getText().toString(), username_paciente);
                if (username_medico.getText().toString().equals("")) {
                    Toast.makeText(Escolher_medico.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {
                    if (db.VerificarMedicoDisponibilidade(username_medico.getText().toString(), hora, dia, mes, ano)) {
                        if (db.MarcarCompromisso(compromisso)) {
                            Toast.makeText(Escolher_medico.this, "Marcação agendada com sucesso!!", Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(Escolher_medico.this, adicionar_consulta.class);
                            intent.putExtra("key_paciente", username_paciente);
                            startActivity(intent);
                        } else {
                            Toast.makeText(Escolher_medico.this, "ERRO!!", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(Escolher_medico.this, "Medico ocupado, escolha ", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(Escolher_medico.this, adicionar_consulta.class);
                        intent.putExtra("key_paciente", username_paciente);
                        startActivity(intent);
                    }
                }


            }
        });

        VerData();


        lista_medicos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

            }
        });

    }

    private void VerData() {
        Cursor cursor = db.VerMedicos(especialidade);

        while (cursor.moveToNext()) {
            listmedico.add(cursor.getString(0));
        }
        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, listmedico);
        lista_medicos.setAdapter(adapter);


    }
}