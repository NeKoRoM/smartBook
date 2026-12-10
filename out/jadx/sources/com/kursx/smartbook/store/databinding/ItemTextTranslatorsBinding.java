package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemTextTranslatorsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f119380a;

    /* JADX INFO: renamed from: b */
    public final ImageView f119381b;

    /* JADX INFO: renamed from: c */
    public final ImageView f119382c;

    /* JADX INFO: renamed from: d */
    public final AppCompatImageView f119383d;

    /* JADX INFO: renamed from: e */
    public final TextView f119384e;

    /* JADX INFO: renamed from: f */
    public final LinearLayout f119385f;

    private ItemTextTranslatorsBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, TextView textView, LinearLayout linearLayout) {
        this.f119380a = constraintLayout;
        this.f119381b = imageView;
        this.f119382c = imageView2;
        this.f119383d = appCompatImageView;
        this.f119384e = textView;
        this.f119385f = linearLayout;
    }

    /* JADX INFO: renamed from: a */
    public static ItemTextTranslatorsBinding m109560a(View view) {
        int i3 = R.id.f119053n;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f119057r;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView2 != null) {
                i3 = R.id.f119061v;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
                if (appCompatImageView != null) {
                    i3 = R.id.f119065z;
                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView != null) {
                        i3 = R.id.f119038C;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                        if (linearLayout != null) {
                            return new ItemTextTranslatorsBinding((ConstraintLayout) view, imageView, imageView2, appCompatImageView, textView, linearLayout);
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
        return this.f119380a;
    }
}
