package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemProductBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f119360a;

    /* JADX INFO: renamed from: b */
    public final TextView f119361b;

    /* JADX INFO: renamed from: c */
    public final ImageView f119362c;

    /* JADX INFO: renamed from: d */
    public final ImageView f119363d;

    /* JADX INFO: renamed from: e */
    public final AppCompatImageView f119364e;

    /* JADX INFO: renamed from: f */
    public final TextView f119365f;

    private ItemProductBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, TextView textView2) {
        this.f119360a = constraintLayout;
        this.f119361b = textView;
        this.f119362c = imageView;
        this.f119363d = imageView2;
        this.f119364e = appCompatImageView;
        this.f119365f = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemProductBinding m109553a(View view) {
        int i3 = R.id.f119049j;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f119053n;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = R.id.f119057r;
                ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.f119061v;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
                    if (appCompatImageView != null) {
                        i3 = R.id.f119065z;
                        TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView2 != null) {
                            return new ItemProductBinding((ConstraintLayout) view, textView, imageView, imageView2, appCompatImageView, textView2);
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
        return this.f119360a;
    }
}
