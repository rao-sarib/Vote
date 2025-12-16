package com.example.voting_app;

import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class user2 extends AppCompatActivity {
Button b31,b32;
TextView t31;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user2);

        t31 = (TextView) findViewById(R.id.txtsubmitted);

        b31=(Button) findViewById(R.id.btnhome);

        FirebaseDatabase db = FirebaseDatabase.getInstance();
        DatabaseReference node = db.getReference();


        b31.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent31= new Intent(user2.this,UserActivity.class);
                startActivity(intent31);
            }
        });

               //int currentvotes21 = Integer.parseInt(m);
                //int votetafter21 = (currentvotes21+1);
                //String votes =  String.valueOf(votetafter21);


                //node.child("data").child("candidates").child("0").child("votes").setValue(votes);
                //Toast.makeText(user2.this, "Your vote has sucessfully submited", Toast.LENGTH_SHORT).show();









    }
}