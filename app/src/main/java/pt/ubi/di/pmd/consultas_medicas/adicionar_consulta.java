package pt.ubi.di.pmd.consultas_medicas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;


public class adicionar_consulta extends AppCompatActivity {

    String username_paciente;
    Calendar data;
    private Button escolher, cancelar;
    private EditText hora, dia, mes, ano, especialidade;
    private int dia_data, mes_data, ano_data, hora_data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adicionar_consulta);

        data = Calendar.getInstance();
        dia_data = data.get(Calendar.DAY_OF_MONTH);
        mes_data = data.get(Calendar.MONTH) + 1;
        ano_data = data.get(Calendar.YEAR);
        hora_data = data.get(Calendar.HOUR_OF_DAY) + 2;


        username_paciente = getIntent().getStringExtra("key_paciente");

        escolher = (Button) findViewById(R.id.medicos_escolher);
        cancelar = (Button) findViewById(R.id.cancelar_consulta_escolha);

        hora = (EditText) findViewById(R.id.horas_escolher);
        dia = (EditText) findViewById(R.id.dia_escolha);
        mes = (EditText) findViewById(R.id.Mes_escolha);
        ano = (EditText) findViewById(R.id.Ano_escolha);
        especialidade = (EditText) findViewById(R.id.especialidade_escolha);

        cancelar.setOnClickListener(view -> {
            Intent intent = new Intent(adicionar_consulta.this, Menu_paciente.class);
            intent.putExtra("key_paciente", username_paciente);
            startActivity(intent);
        });

        escolher.setOnClickListener(view -> {
            //condiçoes para inserir nova consulta , por exemplo nao podemos inserir uma consulta com uma data que seja "menor" a de hoje
            if (hora.getText().toString().equals("") || dia.getText().toString().equals("") || mes.getText().toString().equals("") || ano.getText().toString().equals("") || especialidade.getText().toString().equals("")) {
                Toast.makeText(adicionar_consulta.this, "NÂO PODE HAVER CAMPOS VAZIOS", Toast.LENGTH_LONG).show();
            } else {
                if (Integer.parseInt(hora.getText().toString()) < 0 || Integer.parseInt(hora.getText().toString()) > 23) {
                    Toast.makeText(adicionar_consulta.this, "horario/data invalida", Toast.LENGTH_LONG).show();
                } else {
                    if (Integer.parseInt(dia.getText().toString()) < 1 || Integer.parseInt(dia.getText().toString()) > 31) {
                        Toast.makeText(adicionar_consulta.this, "horario/data invalida", Toast.LENGTH_LONG).show();
                    } else {
                        if (Integer.parseInt(mes.getText().toString()) < 1 || Integer.parseInt(mes.getText().toString()) > 12 || Integer.parseInt(ano.getText().toString()) < ano_data) {
                            Toast.makeText(adicionar_consulta.this, "horario/data invalida ", Toast.LENGTH_LONG).show();
                        } else {
                            if (Integer.parseInt(ano.getText().toString()) == ano_data && Integer.parseInt(mes.getText().toString()) < mes_data) {
                                Toast.makeText(adicionar_consulta.this, "horario/data invalida ", Toast.LENGTH_LONG).show();

                            } else {
                                if (Integer.parseInt(ano.getText().toString()) == ano_data && Integer.parseInt(mes.getText().toString()) == mes_data && Integer.parseInt(dia.getText().toString()) < dia_data) {
                                    Toast.makeText(adicionar_consulta.this, "horario/data invalida ", Toast.LENGTH_LONG).show();
                                } else {
                                    if (Integer.parseInt(ano.getText().toString()) == ano_data && Integer.parseInt(mes.getText().toString()) == mes_data && Integer.parseInt(dia.getText().toString()) == dia_data && Integer.parseInt(hora.getText().toString()) < hora_data) {
                                        Toast.makeText(adicionar_consulta.this, "horario/data invalida ", Toast.LENGTH_LONG).show();
                                    } else {
                                        Intent intent = new Intent(adicionar_consulta.this, Escolher_medico.class);
                                        intent.putExtra("key_paciente", username_paciente);
                                        intent.putExtra("key_hora", hora.getText().toString());
                                        intent.putExtra("key_dia", dia.getText().toString());
                                        intent.putExtra("key_mes", mes.getText().toString());
                                        intent.putExtra("key_ano", ano.getText().toString());
                                        intent.putExtra("key_especialidade", especialidade.getText().toString());
                                        startActivity(intent);

                                    }
                                }

                            }


                        }
                    }

                }
            }


        });
    }

}

