package com.birzeit.exp_6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SecondActivity extends AppCompatActivity {
    private TextView textViewUserName;
    private TextView textViewPassword;
    private Button buttonLoad;
    private Button buttonBackToMain;
    private SharedPrefManager sharePrefManager;
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        textViewUserName = findViewById(R.id.textView_user_name);
        textViewPassword = findViewById(R.id.textView_password);
        buttonLoad = findViewById(R.id.button_load);
        buttonBackToMain = findViewById(R.id.button_back_to_main);
        sharePrefManager = SharedPrefManager.getInstance(this);
        intent = new Intent(SecondActivity.this, MainActivity.class);

        buttonLoad.setOnClickListener(v -> {
            textViewUserName.setText(sharePrefManager.readString("userName", "noValue"));
            textViewPassword.setText(sharePrefManager.readString("password", "noValue"));
            applyDarkMode(sharePrefManager.readBoolean("darkMode", false));
        });
        buttonBackToMain.setOnClickListener(v -> {
            applyDarkMode(false);
            startActivity(intent);
            finish();
        });

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }
    private void applyDarkMode(boolean enable) {

        if (enable) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        }
    }
}