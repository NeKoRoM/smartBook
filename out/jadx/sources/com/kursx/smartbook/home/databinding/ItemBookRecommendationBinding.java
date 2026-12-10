package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes.dex */
public final class ItemBookRecommendationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109956a;

    /* JADX INFO: renamed from: b */
    public final TextView f109957b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f109958c;

    /* JADX INFO: renamed from: d */
    public final TextView f109959d;

    /* JADX INFO: renamed from: e */
    public final TextView f109960e;

    /* JADX INFO: renamed from: f */
    public final ImageView f109961f;

    /* JADX INFO: renamed from: g */
    public final CardView f109962g;

    /* JADX INFO: renamed from: h */
    public final ImageButton f109963h;

    /* JADX INFO: renamed from: i */
    public final TextView f109964i;

    /* JADX INFO: renamed from: j */
    public final TextView f109965j;

    private ItemBookRecommendationBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, ImageView imageView, CardView cardView, ImageButton imageButton, TextView textView4, TextView textView5) {
        this.f109956a = constraintLayout;
        this.f109957b = textView;
        this.f109958c = constraintLayout2;
        this.f109959d = textView2;
        this.f109960e = textView3;
        this.f109961f = imageView;
        this.f109962g = cardView;
        this.f109963h = imageButton;
        this.f109964i = textView4;
        this.f109965j = textView5;
    }

    /* JADX INFO: renamed from: a */
    public static ItemBookRecommendationBinding m103251a(View view) {
        int i3 = R.id.f109748e;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i3 = R.id.f109749f;
            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
            if (textView2 != null) {
                i3 = R.id.f109750g;
                TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView3 != null) {
                    i3 = R.id.f109751h;
                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView != null) {
                        i3 = R.id.f109752i;
                        CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
                        if (cardView != null) {
                            i3 = R.id.f109756m;
                            ImageButton imageButton = (ImageButton) ViewBindings.m41259a(view, i3);
                            if (imageButton != null) {
                                i3 = R.id.f109765v;
                                TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView4 != null) {
                                    i3 = R.id.f109730I;
                                    TextView textView5 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView5 != null) {
                                        return new ItemBookRecommendationBinding(constraintLayout, textView, constraintLayout, textView2, textView3, imageView, cardView, imageButton, textView4, textView5);
                                    }
                                }
                            }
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
        return this.f109956a;
    }
}
