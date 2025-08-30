package com.example.registration;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.icu.util.Calendar;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText inputusername, inputpassword;

    CheckBox cbc, cbcpp, cbhtml, cbcss, cbjava, cbruby;

    RadioGroup radgrp;

    RadioButton rbmale, rbfemale, rbother;

    EditText useraddress;

    Spinner city;
    
    TextView uploadBtn, dobcal;

    Button regbtn;
    private static final int SELECT_PHOTO_REQUEST_CODE = 1;
    private Uri selectedPhotoUri;
    private Bitmap selectedPhotoBitmap;

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    Switch toggleSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        inputusername = findViewById(R.id.inputUsername);
        inputpassword = findViewById(R.id.inputPassword);
        cbc = findViewById(R.id.cbC);
        cbcpp = findViewById(R.id.cbCPP);
        cbhtml = findViewById(R.id.cbHTML);
        cbcss = findViewById(R.id.cbCSS);
        cbjava = findViewById(R.id.cbJAVA);
        cbruby = findViewById(R.id.cbRUBY);
        radgrp = findViewById(R.id.radgrp);
        rbmale = findViewById(R.id.rbMale);
        rbfemale = findViewById(R.id.rbFemale);
        rbother = findViewById(R.id.rbOther);
        dobcal = findViewById(R.id.dob_cal);
        uploadBtn = findViewById(R.id.User_pic);
        useraddress = findViewById(R.id.User_address);
        city = findViewById(R.id.City);
        regbtn = findViewById(R.id.RegBtn);
        toggleSwitch = findViewById(R.id.CheckDeclare);

        setUpSpinner();

        regbtn.setOnClickListener(view -> handleLogin());
        dobcal.setOnClickListener(view -> showDatePickerDialog());
        uploadBtn.setOnClickListener(view -> uploadPhoto());

    }

    private void uploadPhoto() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, SELECT_PHOTO_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == SELECT_PHOTO_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            selectedPhotoUri = data.getData();
            try {
                // Load the selected photo into a Bitmap
                selectedPhotoBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedPhotoUri);

                // Display the photo in the ImageView
                ImageView selectedPhotoView = findViewById(R.id.showImg);
                selectedPhotoView.setImageBitmap(selectedPhotoBitmap);
            } catch (IOException e) {

                Toast.makeText(this, "Failed to load the photo", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year1, month1, dayOfMonth) -> dobcal.setText(dayOfMonth + "/" + (month1 + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }
    private void setUpSpinner(){
        String[] cities ={"Select City", "Pune", "Mumbai", "Delhi", "Bangalore", "Chennai", "Hyderabad",
                "Ahmedabad", "Kolkata", "Jaipur", "Lucknow", "Kanpur", "Nagpur", "Patna", "Indore",
                "Thane", "Nashik", "Bhopal", "Vadodara", "Ghaziabad", "Ludhiana", "Agra", "Meerut"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, cities);
        city.setAdapter(adapter);
    }

    private void handleLogin() {
        String username = inputusername.getText().toString().trim();
        String password = inputpassword.getText().toString().trim();

        ArrayList<String> selectedCourses = new ArrayList<>();
        if (cbc.isChecked()) selectedCourses.add(cbc.getText().toString());
        if (cbcpp.isChecked()) selectedCourses.add(cbcpp.getText().toString());
        if (cbhtml.isChecked()) selectedCourses.add(cbhtml.getText().toString());
        if (cbcss.isChecked()) selectedCourses.add(cbcss.getText().toString());
        if (cbjava.isChecked()) selectedCourses.add(cbjava.getText().toString());
        if (cbruby.isChecked()) selectedCourses.add(cbruby.getText().toString());

        int selectedId = radgrp.getCheckedRadioButtonId();

        String selectedCity = city.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty() || selectedCourses.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedOptionString = String.join(", ", selectedCourses);
        RadioButton selectedRadioButton = findViewById(selectedId);
        String selectedOption = selectedRadioButton.getText().toString();


        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        intent.putExtra("USER_INPUT", username);
        intent.putExtra("PASS_INPUT", password);
        intent.putExtra("COURSES_INPUT", selectedOptionString);
        intent.putExtra("GENDER_INPUT", selectedOption);
        intent.putExtra("CITY_INPUT", selectedCity);

        if (selectedPhotoUri != null) {
            intent.putExtra("PHOTO_URI", selectedPhotoUri.toString());
        } else {
            intent.putExtra("PHOTO_URI", "No photo selected");
            Toast.makeText(this, "No photo selected", Toast.LENGTH_SHORT).show();
        }
        startActivity(intent);
    }
}