package com.kursx.smartbook.auth.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.auth.R;

/* JADX INFO: loaded from: classes10.dex */
public final class FragmentLoginBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f105839a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f105840b;

    /* JADX INFO: renamed from: c */
    public final TextView f105841c;

    /* JADX INFO: renamed from: d */
    public final ImageView f105842d;

    /* JADX INFO: renamed from: e */
    public final IncludeLoginInputBinding f105843e;

    /* JADX INFO: renamed from: f */
    public final Button f105844f;

    /* JADX INFO: renamed from: g */
    public final RelativeLayout f105845g;

    /* JADX INFO: renamed from: h */
    public final View f105846h;

    /* JADX INFO: renamed from: i */
    public final View f105847i;

    /* JADX INFO: renamed from: j */
    public final ConstraintLayout f105848j;

    /* JADX INFO: renamed from: k */
    public final View f105849k;

    /* JADX INFO: renamed from: l */
    public final TextView f105850l;

    /* JADX INFO: renamed from: m */
    public final TextView f105851m;

    /* JADX INFO: renamed from: n */
    public final TextView f105852n;

    private FragmentLoginBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, ImageView imageView, IncludeLoginInputBinding includeLoginInputBinding, Button button, RelativeLayout relativeLayout, View view, View view2, ConstraintLayout constraintLayout2, View view3, TextView textView2, TextView textView3, TextView textView4) {
        this.f105839a = constraintLayout;
        this.f105840b = linearLayout;
        this.f105841c = textView;
        this.f105842d = imageView;
        this.f105843e = includeLoginInputBinding;
        this.f105844f = button;
        this.f105845g = relativeLayout;
        this.f105846h = view;
        this.f105847i = view2;
        this.f105848j = constraintLayout2;
        this.f105849k = view3;
        this.f105850l = textView2;
        this.f105851m = textView3;
        this.f105852n = textView4;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentLoginBinding m100158a(View view) {
        View viewM41259a;
        View viewM41259a2;
        View viewM41259a3;
        View viewM41259a4;
        int i3 = R.id.f105783a;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout != null) {
            i3 = R.id.f105787e;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f105788f;
                ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f105789g))) != null) {
                    IncludeLoginInputBinding includeLoginInputBindingM100163a = IncludeLoginInputBinding.m100163a(viewM41259a);
                    i3 = R.id.f105790h;
                    Button button = (Button) ViewBindings.m41259a(view, i3);
                    if (button != null) {
                        i3 = R.id.f105791i;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.m41259a(view, i3);
                        if (relativeLayout != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f105792j))) != null && (viewM41259a3 = ViewBindings.m41259a(view, (i3 = R.id.f105793k))) != null) {
                            i3 = R.id.f105794l;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                            if (constraintLayout != null && (viewM41259a4 = ViewBindings.m41259a(view, (i3 = R.id.f105795m))) != null) {
                                i3 = R.id.f105796n;
                                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView2 != null) {
                                    i3 = R.id.f105801s;
                                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView3 != null) {
                                        i3 = R.id.f105782B;
                                        TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                        if (textView4 != null) {
                                            return new FragmentLoginBinding((ConstraintLayout) view, linearLayout, textView, imageView, includeLoginInputBindingM100163a, button, relativeLayout, viewM41259a2, viewM41259a3, constraintLayout, viewM41259a4, textView2, textView3, textView4);
                                        }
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
        return this.f105839a;
    }
}
