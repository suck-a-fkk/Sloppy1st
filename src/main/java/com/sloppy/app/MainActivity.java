package com.sloppy.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // This creates a text view (label) dynamically
        TextView tv = new TextView(this);
        tv.setText("Hello! This is Sloppy1st running from Termux!");
        
        // This tells the app to show that text view on the screen
        setContentView(tv);
    }
}
