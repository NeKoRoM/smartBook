package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBookmarkBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109966a;

    /* JADX INFO: renamed from: b */
    public final TextView f109967b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f109968c;

    /* JADX INFO: renamed from: d */
    public final TextView f109969d;

    /* JADX INFO: renamed from: e */
    public final TextView f109970e;

    /* JADX INFO: renamed from: f */
    public final ImageView f109971f;

    /* JADX INFO: renamed from: g */
    public final CardView f109972g;

    /* JADX INFO: renamed from: h */
    public final TextView f109973h;

    /* JADX INFO: renamed from: i */
    public final Button f109974i;

    private ItemBookmarkBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, ImageView imageView, CardView cardView, TextView textView4, Button button) {
        this.f109966a = constraintLayout;
        this.f109967b = textView;
        this.f109968c = constraintLayout2;
        this.f109969d = textView2;
        this.f109970e = textView3;
        this.f109971f = imageView;
        this.f109972g = cardView;
        this.f109973h = textView4;
        this.f109974i = button;
    }

    /* JADX INFO: renamed from: a */
    public static ItemBookmarkBinding m103253a(View view) {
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
                            i3 = R.id.f109722A;
                            TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView4 != null) {
                                i3 = R.id.f109723B;
                                Button button = (Button) ViewBindings.m41259a(view, i3);
                                if (button != null) {
                                    return new ItemBookmarkBinding(constraintLayout, textView, constraintLayout, textView2, textView3, imageView, cardView, textView4, button);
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
        return this.f109966a;
    }
}
