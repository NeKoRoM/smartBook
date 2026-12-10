package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;

/* JADX INFO: loaded from: classes14.dex */
public final class AuthIdentificationInfoBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final TopBarDefault topBar;

    private AuthIdentificationInfoBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault) {
        this.rootView = coordinatorLayout;
        this.action = primaryButtonView;
        this.topBar = topBarDefault;
    }

    @NonNull
    public static AuthIdentificationInfoBinding bind(@NonNull View view) {
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.top_bar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null) {
                return new AuthIdentificationInfoBinding((CoordinatorLayout) view, primaryButtonView, topBarDefault);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthIdentificationInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthIdentificationInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_identification_info, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
