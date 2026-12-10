package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kursx.smartbook.dictionary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class FragmentDictionaryBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CoordinatorLayout f108821a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f108822b;

    /* JADX INFO: renamed from: c */
    public final BottomSheetDictionaryBinding f108823c;

    /* JADX INFO: renamed from: d */
    public final FloatingActionButton f108824d;

    /* JADX INFO: renamed from: e */
    public final TextView f108825e;

    /* JADX INFO: renamed from: f */
    public final RecyclerView f108826f;

    /* JADX INFO: renamed from: g */
    public final ProgressBar f108827g;

    /* JADX INFO: renamed from: h */
    public final Button f108828h;

    /* JADX INFO: renamed from: i */
    public final TextView f108829i;

    /* JADX INFO: renamed from: j */
    public final Toolbar f108830j;

    /* JADX INFO: renamed from: k */
    public final ConstraintLayout f108831k;

    /* JADX INFO: renamed from: l */
    public final TextView f108832l;

    private FragmentDictionaryBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, BottomSheetDictionaryBinding bottomSheetDictionaryBinding, FloatingActionButton floatingActionButton, TextView textView, RecyclerView recyclerView, ProgressBar progressBar, Button button, TextView textView2, Toolbar toolbar, ConstraintLayout constraintLayout, TextView textView3) {
        this.f108821a = coordinatorLayout;
        this.f108822b = appBarLayout;
        this.f108823c = bottomSheetDictionaryBinding;
        this.f108824d = floatingActionButton;
        this.f108825e = textView;
        this.f108826f = recyclerView;
        this.f108827g = progressBar;
        this.f108828h = button;
        this.f108829i = textView2;
        this.f108830j = toolbar;
        this.f108831k = constraintLayout;
        this.f108832l = textView3;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentDictionaryBinding m102311a(View view) {
        View viewM41259a;
        int i3 = R.id.f108653b;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f108656e))) != null) {
            BottomSheetDictionaryBinding bottomSheetDictionaryBindingM102305a = BottomSheetDictionaryBinding.m102305a(viewM41259a);
            i3 = R.id.f108665n;
            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.m41259a(view, i3);
            if (floatingActionButton != null) {
                i3 = R.id.f108669r;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    i3 = R.id.f108634G;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                    if (recyclerView != null) {
                        i3 = R.id.f108636I;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                        if (progressBar != null) {
                            i3 = R.id.f108642O;
                            Button button = (Button) ViewBindings.m41259a(view, i3);
                            if (button != null) {
                                i3 = R.id.f108644Q;
                                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView2 != null) {
                                    i3 = R.id.f108645R;
                                    Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                    if (toolbar != null) {
                                        i3 = R.id.f108647T;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                                        if (constraintLayout != null) {
                                            i3 = R.id.f108651X;
                                            TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                            if (textView3 != null) {
                                                return new FragmentDictionaryBinding((CoordinatorLayout) view, appBarLayout, bottomSheetDictionaryBindingM102305a, floatingActionButton, textView, recyclerView, progressBar, button, textView2, toolbar, constraintLayout, textView3);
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
    public CoordinatorLayout getRoot() {
        return this.f108821a;
    }
}
