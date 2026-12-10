package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;

/* JADX INFO: loaded from: classes11.dex */
public final class AuthLoginInformationBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView button;

    @NonNull
    private final LinearLayout rootView;

    private AuthLoginInformationBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView) {
        this.rootView = linearLayout;
        this.button = primaryButtonView;
    }

    @NonNull
    public static AuthLoginInformationBinding bind(@NonNull View view) {
        int i3 = C26106R.id.button;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            return new AuthLoginInformationBinding((LinearLayout) view, primaryButtonView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthLoginInformationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthLoginInformationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_login_information, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
