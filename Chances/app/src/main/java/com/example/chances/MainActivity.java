package com.example.chances;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import 	android.util.Log;

import java.util.*;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Random;
import java.util.ArrayList;








public class MainActivity extends AppCompatActivity {



    int img_arr1[][] = {
            {R.id.img1,R.id.img2,R.id.img3,R.id.img4},
            {R.id.img5,R.id.img6,R.id.img7,R.id.img8},
            {R.id.img9,R.id.img10,R.id.img11,R.id.img12},
            {R.id.img13,R.id.img14,R.id.img15,R.id.img16}
    };
    int txt_arr[][] = {
            {R.id.txt1,R.id.txt2,R.id.txt3,R.id.txt4},
            {R.id.txt5,R.id.txt6,R.id.txt7,R.id.txt8},
            {R.id.txt9,R.id.txt10,R.id.txt11,R.id.txt12},
            {R.id.txt13,R.id.txt14,R.id.txt15,R.id.txt16}
    };




    int img_arr2[]={

            R.id.img1,R.id.img2,R.id.img3,R.id.img4,
            R.id.img5,R.id.img6,R.id.img7,R.id.img8,
            R.id.img9,R.id.img10,R.id.img11,R.id.img12,
            R.id.img13,R.id.img14,R.id.img15,R.id.img16

    };

    int pills[]={
            R.drawable.pill2,
            R.drawable.pill1,
            R.drawable.pill3,
            R.drawable.pill4,
    };


    boolean timeToStop = true;

   int player1_health = 4;
   int player2_health = 4;

   boolean turn = true;

   int map[][] = new int[4][4];



   public void reset(){


               b1 = false;
               b2 = false;
               b3 = false;
               b4 = false;


               b11.setEnabled(true);
               b22.setEnabled(true);
               b33.setEnabled(true);
               b44.setEnabled(true);

               b11.setImageResource(R.drawable.hammer);
               b22.setImageResource(R.drawable.heart_plus);
               b33.setImageResource(R.drawable.magnifying_glass);
               b44.setImageResource(R.drawable.refresh);





       for (int i = 0; i < 4; i++) {
           for (int j = 0; j < 4; j++) {
               map[i][j]=0;
               ImageView temp = findViewById(img_arr1[i][j]);
               temp.setImageResource(android.R.color.transparent);
           }
       }
       player1_health = 4;
       player2_health = 4;
               if(player){
                      turn=true;

               }
               else{
                     turn = false;

               }

           hearts();





   }




