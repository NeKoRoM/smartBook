package com.kursx.smartbook.chapters.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.chapters.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemBookStatisticsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f106840a;

    /* JADX INFO: renamed from: b */
    public final ImageView f106841b;

    /* JADX INFO: renamed from: c */
    public final TextView f106842c;

    /* JADX INFO: renamed from: d */
    public final TextView f106843d;

    private ItemBookStatisticsBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f106840a = constraintLayout;
        this.f106841b = imageView;
        this.f106842c = textView;
        this.f106843d = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemBookStatisticsBinding m100868a(View view) {
        int i3 = R.id.f106779v;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f106752H;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f106754J;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    return new ItemBookStatisticsBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f106840a;
    }
}
