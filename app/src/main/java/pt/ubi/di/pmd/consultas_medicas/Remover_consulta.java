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

public class Remover_consulta extends AppCompatActivity {
    String username_paciente;

    DataBaseHelper db;

    ListView lista_ids;

    ArrayList<String> listid;
    ArrayAdapter adapter;

    EditText id_consulta;

    Button Desmarcar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remover_consulta);

        username_paciente = getIntent().getStringExtra("key_paciente");
        id_consulta = (EditText) findViewById(R.id.text_escolher_id_desmarcar);

        db = new DataBaseHelper(this);

        listid = new ArrayList<>();
        lista_ids = (ListView) findViewById(R.id.listview_consultas_desmarcar);


        Desmarcar = (Button) findViewById(R.id.desmarcar_consulta_remover);

        Desmarcar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (id_consulta.getText().toString().equals("")) {
                    Toast.makeText(Remover_consulta.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {
                    if (db.VerificarExistenciaConsultas(username_paciente)) {
                        Toast.makeText(Remover_consulta.this, "Consulta desmarcada com sucesso ", Toast.LENGTH_LONG).show();
                        db.DesmarcarCompromisso(Integer.parseInt(id_consulta.getText().toString()));
                        Intent intent = new Intent(Remover_consulta.this, Menu_paciente.class);
                        intent.putExtra("key_paciente", username_paciente);
                        startActivity(intent);
                    } else {
                        Toast.makeText(Remover_consulta.this, "Não tem consultas agendadas ", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(Remover_consulta.this, Menu_paciente.class);
                        intent.putExtra("key_paciente", username_paciente);
                        startActivity(intent);
                    }
                }


            }
        });

        VerData();

        lista_ids.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

            }
        });
    }

    private void VerData() {
        Cursor cursor = db.VerIdConsultas(username_paciente);

        while (cursor.moveToNext()) {
            listid.add(cursor.getString(0));
        }
        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, listid);
        lista_ids.setAdapter(adapter);
    }
}