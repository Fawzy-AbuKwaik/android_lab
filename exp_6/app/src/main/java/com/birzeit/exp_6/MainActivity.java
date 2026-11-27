package com.birzeit.exp_6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ShareActionProvider;
import android.widget.Spinner;
import android.widget.Toast;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextName;
    EditText editTextPassword;
    Button buttonSave;
    Button buttonGoToNextActivity;
    SharedPrefManager sharePrefManager;
    Intent intent;
    CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editTextName = findViewById(R.id.editText_name);
        editTextPassword = findViewById(R.id.editText_password);
        buttonSave = findViewById(R.id.button_save);
        buttonGoToNextActivity = findViewById(R.id.button_go_to_next_activity);
        sharePrefManager = SharedPrefManager.getInstance(this);
        intent = new Intent(MainActivity.this, SecondActivity.class);
        /////////////////////////////////////////////////////
        checkBox = findViewById(R.id.checkBox);
        boolean darkMode = sharePrefManager.readBoolean("darkMode", false);
        checkBox.setChecked(darkMode);
        applyDarkMode(darkMode);
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sharePrefManager.writeBoolean("darkMode", isChecked);
            applyDarkMode(isChecked);
        });

        ////////////////////////////////////////////////////
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sharePrefManager.writeString("userName", editTextName.getText().toString());
                sharePrefManager.writeString("password", editTextPassword.getText().toString());
//                sharePrefManager.writeBoolean("darkMode", checkBox.isChecked());
                Toast.makeText(MainActivity.this, "Saved", Toast.LENGTH_SHORT).show();
            }
        });
        buttonGoToNextActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
                finish();
            }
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