package com.example.pesquisaelei;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Pesquisa {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String candidato;
    public String problema;
    public String nome;
    public String telefone;
    public String latitude;
    public String longitude;
    public String dataHora;

    public String tipo;

    public String cidade;
}