package com.crestifer.mvvm;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.crestifer.mvvm.databinding.ActivityMainBinding;
import com.crestifer.mvvm.handler.MainActivityClickHandler;
import com.crestifer.mvvm.model.ContactDataBase;
import com.crestifer.mvvm.model.Contacts;
import com.crestifer.mvvm.viewmodel.MyViewModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    //Data Sources
    private ContactDataBase contactsDatabase;
    private ArrayList<Contacts> contactsArrayList = new ArrayList<>();

    // Adapter
    private MyAdapter myAdapter;

    // Binding
    private ActivityMainBinding mainBinding;
    private MainActivityClickHandler handlers;
    private View.OnClickListener onClickHandler;  // Corrected this line

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        handlers = new MainActivityClickHandler(this);
        mainBinding.setClickHandler(handlers);

        // Recycler View
        RecyclerView recyclerView = mainBinding.recviv1;  // Ensure ID is correct in XML
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // Database
        contactsDatabase = ContactDataBase.getInstance(this);

        // View Model
        MyViewModel viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        // Loading Data from DB
        viewModel.getAllContacts().observe(this, new Observer<List<Contacts>>() {
            @Override
            public void onChanged(List<Contacts> newContacts) {
                contactsArrayList.clear();
                for (Contacts c : newContacts) {
                    Log.v("TAGGY", c.getEmail());
                    contactsArrayList.add(c);
                }
                myAdapter.notifyDataSetChanged();
            }
        });

        // Adapter
        myAdapter = new MyAdapter(contactsArrayList);

        // Linking RecyclerView with Adapter
        recyclerView.setAdapter(myAdapter);

        // Swipe to delete
        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                // If swiped to left
                Contacts c = contactsArrayList.get(viewHolder.getAdapterPosition());

                viewModel.deleteNewContact(c);
            }
        }).attachToRecyclerView(recyclerView);
    }
}
