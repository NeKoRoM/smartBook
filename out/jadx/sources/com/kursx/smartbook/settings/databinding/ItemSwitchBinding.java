package com.kursx.smartbook.settings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes.dex */
public final class ItemSwitchBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RelativeLayout f116122a;

    /* JADX INFO: renamed from: b */
    public final TextView f116123b;

    /* JADX INFO: renamed from: c */
    public final TextView f116124c;

    /* JADX INFO: renamed from: d */
    public final SwitchCompat f116125d;

    private ItemSwitchBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, SwitchCompat switchCompat) {
        this.f116122a = relativeLayout;
        this.f116123b = textView;
        this.f116124c = textView2;
        this.f116125d = switchCompat;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSwitchBinding m107240a(View view) {
        int i3 = R.id.f115396w;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f115344b0;
            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
            if (textView2 != null) {
                i3 = R.id.f115357f1;
                SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                if (switchCompat != null) {
                    return new ItemSwitchBinding((RelativeLayout) view, textView, textView2, switchCompat);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    /* JADX INFO: renamed from: c */
    public static ItemSwitchBinding m107241c(LayoutInflater layoutInflater) {
        return m107242d(layoutInflater, null, false);
    }

    /* JADX INFO: renamed from: d */
    public static ItemSwitchBinding m107242d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.f115407D, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return m107240a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f116122a;
    }
}
