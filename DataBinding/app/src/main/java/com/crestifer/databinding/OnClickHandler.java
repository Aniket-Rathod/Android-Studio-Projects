package com.crestifer.databinding;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

public class OnClickHandler {

    Context context;

    public OnClickHandler(Context context) {
        this.context = context;
    }

    public void onButtonClick(View view){
        Toast.makeText(context, "Pikachuuu..!", Toast.LENGTH_SHORT).show();

    }
}
