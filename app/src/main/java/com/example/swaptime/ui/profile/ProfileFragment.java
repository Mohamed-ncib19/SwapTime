package com.example.swaptime.ui.profile;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.swaptime.R;
import com.example.swaptime.ui.auth.AuthActivity;

public class ProfileFragment extends Fragment {

    private ProfileViewModel viewModel;
    private TextView tvName, tvEmail, tvBio;
    private com.google.android.material.chip.ChipGroup chipGroupSkills;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);

        tvName = view.findViewById(R.id.tvName);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvBio = view.findViewById(R.id.tvBio);
        chipGroupSkills = view.findViewById(R.id.chipGroupSkills);
        Button btnLogout = view.findViewById(R.id.btnLogout);
        Button btnSettings = view.findViewById(R.id.btnSettings);

        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        ViewPager2 viewPager = view.findViewById(R.id.viewPager);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        // Setup ViewPager
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                switch (position) {
                    case 0:
                        return RequestListFragment.newInstance(RequestListFragment.TYPE_MY_OFFERS);
                    case 1:
                        return RequestListFragment.newInstance(RequestListFragment.TYPE_SAVED);
                    case 2:
                        return RequestListFragment.newInstance(RequestListFragment.TYPE_SENT);
                    case 3:
                        return new ManageOffersFragment();
                    default:
                        return new Fragment();
                }
            }

            @Override
            public int getItemCount() {
                return 4;
            }
        });

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("My Offers");
                    break;
                case 1:
                    tab.setText("Saved");
                    break;
                case 2:
                    tab.setText("Sent");
                    break;
                case 3:
                    tab.setText("Manage");
                    break;
            }
        }).attach();

        if (userId != -1) {
            viewModel.getUser(userId).observe(getViewLifecycleOwner(), user -> {
                if (user != null) {
                    tvName.setText(user.name);
                    tvEmail.setText(user.email);
                    tvBio.setText(user.bio);
                    displaySkills(user.skills);
                }
            });
        }

        btnSettings.setOnClickListener(v -> {
            SettingsFragment settingsFragment = new SettingsFragment();
            settingsFragment.setEnterTransition(new com.google.android.material.transition.MaterialSharedAxis(
                    com.google.android.material.transition.MaterialSharedAxis.X, true));
            settingsFragment.setReturnTransition(new com.google.android.material.transition.MaterialSharedAxis(
                    com.google.android.material.transition.MaterialSharedAxis.X, false));

            setExitTransition(new com.google.android.material.transition.MaterialSharedAxis(
                    com.google.android.material.transition.MaterialSharedAxis.X, true));
            setReenterTransition(new com.google.android.material.transition.MaterialSharedAxis(
                    com.google.android.material.transition.MaterialSharedAxis.X, false));

            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, settingsFragment)
                    .addToBackStack(null)
                    .commit();
        });

        btnLogout.setOnClickListener(v -> {
            prefs.edit().clear().apply();
            Intent intent = new Intent(requireContext(), AuthActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            requireActivity().finish();
        });
    }

    private void displaySkills(String skills) {
        chipGroupSkills.removeAllViews();
        if (skills != null && !skills.trim().isEmpty()) {
            String[] skillArray = skills.split(",");
            for (String skill : skillArray) {
                skill = skill.trim();
                if (!skill.isEmpty()) {
                    com.google.android.material.chip.Chip chip = new com.google.android.material.chip.Chip(
                            getContext());
                    chip.setText(skill);
                    chip.setChipBackgroundColorResource(android.R.color.darker_gray);
                    chip.setTextColor(getResources().getColor(android.R.color.white, null));
                    chip.setClickable(false);
                    chip.setCheckable(false);
                    chipGroupSkills.addView(chip);
                }
            }
        }
    }
}
