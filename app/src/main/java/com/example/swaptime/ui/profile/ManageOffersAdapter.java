package com.example.swaptime.ui.profile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swaptime.R;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.OfferWithUser;
import com.example.swaptime.data.model.RequestWithOffers;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class ManageOffersAdapter extends RecyclerView.Adapter<ManageOffersAdapter.OfferViewHolder> {

    private List<RequestWithOffers> offers = new ArrayList<>();
    private Set<Integer> expandedPositions = new HashSet<>();
    private OnOfferActionListener listener;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    public interface OnOfferActionListener {
        void onAcceptHelpRequest(Offer offer);

        void onRejectHelpRequest(Offer offer);

        void onViewHelperProfile(com.example.swaptime.data.model.User helper);

        void onChatWithHelper(com.example.swaptime.data.model.User helper, int requestId);

        void onDeleteOffer(int requestId);
    }

    public void setListener(OnOfferActionListener listener) {
        this.listener = listener;
    }

    public void setOffers(List<RequestWithOffers> offers) {
        this.offers = offers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OfferViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manage_offer, parent, false);
        return new OfferViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OfferViewHolder holder, int position) {
        RequestWithOffers item = offers.get(position);
        Context context = holder.itemView.getContext();

        // Bind Offer Details
        holder.tvTitle.setText(item.request.title);
        holder.tvCategory.setText(item.request.category);
        holder.tvDate.setText(dateFormat.format(new Date(item.request.timestamp)));

        int pendingCount = item.getPendingRequestsCount();
        if (pendingCount > 0) {
            holder.tvRequestCount.setText(pendingCount + " pending request(s)");
            holder.tvRequestCount.setTextColor(context.getResources().getColor(R.color.primary));
        } else {
            holder.tvRequestCount.setText("No pending requests");
            holder.tvRequestCount.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
        }

        // Handle Expand/Collapse
        boolean isExpanded = expandedPositions.contains(position);
        holder.layoutExpandable.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        holder.ivExpand.setRotation(isExpanded ? 180f : 0f);

        holder.itemView.setOnClickListener(v -> {
            if (isExpanded) {
                expandedPositions.remove(position);
            } else {
                expandedPositions.add(position);
            }
            notifyItemChanged(position);
        });

        holder.btnDeleteOffer.setOnClickListener(v -> {
            if (listener != null)
                listener.onDeleteOffer(item.request.id);
        });

        // Bind Help Requests dynamically
        holder.containerRequests.removeAllViews();
        if (item.helpRequests != null && !item.helpRequests.isEmpty()) {
            holder.tvRequestsHeader.setVisibility(View.VISIBLE);

            for (OfferWithUser helpRequest : item.helpRequests) {
                View requestView = LayoutInflater.from(context).inflate(R.layout.item_help_request,
                        holder.containerRequests, false);

                TextView tvHelperName = requestView.findViewById(R.id.tvHelperName);
                TextView tvMessage = requestView.findViewById(R.id.tvMessage);
                Chip chipStatus = requestView.findViewById(R.id.chipStatus);
                ChipGroup chipGroupSkills = requestView.findViewById(R.id.chipGroupSkills);
                Button btnAccept = requestView.findViewById(R.id.btnAccept);
                Button btnReject = requestView.findViewById(R.id.btnReject);
                Button btnViewProfile = requestView.findViewById(R.id.btnViewProfile);
                Button btnChat = requestView.findViewById(R.id.btnChat);

                tvHelperName.setText(helpRequest.helper.name);
                tvMessage.setText(helpRequest.offer.message);

                // Status styling
                String status = helpRequest.offer.status;
                chipStatus.setText(status);
                if ("ACCEPTED".equals(status)) {
                    chipStatus.setChipBackgroundColorResource(R.color.success);
                    btnAccept.setVisibility(View.GONE);
                    btnReject.setVisibility(View.GONE);
                    btnChat.setVisibility(View.VISIBLE);
                } else if ("REJECTED".equals(status)) {
                    chipStatus.setChipBackgroundColorResource(android.R.color.holo_red_light);
                    btnAccept.setVisibility(View.GONE);
                    btnReject.setVisibility(View.GONE);
                    btnChat.setVisibility(View.GONE);
                } else {
                    chipStatus.setChipBackgroundColorResource(R.color.primary_container);
                    btnAccept.setVisibility(View.VISIBLE);
                    btnReject.setVisibility(View.VISIBLE);
                    btnChat.setVisibility(View.GONE);
                }

                // Skills
                if (helpRequest.helper.skills != null && !helpRequest.helper.skills.isEmpty()) {
                    String[] skills = helpRequest.helper.skills.split(",");
                    for (String skill : skills) {
                        if (!skill.trim().isEmpty()) {
                            Chip skillChip = new Chip(context);
                            skillChip.setText(skill.trim());
                            skillChip.setTextSize(10f);
                            chipGroupSkills.addView(skillChip);
                        }
                    }
                }

                // Listeners
                btnAccept.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onAcceptHelpRequest(helpRequest.offer);
                });

                btnReject.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onRejectHelpRequest(helpRequest.offer);
                });

                btnViewProfile.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onViewHelperProfile(helpRequest.helper);
                });

                btnChat.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onChatWithHelper(helpRequest.helper, item.request.id);
                });

                holder.containerRequests.addView(requestView);
            }
        } else {
            holder.tvRequestsHeader.setVisibility(View.GONE);
            TextView emptyView = new TextView(context);
            emptyView.setText("No help requests received yet.");
            emptyView.setPadding(0, 16, 0, 16);
            holder.containerRequests.addView(emptyView);
        }
    }

    @Override
    public int getItemCount() {
        return offers.size();
    }

    static class OfferViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvDate, tvRequestCount, tvRequestsHeader;
        ImageView ivExpand;
        LinearLayout layoutExpandable, containerRequests;
        Button btnDeleteOffer;

        public OfferViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvRequestCount = itemView.findViewById(R.id.tvRequestCount);
            ivExpand = itemView.findViewById(R.id.ivExpand);
            layoutExpandable = itemView.findViewById(R.id.layoutExpandable);
            tvRequestsHeader = itemView.findViewById(R.id.tvRequestsHeader);
            containerRequests = itemView.findViewById(R.id.containerRequests);
            btnDeleteOffer = itemView.findViewById(R.id.btnDeleteOffer);
        }
    }
}
