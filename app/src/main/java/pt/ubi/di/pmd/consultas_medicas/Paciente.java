package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class Paciente extends AppCompatActivity {

    DataBaseHelper db;
    private Button paciente_registro;
    private Button paciente_login;
    private Button voltar;
    private EditText paciente_usename, paciente_password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paciente);

        paciente_registro = (Button) findViewById(R.id.butao_registrar_paciente);
        paciente_login = (Button) findViewById(R.id.butao_entrar_paciente);
        voltar = (Button) findViewById(R.id.butao_voltar_paciente);

        paciente_usename = (EditText) findViewById(R.id.username_paciente);
        paciente_password = (EditText) findViewById(R.id.password_paciente);

        db = new DataBaseHelper(this);

        paciente_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Paciente.this, Paciente_registro_activity.class);
                startActivity(intent);
            }
        });

        paciente_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (paciente_usename.getText().toString().equals("") || paciente_password.getText().toString().equals("")) {
                    Toast.makeText(Paciente.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {
                    if (db.VerificarPacienteUsernamePassword(paciente_usename.getText().toString(), paciente_password.getText().toString())) {
                        Toast.makeText(Paciente.this, "Login efetuado com sucesso!!", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(Paciente.this, Menu_paciente.class);
                        intent.putExtra("key_paciente", paciente_usename.getText().toString());
                        startActivity(intent);
                    } else {
                        Toast.makeText(Paciente.this, "ERRO!Username ou password errados", Toast.LENGTH_LONG).show();
                    }
                }


            }
        });

        voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Paciente.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}