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

public class AdminRegestration extends AppCompatActivity {
Button b101,b102;
AppCompatButton b103;
ProgressBar bar101;
TextInputLayout t101,t102,t103,t104,t105;
TextInputEditText edt101,edt102,edt103,edt104,edt105;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_regestration);

        bar101=(ProgressBar)findViewById(R.id.pbar101);

        b101=(Button) findViewById(R.id.adminsignin);
        b102=(Button) findViewById(R.id.txtadminsignin);
        b103=(AppCompatButton) findViewById(R.id.adminbtnregister);

        t101=(TextInputLayout) findViewById(R.id.adminname);
        t102=(TextInputLayout) findViewById(R.id.adminemail);
        t103=(TextInputLayout) findViewById(R.id.adminnumber);
        t104=(TextInputLayout) findViewById(R.id.adminpassword);
        t105=(TextInputLayout) findViewById(R.id.adminrepassword);


        edt101=(TextInputEditText) findViewById(R.id.adminnameedt);
        edt102=(TextInputEditText) findViewById(R.id.adminemailedt);
        edt103=(TextInputEditText) findViewById(R.id.adminnumberedt);
        edt104=(TextInputEditText) findViewById(R.id.adminpasswordedt);
        edt105=(TextInputEditText) findViewById(R.id.adminrepasswordedt);



        b101.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i101 = new Intent(AdminRegestration.this,AdminLogIn.class);
                startActivity(i101);
            }
        });

        b102.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i102 = new Intent(AdminRegestration.this,AdminLogIn.class);
                startActivity(i102);
            }
        });

        b103.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bar101.setVisibility(View.VISIBLE);

                String Adminnamest = edt101.getText().toString();
                String Adminemailst = edt102.getText().toString();
                String Adminnumberst = edt103.getText().toString();
                String Adminpasswordst = edt104.getText().toString();
                String Adminrepasswordst = edt105.getText().toString();

                String Candidates="Candidates";
                String candidate1="candidate1";
                String candidate2="candidate2";
                String candidate3="candidate3";
                String name="name";
                String votes="votes";
                String defaultname="default";
                String zero="0";
                String users="users";
                String remainingvoters="remainingvoters";
                String information="information";

                AdminRegestrationDataholder admindata = new AdminRegestrationDataholder(Adminnamest, Adminemailst, Adminnumberst, Adminpasswordst);

                FirebaseDatabase db = FirebaseDatabase.getInstance();
                DatabaseReference node = db.getReference();

                if (Adminnamest.isEmpty() || Adminemailst.isEmpty() || Adminnumberst.isEmpty() || Adminpasswordst.isEmpty() || Adminrepasswordst.isEmpty())
                {
                    bar101.setVisibility(View.INVISIBLE);
                    Toast.makeText(AdminRegestration.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

                }

                else if (Adminnumberst.length() < 11)
                {
                    bar101.setVisibility(View.INVISIBLE);
                    Toast.makeText(AdminRegestration.this, "Phone digits must be 11", Toast.LENGTH_SHORT).show();
                }

                else if (!Adminpasswordst.equals(Adminrepasswordst))
                {
                    bar101.setVisibility(View.INVISIBLE);
                    Toast.makeText(AdminRegestration.this, "Password does not match with Repassword", Toast.LENGTH_SHORT).show();
                }

                else{
                    node.child("data").child("admins").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.hasChild(Adminnumberst))
                            {
                                bar101.setVisibility(View.INVISIBLE);
                                Toast.makeText(AdminRegestration.this, "This Phone is already Registered", Toast.LENGTH_SHORT).show();
                            }
                            else
                            {
                                //node.child("data").child("admins").child(Adminnumberst).setValue(admindata);
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate1).child(name).setValue("defaultname");
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate1).child(votes).setValue("zero");
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate2).child(name).setValue("defaultname");
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate2).child(votes).setValue("zero");
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate3).child(name).setValue("defaultname");
                                node.child("data").child("admins").child(Adminnumberst).child(Candidates).child(candidate3).child(votes).setValue("zero");

                                node.child("data").child("admins").child(Adminnumberst).child(users).child(zero).setValue("zero");
                                node.child("data").child("admins").child(Adminnumberst).child(remainingvoters).child(zero).setValue("zero");


                                node.child("data").child("admins").child(Adminnumberst).child(information).setValue(admindata);


                                //  node.child("data").child("remainingVoters").child(Phone).setValue(obj);

                                edt101.setText("");
                                edt102.setText("");
                                edt103.setText("");
                                edt104.setText("");
                                edt105.setText("");
                                bar101.setVisibility(View.INVISIBLE);
                                Intent i103= new Intent(AdminRegestration.this,AdminLogIn.class);
                                startActivity(i103);
                                Toast.makeText(AdminRegestration.this, "User Registered Sucessfully", Toast.LENGTH_LONG).show();

                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }
            }
        });
    }
}