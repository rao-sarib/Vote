package com.example.voting_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class UserActivity extends AppCompatActivity {
ImageButton imgb11;
Button btn16,btn17;
ProgressBar baruser11;
TextInputLayout eid11,ename11;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        baruser11=(ProgressBar)findViewById(R.id.progressBaruser);

        eid11=(TextInputLayout)findViewById(R.id.voteriduser);
        ename11=(TextInputLayout)findViewById(R.id.voternameuser);


        imgb11 = (ImageButton) findViewById(R.id.imgbutuser);
        btn16 = (Button) findViewById(R.id.verify);
        btn17 = (Button) findViewById(R.id.signuphereuser);

        imgb11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent imgin1= new Intent(UserActivity.this,MainActivity.class);
                startActivity(imgin1);
            }
        });


        btn16.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                baruser11.setVisibility(View.VISIBLE);

                String Phone=eid11.getEditText().getText().toString();
                String FullName=ename11.getEditText().getText().toString();

                FirebaseDatabase db = FirebaseDatabase.getInstance();
                DatabaseReference node = db.getReference();

                if (Phone.isEmpty() || FullName.isEmpty()){
                    baruser11.setVisibility(View.INVISIBLE);
                    Toast.makeText(getBaseContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                }
                else
                    if (Phone.length()<11){
                        baruser11.setVisibility(View.INVISIBLE);
                    Toast.makeText(UserActivity.this, "Phone digits must be atleast 11", Toast.LENGTH_SHORT).show();
                }
                else {
                    node.child("data").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.child("remainingVoters").hasChild(Phone))
                            {
                                String getname = snapshot.child("remainingVoters").child(Phone).child("fullName").getValue(String.class);
                                if (getname.equals(FullName))
                                {
                                    baruser11.setVisibility(View.INVISIBLE);
                                    Toast.makeText(UserActivity.this, "Sucessflly Logged in", Toast.LENGTH_SHORT).show();
                                    Intent in1= new Intent(UserActivity.this,user1.class);
                                    in1.putExtra("key",eid11.getEditText().getText().toString());
                                    startActivity(in1);
                                    finish();
                                }
                                else
                                {
                                    baruser11.setVisibility(View.INVISIBLE);
                                    Toast.makeText(UserActivity.this, "Name does not match with Phone Number", Toast.LENGTH_LONG).show();
                                }
                            }
                                else
                                if (snapshot.child("users").hasChild(Phone))
                                {
                                    baruser11.setVisibility(View.INVISIBLE);
                                    Toast.makeText(UserActivity.this, "You have already voted!", Toast.LENGTH_LONG).show();
                                }
                                else {
                                    baruser11.setVisibility(View.INVISIBLE);
                                Toast.makeText(UserActivity.this, "This Phone Number is not registered", Toast.LENGTH_LONG).show();

                            }

                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }

            }
        });


        btn17.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in12 = new Intent(UserActivity.this,UserSignup.class);
                startActivity(in12);
            }
        });

    }
}