package com.example.list;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Custom_Countries_listview extends AppCompatActivity {

    ListView listView;

    ArrayList<Country> countryArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_custom_countries_listview);

        listView = findViewById(R.id.listview);

        countryArrayList = new ArrayList<>();

        countryArrayList.add(new Country(R.drawable.india, "INDIA","2 - Nepal, Shrilanka" ));
        countryArrayList.add(new Country(R.drawable.usa, "UNITED-STATES","2 - Maxico, Canada " ));
        countryArrayList.add(new Country(R.drawable.canada, "CANADA","2 - Alaska(USA), Greenland(Denmark)" ));
        countryArrayList.add(new Country(R.drawable.maxico, "MEXICO","2 - Brazil, United-States" ));
        countryArrayList.add(new Country(R.drawable.brazil, "BRAZIL","4 - Peru, Bolivia, Argentina, colombia" ));
        countryArrayList.add(new Country(R.drawable.colombia, "COLOMBIA","3 - Ecuador, Panama, Guyana" ));
        countryArrayList.add(new Country(R.drawable.uruguay, "URUGUAY","4 - Brazil, Chile, Argentina, Bolivia" ));

        MyCustomCountryAdapter adapter = new MyCustomCountryAdapter(this,countryArrayList);
        listView.setAdapter(adapter);

        //Handeling click event on list items
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String countryName = ((Country) parent.getItemAtPosition(position)).getTitle();
            Toast.makeText(Custom_Countries_listview.this, "Country Name: " + countryName, Toast.LENGTH_SHORT).show();

    });


    }
}