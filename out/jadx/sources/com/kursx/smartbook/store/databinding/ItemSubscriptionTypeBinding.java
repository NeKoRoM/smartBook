package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes.dex */
public final class ItemSubscriptionTypeBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f119369a;

    /* JADX INFO: renamed from: b */
    public final RadioButton f119370b;

    /* JADX INFO: renamed from: c */
    public final TextView f119371c;

    /* JADX INFO: renamed from: d */
    public final TextView f119372d;

    /* JADX INFO: renamed from: e */
    public final TextView f119373e;

    /* JADX INFO: renamed from: f */
    public final Guideline f119374f;

    /* JADX INFO: renamed from: g */
    public final View f119375g;

    /* JADX INFO: renamed from: h */
    public final RadioButton f119376h;

    /* JADX INFO: renamed from: i */
    public final TextView f119377i;

    /* JADX INFO: renamed from: j */
    public final TextView f119378j;

    /* JADX INFO: renamed from: k */
    public final View f119379k;

    private ItemSubscriptionTypeBinding(ConstraintLayout constraintLayout, RadioButton radioButton, TextView textView, TextView textView2, TextView textView3, Guideline guideline, View view, RadioButton radioButton2, TextView textView4, TextView textView5, View view2) {
        this.f119369a = constraintLayout;
        this.f119370b = radioButton;
        this.f119371c = textView;
        this.f119372d = textView2;
        this.f119373e = textView3;
        this.f119374f = guideline;
        this.f119375g = view;
        this.f119376h = radioButton2;
        this.f119377i = textView4;
        this.f119378j = textView5;
        this.f119379k = view2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSubscriptionTypeBinding m109558a(View view) {
        View viewM41259a;
        View viewM41259a2;
        int i3 = R.id.f119040a;
        RadioButton radioButton = (RadioButton) ViewBindings.m41259a(view, i3);
        if (radioButton != null) {
            i3 = R.id.f119041b;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f119042c;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f119043d;
                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView3 != null) {
                        i3 = R.id.f119047h;
                        Guideline guideline = (Guideline) ViewBindings.m41259a(view, i3);
                        if (guideline != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f119052m))) != null) {
                            i3 = R.id.f119054o;
                            RadioButton radioButton2 = (RadioButton) ViewBindings.m41259a(view, i3);
                            if (radioButton2 != null) {
                                i3 = R.id.f119055p;
                                TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView4 != null) {
                                    i3 = R.id.f119056q;
                                    TextView textView5 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView5 != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f119062w))) != null) {
                                        return new ItemSubscriptionTypeBinding((ConstraintLayout) view, radioButton, textView, textView2, textView3, guideline, viewM41259a, radioButton2, textView4, textView5, viewM41259a2);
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
        return this.f119369a;
    }
}
