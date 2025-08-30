package com.example.registration;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.InputStream;

public class MainActivity2 extends AppCompatActivity {

    TextView username, password, courses, gender, city;
    ImageView imageView;
    Button regnow;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        username = findViewById(R.id.Username);
        password = findViewById(R.id.Password);
        courses = findViewById(R.id.Courses);
        gender = findViewById(R.id.Gender);
        city = findViewById(R.id.City);
        regnow = findViewById(R.id.RegNow);
        imageView = findViewById(R.id.imgOut);

        String usernameValue = getIntent().getStringExtra("USER_INPUT");
        String passwordValue = getIntent().getStringExtra("PASS_INPUT");
        String coursesValue = getIntent().getStringExtra("COURSES_INPUT");
        String genderValue = getIntent().getStringExtra("GENDER_INPUT");
        String cityValue = getIntent().getStringExtra("CITY_INPUT");
        String uploadPic = getIntent().getStringExtra("PHOTO_URI");

        username.setText(getFallbackText(usernameValue, "No Username"));
        password.setText(getFallbackText(passwordValue, "No Password"));
        courses.setText(getFallbackText(coursesValue, "No Courses Selected"));
        gender.setText(getFallbackText(genderValue, "No Gender Selected"));
        city.setText(getFallbackText(cityValue, "No City Selected"));

        // Display the uploaded photo
        if (uploadPic != null) {
            try {
                Uri photoUri = Uri.parse(uploadPic);
                InputStream inputStream = getContentResolver().openInputStream(photoUri);
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                imageView.setImageBitmap(bitmap);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                imageView.setImageResource(R.drawable.registrationicon);
            }
        }else{
            imageView.setImageResource(R.drawable.registrationicon);
        }

    }

    private String getFallbackText(String input, String fallback) {
        return input != null && !input.isEmpty() ? input : fallback;
    }
}