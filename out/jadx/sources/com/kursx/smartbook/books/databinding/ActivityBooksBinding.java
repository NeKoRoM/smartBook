package com.kursx.smartbook.books.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.kursx.smartbook.books.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityBooksBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RelativeLayout f106319a;

    /* JADX INFO: renamed from: b */
    public final AppCompatButton f106320b;

    /* JADX INFO: renamed from: c */
    public final ExtendedFloatingActionButton f106321c;

    /* JADX INFO: renamed from: d */
    public final AppBarLayout f106322d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f106323e;

    /* JADX INFO: renamed from: f */
    public final CoordinatorLayout f106324f;

    /* JADX INFO: renamed from: g */
    public final FrameLayout f106325g;

    /* JADX INFO: renamed from: h */
    public final RecyclerView f106326h;

    /* JADX INFO: renamed from: i */
    public final TextView f106327i;

    /* JADX INFO: renamed from: j */
    public final FrameLayout f106328j;

    /* JADX INFO: renamed from: k */
    public final TextView f106329k;

    /* JADX INFO: renamed from: l */
    public final MaterialCardView f106330l;

    /* JADX INFO: renamed from: m */
    public final TextView f106331m;

    /* JADX INFO: renamed from: n */
    public final Toolbar f106332n;

    private ActivityBooksBinding(RelativeLayout relativeLayout, AppCompatButton appCompatButton, ExtendedFloatingActionButton extendedFloatingActionButton, AppBarLayout appBarLayout, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView, FrameLayout frameLayout2, TextView textView2, MaterialCardView materialCardView, TextView textView3, Toolbar toolbar) {
        this.f106319a = relativeLayout;
        this.f106320b = appCompatButton;
        this.f106321c = extendedFloatingActionButton;
        this.f106322d = appBarLayout;
        this.f106323e = linearLayout;
        this.f106324f = coordinatorLayout;
        this.f106325g = frameLayout;
        this.f106326h = recyclerView;
        this.f106327i = textView;
        this.f106328j = frameLayout2;
        this.f106329k = textView2;
        this.f106330l = materialCardView;
        this.f106331m = textView3;
        this.f106332n = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static ActivityBooksBinding m100572a(View view) {
        int i3 = R.id.f106268b;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.m41259a(view, i3);
        if (appCompatButton != null) {
            i3 = R.id.f106270d;
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) ViewBindings.m41259a(view, i3);
            if (extendedFloatingActionButton != null) {
                i3 = R.id.f106271e;
                AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
                if (appBarLayout != null) {
                    i3 = R.id.f106289w;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.f106252C;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.m41259a(view, i3);
                        if (coordinatorLayout != null) {
                            i3 = R.id.f106253D;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                            if (frameLayout != null) {
                                i3 = R.id.f106255F;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                if (recyclerView != null) {
                                    i3 = R.id.f106256G;
                                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView != null) {
                                        i3 = R.id.f106260K;
                                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.m41259a(view, i3);
                                        if (frameLayout2 != null) {
                                            i3 = R.id.f106262M;
                                            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                            if (textView2 != null) {
                                                i3 = R.id.f106263N;
                                                MaterialCardView materialCardView = (MaterialCardView) ViewBindings.m41259a(view, i3);
                                                if (materialCardView != null) {
                                                    i3 = R.id.f106265P;
                                                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                                    if (textView3 != null) {
                                                        i3 = R.id.f106266Q;
                                                        Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                                        if (toolbar != null) {
                                                            return new ActivityBooksBinding((RelativeLayout) view, appCompatButton, extendedFloatingActionButton, appBarLayout, linearLayout, coordinatorLayout, frameLayout, recyclerView, textView, frameLayout2, textView2, materialCardView, textView3, toolbar);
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
    public RelativeLayout getRoot() {
        return this.f106319a;
    }
}
