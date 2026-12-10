package com.kursx.smartbook.settings.databinding;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes12.dex */
public final class FragmentPronunciationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RecyclerView f116065a;

    /* JADX INFO: renamed from: b */
    public final RecyclerView f116066b;

    private FragmentPronunciationBinding(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.f116065a = recyclerView;
        this.f116066b = recyclerView2;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentPronunciationBinding m107215a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new FragmentPronunciationBinding(recyclerView, recyclerView);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecyclerView getRoot() {
        return this.f116065a;
    }
}
