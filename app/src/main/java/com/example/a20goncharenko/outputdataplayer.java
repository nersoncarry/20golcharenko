package com.example.a20goncharenko;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class outputdataplayer extends AppCompatActivity {
    private DatabaseReference Data;
    private TextView age,surname,year_of_birth,city,profession,name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_outputdataplayer);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Data= FirebaseDatabase.getInstance().getReference("users");
        age = findViewById(R.id.textView_AGE);
        surname = findViewById(R.id.textView_SURNAME);
        year_of_birth = findViewById(R.id.textView_YEAR_OF_BIRTH);
        city = findViewById(R.id.textView_city);
        profession = findViewById(R.id.textView_profession);
        name = findViewById(R.id.textView_NAME);
        Data.child("users").child("id20").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (!task.isSuccessful()) {Log.e("text!!!","firebase errrror");
                }
                Log.d("firebase",String.valueOf(task.getResult().getValue()));
                User user = task.getResult().getValue(User.class);
//                User user = (User) Data.get().getResult().child("users").child("id20").getValue();
                assert user != null;
                name.setText(user.getName());
                surname.setText((user.getSurname()));
                age.setText(user.getAge());
                year_of_birth.setText(user.getYear_of_birth());
                city.setText(user.getCity());
                profession.setText(user.getProfession());

            }
        });
    }
    public void transition(View view)
    {
        Intent insets = new Intent(this, MainActivity.class);
        startActivity(insets);
    }
}import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class outputdataplayer extends AppCompatActivity {
    private DatabaseReference Data;
    private TextView age,surname,year_of_birth,city,profession,name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_outputdataplayer);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Data= FirebaseDatabase.getInstance().getReference("users");
        age = findViewById(R.id.textView_AGE);
        surname = findViewById(R.id.textView_SURNAME);
        year_of_birth = findViewById(R.id.textView_YEAR_OF_BIRTH);
        city = findViewById(R.id.textView_city);
        profession = findViewById(R.id.textView_profession);
        name = findViewById(R.id.textView_NAME);
        Data.child("users").child("id20").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (!task.isSuccessful()) {Log.e("text!!!","firebase errrror");
                }
                Log.d("firebase",String.valueOf(task.getResult().getValue()));
                User user = task.getResult().getValue(User.class);
//                User user = (User) Data.get().getResult().child("users").child("id20").getValue();
                assert user != null;
                name.setText(user.getName());
                surname.setText((user.getSurname()));
                age.setText(user.getAge());
                year_of_birth.setText(user.getYear_of_birth());
                city.setText(user.getCity());
                profession.setText(user.getProfession());

            }
        });
    }
    public void transition(View view)
    {
        Intent insets = new Intent(this, MainActivity.class);
        startActivity(insets);
    }
}