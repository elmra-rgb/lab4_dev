package com.example.lab4_dev;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button firstOption, secondOption;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstOption = findViewById(R.id.actionOne);
        secondOption = findViewById(R.id.actionTwo);

        if (savedInstanceState == null) {
            displayNewFragment(new FirstFragment(), false);
        }

        firstOption.setOnClickListener(view -> displayNewFragment(new FirstFragment(), true));
        secondOption.setOnClickListener(view -> displayNewFragment(new SecondFragment(), true));
    }

    private void displayNewFragment(Fragment targetFragment, boolean keepHistory) {
        FragmentManager fragmentController = getSupportFragmentManager();
        FragmentTransaction transition = fragmentController.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.screen_holder, targetFragment);

        if (keepHistory) {
            transition.addToBackStack(null);
        }

        transition.commit();
    }
}