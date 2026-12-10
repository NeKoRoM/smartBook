package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes12.dex */
public final class ItemSettingRadioBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116114a;

    /* JADX INFO: renamed from: b */
    public final TextView f116115b;

    /* JADX INFO: renamed from: c */
    public final TextView f116116c;

    /* JADX INFO: renamed from: d */
    public final RadioGroup f116117d;

    /* JADX INFO: renamed from: e */
    public final SwitchCompat f116118e;

    private ItemSettingRadioBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, RadioGroup radioGroup, SwitchCompat switchCompat) {
        this.f116114a = constraintLayout;
        this.f116115b = textView;
        this.f116116c = textView2;
        this.f116117d = radioGroup;
        this.f116118e = switchCompat;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSettingRadioBinding m107235a(View view) {
        int i3 = R.id.f115396w;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f115344b0;
            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
            if (textView2 != null) {
                i3 = R.id.f115387r0;
                RadioGroup radioGroup = (RadioGroup) ViewBindings.m41259a(view, i3);
                if (radioGroup != null) {
                    i3 = R.id.f115357f1;
                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                    if (switchCompat != null) {
                        return new ItemSettingRadioBinding((ConstraintLayout) view, textView, textView2, radioGroup, switchCompat);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116114a;
    }
}
