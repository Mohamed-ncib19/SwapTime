package com.example.swaptime.ui.profile;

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
import com.example.swaptime.data.model.User;
import com.google.android.material.textfield.TextInputEditText;

public class SettingsFragment extends Fragment {

    private ProfileViewModel viewModel;
    private TextInputEditText etName, etEmail, etBio, etSkills;
    private User currentUser;
    private java.util.Set<String> selectedSkills = new java.util.HashSet<>();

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
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);

        etName = view.findViewById(R.id.etName);
        etEmail = view.findViewById(R.id.etEmail);
        etBio = view.findViewById(R.id.etBio);
        etSkills = view.findViewById(R.id.etSkills);
        com.google.android.material.switchmaterial.SwitchMaterial switchPrivacy = view.findViewById(R.id.switchPrivacy);
        Button btnSave = view.findViewById(R.id.btnSave);

        // Skills selection dialog
        etSkills.setOnClickListener(v -> showSkillsDialog());

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);
        boolean isPrivate = prefs.getBoolean("is_private_" + userId, false);
        switchPrivacy.setChecked(isPrivate);

        if (userId != -1) {
            viewModel.getUser(userId).observe(getViewLifecycleOwner(), user -> {
                if (user != null) {
                    currentUser = user;
                    if (etName.getText().toString().isEmpty())
                        etName.setText(user.name);
                    if (etEmail.getText().toString().isEmpty())
                        etEmail.setText(user.email);
                    if (etBio.getText().toString().isEmpty())
                        etBio.setText(user.bio);
                    if (etSkills.getText().toString().isEmpty() && user.skills != null && !user.skills.isEmpty()) {
                        etSkills.setText(user.skills);
                        // Parse existing skills
                        String[] skills = user.skills.split(",");
                        for (String skill : skills) {
                            selectedSkills.add(skill.trim());
                        }
                    }
                }
            });
        }

        btnSave.setOnClickListener(v -> {
            if (currentUser != null) {
                currentUser.name = etName.getText().toString();
                currentUser.email = etEmail.getText().toString();
                currentUser.bio = etBio.getText().toString();
                currentUser.skills = selectedSkills != null && !selectedSkills.isEmpty()
                        ? android.text.TextUtils.join(", ", selectedSkills)
                        : "";

                viewModel.updateUser(currentUser);

                prefs.edit().putBoolean("is_private_" + userId, switchPrivacy.isChecked()).apply();

                Toast.makeText(getContext(), "Profile updated successfully", Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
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
}
