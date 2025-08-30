package com.example.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity2 extends AppCompatActivity {

    TextView nameOp, numberOp;

    Button Share;

    String nameOut;

    int randomNumOut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        nameOp = findViewById(R.id.nameviv);
        numberOp = findViewById(R.id.lcknoviv);
        Share = findViewById(R.id.btnshare);

        nameOut = getIntent().getStringExtra("NAME_INPUT");
        nameOp.setText(getFallbackText(nameOut, "No Input From User."));

        randomNumOut = generateRandom();
        numberOp.setText(""+randomNumOut);

        Share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                handleShare();

            }
        });

    }

    private void handleShare() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, nameOut + "Got lucky today!");
        intent.putExtra(Intent.EXTRA_TEXT, "Your Lucky No is: "+Share);
        startActivity(Intent.createChooser(intent, "Share Details"));
    }

    private int generateRandom() {
        Random random = new Random();
        int upperlimit = 1000;

        return random.nextInt(upperlimit);
    }

    private String getFallbackText(String input, String fallback) {
        return input != null && !input.isEmpty() ? input : fallback;
    }

}