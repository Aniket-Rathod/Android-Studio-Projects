package com.example.loginpage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

            loginBtn = findViewById(R.id.button1);
            loginBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this,"Login Successfull", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(MainActivity.this, SecondActivity.class);






                    startActivity(intent);
    //                finish();
                }
            });
    }

    @Override
    protected  void onStart() {
        Toast.makeText(MainActivity.this,"onStart YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onStart();
        Log.d("Lifecycle", "onStart called");

    }

    @Override
    protected  void onResume() {
        Toast.makeText(MainActivity.this,"onResume YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onResume();
        Log.d("Lifecycle", "onResume called");

    }

    @Override
    protected  void onPause() {
        Toast.makeText(MainActivity.this,"onPause YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onPause();
        Log.d("Lifecycle", "onPause called");

    }

    @Override
    protected  void onStop() {
        Toast.makeText(MainActivity.this,"onStop YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onStop();
        Log.d("Lifecycle", "onStop called");

    }

    @Override
    protected  void onDestroy() {
        Toast.makeText(MainActivity.this,"onDestroy YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy called");

    }

    @Override
    protected  void onRestart() {
        Toast.makeText(MainActivity.this,"onRestart YooHooHooHoo", Toast.LENGTH_LONG).show();
        super.onRestart();
        Log.d("Lifecycle", "onRestart called");

    }

}