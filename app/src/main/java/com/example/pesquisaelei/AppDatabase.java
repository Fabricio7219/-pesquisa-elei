package com.example.pesquisaelei;

import androidx.room.Database;
import androidx.room.RoomDatabase;


@Database(entities = {Pesquisa.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PesquisaDao pesquisaDao();

}