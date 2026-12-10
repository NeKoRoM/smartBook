package com.kursx.smartbook.chapters.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.chapters.R;

/* JADX INFO: loaded from: classes11.dex */
public final class DialogWordStatisticsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f106825a;

    /* JADX INFO: renamed from: b */
    public final ImageView f106826b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f106827c;

    /* JADX INFO: renamed from: d */
    public final ImageView f106828d;

    /* JADX INFO: renamed from: e */
    public final Group f106829e;

    /* JADX INFO: renamed from: f */
    public final CardView f106830f;

    /* JADX INFO: renamed from: g */
    public final SwitchCompat f106831g;

    /* JADX INFO: renamed from: h */
    public final TextView f106832h;

    /* JADX INFO: renamed from: i */
    public final TextView f106833i;

    /* JADX INFO: renamed from: j */
    public final TextView f106834j;

    /* JADX INFO: renamed from: k */
    public final TextView f106835k;

    /* JADX INFO: renamed from: l */
    public final TextView f106836l;

    /* JADX INFO: renamed from: m */
    public final ProgressBar f106837m;

    /* JADX INFO: renamed from: n */
    public final RecyclerView f106838n;

    /* JADX INFO: renamed from: o */
    public final SwitchCompat f106839o;

    private DialogWordStatisticsBinding(MaterialCardView materialCardView, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, Group group, CardView cardView, SwitchCompat switchCompat, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ProgressBar progressBar, RecyclerView recyclerView, SwitchCompat switchCompat2) {
        this.f106825a = materialCardView;
        this.f106826b = imageView;
        this.f106827c = constraintLayout;
        this.f106828d = imageView2;
        this.f106829e = group;
        this.f106830f = cardView;
        this.f106831g = switchCompat;
        this.f106832h = textView;
        this.f106833i = textView2;
        this.f106834j = textView3;
        this.f106835k = textView4;
        this.f106836l = textView5;
        this.f106837m = progressBar;
        this.f106838n = recyclerView;
        this.f106839o = switchCompat2;
    }

    /* JADX INFO: renamed from: a */
    public static DialogWordStatisticsBinding m100866a(View view) {
        int i3 = R.id.f106769l;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f106771n;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
            if (constraintLayout != null) {
                i3 = R.id.f106772o;
                ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.f106773p;
                    Group group = (Group) ViewBindings.m41259a(view, i3);
                    if (group != null) {
                        i3 = R.id.f106775r;
                        CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
                        if (cardView != null) {
                            i3 = R.id.f106776s;
                            SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                            if (switchCompat != null) {
                                i3 = R.id.f106777t;
                                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView != null) {
                                    i3 = R.id.f106778u;
                                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView2 != null) {
                                        i3 = R.id.f106781x;
                                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                        if (textView3 != null) {
                                            i3 = R.id.f106745A;
                                            TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                            if (textView4 != null) {
                                                i3 = R.id.f106746B;
                                                TextView textView5 = (TextView) ViewBindings.m41259a(view, i3);
                                                if (textView5 != null) {
                                                    i3 = R.id.f106747C;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                                    if (progressBar != null) {
                                                        i3 = R.id.f106748D;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                                        if (recyclerView != null) {
                                                            i3 = R.id.f106751G;
                                                            SwitchCompat switchCompat2 = (SwitchCompat) ViewBindings.m41259a(view, i3);
                                                            if (switchCompat2 != null) {
                                                                return new DialogWordStatisticsBinding((MaterialCardView) view, imageView, constraintLayout, imageView2, group, cardView, switchCompat, textView, textView2, textView3, textView4, textView5, progressBar, recyclerView, switchCompat2);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f106825a;
    }
}
