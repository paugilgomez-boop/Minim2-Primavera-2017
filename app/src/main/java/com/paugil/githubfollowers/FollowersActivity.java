package com.paugil.githubfollowers;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class FollowersActivity extends AppCompatActivity {

    private ImageView imageViewAvatar;
    private TextView textViewUsername;
    private TextView textViewRepos;
    private TextView textViewFollowing;
    private TextView textViewLoading;
    private TextView textViewError;
    private ProgressBar progressBar;

    private GitHubApi gitHubApi;
    private String username;
    private RecyclerView recyclerViewFollowers;
    private FollowerAdapter followerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_followers);

        username = getIntent().getStringExtra("username");

        connectViews();
        configureRecyclerView();
        configureRetrofit();
        loadUser();
    }

    private void connectViews() {
        imageViewAvatar = findViewById(R.id.imageViewAvatar);
        textViewUsername = findViewById(R.id.textViewUsername);
        textViewRepos = findViewById(R.id.textViewRepos);
        textViewFollowing = findViewById(R.id.textViewFollowing);
        textViewLoading = findViewById(R.id.textViewLoading);
        textViewError = findViewById(R.id.textViewError);
        progressBar = findViewById(R.id.progressBar);
        recyclerViewFollowers = findViewById(R.id.recyclerViewFollowers);
    }

    private void configureRecyclerView() {
        followerAdapter = new FollowerAdapter(new ArrayList<>());
        recyclerViewFollowers.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewFollowers.setAdapter(followerAdapter);
    }

    private void configureRetrofit() {
        OkHttpClient okHttpClient = new OkHttpClient.Builder().build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.github.com/")
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        gitHubApi = retrofit.create(GitHubApi.class);
    }

    private void loadUser() {
        showLoading();

        gitHubApi.getUser(username).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    showError("No se encontró el usuario o GitHub devolvió un error.");
                    return;
                }

                showUser(response.body());
                loadFollowers();
            }

            @Override
            public void onFailure(Call<User> call, Throwable throwable) {
                showError("No hay internet o falló la petición.");
            }
        });
    }

    private void loadFollowers() {
        gitHubApi.getFollowers(username).enqueue(new Callback<List<Follower>>() {
            @Override
            public void onResponse(Call<List<Follower>> call, Response<List<Follower>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    showError("No se pudieron cargar los followers.");
                    return;
                }

                showContent();
                followerAdapter.setFollowers(response.body());
            }

            @Override
            public void onFailure(Call<List<Follower>> call, Throwable throwable) {
                showError("No hay internet o falló la petición de followers.");
            }
        });
    }

    private void showUser(User user) {
        textViewUsername.setText(user.getLogin());
        textViewRepos.setText("Repositorios públicos: " + user.getPublicRepos());
        textViewFollowing.setText("Siguiendo: " + user.getFollowing());

        Picasso.get()
                .load(user.getAvatarUrl())
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .into(imageViewAvatar);
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        textViewLoading.setVisibility(View.VISIBLE);
        textViewError.setVisibility(View.GONE);
        recyclerViewFollowers.setVisibility(View.GONE);
    }

    private void showContent() {
        progressBar.setVisibility(View.GONE);
        textViewLoading.setVisibility(View.GONE);
        textViewError.setVisibility(View.GONE);
        recyclerViewFollowers.setVisibility(View.VISIBLE);
    }

    private void showError(String message) {
        progressBar.setVisibility(View.GONE);
        textViewLoading.setVisibility(View.GONE);
        recyclerViewFollowers.setVisibility(View.GONE);
        textViewError.setText(message);
        textViewError.setVisibility(View.VISIBLE);
    }
}