package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ItemSettingsTitleBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116119a;

    /* JADX INFO: renamed from: b */
    public final TextView f116120b;

    private ItemSettingsTitleBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.f116119a = constraintLayout;
        this.f116120b = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSettingsTitleBinding m107237a(View view) {
        int i3 = R.id.f115363h1;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            return new ItemSettingsTitleBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116119a;
    }
}
