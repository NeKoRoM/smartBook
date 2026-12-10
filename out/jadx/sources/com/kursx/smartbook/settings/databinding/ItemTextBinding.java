package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemTextBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116126a;

    /* JADX INFO: renamed from: b */
    public final EditText f116127b;

    /* JADX INFO: renamed from: c */
    public final TextView f116128c;

    private ItemTextBinding(ConstraintLayout constraintLayout, EditText editText, TextView textView) {
        this.f116126a = constraintLayout;
        this.f116127b = editText;
        this.f116128c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemTextBinding m107244a(View view) {
        int i3 = R.id.f115400y;
        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
        if (editText != null) {
            i3 = R.id.f115344b0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemTextBinding((ConstraintLayout) view, editText, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116126a;
    }
}
