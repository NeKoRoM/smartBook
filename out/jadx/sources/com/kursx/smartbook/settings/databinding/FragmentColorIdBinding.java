package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentColorIdBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116030a;

    /* JADX INFO: renamed from: b */
    public final EditText f116031b;

    private FragmentColorIdBinding(ConstraintLayout constraintLayout, EditText editText) {
        this.f116030a = constraintLayout;
        this.f116031b = editText;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentColorIdBinding m107197a(View view) {
        int i3 = R.id.f115400y;
        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
        if (editText != null) {
            return new FragmentColorIdBinding((ConstraintLayout) view, editText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116030a;
    }
}
