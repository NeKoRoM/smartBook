package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes13.dex */
public final class FragmentTranslatorsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116092a;

    /* JADX INFO: renamed from: b */
    public final ConstraintLayout f116093b;

    /* JADX INFO: renamed from: c */
    public final AppBarLayout f116094c;

    /* JADX INFO: renamed from: d */
    public final Button f116095d;

    /* JADX INFO: renamed from: e */
    public final EditText f116096e;

    /* JADX INFO: renamed from: f */
    public final ImageView f116097f;

    /* JADX INFO: renamed from: g */
    public final ImageView f116098g;

    /* JADX INFO: renamed from: h */
    public final RecyclerView f116099h;

    /* JADX INFO: renamed from: i */
    public final EditText f116100i;

    /* JADX INFO: renamed from: j */
    public final Toolbar f116101j;

    private FragmentTranslatorsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppBarLayout appBarLayout, Button button, EditText editText, ImageView imageView, ImageView imageView2, RecyclerView recyclerView, EditText editText2, Toolbar toolbar) {
        this.f116092a = constraintLayout;
        this.f116093b = constraintLayout2;
        this.f116094c = appBarLayout;
        this.f116095d = button;
        this.f116096e = editText;
        this.f116097f = imageView;
        this.f116098g = imageView2;
        this.f116099h = recyclerView;
        this.f116100i = editText2;
        this.f116101j = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentTranslatorsBinding m107226a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i3 = R.id.f115378n;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f115394v;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                i3 = R.id.f115341a0;
                EditText editText = (EditText) ViewBindings.m41259a(view, i3);
                if (editText != null) {
                    i3 = R.id.f115362h0;
                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView != null) {
                        i3 = R.id.f115365i0;
                        ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView2 != null) {
                            i3 = R.id.f115389s0;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                            if (recyclerView != null) {
                                i3 = R.id.f115366i1;
                                EditText editText2 = (EditText) ViewBindings.m41259a(view, i3);
                                if (editText2 != null) {
                                    i3 = R.id.f115369j1;
                                    Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                    if (toolbar != null) {
                                        return new FragmentTranslatorsBinding(constraintLayout, constraintLayout, appBarLayout, button, editText, imageView, imageView2, recyclerView, editText2, toolbar);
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
        return this.f116092a;
    }
}
