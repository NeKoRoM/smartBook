package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemRaffleBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109998a;

    /* JADX INFO: renamed from: b */
    public final Button f109999b;

    /* JADX INFO: renamed from: c */
    public final AppCompatImageView f110000c;

    /* JADX INFO: renamed from: d */
    public final TextView f110001d;

    /* JADX INFO: renamed from: e */
    public final TextView f110002e;

    /* JADX INFO: renamed from: f */
    public final TextView f110003f;

    /* JADX INFO: renamed from: g */
    public final ProgressBar f110004g;

    /* JADX INFO: renamed from: h */
    public final TextView f110005h;

    /* JADX INFO: renamed from: i */
    public final Group f110006i;

    private ItemRaffleBinding(ConstraintLayout constraintLayout, Button button, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, TextView textView3, ProgressBar progressBar, TextView textView4, Group group) {
        this.f109998a = constraintLayout;
        this.f109999b = button;
        this.f110000c = appCompatImageView;
        this.f110001d = textView;
        this.f110002e = textView2;
        this.f110003f = textView3;
        this.f110004g = progressBar;
        this.f110005h = textView4;
        this.f110006i = group;
    }

    /* JADX INFO: renamed from: a */
    public static ItemRaffleBinding m103264a(View view) {
        int i3 = R.id.f109753j;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f109755l;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
            if (appCompatImageView != null) {
                i3 = R.id.f109757n;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    i3 = R.id.f109759p;
                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.f109767x;
                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView3 != null) {
                            i3 = R.id.f109722A;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                            if (progressBar != null) {
                                i3 = R.id.f109737P;
                                TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView4 != null) {
                                    i3 = R.id.f109741T;
                                    Group group = (Group) ViewBindings.m41259a(view, i3);
                                    if (group != null) {
                                        return new ItemRaffleBinding((ConstraintLayout) view, button, appCompatImageView, textView, textView2, textView3, progressBar, textView4, group);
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
        return this.f109998a;
    }
}
