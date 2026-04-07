package pt.ubi.di.pmd.consultas_medicas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
// classe que serve para expor os dados que o medico precisa de ver num recycleView
public class CustomAdaptar_Medico extends RecyclerView.Adapter<CustomAdaptar_Medico.MyViewHolder> {
    // id_consulta vai corresponder ao emial do paciente neste contexto
    private Context context;
    private ArrayList paciente_username_consulta, dia_consulta, mes_consulta, ano_consulta, hora_consulta, id_consulta;

    CustomAdaptar_Medico() {

    }

    CustomAdaptar_Medico(Context context, ArrayList paciente_username_consulta, ArrayList dia_consulta, ArrayList mes_consulta, ArrayList ano_consulta, ArrayList hora_consulta, ArrayList id_consulta) {
        this.context = context;
        this.paciente_username_consulta = paciente_username_consulta;
        this.dia_consulta = dia_consulta;
        this.mes_consulta = mes_consulta;
        this.ano_consulta = ano_consulta;
        this.hora_consulta = hora_consulta;
        this.id_consulta = id_consulta;

    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.consultas_medico_view, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.paciente_username_consulta_txt.setText(String.valueOf(paciente_username_consulta.get(position)));
        holder.dia_consulta_txt.setText(String.valueOf(dia_consulta.get(position)));
        holder.mes_consulta_txt.setText(String.valueOf(mes_consulta.get(position)));
        holder.ano_consulta_txt.setText(String.valueOf(ano_consulta.get(position)));
        holder.hora_consulta_txt.setText(String.valueOf(hora_consulta.get(position)));
        holder.id_consulta_txt.setText(String.valueOf(id_consulta.get(position)));

    }

    @Override
    public int getItemCount() {
        return paciente_username_consulta.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView paciente_username_consulta_txt, dia_consulta_txt, mes_consulta_txt, ano_consulta_txt, hora_consulta_txt, id_consulta_txt;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            paciente_username_consulta_txt = itemView.findViewById(R.id.username_medico_consulta_medico);
            dia_consulta_txt = itemView.findViewById(R.id.dia_consulta_medico);
            mes_consulta_txt = itemView.findViewById(R.id.mes_consulta_medico);
            ano_consulta_txt = itemView.findViewById(R.id.ano_consulta_medico);
            hora_consulta_txt = itemView.findViewById(R.id.horas_consulta_medico);
            id_consulta_txt = itemView.findViewById(R.id.id_consulta_medico);
        }
    }
}
