package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentInterfaceSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f116057a;

    /* JADX INFO: renamed from: b */
    public final DropDown f116058b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView f116059c;

    private FragmentInterfaceSettingsBinding(LinearLayout linearLayout, DropDown dropDown, RecyclerView recyclerView) {
        this.f116057a = linearLayout;
        this.f116058b = dropDown;
        this.f116059c = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentInterfaceSettingsBinding m107210a(View view) {
        int i3 = R.id.f115324S;
        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
        if (dropDown != null) {
            i3 = R.id.f115391t0;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
            if (recyclerView != null) {
                return new FragmentInterfaceSettingsBinding((LinearLayout) view, dropDown, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f116057a;
    }
}
