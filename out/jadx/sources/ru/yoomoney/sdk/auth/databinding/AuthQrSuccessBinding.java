package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthQrSuccessBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final ImageView close;

    @NonNull
    public final EmptyStateLargeView content;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final PrimaryButtonView primaryAction;

    @NonNull
    private final ConstraintLayout rootView;

    private AuthQrSuccessBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TopBarDefault topBarDefault, @NonNull ImageView imageView, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull ConstraintLayout constraintLayout2, @NonNull PrimaryButtonView primaryButtonView) {
        this.rootView = constraintLayout;
        this.appBar = topBarDefault;
        this.close = imageView;
        this.content = emptyStateLargeView;
        this.parent = constraintLayout2;
        this.primaryAction = primaryButtonView;
    }

    @NonNull
    public static AuthQrSuccessBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.close;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = C26106R.id.content;
                EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
                if (emptyStateLargeView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i3 = C26106R.id.primaryAction;
                    PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
                    if (primaryButtonView != null) {
                        return new AuthQrSuccessBinding(constraintLayout, topBarDefault, imageView, emptyStateLargeView, constraintLayout, primaryButtonView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthQrSuccessBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthQrSuccessBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_qr_success, viewGroup, false);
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
