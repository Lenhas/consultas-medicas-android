package pt.ubi.di.pmd.consultas_medicas;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
//IMPORTANTE!! esta classe gera todas as funçoes que atuam sobre a base de dados
public class DataBaseHelper extends SQLiteOpenHelper {

    // Logcat tag
    private static final String LOG = "DatabaseHelper";

    // Database Version
    private static final int DATABASE_VERSION = 1;

    // Database Name
    private static final String DATABASE_NAME = "hospital";

    // Table Names
    private static final String TABELA_PACIENTES = "pacientes";
    private static final String TABELA_MEDICOS = "medicos";
    private static final String TABELA_COMPROMISSOS = "compromissos";

    DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        //criar tabelas
        String pacientes = " CREATE TABLE " + TABELA_PACIENTES + "(username_paciente TEXT PRIMARY KEY,nome_paciente TEXT,email TEXT,password TEXT)";
        String medicos = " CREATE TABLE  " + TABELA_MEDICOS + "(username_medico TEXT PRIMARY KEY,nome_medico TEXT,especialidade TEXT,password TEXT)";
        String compromissos = " CREATE TABLE " + TABELA_COMPROMISSOS + "(id INTEGER  PRIMARY KEY AUTOINCREMENT ,username_paciente TEXT ,username_medico TEXT ,dia INTEGER, mes INTEGER, ano INTEGER,horas INTEGER)";

        sqLiteDatabase.execSQL(pacientes);
        sqLiteDatabase.execSQL(medicos);
        sqLiteDatabase.execSQL(compromissos);

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL(" DROP TABLE IF EXISTS " + TABELA_PACIENTES);
        sqLiteDatabase.execSQL(" DROP TABLE IF EXISTS " + TABELA_MEDICOS);
        sqLiteDatabase.execSQL(" DROP TABLE IF EXISTS " + TABELA_COMPROMISSOS);
        onCreate(sqLiteDatabase);

    }

    public boolean RegistrarPaciente(Paciente_tabela paciente_tabela) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("username_paciente", paciente_tabela.getUsername_paciente());
        cv.put("nome_paciente", paciente_tabela.getNome_paciente());
        cv.put("email", paciente_tabela.getEmail());
        cv.put("password", paciente_tabela.getPassword_paciente());

        long insert = db.insert(TABELA_PACIENTES, null, cv);

        return insert != -1;
    }

    public boolean RegistrarMedico(Medico_tabela medico_tabela) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("username_medico", medico_tabela.getUsername_medico());
        cv.put("nome_medico", medico_tabela.getNome_medico());
        cv.put("especialidade", medico_tabela.getEspecialidade());
        cv.put("password", medico_tabela.getPassword_medico());

        long insert = db.insert(TABELA_MEDICOS, null, cv);

        return insert != -1;
    }

    public boolean VerificarPacienteUsernamePassword(String paciente_username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from pacientes where username_paciente = ? and password=? ", new String[]{paciente_username, password});

        return cursor.getCount() > 0;
    }


    public boolean VerificarMedicoUsernamePassword(String medico_username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from medicos where username_medico = ? and password=? ", new String[]{medico_username, password});

        return cursor.getCount() > 0;
    }

    public Cursor VerMedicos(String especialidade) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select username_medico from medicos where especialidade=?", new String[]{especialidade});

        return cursor;
    }

    public boolean VerificarMedicoDisponibilidade(String medico_username, int horas, int dia, int mes, int ano) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from compromissos where username_medico=?  and horas=? and dia=? and mes=? and ano=? ", new String[]{medico_username, String.valueOf(horas), String.valueOf(dia), String.valueOf(mes), String.valueOf(ano)});
        //Cursor cursor = db.rawQuery(" select * from compromissos where username_medico=? ",new String[]{medico_username});
        return cursor.getCount() == 0;
    }

    public boolean MarcarCompromisso(Compromisso_tabela compromisso) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("username_medico", compromisso.getUsername_medico_estrangeiro());
        cv.put("username_paciente", compromisso.getUsername_paciente_estrangeiro());
        cv.put("dia", compromisso.getDia());
        cv.put("mes", compromisso.getMes());
        cv.put("ano", compromisso.getAno());
        cv.put("horas", compromisso.getHoras());

        long insert = db.insert(TABELA_COMPROMISSOS, null, cv);

        return insert != -1;
    }

    public Cursor LerCompromissos(String paciente_username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from compromissos where username_paciente=?", new String[]{paciente_username});

        return cursor;
    }

    public Cursor LerCompromissosMedico(String medico_username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from compromissos  INNER JOIN pacientes ON compromissos.username_paciente=pacientes.username_paciente where username_medico=?", new String[]{medico_username});

        return cursor;
    }

    public boolean VerificarExistenciaConsultas(String paciente_username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(" select * from compromissos where username_paciente=? ", new String[]{paciente_username});
        return cursor.getCount() > 0;

    }

    public void DesmarcarCompromisso(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABELA_COMPROMISSOS, "id = ?", new String[]{String.valueOf(id)});

    }

    public Cursor VerIdConsultas(String paciente_username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select id from compromissos where username_paciente=?", new String[]{paciente_username});

        return cursor;
    }

    public void RemoverCOnsultasExpiradas(int dia, int mes, int ano, int hora) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABELA_COMPROMISSOS, "ano < ?", new String[]{String.valueOf(ano)});

        db.delete(TABELA_COMPROMISSOS, "ano = ? and mes < ?", new String[]{String.valueOf(ano), String.valueOf(mes)});

        db.delete(TABELA_COMPROMISSOS, "ano = ? and mes = ? and dia < ?", new String[]{String.valueOf(ano), String.valueOf(mes), String.valueOf(dia)});

        db.delete(TABELA_COMPROMISSOS, "ano = ? and mes = ? and dia = ? and horas < ?", new String[]{String.valueOf(ano), String.valueOf(mes), String.valueOf(dia), String.valueOf(hora)});

    }


}
