package com.example.loginpage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    TextView swipeTv;

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        swipeTv = findViewById(R.id.txtviv);

        GestureDetector gettrueDectector = new GestureDetector(this, new GestureDetector.OnGestureListener() {
            @Override
            public boolean onDown(@NonNull MotionEvent motionEvent) {
                Toast.makeText(SecondActivity.this,"onDown Bankai..!", Toast.LENGTH_LONG).show();
                return false;
            }

            @Override
            public void onShowPress(@NonNull MotionEvent motionEvent) {
                Toast.makeText(SecondActivity.this,"onShowPress Bankai..!", Toast.LENGTH_LONG).show();

            }

            @Override
            public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
                Toast.makeText(SecondActivity.this,"onSingleTapUp Bankai..!", Toast.LENGTH_LONG).show();
                return false;
            }

            @Override
            public boolean onScroll(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent1, float v, float v1) {
                Toast.makeText(SecondActivity.this,"onScroll Bankai..!", Toast.LENGTH_LONG).show();
                return false;
            }

            @Override
            public void onLongPress(@NonNull MotionEvent motionEvent) {
                Toast.makeText(SecondActivity.this,"onLongPress Bankai..!", Toast.LENGTH_LONG).show();

            }

            @Override
            public boolean onFling(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent1, float v, float v1) {
                Toast.makeText(SecondActivity.this,"onFling Bankai..!", Toast.LENGTH_LONG).show();
                return false;
            }
        });

        swipeTv.setOnTouchListener(((v, event) -> gettrueDectector.onTouchEvent(event)));

    }
}