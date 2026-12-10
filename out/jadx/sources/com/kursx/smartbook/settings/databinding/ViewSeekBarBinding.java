package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewSeekBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RelativeLayout f116144a;

    /* JADX INFO: renamed from: b */
    public final SeekBar f116145b;

    /* JADX INFO: renamed from: c */
    public final TextView f116146c;

    private ViewSeekBarBinding(RelativeLayout relativeLayout, SeekBar seekBar, TextView textView) {
        this.f116144a = relativeLayout;
        this.f116145b = seekBar;
        this.f116146c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ViewSeekBarBinding m107252a(View view) {
        int i3 = R.id.f115321Q0;
        SeekBar seekBar = (SeekBar) ViewBindings.m41259a(view, i3);
        if (seekBar != null) {
            i3 = R.id.f115323R0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ViewSeekBarBinding((RelativeLayout) view, seekBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f116144a;
    }
}
