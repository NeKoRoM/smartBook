package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemStarsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f110007a;

    /* JADX INFO: renamed from: b */
    public final RatingBar f110008b;

    /* JADX INFO: renamed from: c */
    public final TextView f110009c;

    private ItemStarsBinding(LinearLayout linearLayout, RatingBar ratingBar, TextView textView) {
        this.f110007a = linearLayout;
        this.f110008b = ratingBar;
        this.f110009c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemStarsBinding m103266a(View view) {
        int i3 = R.id.f109769z;
        RatingBar ratingBar = (RatingBar) ViewBindings.m41259a(view, i3);
        if (ratingBar != null) {
            i3 = R.id.f109737P;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemStarsBinding((LinearLayout) view, ratingBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f110007a;
    }
}
