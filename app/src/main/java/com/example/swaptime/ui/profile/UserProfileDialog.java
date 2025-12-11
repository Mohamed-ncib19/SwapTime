package com.example.swaptime.ui.profile;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.swaptime.R;
import com.example.swaptime.data.model.User;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class UserProfileDialog extends BottomSheetDialogFragment {

    private static final String ARG_USER = "arg_user";
    private User user;

    public static UserProfileDialog newInstance(User user) {
        UserProfileDialog fragment = new UserProfileDialog();
        Bundle args = new Bundle();
        // Since User is not Parcelable/Serializable by default in this project context
        // (based on previous files),
        // we might need to pass fields individually or make User Serializable.
        // Assuming for now we can't easily change User to Parcelable without affecting
        // other things.
        // Let's pass ID and fetch, OR just pass fields.
        // Actually, let's just make User Serializable or Parcelable is best practice,
        // but to avoid touching User.java too much, I'll set it via a setter or pass
        // fields.
        // Better approach for this session: Just set the user object directly since
        // it's in-memory fragment.
        fragment.user = user;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_user_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (user == null) {
            dismiss();
            return;
        }

        TextView tvName = view.findViewById(R.id.tvName);
        TextView tvEmail = view.findViewById(R.id.tvEmail);
        TextView tvBio = view.findViewById(R.id.tvBio);
        TextView tvJoinDate = view.findViewById(R.id.tvJoinDate);
        ChipGroup chipGroupSkills = view.findViewById(R.id.chipGroupSkills);

        tvName.setText(user.name);
        tvEmail.setText(user.email);
        tvBio.setText(user.bio != null ? user.bio : "No bio available");

        SimpleDateFormat sdf = new SimpleDateFormat("MMM yyyy", Locale.getDefault());
        tvJoinDate.setText("Member since " + sdf.format(new Date(user.joinDate)));

        if (user.skills != null && !user.skills.isEmpty()) {
            String[] skills = user.skills.split(",");
            for (String skill : skills) {
                if (!skill.trim().isEmpty()) {
                    Chip chip = new Chip(getContext());
                    chip.setText(skill.trim());
                    chipGroupSkills.addView(chip);
                }
            }
        }
    }
}
