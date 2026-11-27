package com.birzeit.firsttodo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class History extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_history);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        LinearLayout firstLinearLayout=new LinearLayout(this);

        LinearLayout secondLinearLayout=new LinearLayout(this);
        ScrollView scrollView=new ScrollView(this);
        firstLinearLayout.setOrientation(LinearLayout.VERTICAL);
        secondLinearLayout.setOrientation(LinearLayout.VERTICAL);

        for(Customer objCustomer : Customer.customers_arraylist){
//            LinearLayout newLinearLayout = new LinearLayout(this);
//            LinearLayout newVerticalLayout = new LinearLayout(this);
//            newVerticalLayout.setOrientation(LinearLayout.VERTICAL);

            TextView txtCustomerInfo = new TextView(this) ;
            txtCustomerInfo.setTextSize(30);
            txtCustomerInfo.setText(objCustomer.toString());
            secondLinearLayout.addView(txtCustomerInfo);
//            newVerticalLayout.addView(txtCustomerInfo);
        }

        scrollView.addView(secondLinearLayout);
        firstLinearLayout.addView(scrollView);

        Button bButton =new Button(this);
        bButton.setText("Back to main");
        bButton.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT));
        bButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(History.this, MainActivity.class);
                History.this.startActivity(intent);
                finish();
            }
        });
        firstLinearLayout.addView(bButton);
        setContentView(firstLinearLayout);


    }
}