package com.example.voting_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class RegisterFragment extends Fragment {
    AppCompatButton b81;
    TextInputLayout tname81,tnumber84,temail85;
    ProgressBar bar81;
    TextInputEditText e81,e84,e85;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register,container,false);


        e81= view.findViewById(R.id.voternameedt);
        e84= view.findViewById(R.id.entervoternumberedt);
        e85= view.findViewById(R.id.voteremailedt);

        tname81 = view.findViewById(R.id.votername);
        tnumber84 = view.findViewById(R.id.voternumber);
        temail85 = view.findViewById(R.id.voteremail);

        bar81= view.findViewById(R.id.progressBar81);

        b81 = view.findViewById(R.id.registerten);

        b81.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bar81.setVisibility(View.VISIBLE);

                String Email=temail85.getEditText().getText().toString();
                String Phone=tnumber84.getEditText().getText().toString();
                String FullName=tname81.getEditText().getText().toString();

                RegestrationDataholder obj = new RegestrationDataholder(Email,FullName,Phone);

                FirebaseDatabase db = FirebaseDatabase.getInstance();
                DatabaseReference node = db.getReference();



                if (FullName.isEmpty() || Email.isEmpty()|| Phone.isEmpty()){
                    bar81.setVisibility(View.INVISIBLE);
                    Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();

                }
                else if (Phone.length()<11){
                    bar81.setVisibility(View.INVISIBLE);
                    Toast.makeText(getContext(), "Phone digits must be atleast 11", Toast.LENGTH_SHORT).show();
                }
                else{
                    node.child("data").child("users").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.hasChild(Phone)){
                                bar81.setVisibility(View.INVISIBLE);
                                Toast.makeText(getContext(), "Phone is already Registered", Toast.LENGTH_SHORT).show();
                            }
                            else {
                                node.child("data").child("users").child(Phone).setValue(obj);

                                node.child("data").child("remainingVoters").child(Phone).setValue(obj);

                                e81.setText("");
                                e84.setText("");
                                e85.setText("");
                                bar81.setVisibility(View.INVISIBLE);
                                Toast.makeText(getContext(), "User Registered Sucessfully", Toast.LENGTH_LONG).show();

                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

















                }
            }
        });





        return view;


    }
}
