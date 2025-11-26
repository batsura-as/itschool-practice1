package com.abatsura.practice1;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;



import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private TextView textViewCounter;
    private ListView listViewHistory;
    private Button buttonIncrease;
    private Button buttonDecrease;
    private Button buttonReset;

    private int counter = 0;
    private ArrayList<String> history;
    private ArrayAdapter<String> adapter;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
    private static final String KEY_COUNTER = "counter";
    private static final String KEY_HISTORY = "history";
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textViewCounter = findViewById(R.id.textViewCounter);
        listViewHistory = findViewById(R.id.listViewHistory);
        buttonIncrease = findViewById(R.id.buttonIncrease);
        buttonDecrease = findViewById(R.id.buttonDecrease);
        buttonReset = findViewById(R.id.buttonReset);
        history = new ArrayList<>();

        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt(KEY_COUNTER, 0);
            ArrayList<String> savedHistory = savedInstanceState.getStringArrayList(KEY_HISTORY);
            if (savedHistory != null) {
                history.addAll(savedHistory);
            }
        }

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                history);

        listViewHistory.setAdapter(adapter);
        textViewCounter.setText(String.valueOf(counter));
        buttonIncrease.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int old = counter;
                counter = counter + 1;
                textViewCounter.setText(String.valueOf(counter));
                addHistory("Увеличено", old, counter);
            }
        });
        buttonDecrease.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int old = counter;
                counter = counter - 1;
                textViewCounter.setText(String.valueOf(counter));
                addHistory("Уменьшено", old, counter);
            }
        });
        buttonReset.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int old = counter;
                counter = 0;
                textViewCounter.setText(String.valueOf(counter));
                addHistory("Сброшено", old, counter);
            }
        });
    }
    private void addHistory(String action, int from, int to) {
        String time = timeFormat.format(new Date());
        String record = time + " - " + action + " с " + from + " до " + to;
        history.add(record);
        adapter.notifyDataSetChanged();
    }
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt(KEY_COUNTER, counter);
        outState.putStringArrayList(KEY_HISTORY, history);
        super.onSaveInstanceState(outState);
    }
}
