package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityInterfaceSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RelativeLayout f116013a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f116014b;

    /* JADX INFO: renamed from: c */
    public final View f116015c;

    /* JADX INFO: renamed from: d */
    public final TextView f116016d;

    /* JADX INFO: renamed from: e */
    public final RecyclerView f116017e;

    /* JADX INFO: renamed from: f */
    public final View f116018f;

    private ActivityInterfaceSettingsBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, View view, TextView textView, RecyclerView recyclerView, View view2) {
        this.f116013a = relativeLayout;
        this.f116014b = linearLayout;
        this.f116015c = view;
        this.f116016d = textView;
        this.f116017e = recyclerView;
        this.f116018f = view2;
    }

    /* JADX INFO: renamed from: a */
    public static ActivityInterfaceSettingsBinding m107190a(View view) {
        View viewM41259a;
        View viewM41259a2;
        int i3 = R.id.f115355f;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f115382p))) != null) {
            i3 = R.id.f115328U;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f115393u0;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f115372k1))) != null) {
                    return new ActivityInterfaceSettingsBinding((RelativeLayout) view, linearLayout, viewM41259a, textView, recyclerView, viewM41259a2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f116013a;
    }
}
