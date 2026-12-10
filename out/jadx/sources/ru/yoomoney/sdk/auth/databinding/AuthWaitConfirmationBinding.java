package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes9.dex */
public final class AuthWaitConfirmationBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView confirmation;

    @NonNull
    public final TextTitle1View header;

    @NonNull
    public final FrameLayout root;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextBodyView text;

    @NonNull
    public final TextBodyView timer;

    private AuthWaitConfirmationBinding(@NonNull FrameLayout frameLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TextTitle1View textTitle1View, @NonNull FrameLayout frameLayout2, @NonNull TextBodyView textBodyView, @NonNull TextBodyView textBodyView2) {
        this.rootView = frameLayout;
        this.confirmation = primaryButtonView;
        this.header = textTitle1View;
        this.root = frameLayout2;
        this.text = textBodyView;
        this.timer = textBodyView2;
    }

    @NonNull
    public static AuthWaitConfirmationBinding bind(@NonNull View view) {
        int i3 = C26106R.id.confirmation;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.header;
            TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
            if (textTitle1View != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i3 = C26106R.id.text;
                TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                if (textBodyView != null) {
                    i3 = C26106R.id.timer;
                    TextBodyView textBodyView2 = (TextBodyView) ViewBindings.m41259a(view, i3);
                    if (textBodyView2 != null) {
                        return new AuthWaitConfirmationBinding(frameLayout, primaryButtonView, textTitle1View, frameLayout, textBodyView, textBodyView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthWaitConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthWaitConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_wait_confirmation, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
