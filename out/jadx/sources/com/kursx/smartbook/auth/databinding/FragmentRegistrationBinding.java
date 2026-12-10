package com.kursx.smartbook.auth.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.auth.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentRegistrationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f105853a;

    /* JADX INFO: renamed from: b */
    public final CheckBox f105854b;

    /* JADX INFO: renamed from: c */
    public final IncludeLoginInputBinding f105855c;

    /* JADX INFO: renamed from: d */
    public final TextView f105856d;

    /* JADX INFO: renamed from: e */
    public final Button f105857e;

    /* JADX INFO: renamed from: f */
    public final TextView f105858f;

    /* JADX INFO: renamed from: g */
    public final EditText f105859g;

    /* JADX INFO: renamed from: h */
    public final FrameLayout f105860h;

    /* JADX INFO: renamed from: i */
    public final TextView f105861i;

    /* JADX INFO: renamed from: j */
    public final ImageView f105862j;

    private FragmentRegistrationBinding(ConstraintLayout constraintLayout, CheckBox checkBox, IncludeLoginInputBinding includeLoginInputBinding, TextView textView, Button button, TextView textView2, EditText editText, FrameLayout frameLayout, TextView textView3, ImageView imageView) {
        this.f105853a = constraintLayout;
        this.f105854b = checkBox;
        this.f105855c = includeLoginInputBinding;
        this.f105856d = textView;
        this.f105857e = button;
        this.f105858f = textView2;
        this.f105859g = editText;
        this.f105860h = frameLayout;
        this.f105861i = textView3;
        this.f105862j = imageView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentRegistrationBinding m100160a(View view) {
        View viewM41259a;
        int i3 = R.id.f105785c;
        CheckBox checkBox = (CheckBox) ViewBindings.m41259a(view, i3);
        if (checkBox != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f105789g))) != null) {
            IncludeLoginInputBinding includeLoginInputBindingM100163a = IncludeLoginInputBinding.m100163a(viewM41259a);
            i3 = R.id.f105800r;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f105801s;
                Button button = (Button) ViewBindings.m41259a(view, i3);
                if (button != null) {
                    i3 = R.id.f105802t;
                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.f105803u;
                        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
                        if (editText != null) {
                            i3 = R.id.f105804v;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                            if (frameLayout != null) {
                                i3 = R.id.f105805w;
                                TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView3 != null) {
                                    i3 = R.id.f105808z;
                                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                                    if (imageView != null) {
                                        return new FragmentRegistrationBinding((ConstraintLayout) view, checkBox, includeLoginInputBindingM100163a, textView, button, textView2, editText, frameLayout, textView3, imageView);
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
        return this.f105853a;
    }
}
