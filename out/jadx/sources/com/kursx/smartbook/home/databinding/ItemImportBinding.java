package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemImportBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109976a;

    /* JADX INFO: renamed from: b */
    public final ImageView f109977b;

    /* JADX INFO: renamed from: c */
    public final TextView f109978c;

    /* JADX INFO: renamed from: d */
    public final TextView f109979d;

    /* JADX INFO: renamed from: e */
    public final TextView f109980e;

    /* JADX INFO: renamed from: f */
    public final AppCompatButton f109981f;

    /* JADX INFO: renamed from: g */
    public final TextView f109982g;

    /* JADX INFO: renamed from: h */
    public final TextView f109983h;

    /* JADX INFO: renamed from: i */
    public final TextView f109984i;

    /* JADX INFO: renamed from: j */
    public final TextView f109985j;

    /* JADX INFO: renamed from: k */
    public final TextView f109986k;

    /* JADX INFO: renamed from: l */
    public final TextView f109987l;

    private ItemImportBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, AppCompatButton appCompatButton, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.f109976a = constraintLayout;
        this.f109977b = imageView;
        this.f109978c = textView;
        this.f109979d = textView2;
        this.f109980e = textView3;
        this.f109981f = appCompatButton;
        this.f109982g = textView4;
        this.f109983h = textView5;
        this.f109984i = textView6;
        this.f109985j = textView7;
        this.f109986k = textView8;
        this.f109987l = textView9;
    }

    /* JADX INFO: renamed from: a */
    public static ItemImportBinding m103256a(View view) {
        int i3 = R.id.f109755l;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f109760q;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f109761r;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f109762s;
                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView3 != null) {
                        i3 = R.id.f109764u;
                        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.m41259a(view, i3);
                        if (appCompatButton != null) {
                            i3 = R.id.f109727F;
                            TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView4 != null) {
                                i3 = R.id.f109728G;
                                TextView textView5 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView5 != null) {
                                    i3 = R.id.f109729H;
                                    TextView textView6 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView6 != null) {
                                        i3 = R.id.f109732K;
                                        TextView textView7 = (TextView) ViewBindings.m41259a(view, i3);
                                        if (textView7 != null) {
                                            i3 = R.id.f109733L;
                                            TextView textView8 = (TextView) ViewBindings.m41259a(view, i3);
                                            if (textView8 != null) {
                                                i3 = R.id.f109743V;
                                                TextView textView9 = (TextView) ViewBindings.m41259a(view, i3);
                                                if (textView9 != null) {
                                                    return new ItemImportBinding((ConstraintLayout) view, imageView, textView, textView2, textView3, appCompatButton, textView4, textView5, textView6, textView7, textView8, textView9);
                                                }
                                            }
                                        }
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
        return this.f109976a;
    }
}
