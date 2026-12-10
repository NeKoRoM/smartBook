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
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemActionView;

/* JADX INFO: loaded from: classes14.dex */
public final class AuthYandexAcquireNotRegisteredBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView actionButton;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final ItemActionView contacts;

    @NonNull
    public final ItemActionView faq;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextBodyView text;

    @NonNull
    public final TextTitle1View title;

    private AuthYandexAcquireNotRegisteredBinding(@NonNull ConstraintLayout constraintLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault, @NonNull ItemActionView itemActionView, @NonNull ItemActionView itemActionView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextBodyView textBodyView, @NonNull TextTitle1View textTitle1View) {
        this.rootView = constraintLayout;
        this.actionButton = primaryButtonView;
        this.appBar = topBarDefault;
        this.contacts = itemActionView;
        this.faq = itemActionView2;
        this.parent = constraintLayout2;
        this.text = textBodyView;
        this.title = textTitle1View;
    }

    @NonNull
    public static AuthYandexAcquireNotRegisteredBinding bind(@NonNull View view) {
        int i3 = C26106R.id.actionButton;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.appBar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null) {
                i3 = C26106R.id.contacts;
                ItemActionView itemActionView = (ItemActionView) ViewBindings.m41259a(view, i3);
                if (itemActionView != null) {
                    i3 = C26106R.id.faq;
                    ItemActionView itemActionView2 = (ItemActionView) ViewBindings.m41259a(view, i3);
                    if (itemActionView2 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i3 = C26106R.id.text;
                        TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                        if (textBodyView != null) {
                            i3 = C26106R.id.title;
                            TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                            if (textTitle1View != null) {
                                return new AuthYandexAcquireNotRegisteredBinding(constraintLayout, primaryButtonView, topBarDefault, itemActionView, itemActionView2, constraintLayout, textBodyView, textTitle1View);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthYandexAcquireNotRegisteredBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthYandexAcquireNotRegisteredBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_yandex_acquire_not_registered, viewGroup, false);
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
