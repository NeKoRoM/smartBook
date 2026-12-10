package com.kursx.smartbook.news.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.news.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemUpdateLinkBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f111508a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f111509b;

    /* JADX INFO: renamed from: c */
    public final AppCompatImageView f111510c;

    /* JADX INFO: renamed from: d */
    public final TextView f111511d;

    private ItemUpdateLinkBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView) {
        this.f111508a = constraintLayout;
        this.f111509b = appCompatImageView;
        this.f111510c = appCompatImageView2;
        this.f111511d = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemUpdateLinkBinding m104183a(View view) {
        int i3 = R.id.f111320b;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.f111323e;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.m41259a(view, i3);
            if (appCompatImageView2 != null) {
                i3 = R.id.f111324f;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    return new ItemUpdateLinkBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f111508a;
    }
}
