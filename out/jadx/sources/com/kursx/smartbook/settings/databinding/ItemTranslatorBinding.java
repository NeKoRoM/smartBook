package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTranslatorBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116129a;

    /* JADX INFO: renamed from: b */
    public final CheckBox f116130b;

    /* JADX INFO: renamed from: c */
    public final AppCompatImageView f116131c;

    /* JADX INFO: renamed from: d */
    public final AppCompatImageView f116132d;

    /* JADX INFO: renamed from: e */
    public final TextView f116133e;

    /* JADX INFO: renamed from: f */
    public final AppCompatImageView f116134f;

    private ItemTranslatorBinding(ConstraintLayout constraintLayout, CheckBox checkBox, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView, AppCompatImageView appCompatImageView3) {
        this.f116129a = constraintLayout;
        this.f116130b = checkBox;
        this.f116131c = appCompatImageView;
        this.f116132d = appCompatImageView2;
        this.f116133e = textView;
        this.f116134f = appCompatImageView3;
    }

    /* JADX INFO: renamed from: a */
    public static ItemTranslatorBinding m107246a(View view) {
        int i3 = R.id.f115392u;
        CheckBox checkBox = (CheckBox) ViewBindings.m41259a(view, i3);
        if (checkBox != null) {
            i3 = R.id.f115334X;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
            if (appCompatImageView != null) {
                i3 = R.id.f115336Y;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.m41259a(view, i3);
                if (appCompatImageView2 != null) {
                    i3 = R.id.f115344b0;
                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView != null) {
                        i3 = R.id.f115368j0;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.m41259a(view, i3);
                        if (appCompatImageView3 != null) {
                            return new ItemTranslatorBinding((ConstraintLayout) view, checkBox, appCompatImageView, appCompatImageView2, textView, appCompatImageView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116129a;
    }
}
