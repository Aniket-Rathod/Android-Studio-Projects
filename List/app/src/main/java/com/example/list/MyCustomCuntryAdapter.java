package com.example.list;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

class MyCustomCountryAdapter extends ArrayAdapter<Country> {

    private final Context context;

    public MyCustomCountryAdapter(@NonNull Context context, ArrayList<Country> resource) {
        super(context, 0, resource);
        this.context = context;
    }

    private static class MyViewHolder {
        TextView countryName;
        TextView neighbourCnt;
        ImageView countryImg;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        MyViewHolder myViewHolder;
        Country country = getItem(position);

        if (convertView == null) {
            myViewHolder = new MyViewHolder();
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.countrylisttemplate, parent, false);

            myViewHolder.countryName = convertView.findViewById(R.id.cityOnetitle);
            myViewHolder.neighbourCnt = convertView.findViewById(R.id.cityOneNeighbour);
            myViewHolder.countryImg = convertView.findViewById(R.id.cityOneimg);

            convertView.setTag(myViewHolder);
        } else {
            myViewHolder = (MyViewHolder) convertView.getTag();
        }

        if (country != null) {
            myViewHolder.countryName.setText(country.getTitle());
            myViewHolder.neighbourCnt.setText(country.getNeighbourCnt());

            // Set country image if valid; handle default image otherwise
            if (country.getCountryImages() != 0) {
                myViewHolder.countryImg.setImageResource(country.getCountryImages());
            } else {
                myViewHolder.countryImg.setImageResource(R.drawable.loadingscreen); // Replace with your default drawable
            }
        }

        return convertView;
    }
}
