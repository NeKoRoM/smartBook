package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes14.dex */
public final class FragmentOnboardingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109943a;

    /* JADX INFO: renamed from: b */
    public final TextView f109944b;

    /* JADX INFO: renamed from: c */
    public final View f109945c;

    /* JADX INFO: renamed from: d */
    public final Button f109946d;

    /* JADX INFO: renamed from: e */
    public final RecyclerView f109947e;

    /* JADX INFO: renamed from: f */
    public final TextView f109948f;

    /* JADX INFO: renamed from: g */
    public final DropDown f109949g;

    /* JADX INFO: renamed from: h */
    public final TextView f109950h;

    private FragmentOnboardingBinding(ConstraintLayout constraintLayout, TextView textView, View view, Button button, RecyclerView recyclerView, TextView textView2, DropDown dropDown, TextView textView3) {
        this.f109943a = constraintLayout;
        this.f109944b = textView;
        this.f109945c = view;
        this.f109946d = button;
        this.f109947e = recyclerView;
        this.f109948f = textView2;
        this.f109949g = dropDown;
        this.f109950h = textView3;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentOnboardingBinding m103247a(View view) {
        View viewM41259a;
        int i3 = R.id.f109746c;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f109766w))) != null) {
            i3 = R.id.f109724C;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                i3 = R.id.f109726E;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null) {
                    i3 = R.id.f109731J;
                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.f109739R;
                        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                        if (dropDown != null) {
                            i3 = R.id.f109742U;
                            TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView3 != null) {
                                return new FragmentOnboardingBinding((ConstraintLayout) view, textView, viewM41259a, button, recyclerView, textView2, dropDown, textView3);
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
        return this.f109943a;
    }
}
