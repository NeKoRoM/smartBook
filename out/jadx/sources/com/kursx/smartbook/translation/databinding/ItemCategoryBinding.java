package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCategoryBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final FrameLayout f120227a;

    /* JADX INFO: renamed from: b */
    public final TextView f120228b;

    private ItemCategoryBinding(FrameLayout frameLayout, TextView textView) {
        this.f120227a = frameLayout;
        this.f120228b = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemCategoryBinding m110234a(View view) {
        int i3 = R.id.f119807i0;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            return new ItemCategoryBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f120227a;
    }
}
