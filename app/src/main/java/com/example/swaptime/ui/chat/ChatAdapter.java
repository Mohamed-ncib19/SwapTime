package com.example.swaptime.ui.chat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swaptime.R;
import com.example.swaptime.data.model.Message;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_SENT = 1;
    private static final int VIEW_TYPE_RECEIVED = 2;

    private List<Message> messages = new ArrayList<>();
    private int currentUserId;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());

    public ChatAdapter(int currentUserId) {
        this.currentUserId = currentUserId;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        Message message = messages.get(position);
        if (message.senderId == currentUserId) {
            return VIEW_TYPE_SENT;
        } else {
            return VIEW_TYPE_RECEIVED;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_SENT) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message_sent, parent, false);
            return new SentMessageViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message_received, parent, false);
            return new ReceivedMessageViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Message message = messages.get(position);
        if (holder instanceof SentMessageViewHolder) {
            ((SentMessageViewHolder) holder).bind(message);
        } else {
            ((ReceivedMessageViewHolder) holder).bind(message);
        }
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    class SentMessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessage, tvTimestamp;
        ImageView ivAttachment;

        SentMessageViewHolder(View itemView) {
            super(itemView);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            ivAttachment = itemView.findViewById(R.id.ivAttachment);
        }

        void bind(Message message) {
            tvMessage.setText(message.message);
            tvTimestamp.setText(dateFormat.format(new Date(message.timestamp)));

            if (message.attachmentUri != null && !message.attachmentUri.isEmpty()) {
                ivAttachment.setVisibility(View.VISIBLE);
                // In a real app, use Glide/Picasso to load image
                // For now, simple placeholder or URI setting if local
                ivAttachment.setImageURI(android.net.Uri.parse(message.attachmentUri));
            } else {
                ivAttachment.setVisibility(View.GONE);
            }
        }
    }

    class ReceivedMessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessage, tvTimestamp;
        ImageView ivAttachment;

        ReceivedMessageViewHolder(View itemView) {
            super(itemView);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            ivAttachment = itemView.findViewById(R.id.ivAttachment);
        }

        void bind(Message message) {
            tvMessage.setText(message.message);
            tvTimestamp.setText(dateFormat.format(new Date(message.timestamp)));

            if (message.attachmentUri != null && !message.attachmentUri.isEmpty()) {
                ivAttachment.setVisibility(View.VISIBLE);
                ivAttachment.setImageURI(android.net.Uri.parse(message.attachmentUri));
            } else {
                ivAttachment.setVisibility(View.GONE);
            }
        }
    }
}
