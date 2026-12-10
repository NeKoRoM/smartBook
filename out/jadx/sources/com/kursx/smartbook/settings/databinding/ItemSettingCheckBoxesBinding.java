package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemSettingCheckBoxesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116107a;

    /* JADX INFO: renamed from: b */
    public final TextView f116108b;

    /* JADX INFO: renamed from: c */
    public final TextView f116109c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f116110d;

    /* JADX INFO: renamed from: e */
    public final ImageView f116111e;

    /* JADX INFO: renamed from: f */
    public final LinearLayout f116112f;

    /* JADX INFO: renamed from: g */
    public final SwitchCompat f116113g;

    private ItemSettingCheckBoxesBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, SwitchCompat switchCompat) {
        this.f116107a = constraintLayout;
        this.f116108b = textView;
        this.f116109c = textView2;
        this.f116110d = linearLayout;
        this.f116111e = imageView;
        this.f116112f = linearLayout2;
        this.f116113g = switchCompat;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSettingCheckBoxesBinding m107233a(View view) {
        int i3 = R.id.f115396w;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f115344b0;
            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
            if (textView2 != null) {
                i3 = R.id.f115347c0;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                if (linearLayout != null) {
                    i3 = R.id.f115381o0;
                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView != null) {
                        i3 = R.id.f115387r0;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.m41259a(view, i3);
                        if (linearLayout2 != null) {
                            i3 = R.id.f115357f1;
                            SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                            if (switchCompat != null) {
                                return new ItemSettingCheckBoxesBinding((ConstraintLayout) view, textView, textView2, linearLayout, imageView, linearLayout2, switchCompat);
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
        return this.f116107a;
    }
}
