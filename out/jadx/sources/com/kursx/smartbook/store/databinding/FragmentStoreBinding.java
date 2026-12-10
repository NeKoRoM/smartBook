package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes12.dex */
public final class FragmentStoreBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CoordinatorLayout f119341a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f119342b;

    /* JADX INFO: renamed from: c */
    public final LinearLayout f119343c;

    /* JADX INFO: renamed from: d */
    public final View f119344d;

    /* JADX INFO: renamed from: e */
    public final Button f119345e;

    /* JADX INFO: renamed from: f */
    public final RecyclerView f119346f;

    /* JADX INFO: renamed from: g */
    public final TextView f119347g;

    /* JADX INFO: renamed from: h */
    public final Toolbar f119348h;

    /* JADX INFO: renamed from: i */
    public final View f119349i;

    private FragmentStoreBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, View view, Button button, RecyclerView recyclerView, TextView textView, Toolbar toolbar, View view2) {
        this.f119341a = coordinatorLayout;
        this.f119342b = appBarLayout;
        this.f119343c = linearLayout;
        this.f119344d = view;
        this.f119345e = button;
        this.f119346f = recyclerView;
        this.f119347g = textView;
        this.f119348h = toolbar;
        this.f119349i = view2;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentStoreBinding m109549a(View view) {
        View viewM41259a;
        View viewM41259a2;
        int i3 = R.id.f119044e;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f119045f;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
            if (linearLayout != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f119046g))) != null) {
                i3 = R.id.f119058s;
                Button button = (Button) ViewBindings.m41259a(view, i3);
                if (button != null) {
                    i3 = R.id.f119060u;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                    if (recyclerView != null) {
                        i3 = R.id.f119064y;
                        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView != null) {
                            i3 = R.id.f119036A;
                            Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                            if (toolbar != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f119037B))) != null) {
                                return new FragmentStoreBinding((CoordinatorLayout) view, appBarLayout, linearLayout, viewM41259a, button, recyclerView, textView, toolbar, viewM41259a2);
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
        return this.f119341a;
    }
}
