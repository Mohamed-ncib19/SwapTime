package com.example.swaptime.ui.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.swaptime.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.TextView;
import com.google.android.material.chip.Chip;

public class DashboardFragment extends Fragment {

    private DashboardViewModel viewModel;
    private RequestAdapter adapter;
    private TextView tvUserNameHeader;
    private TextView tvEmptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(DashboardViewModel.class);
        tvUserNameHeader = view.findViewById(R.id.tvUserNameHeader);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new RequestAdapter();
        adapter.setCurrentUserId(userId);

        adapter.setListener(new RequestAdapter.OnRequestActionListener() {
            @Override
            public void onSendRequest(com.example.swaptime.data.model.RequestWithUser request) {
                showSendRequestDialog(request);
            }

            @Override
            public void onSaveRequest(com.example.swaptime.data.model.RequestWithUser request) {
                if (userId != -1) {
                    viewModel.saveRequest(userId, request.request.id);
                    android.widget.Toast.makeText(getContext(), "Request Saved!", android.widget.Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onEditOffer(com.example.swaptime.data.model.RequestWithUser request) {
                showEditOfferDialog(request);
            }
        });

        recyclerView.setAdapter(adapter);

        PagerSnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(recyclerView);

        if (userId != -1) {
            viewModel.getUser(userId).observe(getViewLifecycleOwner(), user -> {
                if (user != null) {
                    tvUserNameHeader.setText(user.name);
                }
            });

            viewModel.getOfferedRequestIds(userId).observe(getViewLifecycleOwner(), offeredIds -> {
                adapter.setOfferedRequestIds(offeredIds);
            });
        }

        loadRequests(null); // Load all by default

        setupCategoryChips(view);
    }

    private void setupCategoryChips(View view) {
        Chip chipAll = view.findViewById(R.id.chipAll);
        Chip chipTech = view.findViewById(R.id.chipTech);
        Chip chipArt = view.findViewById(R.id.chipArt);
        Chip chipLifestyle = view.findViewById(R.id.chipLifestyle);
        Chip chipEducation = view.findViewById(R.id.chipEducation);

        chipAll.setOnClickListener(v -> loadRequests(null));
        chipTech.setOnClickListener(v -> loadRequests("Technology"));
        chipArt.setOnClickListener(v -> loadRequests("Art & Design"));
        chipLifestyle.setOnClickListener(v -> loadRequests("Lifestyle"));
        chipEducation.setOnClickListener(v -> loadRequests("Education"));
    }

    private void loadRequests(String category) {
        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        if (category == null) {
            // Load all offers excluding current user's offers
            viewModel.getAllOffersExcludingUser(userId).observe(getViewLifecycleOwner(), requests -> {
                adapter.setRequests(requests);
                tvEmptyState.setVisibility(requests.isEmpty() ? View.VISIBLE : View.GONE);
            });
        } else {
            // Load category offers excluding current user's offers
            viewModel.getOffersByCategoryExcludingUser(category, userId).observe(getViewLifecycleOwner(), requests -> {
                adapter.setRequests(requests);
                tvEmptyState.setVisibility(requests.isEmpty() ? View.VISIBLE : View.GONE);
            });
        }
    }

    private void showSendRequestDialog(com.example.swaptime.data.model.RequestWithUser request) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
        builder.setTitle("Send Request to " + request.user.name);

        // Create a LinearLayout to hold both EditTexts
        android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final android.widget.EditText inputMessage = new android.widget.EditText(getContext());
        inputMessage.setHint("Write a personalized message...");
        layout.addView(inputMessage);

        final android.widget.EditText inputDescription = new android.widget.EditText(getContext());
        inputDescription.setHint("Add details about your offer (optional)");
        inputDescription.setMinLines(3);
        inputDescription.setMaxLines(5);
        android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = 20;
        inputDescription.setLayoutParams(params);
        layout.addView(inputDescription);

        builder.setView(layout);

        builder.setPositiveButton("Send", (dialog, which) -> {
            String messageText = inputMessage.getText().toString();
            String descriptionText = inputDescription.getText().toString();
            SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
            int senderId = prefs.getInt("user_id", -1);

            if (senderId != -1) {
                // Send Message
                com.example.swaptime.data.model.Message message = new com.example.swaptime.data.model.Message(
                        request.request.id, senderId, request.user.id, messageText);
                viewModel.sendMessage(message);

                // Send Notification
                com.example.swaptime.data.model.Notification notification = new com.example.swaptime.data.model.Notification(
                        request.user.id, // Receiver
                        senderId, // Sender
                        "New request from User " + senderId, // Message
                        "REQUEST",
                        System.currentTimeMillis());
                viewModel.sendNotification(notification);

                // Create Offer with description
                com.example.swaptime.data.model.Offer offer = new com.example.swaptime.data.model.Offer(
                        request.request.id,
                        senderId,
                        messageText,
                        descriptionText,
                        System.currentTimeMillis());
                viewModel.insertOffer(offer);

                android.widget.Toast.makeText(getContext(), "Request Sent!", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showEditOfferDialog(com.example.swaptime.data.model.RequestWithUser request) {
        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        if (userId != -1) {
            viewModel.getOffer(userId, request.request.id).observe(getViewLifecycleOwner(), offer -> {
                if (offer != null) {
                    android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
                    builder.setTitle("Edit Offer for " + request.request.title);

                    // Create a LinearLayout to hold both EditTexts
                    android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
                    layout.setOrientation(android.widget.LinearLayout.VERTICAL);
                    layout.setPadding(50, 20, 50, 20);

                    final android.widget.EditText inputMessage = new android.widget.EditText(getContext());
                    inputMessage.setHint("Message");
                    inputMessage.setText(offer.message);
                    layout.addView(inputMessage);

                    final android.widget.EditText inputDescription = new android.widget.EditText(getContext());
                    inputDescription.setHint("Description (optional)");
                    inputDescription.setText(offer.description != null ? offer.description : "");
                    inputDescription.setMinLines(3);
                    inputDescription.setMaxLines(5);
                    android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(
                            android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                            android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
                    params.topMargin = 20;
                    inputDescription.setLayoutParams(params);
                    layout.addView(inputDescription);

                    builder.setView(layout);

                    builder.setPositiveButton("Update", (dialog, which) -> {
                        String newMessage = inputMessage.getText().toString();
                        String newDescription = inputDescription.getText().toString();
                        offer.message = newMessage;
                        offer.description = newDescription;
                        viewModel.updateOffer(offer);
                        android.widget.Toast.makeText(getContext(), "Offer Updated!", android.widget.Toast.LENGTH_SHORT)
                                .show();
                    });
                    builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
                    builder.show();
                }
            });
        }
    }
}
