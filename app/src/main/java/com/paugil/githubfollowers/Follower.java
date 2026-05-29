package com.paugil.githubfollowers;

import com.google.gson.annotations.SerializedName;

public class Follower {

    private String login;

    @SerializedName("avatar_url")
    private String avatarUrl;

    public String getLogin() {
        return login;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }
}