package com.example.voting_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class AdminLogIn extends AppCompatActivity {
    AppCompatButton b42;
    Button b43;
    ImageButton imgb41;
    TextInputEditText edt41,edt42;
    String name41,password41;
    TextView t41;
    ProgressBar bar41;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_log_in);

        bar41=(ProgressBar) findViewById(R.id.progressBar1);

        t41=(TextView) findViewById(R.id.textView2);

        imgb41 = (ImageButton) findViewById(R.id.imgbut);

        b42=(AppCompatButton) findViewById(R.id.login);
        b43 = (Button) findViewById(R.id.btnregisterasadmin);

        edt41=(TextInputEditText) findViewById(R.id.emailedt);
        edt42=(TextInputEditText) findViewById(R.id.pwdedt);

        b42.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                name41= edt41.getText().toString();
                password41= edt42.getText().toString();
                if(name41.equals("7296001")&&password41.equals("0000")){
                    Intent i41=new Intent(AdminLogIn.this,Admin_Home.class);
                    i41.putExtra("key",edt41.getText().toString());
                    startActivity(i41);
                }
                else
                {
                    bar41.setVisibility(View.VISIBLE);

                    String Phone=edt41.getText().toString();
                    String Password=edt42.getText().toString();

                    FirebaseDatabase db = FirebaseDatabase.getInstance();
                    DatabaseReference node = db.getReference();

                    if (Phone.isEmpty() || Password.isEmpty()){
                        bar41.setVisibility(View.INVISIBLE);
                        Toast.makeText(getBaseContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                    }
                    else
                    if (Phone.length()<11){
                        bar41.setVisibility(View.INVISIBLE);
                        Toast.makeText(AdminLogIn.this, "Phone digits must be 11", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        node.child("data").addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if (snapshot.child("admins").hasChild(Phone))
                                {
                                    String getpassword = snapshot.child("admins").child(Phone).child("information").child("adminpasswordst").getValue(String.class);
                                    if (getpassword.equals(Password))
                                    {
                                        bar41.setVisibility(View.INVISIBLE);

                                        Toast.makeText(AdminLogIn.this, "Sucessflly Logged in", Toast.LENGTH_SHORT).show();

                                        Intent in44= new Intent(AdminLogIn.this,Admin_Home.class);
                                        in44.putExtra("keyy",edt41.getText().toString());
                                        startActivity(in44);

                                       // finish();
                                    }
                                    else
                                    {
                                        bar41.setVisibility(View.INVISIBLE);
                                        Toast.makeText(AdminLogIn.this, "Incorrect Password", Toast.LENGTH_LONG).show();
                                    }
                                }
                                else
                                {
                                    bar41.setVisibility(View.INVISIBLE);
                                    Toast.makeText(AdminLogIn.this, "No Admin is registered with this number", Toast.LENGTH_LONG).show();
                                }

                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });

                    }
                }
            }
        });

        imgb41.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent imgin42 = new Intent(AdminLogIn.this,MainActivity.class);
                startActivity(imgin42);
            }
        });

        b43.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in43 = new Intent(AdminLogIn.this,AdminRegestration.class);
                startActivity(in43);

            }
        });





    }
}