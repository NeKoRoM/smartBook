package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthTechnicalSupportBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final TextBodyView description;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextTitle1View title;

    private AuthTechnicalSupportBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault, @NonNull TextBodyView textBodyView, @NonNull ConstraintLayout constraintLayout, @NonNull TextTitle1View textTitle1View) {
        this.rootView = linearLayout;
        this.action = primaryButtonView;
        this.appBar = topBarDefault;
        this.description = textBodyView;
        this.parent = constraintLayout;
        this.title = textTitle1View;
    }

    @NonNull
    public static AuthTechnicalSupportBinding bind(@NonNull View view) {
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.appBar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null) {
                i3 = C26106R.id.description;
                TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                if (textBodyView != null) {
                    i3 = C26106R.id.parent;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                    if (constraintLayout != null) {
                        i3 = C26106R.id.title;
                        TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                        if (textTitle1View != null) {
                            return new AuthTechnicalSupportBinding((LinearLayout) view, primaryButtonView, topBarDefault, textBodyView, constraintLayout, textTitle1View);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthTechnicalSupportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthTechnicalSupportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_technical_support, viewGroup, false);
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
