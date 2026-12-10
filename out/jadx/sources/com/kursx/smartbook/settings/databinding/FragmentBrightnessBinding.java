package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes10.dex */
public final class FragmentBrightnessBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116024a;

    /* JADX INFO: renamed from: b */
    public final SeekBar f116025b;

    /* JADX INFO: renamed from: c */
    public final TextView f116026c;

    /* JADX INFO: renamed from: d */
    public final TextView f116027d;

    /* JADX INFO: renamed from: e */
    public final TextView f116028e;

    /* JADX INFO: renamed from: f */
    public final TextView f116029f;

    private FragmentBrightnessBinding(ConstraintLayout constraintLayout, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f116024a = constraintLayout;
        this.f116025b = seekBar;
        this.f116026c = textView;
        this.f116027d = textView2;
        this.f116028e = textView3;
        this.f116029f = textView4;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentBrightnessBinding m107195a(View view) {
        int i3 = R.id.f115386r;
        SeekBar seekBar = (SeekBar) ViewBindings.m41259a(view, i3);
        if (seekBar != null) {
            i3 = R.id.f115338Z;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f115371k0;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f115397w0;
                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView3 != null) {
                        i3 = R.id.f115363h1;
                        TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView4 != null) {
                            return new FragmentBrightnessBinding((ConstraintLayout) view, seekBar, textView, textView2, textView3, textView4);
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
        return this.f116024a;
    }
}
