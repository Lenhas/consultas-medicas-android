package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Medico extends AppCompatActivity {
    DataBaseHelper db;
    private Button medico_registro;
    private Button medico_login;
    private Button voltar;
    private EditText medico_usename, medico_password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medico);

        medico_registro = (Button) findViewById(R.id.butao_registrar_medico);
        medico_login = (Button) findViewById(R.id.butao_entrar_medico);
        voltar = (Button) findViewById(R.id.butao_voltar_medico);

        medico_usename = (EditText) findViewById(R.id.username_medico);
        medico_password = (EditText) findViewById(R.id.password_medico);

        db = new DataBaseHelper(this);

        medico_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Medico.this, Medico_registro_activity.class);
                startActivity(intent);
            }
        });

        medico_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (medico_usename.getText().toString().equals("") || medico_password.getText().toString().equals("")) {
                    Toast.makeText(Medico.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
                } else {
                    if (db.VerificarMedicoUsernamePassword(medico_usename.getText().toString(), medico_password.getText().toString())) {
                        Toast.makeText(Medico.this, "Login efetuado com sucesso!!", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(Medico.this, Menu_medico.class);
                        intent.putExtra("key_medico", medico_usename.getText().toString());
                        startActivity(intent);
                    } else {
                        Toast.makeText(Medico.this, "ERRO!Username ou password errados", Toast.LENGTH_LONG).show();
                    }
                }


            }
        });

        voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Medico.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

}