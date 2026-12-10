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
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;

/* JADX INFO: loaded from: classes10.dex */
public final class AuthSocialAccountBindingDialogBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextTitle3View title;

    private AuthSocialAccountBindingDialogBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull LinearLayout linearLayout2, @NonNull TextTitle3View textTitle3View) {
        this.rootView = linearLayout;
        this.action = primaryButtonView;
        this.parent = linearLayout2;
        this.title = textTitle3View;
    }

    @NonNull
    public static AuthSocialAccountBindingDialogBinding bind(@NonNull View view) {
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i4 = C26106R.id.title;
            TextTitle3View textTitle3View = (TextTitle3View) ViewBindings.m41259a(view, i4);
            if (textTitle3View != null) {
                return new AuthSocialAccountBindingDialogBinding(linearLayout, primaryButtonView, linearLayout, textTitle3View);
            }
            i3 = i4;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthSocialAccountBindingDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthSocialAccountBindingDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_social_account_binding_dialog, viewGroup, false);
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
