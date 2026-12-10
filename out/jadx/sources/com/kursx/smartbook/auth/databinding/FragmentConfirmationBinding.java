package com.kursx.smartbook.auth.databinding;

import android.view.View;
import android.widget.Button;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.auth.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentConfirmationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f105836a;

    /* JADX INFO: renamed from: b */
    public final Button f105837b;

    /* JADX INFO: renamed from: c */
    public final Button f105838c;

    private FragmentConfirmationBinding(MaterialCardView materialCardView, Button button, Button button2) {
        this.f105836a = materialCardView;
        this.f105837b = button;
        this.f105838c = button2;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentConfirmationBinding m100156a(View view) {
        int i3 = R.id.f105784b;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f105806x;
            Button button2 = (Button) ViewBindings.m41259a(view, i3);
            if (button2 != null) {
                return new FragmentConfirmationBinding((MaterialCardView) view, button, button2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f105836a;
    }
}
