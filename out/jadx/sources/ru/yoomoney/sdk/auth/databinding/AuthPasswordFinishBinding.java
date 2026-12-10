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
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthPasswordFinishBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final PrimaryButtonView button;

    @NonNull
    public final EmptyStateLargeView content;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    private final ConstraintLayout rootView;

    private AuthPasswordFinishBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TopBarDefault topBarDefault, @NonNull PrimaryButtonView primaryButtonView, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.appBar = topBarDefault;
        this.button = primaryButtonView;
        this.content = emptyStateLargeView;
        this.parent = constraintLayout2;
    }

    @NonNull
    public static AuthPasswordFinishBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.button;
            PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
            if (primaryButtonView != null) {
                i3 = C26106R.id.content;
                EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
                if (emptyStateLargeView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    return new AuthPasswordFinishBinding(constraintLayout, topBarDefault, primaryButtonView, emptyStateLargeView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthPasswordFinishBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPasswordFinishBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_password_finish, viewGroup, false);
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
