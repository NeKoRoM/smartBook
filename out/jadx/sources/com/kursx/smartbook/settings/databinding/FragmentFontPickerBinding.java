package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes13.dex */
public final class FragmentFontPickerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f116046a;

    /* JADX INFO: renamed from: b */
    public final Button f116047b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView f116048c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f116049d;

    private FragmentFontPickerBinding(LinearLayout linearLayout, Button button, RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.f116046a = linearLayout;
        this.f116047b = button;
        this.f116048c = recyclerView;
        this.f116049d = linearLayout2;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentFontPickerBinding m107206a(View view) {
        int i3 = R.id.f115388s;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f115332W;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
            if (recyclerView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new FragmentFontPickerBinding(linearLayout, button, recyclerView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f116046a;
    }
}
