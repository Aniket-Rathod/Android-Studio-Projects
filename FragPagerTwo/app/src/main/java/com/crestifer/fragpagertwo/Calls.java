package com.crestifer.fragpagertwo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

public class Calls extends AppCompatActivity {

    ListView listView;

    ArrayList<FragCaller>contactArrayList;

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calls,container,false);
        return view;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.fragment_calls);

        listView=findViewById(R.id.listview);

        contactArrayList = new ArrayList<>();

        contactArrayList.add(new FragCaller(R.drawable.persona,"Aman","42 min ago"));
        contactArrayList.add(new FragCaller(R.drawable.personb,"Badsha","2 hrs ago"));
        contactArrayList.add(new FragCaller(R.drawable.personc,"Chotu","Yesterday, 8:34pm"));
        contactArrayList.add(new FragCaller(R.drawable.persond,"Dhondu","Yesterday, 10:30am"));
        contactArrayList.add(new FragCaller(R.drawable.persone,"Erfan","Yesterday, 7:10pm"));
        contactArrayList.add(new FragCaller(R.drawable.personf,"Fanny","12 Feb, 8:20pm"));
        contactArrayList.add(new FragCaller(R.drawable.persong,"Gambhir","11 Feb, 5:12am"));
        contactArrayList.add(new FragCaller(R.drawable.persong,"Husam","23 jan, 6:43 pm"));
        contactArrayList.add(new FragCaller(R.drawable.personh,"Ishani","20 Feb, 4:20pm"));
        contactArrayList.add(new FragCaller(R.drawable.persona,"Kaluaa","18 Feb, 3:15pm"));


    }
}