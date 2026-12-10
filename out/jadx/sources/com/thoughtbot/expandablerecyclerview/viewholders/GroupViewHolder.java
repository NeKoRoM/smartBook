package com.thoughtbot.expandablerecyclerview.viewholders;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.thoughtbot.expandablerecyclerview.listeners.OnGroupClickListener;

/* JADX INFO: loaded from: classes13.dex */
public abstract class GroupViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    private OnGroupClickListener f131185l;

    public GroupViewHolder(View view) {
        super(view);
        view.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: f */
    public void m119714f() {
    }

    /* JADX INFO: renamed from: g */
    public void m119715g() {
    }

    /* JADX INFO: renamed from: h */
    public void m119716h(OnGroupClickListener onGroupClickListener) {
        this.f131185l = onGroupClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnGroupClickListener onGroupClickListener = this.f131185l;
        if (onGroupClickListener != null) {
            onGroupClickListener.mo119690b(getAdapterPosition());
        }
    }
}
