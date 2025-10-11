package com.example.a20goncharenko;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.Firebase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    private EditText age,surname,year_of_birth,city,profession,name;
    private DatabaseReference Data;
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
        Data= FirebaseDatabase.getInstance().getReference("users");
        age = findViewById(R.id.editText_AGE);
        surname = findViewById(R.id.editText_SURNAME);
        year_of_birth = findViewById(R.id.editText_year_of_birth);
        city = findViewById(R.id.editText_City);
        profession = findViewById(R.id.editText_profession);
        name = findViewById(R.id.editText_NAME);
    }
    public void savedata(View view)
    {
        Data.child("users").child("id20").setValue(new User(name.getText().toString(),surname.getText().toString(),age.getText().toString(),city.getText().toString(),year_of_birth.getText().toString(),profession.getText().toString()));

    }
    public void transition(View view)
    {
        Intent insets = new Intent(this,outputdataplayer.class);
        startActivity(insets);
    }
}