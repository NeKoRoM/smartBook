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
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes.dex */
public final class AuthEmailConfirmSupportBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView button;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextBodyView text;

    private AuthEmailConfirmSupportBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull LinearLayout linearLayout2, @NonNull TextBodyView textBodyView) {
        this.rootView = linearLayout;
        this.button = primaryButtonView;
        this.parent = linearLayout2;
        this.text = textBodyView;
    }

    @NonNull
    public static AuthEmailConfirmSupportBinding bind(@NonNull View view) {
        int i3 = C26106R.id.button;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i4 = C26106R.id.text;
            TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i4);
            if (textBodyView != null) {
                return new AuthEmailConfirmSupportBinding(linearLayout, primaryButtonView, linearLayout, textBodyView);
            }
            i3 = i4;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthEmailConfirmSupportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthEmailConfirmSupportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_email_confirm_support, viewGroup, false);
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
