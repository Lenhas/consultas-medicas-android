package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Medico_registro_activity extends AppCompatActivity {
    EditText username_medico_registro, nome_medico_registro, especialidade, password_medico_registro;
    Button registro_registro;
    DataBaseHelper mydb;
    boolean estado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medico_registro);

        username_medico_registro = (EditText) findViewById(R.id.username_medico_registro);
        nome_medico_registro = (EditText) findViewById(R.id.nome_medico_registro);
        especialidade = (EditText) findViewById(R.id.especialidade);
        password_medico_registro = (EditText) findViewById(R.id.password_medico_registro);

        registro_registro = (Button) findViewById(R.id.butao_registrar_medico_registro);

        mydb = new DataBaseHelper(this);


        registro_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Medico_tabela medico_tabela = new Medico_tabela(username_medico_registro.getText().toString(), nome_medico_registro.getText().toString(), especialidade.getText().toString(), password_medico_registro.getText().toString());

                if (username_medico_registro.getText().toString().equals("") || nome_medico_registro.getText().toString().equals("") || especialidade.getText().toString().equals("") || password_medico_registro.getText().toString().equals("")) {
                    Toast.makeText(Medico_registro_activity.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {

                    estado = mydb.RegistrarMedico(medico_tabela);
                    if (estado == false) {
                        Toast.makeText(Medico_registro_activity.this, "ERRO", Toast.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent(Medico_registro_activity.this, Medico.class);
                        startActivity(intent);
                    }
                }


            }
        });

    }
}