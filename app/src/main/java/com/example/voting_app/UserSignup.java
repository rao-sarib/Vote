package com.example.voting_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class UserSignup extends AppCompatActivity {
    AppCompatButton b91;
    Button b92,b93;
    TextInputLayout tname91,tnumber94,temail95;
    ProgressBar bar91;
    TextInputEditText e91,e94,e95;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_signup);


        e91= (TextInputEditText) findViewById(R.id.voternameedt91) ;
        e94= (TextInputEditText)findViewById(R.id.entervoternumberedt91);
        e95= (TextInputEditText)findViewById(R.id.voteremailedt91);

        tname91 = (TextInputLayout) findViewById(R.id.votername91);
        tnumber94 = (TextInputLayout)findViewById(R.id.voternumber91);
        temail95 = (TextInputLayout)findViewById(R.id.voteremail91);

        bar91= (ProgressBar) findViewById(R.id.progressBar91);

        b91 = (AppCompatButton) findViewById(R.id.registerten91);
        b92 = (Button) findViewById(R.id.loginhereuser);
        b93 = (Button) findViewById(R.id.txtsignin);

        b91.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bar91.setVisibility(View.VISIBLE);

                String Email=temail95.getEditText().getText().toString();
                String Phone=tnumber94.getEditText().getText().toString();
                String FullName=tname91.getEditText().getText().toString();

                RegestrationDataholder obj = new RegestrationDataholder(Email,FullName,Phone);

                FirebaseDatabase db = FirebaseDatabase.getInstance();
                DatabaseReference node = db.getReference();



                if (FullName.isEmpty() || Email.isEmpty()|| Phone.isEmpty()){
                    bar91.setVisibility(View.INVISIBLE);
                    Toast.makeText(UserSignup.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

                } else if (Phone.length()<11){
                    bar91.setVisibility(View.INVISIBLE);
                    Toast.makeText(UserSignup.this, "Phone digits must be atleast 11", Toast.LENGTH_SHORT).show();
                }
                else{
                    node.child("data").child("users").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.hasChild(Phone)){
                                bar91.setVisibility(View.INVISIBLE);
                                Toast.makeText(UserSignup.this, "Phone is already Registered", Toast.LENGTH_SHORT).show();
                            }
                            else {
                                node.child("data").child("users").child(Phone).setValue(obj);

                                node.child("data").child("remainingVoters").child(Phone).setValue(obj);

                                e91.setText("");
                                e94.setText("");
                                e95.setText("");
                                bar91.setVisibility(View.INVISIBLE);
                                Toast.makeText(UserSignup.this, "User Registered Sucessfully", Toast.LENGTH_LONG).show();

                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });





                }
            }
        });



        b92.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i91 = new Intent(UserSignup.this,UserActivity.class);
                startActivity(i91);
            }
        });

        b93.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i92 = new Intent(UserSignup.this,UserActivity.class);
                startActivity(i92);
            }
        });

    }
}