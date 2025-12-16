package com.example.voting_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import com.google.android.material.navigation.NavigationView;

public class Admin_Home extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    TextView t52;
    private DrawerLayout drawer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        Bundle b= getIntent().getExtras();
        String m=b.getString("keyy");


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        if (savedInstanceState == null) {

            Bundle bundle = new Bundle();
            bundle.putString("edttext",m);
            // set Fragmentclass Arguments
            HomeFragment fragobj = new HomeFragment();
            fragobj.setArguments(bundle);


            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    fragobj).commit();
            navigationView.setCheckedItem(R.id.nav_home);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.nav_home:

                Bundle b1= getIntent().getExtras();
                String m1=b1.getString("keyy");


                Bundle bundle = new Bundle();
                bundle.putString("edttext",m1);
                // set Fragmentclass Arguments
                HomeFragment fragobj = new HomeFragment();
                fragobj.setArguments(bundle);

                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                        fragobj).commit();
                break;

            case R.id.nav_add:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                        new AddFragment()).commit();
                break;

            case R.id.nav_register:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                        new RegisterFragment()).commit();
                break;
            case R.id.nav_signin:
                Intent i52 = new Intent(Admin_Home.this,UserActivity.class);
                startActivity(i52);
                break;

            case R.id.nav_signout:
                Intent i53 = new Intent(Admin_Home.this,AdminLogIn.class);
                startActivity(i53);
                break;
        }
        drawer.closeDrawer(GravityCompat.START);

        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}