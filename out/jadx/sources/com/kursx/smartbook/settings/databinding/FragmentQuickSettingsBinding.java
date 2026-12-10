package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes8.dex */
public final class FragmentQuickSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f116072a;

    /* JADX INFO: renamed from: b */
    public final FragmentContainerView f116073b;

    /* JADX INFO: renamed from: c */
    public final ProgressBar f116074c;

    /* JADX INFO: renamed from: d */
    public final Button f116075d;

    /* JADX INFO: renamed from: e */
    public final RecyclerView f116076e;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f116077f;

    /* JADX INFO: renamed from: g */
    public final DropDown f116078g;

    private FragmentQuickSettingsBinding(MaterialCardView materialCardView, FragmentContainerView fragmentContainerView, ProgressBar progressBar, Button button, RecyclerView recyclerView, FrameLayout frameLayout, DropDown dropDown) {
        this.f116072a = materialCardView;
        this.f116073b = fragmentContainerView;
        this.f116074c = progressBar;
        this.f116075d = button;
        this.f116076e = recyclerView;
        this.f116077f = frameLayout;
        this.f116078g = dropDown;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentQuickSettingsBinding m107220a(View view) {
        int i3 = R.id.f115384q;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.m41259a(view, i3);
        if (fragmentContainerView != null) {
            i3 = R.id.f115377m0;
            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
            if (progressBar != null) {
                i3 = R.id.f115383p0;
                Button button = (Button) ViewBindings.m41259a(view, i3);
                if (button != null) {
                    i3 = R.id.f115319P0;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                    if (recyclerView != null) {
                        i3 = R.id.f115339Z0;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                        if (frameLayout != null) {
                            i3 = R.id.f115375l1;
                            DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                            if (dropDown != null) {
                                return new FragmentQuickSettingsBinding((MaterialCardView) view, fragmentContainerView, progressBar, button, recyclerView, frameLayout, dropDown);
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
        return this.f116072a;
    }
}
