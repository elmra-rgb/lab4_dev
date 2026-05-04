package com.example.lab4_dev;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

public class SecondFragment extends Fragment {

    private TextView numericDisplay;
    private SeekBar sliderControl;
    private int currentNumber = 0;
    private static final String SAVED_NUMBER = "stored_value";

    public SecondFragment() {
        super(R.layout.fragment_second);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle previousState) {
        numericDisplay = view.findViewById(R.id.currentValue);
        sliderControl = view.findViewById(R.id.valueSlider);

        if (previousState != null) {
            currentNumber = previousState.getInt(SAVED_NUMBER, 0);
            sliderControl.setProgress(currentNumber);
            numericDisplay.setText("Valeur actuelle : " + currentNumber);
        }

        sliderControl.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar slider, int valeur, boolean userAction) {
                if (userAction) {
                    currentNumber = valeur;
                    numericDisplay.setText("Valeur actuelle : " + currentNumber);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar slider) {}

            @Override
            public void onStopTrackingTouch(SeekBar slider) {}
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(SAVED_NUMBER, currentNumber);
    }
}