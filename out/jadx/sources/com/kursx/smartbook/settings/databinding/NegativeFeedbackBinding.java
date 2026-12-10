package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NegativeFeedbackBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f116137a;

    /* JADX INFO: renamed from: b */
    public final CheckBox f116138b;

    /* JADX INFO: renamed from: c */
    public final TextInputEditText f116139c;

    /* JADX INFO: renamed from: d */
    public final TextInputEditText f116140d;

    /* JADX INFO: renamed from: e */
    public final TextInputLayout f116141e;

    /* JADX INFO: renamed from: f */
    public final TextView f116142f;

    /* JADX INFO: renamed from: g */
    public final Button f116143g;

    private NegativeFeedbackBinding(MaterialCardView materialCardView, CheckBox checkBox, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, TextView textView, Button button) {
        this.f116137a = materialCardView;
        this.f116138b = checkBox;
        this.f116139c = textInputEditText;
        this.f116140d = textInputEditText2;
        this.f116141e = textInputLayout;
        this.f116142f = textView;
        this.f116143g = button;
    }

    /* JADX INFO: renamed from: a */
    public static NegativeFeedbackBinding m107250a(View view) {
        int i3 = R.id.f115373l;
        CheckBox checkBox = (CheckBox) ViewBindings.m41259a(view, i3);
        if (checkBox != null) {
            i3 = R.id.f115402z;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.m41259a(view, i3);
            if (textInputEditText != null) {
                i3 = R.id.f115288A;
                TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.m41259a(view, i3);
                if (textInputEditText2 != null) {
                    i3 = R.id.f115290B;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.m41259a(view, i3);
                    if (textInputLayout != null) {
                        i3 = R.id.f115292C;
                        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView != null) {
                            i3 = R.id.f115399x0;
                            Button button = (Button) ViewBindings.m41259a(view, i3);
                            if (button != null) {
                                return new NegativeFeedbackBinding((MaterialCardView) view, checkBox, textInputEditText, textInputEditText2, textInputLayout, textView, button);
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
    public MaterialCardView getRoot() {
        return this.f116137a;
    }
}
