package com.paugil.githubfollowers;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class FollowerAdapter extends RecyclerView.Adapter<FollowerAdapter.FollowerViewHolder> {

    private List<Follower> followers;

    public FollowerAdapter(List<Follower> followers) {
        this.followers = followers;
    }

    public void setFollowers(List<Follower> followers) {
        this.followers = followers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FollowerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_follower, parent, false);
        return new FollowerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FollowerViewHolder holder, int position) {
        Follower follower = followers.get(position);

        holder.textViewFollowerName.setText(follower.getLogin());

        Picasso.get()
                .load(follower.getAvatarUrl())
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .into(holder.imageViewFollower);
    }

    @Override
    public int getItemCount() {
        return followers.size();
    }

    static class FollowerViewHolder extends RecyclerView.ViewHolder {

        ImageView imageViewFollower;
        TextView textViewFollowerName;

        FollowerViewHolder(@NonNull View itemView) {
            super(itemView);

            imageViewFollower = itemView.findViewById(R.id.imageViewFollower);
            textViewFollowerName = itemView.findViewById(R.id.textViewFollowerName);
        }
    }
}