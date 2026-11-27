package com.birzeit.firsttodo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final EditText nEditText =
                (EditText)findViewById(R.id.edit_Name);
        final EditText wEditText =
                (EditText)findViewById(R.id.edit_Weight);
        final EditText hEditText =
                (EditText)findViewById(R.id.edit_Height);
        final TextView bmiText =
                (TextView) findViewById(R.id.textView_BMI);
        final TextView cText =
                (TextView) findViewById(R.id.textView_Category);

            Button calculateButton = (Button) findViewById(R.id.button_Add);
            calculateButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Customer newCustomer = new Customer();
                    if (nEditText.getText().toString().isEmpty())
                        newCustomer.setName(" ");
                    else
                        newCustomer.setName(nEditText.getText().toString());
                    if (wEditText.getText().toString().isEmpty())
                        newCustomer.setWeight(0);
                    else
                        newCustomer.setWeight(Float.parseFloat(wEditText.getText().toString()));
                    if (hEditText.getText().toString().isEmpty())
                        newCustomer.setHeight(0);
                    else
                        newCustomer.setHeight(Float.parseFloat(hEditText.getText().toString()));
                    newCustomer.setBmi(newCustomer.getWeight()/((newCustomer.getHeight()/100)*(newCustomer.getHeight()/100)));
                    if(newCustomer.getBmi() < 18.5) {
                        newCustomer.setCategory("Under");
                    }
                    else if(newCustomer.getBmi() >= 18.5 && newCustomer.getBmi() < 25) {
                        newCustomer.setCategory("Normal");
                    }
                    else if(newCustomer.getBmi() >= 25 && newCustomer.getBmi() < 30) {
                        newCustomer.setCategory("Over");
                    }
                    else
                        newCustomer.setCategory("Obese");
                    bmiText.setText((int)newCustomer.getBmi());
                    cText.setText(newCustomer.getCategory());
                    Customer.customers_arraylist.add(newCustomer);
                }
            });

            Button historyB = (Button) findViewById(R.id.button_History);
            historyB.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, History.class);
                    MainActivity.this.startActivity(intent);
                    finish();
                }
            });


    }
}