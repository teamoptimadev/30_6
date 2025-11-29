package com.example.a30_6;


import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText editDevice;
    Button btnLogin, btnView;
    ListView listLogs;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editDevice = findViewById(R.id.editDevice);
        btnLogin = findViewById(R.id.btnLogin);
        btnView = findViewById(R.id.btnView);
        listLogs = findViewById(R.id.listLogs);

        db = new DBHelper(this);

        btnLogin.setOnClickListener(v -> {
            String device = editDevice.getText().toString();


            String timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault())
                    .format(new Date());

            db.insertLog(timestamp, device);

            editDevice.setText("");
        });

        btnView.setOnClickListener(v -> loadLogs());
    }

    private void loadLogs() {
        Cursor c = db.getAllLogs();
        ArrayList<String> logs = new ArrayList<>();

        while (c.moveToNext()) {
            String timestamp = c.getString(1);
            String device = c.getString(2);

            logs.add(timestamp + " | " + device);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, logs);

        listLogs.setAdapter(adapter);
    }
}
