package com.example.voting_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class AddFragment extends Fragment {
TextInputLayout t71,t72,t73,t74,t75,t76;
TextInputEditText e71,e72,e73,e74,e75,e76;
AppCompatButton baddcandidates71;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view71 = inflater.inflate(R.layout.fragment_add,container,false);

        e71 = view71.findViewById(R.id.candidatenameedt);
        e72 = view71.findViewById(R.id.pwdedt);
        e73 = view71.findViewById(R.id.candidatenameedt2);
        e74 = view71.findViewById(R.id.pwdedt2);
        e75 = view71.findViewById(R.id.candidatenameedt3);
        e76 = view71.findViewById(R.id.pwdedt3);

        t71 = view71.findViewById(R.id.candidate1name);
        t72 = view71.findViewById(R.id.pwd1);
        t73 = view71.findViewById(R.id.candidatename2);
        t74 = view71.findViewById(R.id.pwd2);
        t75 = view71.findViewById(R.id.candidatename3);
        t76 = view71.findViewById(R.id.pwd3);


        baddcandidates71= view71.findViewById(R.id.btnaddcandidates);
        baddcandidates71.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Candidate1 =t71.getEditText().getText().toString();
                String Party1     =t72.getEditText().getText().toString();
                String Candidate2 =t73.getEditText().getText().toString();
                String Party2    =t74.getEditText().getText().toString();
                String Candidate3=t75.getEditText().getText().toString();
                String Party3     =t76.getEditText().getText().toString();
//                String serial1 = ("1");
//                String serial2 = ("2");
//                String serial3 = ("3");

                //AddoneDataholder one = new AddoneDataholder(Candidate1,Party1);
                //AddtwoDataholder two = new AddtwoDataholder(Candidate2,Party2);
                //AddthreeDataholder three = new AddthreeDataholder(Candidate3,Party3);

                FirebaseDatabase db = FirebaseDatabase.getInstance();
                DatabaseReference node = db.getReference();



                        node.child("data").child("candidates").child("1").child("candidate1").setValue(Candidate1);
                        node.child("data").child("candidates").child("1").child("party1").setValue(Party1);
                        node.child("data").child("candidates").child("2").child("candidate2").setValue(Candidate2);
                        node.child("data").child("candidates").child("2").child("party2").setValue(Party2);
                        node.child("data").child("candidates").child("3").child("candidate3").setValue(Candidate3);
                        node.child("data").child("candidates").child("3").child("party3").setValue(Party3);

                        node.child("data").child("candidates").child("1").child("votes1").setValue("0");
                        node.child("data").child("candidates").child("2").child("votes2").setValue("0");
                        node.child("data").child("candidates").child("3").child("votes3").setValue("0");


                        e71.setText("");
                        e72.setText("");
                        e73.setText("");
                        e74.setText("");
                        e75.setText("");
                        e76.setText("");
                        Toast.makeText(getContext(), "Candidate added Sucessfully", Toast.LENGTH_LONG).show();

            }
        });


        return view71;
    }
}
