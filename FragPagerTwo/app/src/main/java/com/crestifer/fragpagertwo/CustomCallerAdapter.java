package com.crestifer.fragpagertwo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class CustomCallerAdapter extends ArrayAdapter<FragCaller> {

    private ArrayList<FragCaller> contactArrayList;
    private Context context;

    // Constructor
    public CustomCallerAdapter(@NonNull Context context, ArrayList<FragCaller> contactArrayList) {
        super(context, R.layout.callers, contactArrayList);
        this.contactArrayList = contactArrayList;
        this.context = context;
    }

    private static class MyViewHolder {
        ImageView userbg;
        TextView username, userno;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        FragCaller contact = getItem(position);
        MyViewHolder myViewHolder;

        if (convertView == null) {
            myViewHolder = new MyViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.callers, parent, false);

            myViewHolder.userbg = convertView.findViewById(R.id.userbg);
            myViewHolder.username = convertView.findViewById(R.id.username);
            myViewHolder.userno = convertView.findViewById(R.id.userno);

            convertView.setTag(myViewHolder);
        } else {
            myViewHolder = (MyViewHolder) convertView.getTag();
        }

        if (contact != null) {
            myViewHolder.userbg.setImageResource(contact.getUserbg());
            myViewHolder.username.setText(contact.getUsername());
            myViewHolder.userno.setText(contact.getUserno());
        }

        return convertView;
    }
}
