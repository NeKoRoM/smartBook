package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes13.dex */
public final class ItemUpdateBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f110010a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f110011b;

    /* JADX INFO: renamed from: c */
    public final AppCompatImageView f110012c;

    /* JADX INFO: renamed from: d */
    public final TextView f110013d;

    private ItemUpdateBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView) {
        this.f110010a = constraintLayout;
        this.f110011b = appCompatImageView;
        this.f110012c = appCompatImageView2;
        this.f110013d = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemUpdateBinding m103268a(View view) {
        int i3 = R.id.f109755l;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.f109768y;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.m41259a(view, i3);
            if (appCompatImageView2 != null) {
                i3 = R.id.f109736O;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    return new ItemUpdateBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f110010a;
    }
}
