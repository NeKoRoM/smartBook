package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemMainHeaderBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109988a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f109989b;

    /* JADX INFO: renamed from: c */
    public final TextView f109990c;

    /* JADX INFO: renamed from: d */
    public final TextView f109991d;

    private ItemMainHeaderBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f109988a = constraintLayout;
        this.f109989b = linearLayout;
        this.f109990c = textView;
        this.f109991d = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemMainHeaderBinding m103258a(View view) {
        int i3 = R.id.f109753j;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout != null) {
            i3 = R.id.f109754k;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f109737P;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    return new ItemMainHeaderBinding((ConstraintLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f109988a;
    }
}
