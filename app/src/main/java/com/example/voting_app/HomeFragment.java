package com.example.voting_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;



public class HomeFragment extends Fragment {
TextView t61,t62,t63,t64,t65,t66,t67,t68,t69,t70;
Button b61;

    @Override
    public View onCreateView( LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle getbundle = getArguments();
        String h = getbundle.getString("edttext");
        View view61= inflater.inflate(R.layout.fragment_home,container,false);




        b61=view61.findViewById(R.id.resetvotes);

        t61=view61.findViewById(R.id.txtcandidate1);
        t62=view61.findViewById(R.id.txtvotenumber);
        t63=view61.findViewById(R.id.txtcandidate2);
        t64=view61.findViewById(R.id.txtvotenumber2);
        t65=view61.findViewById(R.id.txtcandidate3);
        t66=view61.findViewById(R.id.txtvotenumber3);


        t67=view61.findViewById(R.id.txtparty1);
        t68=view61.findViewById(R.id.txtparty2);
        t69=view61.findViewById(R.id.txtparty3);

        t70=view61.findViewById(R.id.txthome);

        FirebaseDatabase db =  FirebaseDatabase.getInstance();
        DatabaseReference node = db.getReference();

        t70.setText(h);

        node.child("data").child("candidates").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String getnameo61= snapshot.child("1").child("candidate1").getValue().toString();
                String getpartyo61= snapshot.child("1").child("party1").getValue().toString();
                String getvoteso61= snapshot.child("1").child("votes1").getValue().toString();
                String getnamet62= snapshot.child("2").child("candidate2").getValue().toString();
                String getpartyt62= snapshot.child("2").child("party2").getValue().toString();
                String getvotest62= snapshot.child("2").child("votes2").getValue().toString();
                String getnameth63= snapshot.child("3").child("candidate3").getValue().toString();
                String getpartyth63= snapshot.child("3").child("party3").getValue().toString();
                String getvotesth63= snapshot.child("3").child("votes3").getValue().toString();
                t61.setText(getnameo61);
                t62.setText(getvoteso61);
                t67.setText(getpartyo61);
                t63.setText(getnamet62);
                t68.setText(getpartyt62);
                t64.setText(getvotest62);
                t65.setText(getnameth63);
                t69.setText(getpartyth63);
                t66.setText(getvotesth63);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        b61.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                node.child("data").child("candidates").child("1").child("votes1").setValue("0");
                node.child("data").child("candidates").child("2").child("votes2").setValue("0");
                node.child("data").child("candidates").child("3").child("votes3").setValue("0");

                Toast.makeText(getContext(), "Votes Reset Sucessfullly", Toast.LENGTH_SHORT).show();
            }
        });




        return view61;
    }
}
