package com.example.chances;



import android.Manifest;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class StartActivity extends AppCompatActivity {




    public  void showStatus(String s){
        Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT).show();

    }




    FirebaseDatabase database;
    DatabaseReference myRef ;


    String game_key="";
    String game_password="";


    EditText edt_code,edt_pass;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_start);

        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("games");

        edt_code = findViewById(R.id.edt_code);
        edt_pass = findViewById(R.id.edt_pass);




    }










    public void create_game(View view) {


        String gameId = myRef.push().getKey();
        showStatus("Creating Your Game...");


        if (gameId == null) {
            Log.e("Firebase", "Failed to generate ID.");
            showStatus("Failed to generate ID.");
            return;
        }


        game_key = edt_code.getText().toString();
        game_password = edt_pass.getText().toString();

        if (!game_key.isEmpty() && !game_password.isEmpty() &&  (game_key.length()>=5) && (game_password.length()>=5) ) {




            Map<String, Object> idMap = new HashMap<>();

            idMap.put("game_key", game_key);
            idMap.put("game_password", game_password);
            idMap.put("match", "0");



            // Set the data under the generated key
            myRef.child(gameId).setValue(idMap)
                    .addOnSuccessListener(aVoid -> {
                        Log.d("Firebase", "Game Id : " + gameId);

                        Intent i = new Intent(StartActivity.this, MainActivity.class);
                        i.putExtra("imp_key",gameId);
                        i.putExtra("imp_player",true);
                        startActivity(i);

                    })
                    .addOnFailureListener(e -> {
                        Log.e("Firebase", "Error creating game", e);
                        showStatus("Error creating game");
                    });




        } else {

            Toast.makeText(this, "Please enter both fields properly, code and password length should be atleast 5", Toast.LENGTH_SHORT).show();
        }

        // Create a HashMap with only the 'id' field






    }



    private void getKeyByCodeAndPassword(String code, String password) {


        // Query users where 'code' equals the provided code
        Query query = myRef.orderByChild("game_key").equalTo(code);

        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                boolean found = false;

                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                    String dbPassword = userSnapshot.child("game_password").getValue(String.class);

                    if (dbPassword != null && dbPassword.equals(password)) {
                        String matchedKey = userSnapshot.getKey();
                        Log.d("Firebase", "Matching key found: " + matchedKey);
                        showStatus("Matching key found");
                        found = true;

                        Intent i = new Intent(StartActivity.this, MainActivity.class);
                        i.putExtra("imp_key",matchedKey);
                        i.putExtra("imp_player",false);
                        startActivity(i);
                        // You can now use matchedKey for update/delete/anything
                        break;
                    }
                }

                if (!found) {
                    Log.d("Firebase", "No matching user found with code and password.");
                    showStatus("No matching user found with code and password.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e("Firebase", "Database error: " + databaseError.getMessage());
                showStatus("Database error: " + databaseError.getMessage());
            }
        });
    }

    public void join_game(View view) {

        game_key = edt_code.getText().toString();
        game_password = edt_pass.getText().toString();

        if (!game_key.isEmpty() && !game_password.isEmpty() &&  (game_key.length()>=5) && (game_password.length()>=5) ) {
            // Call your search method

            showStatus("About to Join");
           getKeyByCodeAndPassword(game_key,game_password);



        } else {


            Toast.makeText(this, "Please enter both fields properly, code and password length should be atleast 5", Toast.LENGTH_SHORT).show();
        }




    }



}