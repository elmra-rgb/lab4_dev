package com.example.lab4_dev;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class FirstFragment extends Fragment {

    private TextView outputLabel;
    private Button actionButton;

    public FirstFragment() {
        super(R.layout.fragment_first);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedData) {
        super.onViewCreated(view, savedData);

        outputLabel = view.findViewById(R.id.displayMessage);
        actionButton = view.findViewById(R.id.greetButton);

        actionButton.setOnClickListener(click -> outputLabel.setText("Salut depuis le premier fragment !"));
    }

    @Override
    public void onResume() {
        super.onResume();
        android.util.Log.d("FirstFragment", "Le fragment est visible");
    }

    @Override
    public void onPause() {
        super.onPause();
        android.util.Log.d("FirstFragment", "Le fragment est caché");
    }
}