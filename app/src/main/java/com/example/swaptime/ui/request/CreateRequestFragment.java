package com.example.swaptime.ui.request;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.swaptime.R;
import com.example.swaptime.ui.dashboard.DashboardFragment;
import com.google.android.material.textfield.TextInputLayout;

public class CreateRequestFragment extends Fragment {

    private CreateRequestViewModel viewModel;
    private TextInputLayout etTitle, etCategory, etDescription;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_create_request, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(CreateRequestViewModel.class);

        etTitle = view.findViewById(R.id.etTitle);
        etCategory = view.findViewById(R.id.etCategory);
        etDescription = view.findViewById(R.id.etDescription);
        Button btnSubmit = view.findViewById(R.id.btnSubmit);

        String[] categories = new String[] { "Technology", "Art & Design", "Lifestyle", "Education", "Other" };
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                categories);
        ((android.widget.AutoCompleteTextView) etCategory.getEditText()).setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            String title = etTitle.getEditText().getText().toString();
            String category = etCategory.getEditText().getText().toString();
            String description = etDescription.getEditText().getText().toString();

            if (validate(title, category, description)) {
                SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
                int userId = prefs.getInt("user_id", -1);
                if (userId != -1) {
                    viewModel.createRequest(userId, title, category, description);
                }
            }
        });

        viewModel.getSuccess().observe(getViewLifecycleOwner(), success -> {
            if (success) {
                Toast.makeText(getContext(), "Request created successfully", Toast.LENGTH_SHORT).show();
                // Navigate back to dashboard
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new DashboardFragment())
                        .commit();
            }
        });
    }

    private boolean validate(String title, String category, String description) {
        if (title.isEmpty()) {
            etTitle.setError("Title required");
            return false;
        }
        if (category.isEmpty()) {
            etCategory.setError("Category required");
            return false;
        }
        if (description.isEmpty()) {
            etDescription.setError("Description required");
            return false;
        }
        return true;
    }
}
