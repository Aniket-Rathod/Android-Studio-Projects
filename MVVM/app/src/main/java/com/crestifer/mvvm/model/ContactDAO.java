package com.crestifer.mvvm.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao

public interface ContactDAO {
    @Insert
    void insert(Contacts contacts);
    @Delete
    void delete(Contacts contacts);

    @Query("Select * from Contact_table")
    LiveData<List<Contacts>> getAllContacts();
}
