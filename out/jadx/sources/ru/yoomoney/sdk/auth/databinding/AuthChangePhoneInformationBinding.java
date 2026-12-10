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

/* JADX INFO: loaded from: classes8.dex */
public final class AuthChangePhoneInformationBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView button;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextTitle3View title;

    private AuthChangePhoneInformationBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TextTitle3View textTitle3View) {
        this.rootView = linearLayout;
        this.button = primaryButtonView;
        this.title = textTitle3View;
    }

    @NonNull
    public static AuthChangePhoneInformationBinding bind(@NonNull View view) {
        int i3 = C26106R.id.button;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.title;
            TextTitle3View textTitle3View = (TextTitle3View) ViewBindings.m41259a(view, i3);
            if (textTitle3View != null) {
                return new AuthChangePhoneInformationBinding((LinearLayout) view, primaryButtonView, textTitle3View);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthChangePhoneInformationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthChangePhoneInformationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_change_phone_information, viewGroup, false);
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
