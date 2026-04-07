package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class Email extends AppCompatActivity {
    EditText email_assunto, email_para, email_mensagem;
    Button enviar, cancelar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email);

        email_para = findViewById(R.id.email_para);
        email_assunto = findViewById(R.id.email_assunto);
        email_mensagem = findViewById(R.id.email_mensagem);

        enviar = findViewById(R.id.enviar_email);
        cancelar = findViewById(R.id.cancelar_email);

        enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("mailto:" + email_para.getText().toString()));
                intent.putExtra(Intent.EXTRA_SUBJECT, email_assunto.getText().toString());
                intent.putExtra(Intent.EXTRA_TEXT, email_mensagem.getText().toString());
                startActivity(intent);

            }
        });

        cancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Email.this, Menu_medico.class);
                startActivity(intent);
            }
        });
    }
}