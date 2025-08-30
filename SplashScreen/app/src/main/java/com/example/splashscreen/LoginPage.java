package com.example.splashscreen;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.icu.util.Calendar;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.ArrayList;

@SuppressLint("UseSwitchCompatOrMaterialCode")
public class LoginPage extends AppCompatActivity {

    // UI components
    Button loginBtn;
    EditText input1, input2;
    CheckBox cCb, cplusCb, html, java, css, ruby, python, js, php;
    RadioButton maleRb, femaleRb, otherRb;
    RadioGroup radioGroup;
    Spinner citySpinner;
    TextView dobTv;

    TextView uploadImage;
    private static final int SELECT_PHOTO_REQUEST_CODE = 1;
    private Uri selectedPhotoUri;
    private Bitmap selectedPhotoBitmap;
    Switch toggleSwitch;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_page);

        // Log lifecycle event
//        Log.d("Lifecycle", "onCreate called");
//        Toast.makeText(this, "OnCreate Called", Toast.LENGTH_SHORT).show();

        loginBtn = findViewById(R.id.btn);
        input1 = findViewById(R.id.inputUsername);
        input2 = findViewById(R.id.inputPassword);
        cCb = findViewById(R.id.cCb);
        cplusCb = findViewById(R.id.cplusCb);
        html = findViewById(R.id.htmlCb);
        css = findViewById(R.id.cssCb);
        java = findViewById(R.id.javaCb);
        ruby = findViewById(R.id.rubyCb);
        python = findViewById(R.id.pythonCb);
        js = findViewById(R.id.jsCb);
        php = findViewById(R.id.phpCb);
        radioGroup = findViewById(R.id.genderRadioGroup);
        maleRb = findViewById(R.id.radioMale);
        femaleRb = findViewById(R.id.radioFemale);
        otherRb = findViewById(R.id.radioOther);
        citySpinner = findViewById(R.id.citySpinner);
        dobTv = findViewById(R.id.dob_calender);
        uploadImage = findViewById(R.id.upload_img);
        toggleSwitch = findViewById(R.id.toggleBtn);

        input1.setOnClickListener(v -> Toast.makeText(LoginPage.this, "Enter Username", Toast.LENGTH_SHORT).show());

        // Set up Spinner with city options
        setupCitySpinner();

        // Date picker for DOB selection
        dobTv.setOnClickListener(v -> showDatePickerDialog());

//        // Upload Photo
//        uploadImage.setOnClickListener(v -> uploadPhotograph());
        uploadImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uploadPhotograph();
            }
        });

        // Login button click listener
        loginBtn.setOnClickListener(v -> handleLogin());

        toggleSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                loginBtn.setEnabled(isChecked);
            }
        });
    }



    private void setupCitySpinner() {
        String[] cities = {
                "Select City", "Mumbai", "Pune", "Nagpur", "Nashik", "Thane",
                "Aurangabad", "Solapur", "Amravati", "Kolhapur", "Sangli",
                "Jalgaon", "Akola", "Latur", "Nanded", "Ahmednagar",
                "Chandrapur", "Dhule", "Ratnagiri", "Satara", "Beed"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, cities);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        citySpinner.setAdapter(adapter);
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year1, month1, dayOfMonth) -> dobTv.setText(dayOfMonth + "/" + (month1 + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }

    private void handleLogin() {
        String userInput1 = input1.getText().toString().trim();
        String userInput2 = input2.getText().toString().trim();
        int selectedId = radioGroup.getCheckedRadioButtonId();
        String selectedCity = citySpinner.getSelectedItem().toString();
        String selectDob = dobTv.getText().toString();

        // Collect selected options
        ArrayList<String> selectedOptions = new ArrayList<>();
        if (cCb.isChecked()) selectedOptions.add(cCb.getText().toString());
        if (cplusCb.isChecked()) selectedOptions.add(cplusCb.getText().toString());
        if (java.isChecked()) selectedOptions.add(java.getText().toString());
        if (html.isChecked()) selectedOptions.add(html.getText().toString());
        if (css.isChecked()) selectedOptions.add(css.getText().toString());
        if (js.isChecked()) selectedOptions.add(js.getText().toString());
        if (ruby.isChecked()) selectedOptions.add(ruby.getText().toString());
        if (python.isChecked()) selectedOptions.add(python.getText().toString());
        if (php.isChecked()) selectedOptions.add(php.getText().toString());

        if (userInput1.isEmpty() || userInput2.isEmpty() || selectedOptions.isEmpty() || selectedId == -1 || selectedCity.isEmpty()) {
            Toast.makeText(this, "Please fill all fields and select options", Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedOptionsString = String.join(", ", selectedOptions);
        RadioButton selectedRadioButton = findViewById(selectedId);
        String selectedGender = selectedRadioButton.getText().toString();

        // Pass data to SecondActivity
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("USER_INPUT", userInput1);
        intent.putExtra("PASS_INPUT", userInput2);
        intent.putExtra("SELECTED_OPTIONS", selectedOptionsString);
        intent.putExtra("SELECTED_GENDER", selectedGender);
        intent.putExtra("SELECTED_CITY", selectedCity);
        intent.putExtra("SELECTED_DATE", selectDob);
        if (selectedPhotoUri != null) {
            intent.putExtra("PHOTO_URI", selectedPhotoUri.toString());
        } else {
            intent.putExtra("PHOTO_URI", "No photo selected");
            Toast.makeText(this, "No photo selected", Toast.LENGTH_SHORT).show();
        }
        startActivity(intent);
    }

    private void uploadPhotograph() {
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
                ImageView selectedPhotoView = findViewById(R.id.selectedPhotoView);
                selectedPhotoView.setImageBitmap(selectedPhotoBitmap);
            } catch (IOException e) {

                Toast.makeText(this, "Failed to load the photo", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Lifecycle logs
    @Override
    protected void onStart() {
        super.onStart();
        Log.v("Lifecycle Verbose", "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("Lifecycle Info", "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle", "onStop called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Lifecycle", "onRestart called");
    }
}
