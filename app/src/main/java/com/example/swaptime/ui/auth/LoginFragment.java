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

public class LoginFragment extends Fragment {

    private AuthViewModel viewModel;
    private TextInputLayout etEmail, etPassword;
    private boolean isNavigating = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        Button btnLogin = view.findViewById(R.id.btnLogin);
        TextView tvRegister = view.findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getEditText().getText().toString();
            String password = etPassword.getEditText().getText().toString();
            if (validate(email, password)) {
                viewModel.login(email, password);
            }
        });

        tvRegister.setOnClickListener(v -> {
            ((AuthActivity) requireActivity()).loadFragment(new RegisterFragment());
        });

        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null && !isNavigating) {
                isNavigating = true;
                saveSession(user.id);
                Toast.makeText(getContext(), "Login successful!", Toast.LENGTH_SHORT).show();
                ((AuthActivity) requireActivity()).navigateToMain();
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validate(String email, String password) {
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
