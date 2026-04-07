package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Paciente_registro_activity extends AppCompatActivity {

    EditText username_paciente_registro, nome_paciente_registro, paciente_mail, password_paciente_registro;
    Button registro_registro;
    DataBaseHelper mydb;
    boolean estado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paciente_registro);

        username_paciente_registro = (EditText) findViewById(R.id.username_paciente_registro);
        nome_paciente_registro = (EditText) findViewById(R.id.nome_paciente_registro);
        paciente_mail = (EditText) findViewById(R.id.paciente_email);
        password_paciente_registro = (EditText) findViewById(R.id.password_paciente_registro);

        registro_registro = (Button) findViewById(R.id.butao_registrar_paciente_registro);

        mydb = new DataBaseHelper(this);


        registro_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Paciente_tabela paciente_tabela;

                paciente_tabela = new Paciente_tabela(username_paciente_registro.getText().toString(), nome_paciente_registro.getText().toString(), paciente_mail.getText().toString(), password_paciente_registro.getText().toString());

                if (username_paciente_registro.getText().toString().equals("") || nome_paciente_registro.getText().toString().equals("") || paciente_mail.getText().toString().equals("") || password_paciente_registro.getText().toString().equals("")) {
                    Toast.makeText(Paciente_registro_activity.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {

                    estado = mydb.RegistrarPaciente(paciente_tabela);
                    if (estado == false) {
                        Toast.makeText(Paciente_registro_activity.this, "ERRO", Toast.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent(Paciente_registro_activity.this, Paciente.class);
                        startActivity(intent);
                    }
                }


            }
        });

    }
}