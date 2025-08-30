package com.crestifer.mvvm.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.crestifer.mvvm.model.Contacts;
import com.crestifer.mvvm.model.Repository;

import java.util.List;

public class MyViewModel extends AndroidViewModel {

    private Repository myRepository;

    private LiveData<List<Contacts>> allcontacts;

    public MyViewModel(@NonNull Application application) {
        super(application);
        this.myRepository = new Repository(application);
    }

    public LiveData<List<Contacts>> getAllContacts(){
        allcontacts = myRepository.getAllContacts();
        return allcontacts;
    }

    public void addNewContact(Contacts contacts) {myRepository.addContact(contacts);}

    public void deleteNewContact(Contacts contacts) {myRepository.deleteContacts(contacts);}

}
