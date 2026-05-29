package com.paugil.githubfollowers;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private Button buttonSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.editTextUsername);
        buttonSearch = findViewById(R.id.buttonSearch);

        buttonSearch.setOnClickListener(view -> checkUsername());
    }

    private void checkUsername() {
        String username = editTextUsername.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "Escribe un usuario de GitHub", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, FollowersActivity.class);
        intent.putExtra("username", username);
        startActivity(intent);
    }
}