package com.example.sloppy1st;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EditText noteInput = findViewById(R.id.noteInput);
        final Button saveButton = findViewById(R.id.saveButton);
        final TextView noteDisplay = findViewById(R.id.noteDisplay);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = noteInput.getText().toString();
                noteDisplay.setText(text);
                noteInput.setText(""); 
            }
        });
    }
}
