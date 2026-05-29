package com.paugil.githubfollowers;

import com.google.gson.annotations.SerializedName;

public class User {

    private String login;

    @SerializedName("avatar_url")
    private String avatarUrl;

    @SerializedName("public_repos")
    private int publicRepos;

    private int following;

    public String getLogin() {
        return login;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public int getPublicRepos() {
        return publicRepos;
    }

    public int getFollowing() {
        return following;
    }
}