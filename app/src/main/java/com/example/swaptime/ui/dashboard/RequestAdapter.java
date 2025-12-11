package com.example.swaptime.ui.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swaptime.R;
import com.example.swaptime.data.model.RequestWithUser;

import java.util.ArrayList;
import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    public interface OnRequestActionListener {
        void onSendRequest(RequestWithUser request);

        void onSaveRequest(RequestWithUser request);

        void onEditOffer(RequestWithUser request);
    }

    private List<RequestWithUser> requests = new ArrayList<>();
    private java.util.Set<Integer> offeredRequestIds = new java.util.HashSet<>();
    private OnRequestActionListener listener;
    private int currentUserId = -1;

    public void setCurrentUserId(int currentUserId) {
        this.currentUserId = currentUserId;
        notifyDataSetChanged();
    }

    public void setOfferedRequestIds(List<Integer> offeredRequestIds) {
        this.offeredRequestIds = new java.util.HashSet<>(offeredRequestIds);
        notifyDataSetChanged();
    }

    public void setListener(OnRequestActionListener listener) {
        this.listener = listener;
    }

    public void setRequests(List<RequestWithUser> requests) {
        this.requests = requests;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_request, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        RequestWithUser item = requests.get(position);
        holder.tvTitle.setText(item.request.title);
        holder.tvCategory.setText(item.request.category);
        holder.tvDescription.setText(item.request.description);
        holder.tvUserName.setText(item.user.name);
        holder.tvDate.setText(new java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date(item.request.timestamp)));

        // Display user skills
        displaySkills(holder.chipGroupSkills, item.user.skills, holder.itemView.getContext());

        if (item.user.id == currentUserId) {
            holder.btnSendRequest.setVisibility(View.GONE);
            holder.btnSave.setVisibility(View.GONE);
            holder.tvWaiting.setVisibility(View.GONE);
        } else {
            holder.btnSendRequest.setVisibility(View.VISIBLE);
            holder.btnSave.setVisibility(View.VISIBLE);

            boolean isOffered = offeredRequestIds.contains(item.request.id);
            if (isOffered) {
                holder.btnSendRequest.setText("Request Sent");
                holder.btnSendRequest.setIconResource(R.drawable.ic_check);
                holder.tvWaiting.setVisibility(View.VISIBLE);
                holder.btnSendRequest.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onEditOffer(item);
                });
            } else {
                holder.btnSendRequest.setText("Request to Help");
                holder.btnSendRequest.setIconResource(android.R.drawable.ic_menu_send);
                holder.tvWaiting.setVisibility(View.GONE);
                holder.btnSendRequest.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onSendRequest(item);
                });
            }

            holder.btnSave.setOnClickListener(v -> {
                if (listener != null)
                    listener.onSaveRequest(item);
            });
        }
    }

    @Override
    public int getItemCount() {
        return requests.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvDescription, tvUserName, tvDate, tvWaiting;
        com.google.android.material.chip.ChipGroup chipGroupSkills;
        com.google.android.material.button.MaterialButton btnSendRequest, btnSave;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvWaiting = itemView.findViewById(R.id.tvWaiting);
            chipGroupSkills = itemView.findViewById(R.id.chipGroupSkills);
            btnSendRequest = itemView.findViewById(R.id.btnSendRequest);
            btnSave = itemView.findViewById(R.id.btnSave);
        }
    }

    private void displaySkills(com.google.android.material.chip.ChipGroup chipGroup, String skills,
            android.content.Context context) {
        chipGroup.removeAllViews();
        if (skills != null && !skills.trim().isEmpty()) {
            String[] skillArray = skills.split(",");
            for (String skill : skillArray) {
                skill = skill.trim();
                if (!skill.isEmpty()) {
                    com.google.android.material.chip.Chip chip = new com.google.android.material.chip.Chip(context);
                    chip.setText(skill);
                    // Soft background with dark text
                    chip.setChipBackgroundColor(android.content.res.ColorStateList.valueOf(
                            context.getResources().getColor(android.R.color.white, null)));
                    chip.setTextColor(context.getResources().getColor(android.R.color.black, null));
                    chip.setChipStrokeWidth(0f);
                    chip.setClickable(false);
                    chip.setCheckable(false);
                    chipGroup.addView(chip);
                }
            }
        }
    }
}
