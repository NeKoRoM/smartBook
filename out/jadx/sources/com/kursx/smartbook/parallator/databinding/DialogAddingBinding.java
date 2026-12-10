package com.kursx.smartbook.parallator.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.parallator.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogAddingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f112449a;

    /* JADX INFO: renamed from: b */
    public final TextView f112450b;

    /* JADX INFO: renamed from: c */
    public final Button f112451c;

    /* JADX INFO: renamed from: d */
    public final EditText f112452d;

    private DialogAddingBinding(MaterialCardView materialCardView, TextView textView, Button button, EditText editText) {
        this.f112449a = materialCardView;
        this.f112450b = textView;
        this.f112451c = button;
        this.f112452d = editText;
    }

    /* JADX INFO: renamed from: a */
    public static DialogAddingBinding m104851a(View view) {
        int i3 = R.id.f112404o;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f112406q;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                i3 = R.id.f112414y;
                EditText editText = (EditText) ViewBindings.m41259a(view, i3);
                if (editText != null) {
                    return new DialogAddingBinding((MaterialCardView) view, textView, button, editText);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f112449a;
    }
}
