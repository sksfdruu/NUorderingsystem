
package com.example.nuorderingsystem;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends Activity {

    EditText usernameInput, passwordInput;
    Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(view -> {

            String username = usernameInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            if (TextUtils.isEmpty(username)) {
                usernameInput.setError("Enter username");
                usernameInput.requestFocus();

            } else if (TextUtils.isEmpty(password)) {
                passwordInput.setError("Enter password");
                passwordInput.requestFocus();

            } else {

                Intent intent = new Intent(
                        MainActivity.this,
                        HomeActivity.class
                );

                intent.putExtra("username", username);
                startActivity(intent);
            }
        });
    }
}
