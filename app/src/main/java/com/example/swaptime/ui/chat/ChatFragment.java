package com.example.swaptime.ui.chat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swaptime.R;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class ChatFragment extends Fragment {

    private ChatViewModel viewModel;
    private ChatAdapter adapter;
    private EditText etMessageInput;
    private int requestId;
    private int otherUserId; // The person we are chatting with
    private int currentUserId;
    private String selectedAttachmentUri = null;

    private ActivityResultLauncher<Intent> filePickerLauncher;

    public static ChatFragment newInstance(int requestId, int otherUserId) {
        ChatFragment fragment = new ChatFragment();
        Bundle args = new Bundle();
        args.putInt("request_id", requestId);
        args.putInt("other_user_id", otherUserId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            requestId = getArguments().getInt("request_id");
            otherUserId = getArguments().getInt("other_user_id");
        }

        // Setup File Picker
        filePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();
                        if (uri != null) {
                            selectedAttachmentUri = uri.toString();
                            etMessageInput.setHint("Image attached. Type message...");
                        }
                    }
                });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_chat, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ChatViewModel.class);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("user_id", -1);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewMessages);
        etMessageInput = view.findViewById(R.id.etMessageInput);
        MaterialButton btnSend = view.findViewById(R.id.btnSend);
        MaterialButton btnAttach = view.findViewById(R.id.btnAttach);
        Button btnCompleteTask = view.findViewById(R.id.btnCompleteTask);
        View toolbar = view.findViewById(R.id.toolbar);

        // Setup Toolbar back button
        if (toolbar instanceof com.google.android.material.appbar.MaterialToolbar) {
            ((com.google.android.material.appbar.MaterialToolbar) toolbar)
                    .setNavigationOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        }

        adapter = new ChatAdapter(currentUserId);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setStackFromEnd(true); // Scroll to bottom
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        // Observe Messages
        viewModel.getMessages(requestId).observe(getViewLifecycleOwner(), messages -> {
            adapter.setMessages(messages);
            if (messages != null && !messages.isEmpty()) {
                recyclerView.smoothScrollToPosition(messages.size() - 1);
            }
        });

        // Send Message
        btnSend.setOnClickListener(v -> {
            String content = etMessageInput.getText().toString().trim();
            if (!content.isEmpty() || selectedAttachmentUri != null) {
                // Determine attachment type (simplistic)
                String type = selectedAttachmentUri != null ? "IMAGE" : null;

                viewModel.sendMessage(requestId, currentUserId, otherUserId, content, selectedAttachmentUri, type);

                etMessageInput.setText("");
                selectedAttachmentUri = null;
                etMessageInput.setHint("Type a message...");
            }
        });

        // Attach File (Image)
        btnAttach.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            filePickerLauncher.launch(intent);
        });

        // Complete Task
        btnCompleteTask.setOnClickListener(v -> {
            viewModel.completeTask(requestId, currentUserId);
            android.widget.Toast.makeText(getContext(), "Task marked as COMPLETED!", android.widget.Toast.LENGTH_SHORT)
                    .show();
            requireActivity().getSupportFragmentManager().popBackStack();
        });
    }
}
