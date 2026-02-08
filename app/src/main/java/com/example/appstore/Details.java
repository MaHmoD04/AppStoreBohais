package com.example.appstore;


import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Details extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.app_details);

        TextView dName = findViewById(R.id.tvNameValue);
        TextView dType = findViewById(R.id.tvTypeValue);
        TextView dInfo = findViewById(R.id.tvInfoValue);

        dName.setText(getIntent().getStringExtra("name"));
        dType.setText(getIntent().getStringExtra("type"));
        dInfo.setText(getIntent().getStringExtra("info"));
    }
}
