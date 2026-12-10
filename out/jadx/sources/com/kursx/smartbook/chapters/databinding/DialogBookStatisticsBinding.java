package com.kursx.smartbook.chapters.databinding;

import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.chapters.R;

/* JADX INFO: loaded from: classes8.dex */
public final class DialogBookStatisticsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f106821a;

    /* JADX INFO: renamed from: b */
    public final RecyclerView f106822b;

    /* JADX INFO: renamed from: c */
    public final Button f106823c;

    private DialogBookStatisticsBinding(MaterialCardView materialCardView, RecyclerView recyclerView, Button button) {
        this.f106821a = materialCardView;
        this.f106822b = recyclerView;
        this.f106823c = button;
    }

    /* JADX INFO: renamed from: a */
    public static DialogBookStatisticsBinding m100863a(View view) {
        int i3 = R.id.f106748D;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
        if (recyclerView != null) {
            i3 = R.id.f106757M;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                return new DialogBookStatisticsBinding((MaterialCardView) view, recyclerView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f106821a;
    }
}
