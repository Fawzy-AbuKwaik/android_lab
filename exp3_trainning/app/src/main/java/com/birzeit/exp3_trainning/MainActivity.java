package com.birzeit.exp3_trainning;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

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

        Button dial_button = (Button) findViewById(R.id.button_dial);
        dial_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dial_intent = new Intent();
                dial_intent.setAction(Intent.ACTION_DIAL);
                dial_intent.setData(Uri.parse("tel:+9725"));
                startActivity(dial_intent);
            }
        });

        Button gmail_button = (Button) findViewById(R.id.button_gmail);
        gmail_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent gmail_intent = new Intent();
                gmail_intent.setAction(Intent.ACTION_SENDTO);
                gmail_intent.setType("message/rfc822");
                gmail_intent.setData(Uri.parse("mailto:"));
                gmail_intent.putExtra(Intent.EXTRA_EMAIL, new String [] {"1201151@student.birzeit.edu"});
                gmail_intent.putExtra(Intent.EXTRA_SUBJECT, "My_Subject");
                gmail_intent.putExtra(Intent.EXTRA_TEXT, "Content of the message");
                startActivity(gmail_intent);
            }
        });

        Button map_button = (Button) findViewById(R.id.button_maps);
        map_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent map_intent = new Intent();
                map_intent.setAction(Intent.ACTION_VIEW);
                map_intent.setData(Uri.parse("geo:19.076,72.8777"));
                startActivity(map_intent);
            }
        });

        Button noti_button = (Button) findViewById(R.id.button_notificatin);
        noti_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createNotification(NOTIFICATION_TITLE, NOTIFICATION_BODY);
            }
        });

        Button toast_button = (Button) findViewById(R.id.button_toast);
        toast_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast toast = Toast.makeText(MainActivity.this, toast_text, Toast.LENGTH_SHORT);
                toast.show();
            }
        });
        String title = "Android Lab";
        String location = "Birzeit University";

        Calendar startTime = Calendar.getInstance();
        startTime.add(Calendar.HOUR_OF_DAY, 1);

        long begin = startTime.getTimeInMillis();

        Calendar endTime = (Calendar) startTime.clone();
        endTime.add(Calendar.HOUR_OF_DAY, 1);

        long end = endTime.getTimeInMillis();
        Button calender_button = (Button) findViewById(R.id.button_calender);
        calender_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_INSERT)
                        .setData(CalendarContract.Events.CONTENT_URI)
                        .putExtra(CalendarContract.Events.TITLE, title)
                        .putExtra(CalendarContract.Events.EVENT_LOCATION, location)
                        .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, begin)
                        .putExtra(CalendarContract.EXTRA_EVENT_END_TIME, end);
                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException exception) {
                    Toast.makeText(
                            MainActivity.this,
                            "لا يوجد تطبيق تقويم",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }

    private static final String toast_text = "This my toast message";
    private static final String my_channel_id = "my_chennal_1";
    private static final String my_channel_name = "my channel";
    private void create_notification_channel() {
        int importance = NotificationManager.IMPORTANCE_DEFAULT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(my_channel_id, my_channel_name, importance);
            NotificationManager notificationManager =
                    getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }
    private static final int request_notification_permission = 100;
    private static final int NOTIFICATION_ID = 123;
    private static final String NOTIFICATION_TITLE = "Notification Title";
    private static final String NOTIFICATION_BODY = "This is the body of my notification";
    public void createNotification(String title, String body) {
        Intent intent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        create_notification_channel();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, my_channel_id)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.POST_NOTIFICATIONS
                    },
                    request_notification_permission
            );

            return;
        }
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        notificationManager.notify(NOTIFICATION_ID, builder.build());
    }

}