package com.example.chances;


import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.credentials.CredentialManager;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;

import java.util.Objects;

public class Login extends AppCompatActivity {
    FirebaseAuth auth;
    GoogleSignInClient googleSignInClient;
    TextView name, mail;


//    private final ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
//        @Override
//        public void onActivityResult(ActivityResult result) {
//            if (result.getResultCode() == RESULT_OK) {
//                Task<GoogleSignInAccount> accountTask = GoogleSignIn.getSignedInAccountFromIntent(result.getData());
//                try {
//                    GoogleSignInAccount signInAccount = accountTask.getResult(ApiException.class);
//                    AuthCredential authCredential = GoogleAuthProvider.getCredential(signInAccount.getIdToken(), null);
//                    auth.signInWithCredential(authCredential).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
//                        @Override
//                        public void onComplete(@NonNull Task<AuthResult> task) {
//                            if (task.isSuccessful()) {
//                                auth = FirebaseAuth.getInstance();
//
//                                name.setText(String.format("Welcome %s,", auth.getCurrentUser().getDisplayName()));
//                                mail.setText(auth.getCurrentUser().getEmail());
//
//
//                                Toast.makeText(Login.this, "Signed in successfully!", Toast.LENGTH_SHORT).show();
//                                Intent i = new Intent(Login.this,StartActivity.class);
//                                startActivity(i);
//
//
//                            } else {
//                                Toast.makeText(Login.this, "Failed to sign in: " + task.getException(), Toast.LENGTH_SHORT).show();
//                            }
//                        }
//                    });
//                } catch (ApiException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//    });



    FirebaseAuth mAuth;

    EditText user_mail,user_pass;
    Button login_btn,signup_btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        FirebaseApp.initializeApp(this);

        mAuth = FirebaseAuth.getInstance();

        user_mail = findViewById(R.id.user_mail);
        user_pass = findViewById(R.id.user_pass);

        login_btn = findViewById(R.id.login_btn);
        signup_btn = findViewById(R.id.signup_btn);



        String arr[] = getSavedCredentials(getApplicationContext());
        if ((!arr[0].isEmpty()) && (!arr[1].isEmpty())){
            loginUser(arr[0],arr[1]);
        }




        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String m = user_mail.getText().toString().trim();
                String p = user_pass.getText().toString().trim();



                if (m == null || !android.util.Patterns.EMAIL_ADDRESS.matcher(m).matches()) {
                    Toast.makeText(getApplicationContext(), "Invalid email format", Toast.LENGTH_SHORT).show();
                    return;
                }

                else if (p == null || p.length() < 6 ||
                        !p.matches(".*[A-Za-z].*") ||  // at least one letter
                        !p.matches(".*\\d.*")) {       // at least one digit
                    Toast.makeText(getApplicationContext(), "Password must be at least 6 characters, contain a letter and a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                else{

                loginUser(m,p);


                }



            }
        });



        signup_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String m = user_mail.getText().toString().trim();
                String p = user_pass.getText().toString().trim();



                if (m == null || !android.util.Patterns.EMAIL_ADDRESS.matcher(m).matches()) {
                    Toast.makeText(getApplicationContext(), "Invalid email format", Toast.LENGTH_SHORT).show();
                    return;
                }

                else if (p == null || p.length() < 6 ||
                        !p.matches(".*[A-Za-z].*") ||  // at least one letter
                        !p.matches(".*\\d.*")) {       // at least one digit
                    Toast.makeText(getApplicationContext(), "Password must be at least 6 characters, contain a letter and a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                else{

                    registerUser(m,p);


                }
            }
        });






//        name = findViewById(R.id.nameTV);
//        mail = findViewById(R.id.mailTV);
//
//        GoogleSignInOptions options = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
//                .requestIdToken(getString(R.string.client_id))
//                .requestEmail()
//                .build();
//        googleSignInClient = GoogleSignIn.getClient(Login.this, options);
//
//        auth = FirebaseAuth.getInstance();
//
//        Button signInButton = findViewById(R.id.signIn);
//        signInButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//
//
//
//
//                Toast.makeText(Login.this, "Wait for few minutes", Toast.LENGTH_SHORT).show();
//                Intent intent = googleSignInClient.getSignInIntent();
//                activityResultLauncher.launch(intent);
//            }
//        });
//
//        Button signOut = findViewById(R.id.signout);
//        signOut.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                FirebaseAuth.getInstance().addAuthStateListener(new FirebaseAuth.AuthStateListener() {
//                    @Override
//                    public void onAuthStateChanged(@NonNull FirebaseAuth firebaseAuth) {
//                        if (firebaseAuth.getCurrentUser() == null) {
//                            googleSignInClient.signOut().addOnSuccessListener(new OnSuccessListener<Void>() {
//                                @Override
//                                public void onSuccess(Void unused) {
//                                    Toast.makeText(Login.this, "Signed out successfully", Toast.LENGTH_SHORT).show();
//                                    startActivity(new Intent(Login.this, Login.class));
//                                }
//                            });
//                        }
//                    }
//                });
//                FirebaseAuth.getInstance().signOut();
//            }
//        });
//
//        if (auth.getCurrentUser() != null) {
//            Intent i = new Intent(Login.this,StartActivity.class);
//            startActivity(i);
//
//        }








    }





    public void registerUser(String email, String password) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();

                        Toast.makeText(getApplicationContext(), "Registration successful", Toast.LENGTH_SHORT).show();
                        Toast.makeText(getApplicationContext(), "Now LogIn...", Toast.LENGTH_SHORT).show();
                        if (user != null) {
                            user.sendEmailVerification()
                                    .addOnCompleteListener(verifyTask -> {
                                        if (verifyTask.isSuccessful()) {
                                            Toast.makeText(getApplicationContext(), "Verification email sent to " + user.getEmail(), Toast.LENGTH_SHORT).show();


                                        } else {
                                            Log.e("EmailVerification", "Failed to send verification email.", verifyTask.getException());
                                        }
                                    });
                        }

                        Log.d("Register", "Registration successful: " + user.getEmail());

                    } else {
                        Toast.makeText(getApplicationContext(), "Registration failed", Toast.LENGTH_SHORT).show();

                        Log.e("Register", "Registration failed", task.getException());
                    }
                });
    }



    public void loginUser(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();

                        if (user != null && user.isEmailVerified()) {

                            Log.d("Login", "Login successful: " + user.getEmail());


                            saveCredentials(getApplicationContext(),email,password);
                            Intent i = new Intent(Login.this,StartActivity.class);
                            startActivity(i);
                            finish();
                            // Email is verified
                            Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getApplicationContext(), "Email Not Verified", Toast.LENGTH_SHORT).show();
                        }




                    } else {
                        Toast.makeText(getApplicationContext(), "Login Failed", Toast.LENGTH_SHORT).show();

                        Log.e("Login", "Login failed", task.getException());
                    }
                });
    }

    public void saveCredentials(Context context, String email, String password) {
        SharedPreferences sharedPref = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString("email", email);
        editor.putString("password", password);
        editor.apply(); // or editor.commit();
    }

    public String[] getSavedCredentials(Context context) {
        SharedPreferences sharedPref = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String email = sharedPref.getString("email", "");
        String password = sharedPref.getString("password", "");
        return new String[]{email, password};
    }




}