    public void continue_game(){




                Random rand = new Random();
                int difficulty = rand.nextInt(4)+1;

                int count1 =0,count2=0 ,count3=0,count4=0;
                int bad1 =0,bad2 =0,bad3 =0,bad4 =0;

                if(difficulty==1){
                    count1 = 4;
                    bad1 = 2;

                } else if (difficulty==2) {
                    count1 = 4;
                    count2 = 3;

                    bad1 = 2;
                    bad2 = 1;

                } else if(difficulty==3) {
                    count1 = 4;
                    count2 = 3;
                    count3 = 5;

                    bad1 = 2;
                    bad2 = 1;
                    bad3 = 1;

                }else {
                    count1 = 4;
                    count2 = 3;
                    count3 = 5;
                    count4 = 4;

                    bad1 = 2;
                    bad2 = 1;
                    bad3 = 1;
                    bad4 = 3;
                }

                int good1 = count1 - bad1;
                int good2 = count2 - bad2;
                int good3 = count3 - bad3;
                int good4 = count4 - bad4;

                List<Integer> num1 = new ArrayList<>();
                List<Integer> num2 = new ArrayList<>();
                List<Integer> num3 = new ArrayList<>();
                List<Integer> num4 = new ArrayList<>();


                if(count1!=0) {
                    for (int i = 0; i < good1; i++) {
                        num1.add(1);
                    }
                    for (int i = 0; i < bad1; i++) {
                        num1.add(-1);
                    }
                }
                if(count2!=0) {
                    for (int i = 0; i < good2; i++) {
                        num2.add(2);
                    }
                    for (int i = 0; i < bad2; i++) {
                        num2.add(-2);
                    }
                }
                if(count3!=0) {
                    for (int i = 0; i < good3; i++) {
                        num3.add(3);
                    }
                    for (int i = 0; i < bad3; i++) {
                        num3.add(-3);
                    }
                }
                if(count4!=0) {
                    for (int i = 0; i < good4; i++) {
                        num4.add(4);
                    }
                    for (int i = 0; i < bad4; i++) {
                        num4.add(-4);
                    }
                }


                Collections.shuffle(num1);
                Collections.shuffle(num2);
                Collections.shuffle(num3);
                Collections.shuffle(num4);



                num1.addAll(num2);
                num1.addAll(num3);
                num1.addAll(num4);
                Collections.shuffle(num1);


                int k =0;
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {

                        if(k==num1.size()){
                            break;
                        }

                        ImageView temp = findViewById(img_arr1[i][j]);
                        map[i][j] = num1.get(k);

                        TextView txt = findViewById(txt_arr[i][j]);



                        if(Math.abs(map[i][j])==1){
                            temp.setImageResource(pills[0]);
                            txt.setText("2/4 Chance");
                        } else if (Math.abs(map[i][j])==2) {
                            temp.setImageResource(pills[1]);
                            txt.setText("1/3 Chance");
                        }
                        else if (Math.abs(map[i][j])==3) {
                            temp.setImageResource(pills[2]);
                            txt.setText("1/5 Chance");
                        }
                        else if(Math.abs(map[i][j])==4){
                            temp.setImageResource(pills[3]);
                            txt.setText("3/4 Chance");
                        } else if (Math.abs(map[i][j])>=100) {
                            temp.setImageResource(pills[(Math.abs(map[i][j])/100)-1]);
                            txt.setText("Tested");

                        } else{
                            temp.setImageResource(android.R.color.transparent);
                            txt.setText("");
                        }



                        k++;
                    }
                }
                myRef.child("match").setValue(encapsulate()).addOnSuccessListener(aVoid -> {


                        })
                        .addOnFailureListener(e -> {
                            Log.e("Firebase", "Error Sending", e);
                            Toast.makeText(getApplicationContext(), "Error Sending", Toast.LENGTH_SHORT).show();
                        });




    }


   public void translate(String s){
       runOnUiThread(new Runnable() {
           @Override
           public void run() {




       String str[] = s.split(",");


       int k =0;
       for (int i = 0; i < 4; i++) {
           for (int j = 0; j < 4; j++) {


               ImageView temp = findViewById(img_arr1[i][j]);
               map[i][j] = Integer.parseInt(str[k]);

               TextView txt = findViewById(txt_arr[i][j]);



               if(Math.abs(map[i][j])==1){
                   temp.setImageResource(pills[0]);
                   txt.setText("2/4 Chance");
               } else if (Math.abs(map[i][j])==2) {
                   temp.setImageResource(pills[1]);
                   txt.setText("1/3 Chance");
               }
               else if (Math.abs(map[i][j])==3) {
                   temp.setImageResource(pills[2]);
                   txt.setText("1/5 Chance");
               }
               else if(Math.abs(map[i][j])==4){
                   temp.setImageResource(pills[3]);
                   txt.setText("3/4 Chance");
               }
               else if (Math.abs(map[i][j])>=100) {
                   temp.setImageResource(pills[(Math.abs(map[i][j])/100)-1]);
                   txt.setText("Tested");

               }
               else{
                   temp.setImageResource(android.R.color.transparent);
                   txt.setText("");
               }


               k++;
           }
       }
           }
       });
   }


   public void hearts(){
       runOnUiThread(new Runnable() {
           @Override
           public void run() {
               // UI update code here


       ImageView h4 = findViewById(R.id.h4);
       ImageView h3 = findViewById(R.id.h3);
       ImageView h2 = findViewById(R.id.h2);
       ImageView h1 = findViewById(R.id.h1);
       if(player1_health==4){

           h4.setImageResource(R.drawable.heart);

           h3.setImageResource(R.drawable.heart);

           h2.setImageResource(R.drawable.heart);

           h1.setImageResource(R.drawable.heart);


       } else if (player1_health==3) {

           h4.setImageResource(android.R.color.transparent);

           h3.setImageResource(R.drawable.heart);

           h2.setImageResource(R.drawable.heart);

           h1.setImageResource(R.drawable.heart);
       }
       else if (player1_health==2) {

           h4.setImageResource(android.R.color.transparent);

           h3.setImageResource(android.R.color.transparent);

           h2.setImageResource(R.drawable.heart);

           h1.setImageResource(R.drawable.heart);
       }
       else if (player1_health==1) {

           h4.setImageResource(android.R.color.transparent);

           h3.setImageResource(android.R.color.transparent);

           h2.setImageResource(android.R.color.transparent);

           h1.setImageResource(R.drawable.heart);
       }
       else{

           h4.setImageResource(android.R.color.transparent);

           h3.setImageResource(android.R.color.transparent);

           h2.setImageResource(android.R.color.transparent);

           h1.setImageResource(android.R.color.transparent);
       }
           }
       });
   }



    public void game(){

        runOnUiThread(new Runnable() {
            @Override
            public void run() {




        Random rand = new Random();
        int difficulty = rand.nextInt(4)+1;

        int count1 =0,count2=0 ,count3=0,count4=0;
        int bad1 =0,bad2 =0,bad3 =0,bad4 =0;

        if(difficulty==1){
            count1 = 4;
            bad1 = 2;

        } else if (difficulty==2) {
            count1 = 4;
            count2 = 3;

            bad1 = 2;
            bad2 = 1;

        } else if(difficulty==3) {
            count1 = 4;
            count2 = 3;
            count3 = 5;

            bad1 = 2;
            bad2 = 1;
            bad3 = 1;

        }else {
            count1 = 4;
            count2 = 3;
            count3 = 5;
            count4 = 4;

            bad1 = 2;
            bad2 = 1;
            bad3 = 1;
            bad4 = 3;
        }

        int good1 = count1 - bad1;
        int good2 = count2 - bad2;
        int good3 = count3 - bad3;
        int good4 = count4 - bad4;

        List<Integer> num1 = new ArrayList<>();
        List<Integer> num2 = new ArrayList<>();
        List<Integer> num3 = new ArrayList<>();
        List<Integer> num4 = new ArrayList<>();


        if(count1!=0) {
            for (int i = 0; i < good1; i++) {
                num1.add(1);
            }
            for (int i = 0; i < bad1; i++) {
                num1.add(-1);
            }
        }
        if(count2!=0) {
            for (int i = 0; i < good2; i++) {
                num2.add(2);
            }
            for (int i = 0; i < bad2; i++) {
                num2.add(-2);
            }
        }
        if(count3!=0) {
            for (int i = 0; i < good3; i++) {
                num3.add(3);
            }
            for (int i = 0; i < bad3; i++) {
                num3.add(-3);
            }
        }
        if(count4!=0) {
            for (int i = 0; i < good4; i++) {
                num4.add(4);
            }
            for (int i = 0; i < bad4; i++) {
                num4.add(-4);
            }
        }


        Collections.shuffle(num1);
        Collections.shuffle(num2);
        Collections.shuffle(num3);
        Collections.shuffle(num4);



        num1.addAll(num2);
        num1.addAll(num3);
        num1.addAll(num4);
        Collections.shuffle(num1);


        int k =0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {

                if(k==num1.size()){
                    break;
                }

                ImageView temp = findViewById(img_arr1[i][j]);
                map[i][j] = num1.get(k);
                
                TextView txt = findViewById(txt_arr[i][j]);



                if(Math.abs(map[i][j])==1){
                    temp.setImageResource(pills[0]);
                    txt.setText("2/4 Chance");
                } else if (Math.abs(map[i][j])==2) {
                    temp.setImageResource(pills[1]);
                    txt.setText("1/3 Chance");
                }
                else if (Math.abs(map[i][j])==3) {
                    temp.setImageResource(pills[2]);
                    txt.setText("1/5 Chance");
                }
                else if(Math.abs(map[i][j])==4){
                    temp.setImageResource(pills[3]);
                    txt.setText("3/4 Chance");
                } else if (Math.abs(map[i][j])>=100) {
                    temp.setImageResource(pills[(Math.abs(map[i][j])/100)-1]);
                    txt.setText("Tested");

                } else{
                    temp.setImageResource(android.R.color.transparent);
                    txt.setText("");
                }



                k++;
            }
        }
                myRef.child("match").setValue(encapsulate()).addOnSuccessListener(aVoid -> {


                        })
                        .addOnFailureListener(e -> {
                            Log.e("Firebase", "Error Sending", e);
                            Toast.makeText(getApplicationContext(), "Error Sending", Toast.LENGTH_SHORT).show();
                        });

                myRef.child("turn").setValue("0");
                myRef.child("player1_health").setValue("4");
                myRef.child("player2_health").setValue("4");
                myRef.child("win").setValue("0");
                myRef.child("count").setValue("1");

            }




        });
    }



    public void click(View v){

        whoseTurn(imp_key);
       if(turn == player) {
           ImageView a = (ImageView) v;
           String aa = a.getTag().toString().substring(3);
           int aaa = Integer.parseInt(aa);
           aaa--;
           int r = aaa / 4;
           int c = aaa % 4;




           if(map[r][c]!=0) {
               if (b1) {
                   b1 = false;
                   ImageView img = (ImageView) v;
                   String s = img.getTag().toString().substring(3);
                   int x = Integer.parseInt(s);
                   img.setImageResource(android.R.color.transparent);
                   x--;
                   int row = x / 4;
                   int col = x % 4;
                   map[row][col] = 0;
                   myRef.child("match").setValue(encapsulate());
                   MediaPlayer mediaPlayer;
                   mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.hammer);  // match file name (no extension)
                   mediaPlayer.start();

                   mediaPlayer.setOnCompletionListener(mp -> {
                       mp.release();
                   });
                   if (turn) {
                       myRef.child("turn").setValue("1");
                       turn = false;
                   } else {
                       myRef.child("turn").setValue("0");
                       turn = true;
                   }


               } else if (b3) {
                   b3 = false;
                   ImageView img = (ImageView) v;
                   String s = img.getTag().toString().substring(3);
                   int x = Integer.parseInt(s);
                   img.setImageResource(android.R.color.transparent);
                   x--;
                   int row = x / 4;
                   int col = x % 4;
                   int val = map[row][col];
                   map[row][col] *= 100;
                   myRef.child("match").setValue(encapsulate());
                   if (val < 0) {
                       Toast.makeText(getApplicationContext(), "Pill is Deadly", Toast.LENGTH_SHORT).show();

                   } else {
                       Toast.makeText(getApplicationContext(), "Pill is Safe", Toast.LENGTH_SHORT).show();
                   }


               } else {
                   ImageView img = (ImageView) v;
                   String s = img.getTag().toString().substring(3);
                   int x = Integer.parseInt(s);
                   img.setImageResource(android.R.color.transparent);
                   x--;
                   int row = x / 4;
                   int col = x % 4;
                   int val = map[row][col];

                   TextView txt = (TextView) findViewById(txt_arr[row][col]);
                   String m = "Eaten";
                   txt.setText(m);


                   map[row][col] = 0;
                   myRef.child("match").setValue(encapsulate());


                   if (val < 0) {

                       player1_health--;
                       hearts();


                       if (player) {

                           myRef.child("player1_health").setValue(player1_health + "");
                           if (player1_health == 0) {
                               myRef.child("win").setValue("2");

                           }
                       } else {
                           myRef.child("player2_health").setValue(player1_health + "");
                           if (player1_health == 0) {
                               myRef.child("win").setValue("1");

                           }
                       }

                       MediaPlayer mediaPlayer;
                       mediaPlayer = MediaPlayer.create(this, R.raw.cough);  // match file name (no extension)
                       mediaPlayer.start();

                       mediaPlayer.setOnCompletionListener(mp -> {
                           mp.release();
                       });
                       Toast.makeText(getApplicationContext(), "You Lost a Heart !!!!", Toast.LENGTH_SHORT).show();


                   }
                   else{
                       MediaPlayer mediaPlayer;
                       mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.gulp);  // match file name (no extension)
                       mediaPlayer.start();

                       mediaPlayer.setOnCompletionListener(mp -> {
                           mp.release();
                       });
                   }


                   if (turn) {
                       myRef.child("turn").setValue("1");
                       turn = false;
                   } else {
                       myRef.child("turn").setValue("0");
                       turn = true;
                   }

               }


           }

       }
    }


    public String encapsulate(){

       StringBuilder s = new StringBuilder();

       for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i==3 && j==3) {
                   s.append(map[i][j]);

                }
                else {
                    s.append(map[i][j]+",");

                }


            }}

       return s.toString();

    }



    FirebaseDatabase database;
    DatabaseReference myRef ;

    Boolean player;

    String imp_key="";



    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);


        Intent i = getIntent();
        player =i.getBooleanExtra("imp_player",true);
        imp_key= i.getStringExtra("imp_key");



        b11 = findViewById(R.id.b1);
        b22 = findViewById(R.id.b2);
        b33 = findViewById(R.id.b3);
        b44 = findViewById(R.id.b4);






        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("games").child(imp_key);



        reset();
        turn=true;
        if(player){
            Toast.makeText(getApplicationContext(), "You are Player1", Toast.LENGTH_SHORT).show();

            ImageView indicator = findViewById(R.id.indicator);

                indicator.setImageResource(R.drawable.greenlight);
               game();


        }
        else{
            Toast.makeText(getApplicationContext(), "You are Player2", Toast.LENGTH_SHORT).show();
            ImageView indicator = findViewById(R.id.indicator);

            indicator.setImageResource(R.drawable.redlight);


            getUserDataByKey(imp_key);
            myRef.child("count").setValue("2");



        }

        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                String isWin="";
                String value="";

                try {



                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                value = dataSnapshot.child("match").getValue(String.class);
                translate(value);



                int temp1 = Integer.parseInt(dataSnapshot.child("player1_health").getValue(String.class));
                int temp2 = Integer.parseInt(dataSnapshot.child("player2_health").getValue(String.class));

                if(player){
                    if(player2_health>temp2){
                        Toast.makeText(getApplicationContext(), "Other Player Lost a Heart", Toast.LENGTH_SHORT).show();
                    }

                    player2_health= temp2;

                }
                else{
                    if(player2_health>temp1){
                        Toast.makeText(getApplicationContext(), "Other Player Lost a Heart", Toast.LENGTH_SHORT).show();
                    }

                    player2_health= temp1;

                }



                int count = Integer.parseInt(dataSnapshot.child("count").getValue(String.class));
                TextView txt = findViewById(R.id.player_count);
                txt.setText("Players : "+count);

                whoseTurn(imp_key);


                isWin = dataSnapshot.child("win").getValue(String.class);


                } catch (Exception e) {
                    Log.d("**********************", e.toString());

                }


                if(isWin.equals("1")){


                    if(player){


                        reset();
                        Toast.makeText(getApplicationContext(), "Player 1 Won", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(MainActivity.this,Win.class);
                        startActivity(i);
                        myRef.removeEventListener(this);
                        finish();


                    }
                    else{

                        reset();
                        Toast.makeText(getApplicationContext(), "Player 1 Won", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(MainActivity.this,Lose.class);
                        startActivity(i);
                        myRef.removeEventListener(this);
                        finish();



                    }

                }
                else if(isWin.equals("2")){

                    if(player){


                        reset();
                        Toast.makeText(getApplicationContext(), "Player 2 Won", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(MainActivity.this,Lose.class);
                        startActivity(i);
                        myRef.removeEventListener(this);
                        finish();



                    }else{

                        reset();
                        Toast.makeText(getApplicationContext(), "Player 2 Won", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(MainActivity.this,Win.class);
                        startActivity(i);
                        myRef.removeEventListener(this);
                        finish();



                    }
                }
                else if (value.equals("0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0")){
                    if(player){

                    continue_game();
                    }
                }


                Log.d("**********************", "Value is: " + value);




            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Failed to read value
                Log.w("**********************", "Failed to read value.", error.toException());
            }
        });


    }


    private void whoseTurn(String userKey) {
        myRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Get individual fields
                    String temp = snapshot.child("turn").getValue(String.class);
                    int x = Integer.parseInt(temp);
                    if (x==0)
                    {
                         turn = true;
                         ImageView indicator = findViewById(R.id.indicator);
                         if (player){
                             indicator.setImageResource(R.drawable.greenlight);
                         }
                         else{
                             indicator.setImageResource(R.drawable.redlight);
                         }
                    }
                    else{

                        turn = false;
                        ImageView indicator = findViewById(R.id.indicator);
                        if (player){
                            indicator.setImageResource(R.drawable.redlight);
                        }
                        else{
                            indicator.setImageResource(R.drawable.greenlight);
                        }
                    }

                    Log.d("Firebase", "Found");

                    // Optionally: load into UI or perform further logic
                } else {
                    Log.d("Firebase", "No user found with key: " + userKey);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Database error: " + error.getMessage());
            }
        });
    }













    private void getUserDataByKey(String userKey) {
       myRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Get individual fields
                    String temp = snapshot.child("match").getValue(String.class);
                    translate(temp);


                    Log.d("Firebase", "Found");

                    // Optionally: load into UI or perform further logic
                } else {
                    Log.d("Firebase", "No user found with key: " + userKey);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Database error: " + error.getMessage());
            }
        });
    }




    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player){

        deleteUserByKey(imp_key);
        }
    }
    private void deleteUserByKey(String userKey) {
        DatabaseReference usersRef = FirebaseDatabase.getInstance().getReference("games");

        usersRef.child(userKey).removeValue()
                .addOnSuccessListener(aVoid -> {
                    Log.d("Firebase", "User deleted successfully: " + userKey);
                })
                .addOnFailureListener(e -> {
                    Log.e("Firebase", "Error deleting user", e);
                });
    }


    public void showStatus(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }



    boolean b1 = false;
    boolean b2 = false;
    boolean b3 = false;
    boolean b4 = false;


    ImageView b11,b22,b33,b44;



    public void hammer(View view) {
        if (turn==player){
            b11.setImageResource(android.R.color.transparent);
        b11.setEnabled(false);
        b1=true;
        Toast.makeText(getApplicationContext(), "Select a Pill to Destroy", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getApplicationContext(), "Its Not Your Turn", Toast.LENGTH_SHORT).show();
        }

    }

    public void plus(View view) {
        if (turn==player) {

            b22.setImageResource(android.R.color.transparent);
            b22.setEnabled(false);
            if (player1_health < 4) {
                player1_health++;
                MediaPlayer mediaPlayer;
                mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.heal);  // match file name (no extension)
                mediaPlayer.start();

                mediaPlayer.setOnCompletionListener(mp -> {
                    mp.release();
                });
                if (player) {

                    myRef.child("player1_health").setValue(player1_health + "");
                } else {

                    myRef.child("player2_health").setValue(player1_health + "");
                }
            }
                hearts();
            Toast.makeText(getApplicationContext(), "+1 Heart", Toast.LENGTH_SHORT).show();
        } else {
                Toast.makeText(getApplicationContext(), "Its Not Your Turn", Toast.LENGTH_SHORT).show();
            }

        }

    public void find(View view) {
        if (turn==player){
            b33.setImageResource(android.R.color.transparent);
        b33.setEnabled(false);
        b3=true;
        Toast.makeText(getApplicationContext(), "Select a Pill to Reveal", Toast.LENGTH_SHORT).show();
    }
        else {
        Toast.makeText(getApplicationContext(), "Its Not Your Turn", Toast.LENGTH_SHORT).show();
    }

    }

    public void skip(View view) {
        if (turn==player){
            b44.setImageResource(android.R.color.transparent);
            b44.setEnabled(false);
            b4=false;
            if(turn){
                myRef.child("turn").setValue("1");
                turn = false;
            }
            else{
                myRef.child("turn").setValue("0");
                turn = true;
            }
            Toast.makeText(getApplicationContext(), "Your Turn is Skipped", Toast.LENGTH_SHORT).show();

        }
        else {
            Toast.makeText(getApplicationContext(), "Its Not Your Turn", Toast.LENGTH_SHORT).show();
        }



    }

    private void showQuitDialog(String msg) {
        new AlertDialog.Builder(this)
                .setTitle("Game Over")
                .setMessage(msg)
                .setPositiveButton("Quit", (dialog, which) -> {
                    // Closes the current activity
                    finish();
                })
                .setNegativeButton("Restart", (dialog, which) -> {
                    // Restarts the activity
                    reset();
                    game();
                })
                .setCancelable(false)
                .show();
    }

    private void showDeathDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Game Over")
                .setMessage("You are dead.")
                .setPositiveButton("OK", (dialog, which) -> {
                    dialog.dismiss(); // just close the dialog
                })
                .setCancelable(false).show();// optional:

    }

}