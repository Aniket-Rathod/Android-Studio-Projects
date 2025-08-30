package com.crestifer.viewmodels2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.crestifer.viewmodels2.MyViewModel;
import com.crestifer.viewmodels2.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    MyViewModel ViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding= DataBindingUtil.setContentView(this,R.layout.activity_main);
        //ViewModel = new MyViewModel();
        ViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        binding.setOnClickHandler(ViewModel);
        binding.setLifecycleOwner(this);

        ViewModel.getCounter().observe(this,new Observer<Integer>(){
            @Override
            @SuppressLint("SetTextI18n")
            public void onChanged(Integer counter){
                binding.textView.setText(""+counter);

            }

        });

//        binding.getLifecycleOwner();



//        binding.btninc.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                ViewModel.onIncrease();
//            }
//        });
//
//        binding.btndec.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                ViewModel.onDecrease();
//            }
//        });


    }
}