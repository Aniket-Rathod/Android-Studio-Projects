package com.crestifer.mvvm.handler;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.crestifer.mvvm.AddNewContactActivity;

public class MainActivityClickHandler {

    private Context context;

    public MainActivityClickHandler(Context context){this.context = context;}

    public void onFABClicked(View view){
        Intent i = new Intent(view.getContext(), AddNewContactActivity.class);
        context.startActivity(i);
    }
}
