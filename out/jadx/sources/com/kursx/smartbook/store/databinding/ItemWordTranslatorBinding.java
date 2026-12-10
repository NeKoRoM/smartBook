package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemWordTranslatorBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f119386a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f119387b;

    /* JADX INFO: renamed from: c */
    public final AppCompatImageView f119388c;

    /* JADX INFO: renamed from: d */
    public final ImageView f119389d;

    /* JADX INFO: renamed from: e */
    public final TextView f119390e;

    private ItemWordTranslatorBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageView imageView, TextView textView) {
        this.f119386a = constraintLayout;
        this.f119387b = appCompatImageView;
        this.f119388c = appCompatImageView2;
        this.f119389d = imageView;
        this.f119390e = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemWordTranslatorBinding m109562a(View view) {
        int i3 = R.id.f119053n;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.f119061v;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.m41259a(view, i3);
            if (appCompatImageView2 != null) {
                i3 = R.id.f119063x;
                ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView != null) {
                    i3 = R.id.f119065z;
                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView != null) {
                        return new ItemWordTranslatorBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f119386a;
    }
}
