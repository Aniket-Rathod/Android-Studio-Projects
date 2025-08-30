package com.example.listviewcaller;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<Contact>contactArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView=findViewById(R.id.listview);

        contactArrayList=new ArrayList<>();

        contactArrayList.add(new Contact(R.drawable.pngtreemodified,"Aman","1234567890"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedone,"Badsha","4342554465"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedtwo,"Chotu","5643768634"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedthree,"Dhondu","6534224543"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedfour,"Erfan","1412203333"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedfive,"Fanny","4591159803"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedsix,"Gambhir","7721293279"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodified,"Husam","2452156881"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedsix,"Ishani","9933432210"));
        contactArrayList.add(new Contact(R.drawable.pngtreemodifiedtwo,"Kaluaa","6563457863"));

        CustomContactAdapter adapter=new CustomContactAdapter(this,contactArrayList);
        listView.setAdapter(adapter);
    }
}