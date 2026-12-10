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
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthChangeEmailInformationBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView button;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextBodyView text;

    @NonNull
    public final TextTitle3View title;

    private AuthChangeEmailInformationBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TextBodyView textBodyView, @NonNull TextTitle3View textTitle3View) {
        this.rootView = linearLayout;
        this.button = primaryButtonView;
        this.text = textBodyView;
        this.title = textTitle3View;
    }

    @NonNull
    public static AuthChangeEmailInformationBinding bind(@NonNull View view) {
        int i3 = C26106R.id.button;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.text;
            TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
            if (textBodyView != null) {
                i3 = C26106R.id.title;
                TextTitle3View textTitle3View = (TextTitle3View) ViewBindings.m41259a(view, i3);
                if (textTitle3View != null) {
                    return new AuthChangeEmailInformationBinding((LinearLayout) view, primaryButtonView, textBodyView, textTitle3View);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthChangeEmailInformationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthChangeEmailInformationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_change_email_information, viewGroup, false);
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
