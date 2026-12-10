package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes.dex */
public final class ItemTranslationGoogleBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f120265a;

    /* JADX INFO: renamed from: b */
    public final View f120266b;

    /* JADX INFO: renamed from: c */
    public final View f120267c;

    /* JADX INFO: renamed from: d */
    public final View f120268d;

    /* JADX INFO: renamed from: e */
    public final TextView f120269e;

    private ItemTranslationGoogleBinding(ConstraintLayout constraintLayout, View view, View view2, View view3, TextView textView) {
        this.f120265a = constraintLayout;
        this.f120266b = view;
        this.f120267c = view2;
        this.f120268d = view3;
        this.f120269e = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemTranslationGoogleBinding m110249a(View view) {
        View viewM41259a;
        View viewM41259a2;
        int i3 = R.id.f119820p;
        View viewM41259a3 = ViewBindings.m41259a(view, i3);
        if (viewM41259a3 != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f119822q))) != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f119824r))) != null) {
            i3 = R.id.f119780T0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemTranslationGoogleBinding((ConstraintLayout) view, viewM41259a3, viewM41259a, viewM41259a2, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f120265a;
    }
}
