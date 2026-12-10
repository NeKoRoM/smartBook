package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.auth.view.ServicesAvatarView;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthLoginEnterBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final AuthBannerActionBinding bannerAction;

    @NonNull
    public final ServicesAvatarView icons;

    @NonNull
    public final TextInputView login;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    private final ConstraintLayout rootView;

    private AuthLoginEnterBinding(@NonNull ConstraintLayout constraintLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault, @NonNull AuthBannerActionBinding authBannerActionBinding, @NonNull ServicesAvatarView servicesAvatarView, @NonNull TextInputView textInputView, @NonNull ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.action = primaryButtonView;
        this.appBar = topBarDefault;
        this.bannerAction = authBannerActionBinding;
        this.icons = servicesAvatarView;
        this.login = textInputView;
        this.parent = constraintLayout2;
    }

    @NonNull
    public static AuthLoginEnterBinding bind(@NonNull View view) {
        View viewM41259a;
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.appBar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = C26106R.id.banner_action))) != null) {
                AuthBannerActionBinding authBannerActionBindingBind = AuthBannerActionBinding.bind(viewM41259a);
                i3 = C26106R.id.icons;
                ServicesAvatarView servicesAvatarView = (ServicesAvatarView) ViewBindings.m41259a(view, i3);
                if (servicesAvatarView != null) {
                    i3 = C26106R.id.login;
                    TextInputView textInputView = (TextInputView) ViewBindings.m41259a(view, i3);
                    if (textInputView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new AuthLoginEnterBinding(constraintLayout, primaryButtonView, topBarDefault, authBannerActionBindingBind, servicesAvatarView, textInputView, constraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthLoginEnterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthLoginEnterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_login_enter, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
