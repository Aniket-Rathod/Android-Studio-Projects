package com.example.splashscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileNotFoundException;
import java.io.InputStream;

public class SecondActivity extends AppCompatActivity implements GestureDetector.OnGestureListener {

    LinearLayout mainCl;
    TextView username, password, selectedCourses, selectDate, selectedGender, selectCity, skipBtn;
    GestureDetector gestureDetector;
    ImageView uploadedPhoto;

    @SuppressLint({"ClickableViewAccessibility", "SetTextI18n", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        // Initialize views
        mainCl = findViewById(R.id.main);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        selectedCourses = findViewById(R.id.selectedCourses);
        selectDate = findViewById(R.id.selectedDob);
        selectedGender = findViewById(R.id.selectedGender);
        uploadedPhoto = findViewById(R.id.uploadedImage);
        selectCity = findViewById(R.id.selectedAddress);
        skipBtn = findViewById(R.id.skipBtn);

        skipBtn.setOnClickListener(v -> startActivity(new Intent(SecondActivity.this, ImplicitIntent.class)));

        // Retrieve data from Intent
        String userInput = getIntent().getStringExtra("USER_INPUT");
        String passInput = getIntent().getStringExtra("PASS_INPUT");
        String selectedOptions = getIntent().getStringExtra("SELECTED_OPTIONS");
        String selectGender = getIntent().getStringExtra("SELECTED_GENDER");
        String selectedCity = getIntent().getStringExtra("SELECTED_CITY");
        String selectedDate = getIntent().getStringExtra("SELECTED_DATE");
        String photoUriString = getIntent().getStringExtra("PHOTO_URI");

        // Display input data or fallback text
        username.setText(getFallbackText(userInput, "No username provided"));
        password.setText(getFallbackText(passInput, "No password provided"));
        selectedCourses.setText(getFallbackText(selectedOptions, "No course selected"));
        selectedGender.setText(getFallbackText(selectGender, "No gender selected"));
        selectDate.setText(getFallbackText(selectedDate, "No date selected"));
        selectCity.setText(getFallbackText(selectedCity, "No City Selected"));

        // Display the uploaded photo
        if (photoUriString != null) {
            try {
                Uri photoUri = Uri.parse(photoUriString);
                InputStream inputStream = getContentResolver().openInputStream(photoUri);
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                uploadedPhoto.setImageBitmap(bitmap);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                uploadedPhoto.setImageResource(R.drawable.baseline_account_box_24);
            }
        }else{
            uploadedPhoto.setImageResource(R.drawable.baseline_account_box_24);
        }

        // Initialize GestureDetector
        gestureDetector = new GestureDetector(this, this);

        // Set touch listener on main layout
        mainCl.setOnTouchListener((v, event) -> gestureDetector.onTouchEvent(event));
    }

    // Utility method for fallback text
    private String getFallbackText(String input, String fallback) {
        return input != null && !input.isEmpty() ? input : fallback;
    }

    // GestureDetector.OnGestureListener implementation
    @Override
    public boolean onDown(@NonNull MotionEvent e) {
        showToast("onDown Called");
        return true;
    }

    @Override
    public void onShowPress(@NonNull MotionEvent e) {
        showToast("onShowPress Called");
    }

    @Override
    public boolean onSingleTapUp(@NonNull MotionEvent e) {
        showToast("onSingleTapUp Called");
        return true;
    }

    @Override
    public boolean onScroll(@NonNull MotionEvent e1, @NonNull MotionEvent e2, float distanceX, float distanceY) {
        showToast("onScroll Called");
        return true;
    }

    @Override
    public void onLongPress(@NonNull MotionEvent e) {
        showToast("onLongPress Called");
    }

    @Override
    public boolean onFling(@NonNull MotionEvent e1, @NonNull MotionEvent e2, float velocityX, float velocityY) {
        showToast("onFling Called");
        return true;
    }

    // Helper method for displaying Toast messages
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
