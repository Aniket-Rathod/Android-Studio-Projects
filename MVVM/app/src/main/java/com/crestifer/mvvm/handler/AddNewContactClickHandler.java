package com.crestifer.mvvm.handler;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import com.crestifer.mvvm.MainActivity;
import com.crestifer.mvvm.model.Contacts;
import com.crestifer.mvvm.viewmodel.MyViewModel;

public class AddNewContactClickHandler {
    Contacts contacts;
    Context context;
    MyViewModel myViewModel;

    public AddNewContactClickHandler(Contacts contacts, Context context, MyViewModel myViewModel) {
        this.contacts = contacts;
        this.context = context;
        this.myViewModel = myViewModel;
    }

    public void onSubmitBtnClicled(View view){
        if(contacts.getName() == null || contacts.getEmail() == null)
            Toast.makeText(context, "Field cannot be blank.", Toast.LENGTH_SHORT).show();
        else {
            Intent intent = new Intent(context, MainActivity.class);
//            intent.putExtra(("Name", contacts.getName());
//            intent.putExtra(("Name", contacts.getName());

            Contacts c = new Contacts(
            );
            myViewModel.addNewContact(c);
            context.startActivity(intent);
        }
    }
}
