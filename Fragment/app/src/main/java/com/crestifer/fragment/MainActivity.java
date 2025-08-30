package com.crestifer.fragment;

import static android.app.ProgressDialog.show;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    @SuppressLint("MissingInflated")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button firstBtn = findViewById(R.id.fragment1);
        Button secondBtn = findViewById(R.id.fragment2);
        Button thirdBtn = findViewById(R.id.fragemtn3);

        firstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new FirstFragment());
            }
        });

        secondBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new SecondFregment());
            }
        });

        thirdBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new ThirdFragment());
            }
        });
    }

    @SuppressLint("ResourceType")
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if(itemId == R.id.itemone){
            Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show();
        }
        else if(itemId == R.id.itemtwo){
            Toast.makeText(this, "Service Clicked", Toast.LENGTH_SHORT).show();
        }
        else if(itemId == R.id.itemthree){
            Toast.makeText(this, "Career Clicked", Toast.LENGTH_SHORT).show();
        }
        else if(itemId == R.id.itemfour){
            Toast.makeText(this, "About Clicked", Toast.LENGTH_SHORT).show();
        }
        else if(itemId == R.id.itemfive){
            Toast.makeText(this, "Contact Clicked", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }

   public void loadFragment(Fragment fragment){
       FragmentManager fm = getSupportFragmentManager();
       FragmentTransaction ft = fm.beginTransaction();
       ft.replace(R.id.framemain, fragment);
       ft.commit();
   }
}