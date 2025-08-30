package com.crestifer.viewmodels2;

import android.view.View;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import androidx.databinding.library.baseAdapters.BR;

public class MyViewModel extends BaseObservable {

    private int counter = 0;

    @Bindable
    public int getCounter() {
        return counter;
    }

    public void onIncrease() {
        counter++;
        notifyPropertyChanged(BR.counter);
    }

    public void onDecrease() {
        counter--;
        notifyPropertyChanged(BR.counter);
    }


}
