package com.example.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edittext;

    Button submitbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edittext = findViewById(R.id.txtviv1);
        submitbtn = findViewById(R.id.btn1);

        submitbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSubmit();
            }
        });



    }

    private void handleSubmit() {
        String nameInput = edittext.getText().toString().trim();

        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        intent.putExtra("NAME_INPUT", nameInput);
        startActivity(intent);
    }
}