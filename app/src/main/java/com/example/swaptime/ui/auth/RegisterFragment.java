package com.example.swaptime.ui.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.swaptime.R;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterFragment extends Fragment {

    private AuthViewModel viewModel;
    private TextInputLayout etName, etEmail, etPassword, tilSkills;
    private com.google.android.material.textfield.TextInputEditText etSkills;
    private java.util.Set<String> selectedSkills = new java.util.HashSet<>();
    private boolean isNavigating = false;

    private static final String[] AVAILABLE_SKILLS = {
            "Programming", "Web Development", "Mobile Development", "UI/UX Design",
            "Graphic Design", "Photography", "Video Editing", "Writing",
            "Marketing", "Teaching", "Music", "Cooking",
            "Language Translation", "Data Analysis", "Project Management", "Consulting"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        etName = view.findViewById(R.id.etName);
        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        tilSkills = view.findViewById(R.id.tilSkills);
        etSkills = view.findViewById(R.id.etSkills);
        Button btnRegister = view.findViewById(R.id.btnRegister);
        TextView tvLogin = view.findViewById(R.id.tvLogin);

        // Skills selection dialog
        etSkills.setOnClickListener(v -> showSkillsDialog());

        btnRegister.setOnClickListener(v -> {
            String name = etName.getEditText().getText().toString();
            String email = etEmail.getEditText().getText().toString();
            String password = etPassword.getEditText().getText().toString();
            String skills = selectedSkills != null && !selectedSkills.isEmpty()
                    ? android.text.TextUtils.join(", ", selectedSkills)
                    : "";

            if (validate(name, email, password)) {
                viewModel.register(name, email, password, skills);
            }
        });

        tvLogin.setOnClickListener(v -> {
            ((AuthActivity) requireActivity()).loadFragment(new LoginFragment());
        });

        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null && !isNavigating) {
                isNavigating = true;
                saveSession(user.id);
                Toast.makeText(getContext(), "Registration successful!", Toast.LENGTH_SHORT).show();
                ((AuthActivity) requireActivity()).navigateToMain();
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSkillsDialog() {
        boolean[] checkedItems = new boolean[AVAILABLE_SKILLS.length];
        for (int i = 0; i < AVAILABLE_SKILLS.length; i++) {
            checkedItems[i] = selectedSkills.contains(AVAILABLE_SKILLS[i]);
        }

        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
        builder.setTitle("Select Your Skills");
        builder.setMultiChoiceItems(AVAILABLE_SKILLS, checkedItems, (dialog, which, isChecked) -> {
            if (isChecked) {
                selectedSkills.add(AVAILABLE_SKILLS[which]);
            } else {
                selectedSkills.remove(AVAILABLE_SKILLS[which]);
            }
        });
        builder.setPositiveButton("Done", (dialog, which) -> {
            String skillsText = selectedSkills != null && !selectedSkills.isEmpty()
                    ? android.text.TextUtils.join(", ", selectedSkills)
                    : "";
            etSkills.setText(skillsText);
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private boolean validate(String name, String email, String password) {
        if (name.isEmpty()) {
            etName.setError("Name required");
            return false;
        }
        if (email.isEmpty()) {
            etEmail.setError("Email required");
            return false;
        }
        if (password.isEmpty()) {
            etPassword.setError("Password required");
            return false;
        }
        return true;
    }

    private void saveSession(int userId) {
        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        prefs.edit().putInt("user_id", userId).apply();
    }
}
