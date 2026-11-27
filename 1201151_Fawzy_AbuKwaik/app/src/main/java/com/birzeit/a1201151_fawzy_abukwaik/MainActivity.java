package com.birzeit.a1201151_fawzy_abukwaik;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private LinearLayout layoutRequests;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        layoutRequests = findViewById(R.id.Layout_equests);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        LinearLayout mainLayout = findViewById(R.id.main);
        TextView myName = findViewById(R.id.textView13);
//        mainLayout.addView(myName);

        Button insert_new_request = findViewById(R.id.button_insert_new_request);
//        mainLayout.addView(insert_new_request);
        insert_new_request.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddRequestActivity.class);
                startActivity(intent);
            }
        });



//        TextView editText = findViewById(R.id.textView12);
////        mainLayout.addView(editText);
//        LinearLayout layout_requests = findViewById(R.id.Layout_equests);
//        ScrollView scroll_view = new ScrollView(this);
//        DataBaseHelper dp = new DataBaseHelper(this, "LAB_LOAN_DB", null, 1);
//        TextView textView = new TextView(this);
//        textView.setText(dp.getAllRequests().toString());
//        scroll_view.addView(textView);
//        layout_requests.addView(scroll_view);
////        mainLayout.addView(layout_requests);
////        setContentView(mainLayout);

    }


    @Override
    protected void onResume() {
        super.onResume();

        layoutRequests.removeAllViews();

        DataBaseHelper helper = new DataBaseHelper(this, "LAB_LOAN_DB", null, 1);

        Cursor cursor = helper.getAllRequests();

        while (cursor.moveToNext()) {
            LinearLayout requestLayout = new LinearLayout(this);
            LinearLayout buttons = new LinearLayout(this);
            requestLayout.setOrientation(LinearLayout.VERTICAL);
            long requestId = cursor.getLong(cursor.getColumnIndexOrThrow("REQUESTID"));

            String studentName = cursor.getString(cursor.getColumnIndexOrThrow("STUDENTNAME"));
            String studentID = cursor.getString(cursor.getColumnIndexOrThrow("STUDENTID"));
            String equipmentName = cursor.getString(cursor.getColumnIndexOrThrow("EQUIPMENTNAME"));
            String equipmentCategory = cursor.getString(cursor.getColumnIndexOrThrow("EQUIPMENTCATEGORY"));
            int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("QUANTITY"));
            String borrowingDate = cursor.getString(cursor.getColumnIndexOrThrow("BORROWINGDATE"));
            String expectedReturnDate = cursor.getString(cursor.getColumnIndexOrThrow("EXPECTEDRETURNDATE"));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow("PHONE"));
            String purpose = cursor.getString(cursor.getColumnIndexOrThrow("PURPOSE"));

            TextView requestView = new TextView(this);

            requestView.setText(
                                "Request ID: " + requestId +
                                "\nStudent Name: " + studentName +
                                "\nStudent Id: " + studentID +
                                "\nEquipment Name: " + equipmentName+
                                "\nEquipment Category: " + equipmentCategory+
                                "\nQuantity: " + quantity+
                                "\nBorrowing Date: " + borrowingDate+
                                "\nExpected Return Date: " + expectedReturnDate+
                                "\nPhone: " + phone+
                                "\nPurpose: " + purpose+
                                        "\n\n"

            );
            Button call = new Button(this);
            call.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent dialIntent = new Intent();
                    dialIntent.setAction(Intent.ACTION_DIAL);
                    dialIntent.setData(Uri.parse("tel:" + phone));
                    startActivity(dialIntent);
                }
            });
            call.setText("Call");
            Button find_campus = new Button(this);;
            find_campus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent mapsIntent = new Intent();
                    mapsIntent.setAction(Intent.ACTION_VIEW);
                    mapsIntent.setData(Uri.parse("geo:31.959462, 35.1825"));
                    startActivity(mapsIntent);
                }
            });
            find_campus.setText("Campus Location");
            Button email_support = new Button(this);;
            email_support.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent gmailIntent = new Intent();
                    gmailIntent.setAction(Intent.ACTION_SENDTO);
//                    gmailIntent.setType("message/rfc822");
                    gmailIntent.setData(Uri.parse("mailto:"));
                    gmailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"tarik.zidan@gmail.com"});
                    gmailIntent.putExtra(Intent.EXTRA_SUBJECT, "Lab Loan Request" + requestId);
                    String content =
                            "Student Name: " + studentName +
                                    "\nEquipment Name: " + equipmentName +
                                    "\nQuantity: " + quantity +
                                    "\nBorrowing Date: " + borrowingDate +
                                    "\nExpected Return Date: " + expectedReturnDate +
                                    "\nPurpose: " + purpose;                    gmailIntent.putExtra(Intent.EXTRA_TEXT, content);
                    startActivity(gmailIntent);
                }
            });
            email_support.setText("Email Support");
            buttons.addView(call);
            buttons.addView(find_campus);
            buttons.addView(email_support);
            requestLayout.addView(requestView);
            requestLayout.addView(buttons);
            layoutRequests.addView(requestLayout);
        }

        cursor.close();
    }

}