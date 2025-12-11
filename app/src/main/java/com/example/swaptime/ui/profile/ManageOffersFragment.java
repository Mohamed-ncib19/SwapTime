package com.example.swaptime.ui.profile;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swaptime.R;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.RequestWithOffers;
import com.example.swaptime.data.model.RequestWithUser;
import com.example.swaptime.data.model.User;
import com.example.swaptime.ui.chat.ChatFragment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ManageOffersFragment extends Fragment implements ManageOffersAdapter.OnOfferActionListener {

    private ManageOffersViewModel viewModel;
    private ManageOffersAdapter adapter;
    private TextView tvEmptyState;
    private ProgressBar progressBar;
    private int currentUserId;

    // Local cache to combine Request + Offers
    private List<RequestWithOffers> requestWithOffersList = new ArrayList<>();
    private Map<Integer, RequestWithOffers> requestMap = new HashMap<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_manage_offers, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ManageOffersViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);
        progressBar = view.findViewById(R.id.progressBar);

        adapter = new ManageOffersAdapter();
        adapter.setListener(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("user_id", -1);

        if (currentUserId != -1) {
            loadData();
        } else {
            tvEmptyState.setText("Please log in to manage offers.");
            tvEmptyState.setVisibility(View.VISIBLE);
        }
    }

    private void loadData() {
        progressBar.setVisibility(View.VISIBLE);

        // 1. Fetch User's Offers
        viewModel.getUserOffers(currentUserId).observe(getViewLifecycleOwner(), requests -> {
            progressBar.setVisibility(View.GONE);

            if (requests == null || requests.isEmpty()) {
                tvEmptyState.setVisibility(View.VISIBLE);
                adapter.setOffers(new ArrayList<>());
                return;
            }

            tvEmptyState.setVisibility(View.GONE);

            // Rebuild list but try to preserve existing help requests if already loaded
            List<RequestWithOffers> newList = new ArrayList<>();

            for (RequestWithUser req : requests) {
                RequestWithOffers item;
                if (requestMap.containsKey(req.request.id)) {
                    item = requestMap.get(req.request.id);
                    // Update request details in case they changed
                    item.request = req.request;
                    item.owner = req.user;
                } else {
                    item = new RequestWithOffers(req.request, req.user);
                    requestMap.put(req.request.id, item);

                    // 2. Fetch Help Requests for this offer (only if new)
                    fetchHelpRequests(item);
                }
                newList.add(item);
            }

            requestWithOffersList = newList;
            adapter.setOffers(requestWithOffersList);
        });
    }

    private void fetchHelpRequests(RequestWithOffers item) {
        viewModel.getHelpRequests(item.request.id).observe(getViewLifecycleOwner(), helpRequests -> {
            item.helpRequests = helpRequests;
            // Notify adapter that this specific item changed
            // Finding index efficiently
            int index = requestWithOffersList.indexOf(item);
            if (index != -1) {
                adapter.notifyItemChanged(index);
            }
        });
    }

    @Override
    public void onAcceptHelpRequest(Offer offer) {
        viewModel.acceptHelpRequest(offer);
        Toast.makeText(getContext(), "Help request accepted!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRejectHelpRequest(Offer offer) {
        viewModel.rejectHelpRequest(offer);
        Toast.makeText(getContext(), "Help request rejected.", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onViewHelperProfile(User helper) {
        UserProfileDialog dialog = UserProfileDialog.newInstance(helper);
        dialog.show(getParentFragmentManager(), "UserProfileDialog");
    }

    @Override
    public void onChatWithHelper(User helper, int requestId) {
        ChatFragment chatFragment = ChatFragment.newInstance(requestId, helper.id);
        requireActivity().getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, chatFragment)
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onDeleteOffer(int requestId) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Offer")
                .setMessage("Are you sure you want to delete this offer? All help requests will also be deleted.")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.deleteOffer(requestId);
                    Toast.makeText(getContext(), "Offer deleted.", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
