package com.crestifer.mvvm;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.crestifer.mvvm.databinding.MainItemListBinding;
import com.crestifer.mvvm.model.Contacts;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ContactViewHolder> {
    private ArrayList<Contacts> contactsArrayList;

    public MyAdapter(ArrayList<Contacts> contactsArrayList) {
        this.contactsArrayList = contactsArrayList;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        MainItemListBinding contactListItemBinding = DataBindingUtil.inflate(
                LayoutInflater.from(parent.getContext()),
                R.layout.main_item_list,
                parent, false);
        return new ContactViewHolder(contactListItemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyAdapter.ContactViewHolder holder, int position) {
        Contacts currentContact= contactsArrayList.get(position);
        holder.contactListItemBinding.setContact(currentContact);
    }

    @Override
    public int getItemCount() {
        return (contactsArrayList !=null) ? contactsArrayList.size(): 0;
    }

//    public void setContactsArrayList(ArrayList<Contacts> contactsArrayList){
//        this.contactsArrayList = contactsArrayList;
//        notifyDataSetChanged();
//    }


    class ContactViewHolder extends RecyclerView.ViewHolder {
        private MainItemListBinding contactListItemBinding;

        public ContactViewHolder(@NonNull MainItemListBinding contactListItemBinding) {
            super(contactListItemBinding.getRoot());
            this.contactListItemBinding = contactListItemBinding;
        }
    }

}