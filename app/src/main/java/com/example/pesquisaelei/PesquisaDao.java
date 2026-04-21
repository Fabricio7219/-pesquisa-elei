package com.example.pesquisaelei;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PesquisaDao {


    @Insert
    void inserir(Pesquisa pesquisa);


    @Query("SELECT * FROM Pesquisa")
    List<Pesquisa> listarTodos();


    @Query("SELECT COUNT(*) FROM Pesquisa")
    int getTotalEntrevistados();

    @Query("SELECT candidato, COUNT(*) as total FROM Pesquisa GROUP BY candidato")
    List<ResultadoVoto> getResultadoVotos();



}