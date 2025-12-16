package com.example.voting_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Map;

public class user1 extends AppCompatActivity {
TextView t21,t22,t23,t24,t25,t26,t27;
Button btn21,btn22,btn23;
ProgressBar bar21;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user1);

        bar21=(ProgressBar) findViewById(R.id.progresbar21);

        t21=(TextView) findViewById(R.id.candidatenameone);
        t22=(TextView) findViewById(R.id.txtpartname);
        t23=(TextView) findViewById(R.id.candidatenametwo);
        t24=(TextView) findViewById(R.id.txtpartynametwo);
        t25=(TextView) findViewById(R.id.candidatenamethree);
        t26=(TextView) findViewById(R.id.txtpartynamethree);
        t27=(TextView) findViewById(R.id.txtcandidates);


        btn21=(Button)findViewById(R.id.btnvoteone);
        btn22=(Button)findViewById(R.id.btnvotetwo);
        btn23=(Button)findViewById(R.id.btnvotethree);

        Bundle b=getIntent().getExtras();
        String m=b.getString("key");




        FirebaseDatabase db = FirebaseDatabase.getInstance();
        DatabaseReference node = db.getReference();

        node.child("data").child("candidates").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String getnameo21 = snapshot.child("1").child("candidate1").getValue(String.class);
                String getpartyo22 = snapshot.child("1").child("party1").getValue(String.class);
                String getnamet23 = snapshot.child("2").child("candidate2").getValue(String.class);
                String getpartyt24 = snapshot.child("2").child("party2").getValue(String.class);
                String getnameth25 = snapshot.child("3").child("candidate3").getValue(String.class);
                String getpartyth26 = snapshot.child("3").child("party3").getValue(String.class);
                t21.setText(getnameo21);
                t22.setText(getpartyo22);
                t23.setText(getnamet23);
                t24.setText(getpartyt24);
                t25.setText(getnameth25);
                t26.setText(getpartyth26);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });








        btn21.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                node.child("data").child("candidates").child("1").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        //Map map = (Map)snapshot.child("0").getValue();
                         //String vote21 = map.get("votes").toString();
                        String votet21 = snapshot.child("votes1").getValue().toString();

                        String onenumbe = ("1");
                        int onenumber = Integer.parseInt(onenumbe);
                        int currentvotes21 = Integer.parseInt(votet21);
                        int votetafter21 = (currentvotes21+onenumber);
                        String etove21=  String.valueOf(votetafter21);




                        node.child("data").child("candidates").child("1").child("votes1").setValue(etove21);

                        node.child("data").child("remainingVoters").child(m).removeValue();

                        Toast.makeText(user1.this, "Your vote has sucessfully submited", Toast.LENGTH_SHORT).show();
                        Intent intentusero21 = new Intent(user1.this,user2.class);
                        startActivity(intentusero21);

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

            }
        });









        btn22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                node.child("data").child("candidates").child("2").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        //Map map = (Map)snapshot.child("0").getValue();
                        String votet22 = snapshot.child("votes2").getValue().toString();

                        String onenumbe = ("1");
                        int onenumber = Integer.parseInt(onenumbe);
                        int currentvotes22 = Integer.parseInt(votet22);
                        int votetafter22 = (currentvotes22+onenumber);
                        String etove22=  String.valueOf(votetafter22);


                        node.child("data").child("candidates").child("2").child("votes2").setValue(etove22);
                        node.child("data").child("remainingVoters").child(m).removeValue();

                        Toast.makeText(user1.this, "Your vote has sucessfully submited", Toast.LENGTH_SHORT).show();
                        Intent intentusert22 = new Intent(user1.this,user2.class);
                        startActivity(intentusert22);


                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });




            }
        });





        btn23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                node.child("data").child("candidates").child("3").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        //Map map = (Map)snapshot.child("0").getValue();
                        String votet22 = snapshot.child("votes3").getValue().toString();

                        String onenumbe = ("1");
                        int onenumber = Integer.parseInt(onenumbe);
                        int currentvotes23 = Integer.parseInt(votet22);
                        int votetafter23 = (currentvotes23+onenumber);
                        String etove23=  String.valueOf(votetafter23);


                        node.child("data").child("candidates").child("3").child("votes3").setValue(etove23);
                        node.child("data").child("remainingVoters").child(m).removeValue();

                        Toast.makeText(user1.this, "Your vote has sucessfully submited", Toast.LENGTH_SHORT).show();
                        Intent intentuserth23 = new Intent(user1.this,user2.class);
                        startActivity(intentuserth23);



                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
             }
        });
            }

        });


    }
}