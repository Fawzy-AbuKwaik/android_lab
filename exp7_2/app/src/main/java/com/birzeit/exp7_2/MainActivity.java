package com.birzeit.exp7_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button addFirstFragment = findViewById(R.id.button_addFirstFragment);
        FirstFragment firstFragment = new FirstFragment();
        final FragmentManager fragmentManager = getSupportFragmentManager();
        addFirstFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!firstFragment.isAdded()) {
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.add(R.id.root_layout, firstFragment, "FristFrag");
                    fragmentTransaction.commit();
                }
            }
        });
        Button addSecondFragment = findViewById(R.id.button_addSecondFragment);
        SecondFragment secondFragment = new SecondFragment();
//        final FragmentManager fragmentManager2 = getSupportFragmentManager();
        addSecondFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!secondFragment.isAdded()) {
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.add(R.id.root_layout, secondFragment, "secondFrag");
                    fragmentTransaction.commit();
                }
            }
        });
        Button removeFirstFragment = findViewById(R.id.button_removeFirstFragment);
        removeFirstFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.remove(firstFragment);
                fragmentTransaction.commit();
            }
        });
        Button removeSecondFragment = findViewById(R.id.button_removeSecondFragment);
        removeSecondFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.remove(secondFragment);
                fragmentTransaction.commit();
            }
        });
        Button attachFirstFragment = findViewById(R.id.button_attachFirstFragment);
        attachFirstFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.attach(firstFragment);
                fragmentTransaction.commit();
            }
        });
        Button dettachFirstFragment = findViewById(R.id.button_dettachFirstFragment);
        dettachFirstFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.detach(firstFragment);
                fragmentTransaction.commit();
            }
        });
        Button replaceFWithS = findViewById(R.id.button_replaceFWithS);
        replaceFWithS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.root_layout, secondFragment, "secondFrag");
                fragmentTransaction.commit();
            }
        });
        Button replaceSWithF = findViewById(R.id.button_replaceSWithF);
        replaceSWithF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.root_layout, firstFragment, "FirstFrag");
                fragmentTransaction.commit();
            }
        });

    }
}