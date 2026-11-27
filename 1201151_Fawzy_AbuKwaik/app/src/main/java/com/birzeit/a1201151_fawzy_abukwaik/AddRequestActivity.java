package com.birzeit.a1201151_fawzy_abukwaik;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddRequestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_request);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        final EditText editText_student_name = findViewById(R.id.editText_name);
        final EditText editText_student_id = findViewById(R.id.editText_id);
        final EditText editText_equipment_name = findViewById(R.id.editText_equipment_name);
        final EditText editText_quantity = findViewById(R.id.editText_quantity);
        final EditText editText_borrowing_date = findViewById(R.id.editText_borrowing_date);
        final EditText editText_expected_return_date = findViewById(R.id.editText_expected_return_ate);
        final EditText editText_phone = findViewById(R.id.editText_phone);
        final EditText editText_purpose = findViewById(R.id.editText_purpose);
        final Spinner spinner_equipment_category = findViewById(R.id.spinner_equipment_category);
        Button button_insert = findViewById(R.id.button_insert);
        Button button_back = findViewById(R.id.button_back);

        String [] category = { "Arduino", "Sensors", "Raspberry", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, category);
        spinner_equipment_category.setAdapter(adapter);

        button_insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Requests new_request = new Requests();
                boolean valid = true;
                if(editText_student_name.getText().toString().isEmpty()) {
                    editText_student_name.setError("Please Enter Student Name");
                    valid = false;
                }
                else
                    new_request.setStudentName(editText_student_name.getText().toString());
                if(editText_student_id.getText().toString().isEmpty()){
                    editText_student_id.setError("Please Enter Student Id");
                    valid = false;
                }
                else
                    new_request.setStudentId(editText_student_id.getText().toString());
                if(editText_equipment_name.getText().toString().isEmpty()){
                    editText_equipment_name.setError("Please Enter Equipment Name");
                    valid = false;
                }
                else
                    new_request.setEquipmentName(editText_equipment_name.getText().toString());
                if(editText_quantity.getText().toString().isEmpty()){
                    editText_quantity.setError("Please Enter Quantity");
                    valid = false;
                }
                else
                    new_request.setQuantity(Integer.parseInt(editText_quantity.getText().toString()));
                if(editText_borrowing_date.getText().toString().isEmpty()){
                    editText_borrowing_date.setError("Please Enter Borrowing Date");
                    valid = false;
                }
                else
                    new_request.setBorrowingDate(editText_borrowing_date.getText().toString());
                if(editText_expected_return_date.getText().toString().isEmpty()){
                    editText_expected_return_date.setError("Please Enter Expected Return Date");
                    valid = false;
                }
                else
                    new_request.setExpectedReturnDate(editText_expected_return_date.getText().toString());
                if(editText_phone.getText().toString().isEmpty()){
                    editText_phone.setError("Please Enter Phone");
                    valid = false;
                }

                else
                    new_request.setPhone(editText_phone.getText().toString());
                if(editText_purpose.getText().toString().isEmpty()){
                    editText_purpose.setError("Please Enter Purpose");
                    valid = false;
                }
                else
                    new_request.setPurpose(editText_purpose.getText().toString());

                if(!valid)
                    return;
                new_request.setEquipmentCategory(spinner_equipment_category.getSelectedItem().toString());

                DataBaseHelper dp = new DataBaseHelper(AddRequestActivity.this, "LAB_LOAN_DB", null, 1);
                new_request.setRequestId(dp.getMaxRequestId());
                dp.insertRequest(new_request);

                Intent intent = new Intent(AddRequestActivity.this, MainActivity.class);
                startActivity(intent);

            }
        });


        button_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddRequestActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}