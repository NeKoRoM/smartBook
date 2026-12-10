package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemStoreSubtitleBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final FrameLayout f119367a;

    /* JADX INFO: renamed from: b */
    public final TextView f119368b;

    private ItemStoreSubtitleBinding(FrameLayout frameLayout, TextView textView) {
        this.f119367a = frameLayout;
        this.f119368b = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemStoreSubtitleBinding m109556a(View view) {
        int i3 = R.id.f119065z;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            return new ItemStoreSubtitleBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f119367a;
    }
}
