package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.auth.view.ItemImageRoundIconServicesView;
import ru.yoomoney.sdk.gui.widget.ContentScrollView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes13.dex */
public final class AuthPasswordEnterBinding implements ViewBinding {

    @NonNull
    public final ItemImageRoundIconServicesView accountView;

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final TextBodyView forgot;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final TextInputView password;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final ContentScrollView scroll;

    @NonNull
    public final TextTitle1View title;

    @NonNull
    public final TextBodyView warning;

    private AuthPasswordEnterBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ItemImageRoundIconServicesView itemImageRoundIconServicesView, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault, @NonNull TextBodyView textBodyView, @NonNull ConstraintLayout constraintLayout, @NonNull TextInputView textInputView, @NonNull ContentScrollView contentScrollView, @NonNull TextTitle1View textTitle1View, @NonNull TextBodyView textBodyView2) {
        this.rootView = coordinatorLayout;
        this.accountView = itemImageRoundIconServicesView;
        this.action = primaryButtonView;
        this.appBar = topBarDefault;
        this.forgot = textBodyView;
        this.parent = constraintLayout;
        this.password = textInputView;
        this.scroll = contentScrollView;
        this.title = textTitle1View;
        this.warning = textBodyView2;
    }

    @NonNull
    public static AuthPasswordEnterBinding bind(@NonNull View view) {
        int i3 = C26106R.id.accountView;
        ItemImageRoundIconServicesView itemImageRoundIconServicesView = (ItemImageRoundIconServicesView) ViewBindings.m41259a(view, i3);
        if (itemImageRoundIconServicesView != null) {
            i3 = C26106R.id.action;
            PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
            if (primaryButtonView != null) {
                i3 = C26106R.id.appBar;
                TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
                if (topBarDefault != null) {
                    i3 = C26106R.id.forgot;
                    TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                    if (textBodyView != null) {
                        i3 = C26106R.id.parent;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                        if (constraintLayout != null) {
                            i3 = C26106R.id.password;
                            TextInputView textInputView = (TextInputView) ViewBindings.m41259a(view, i3);
                            if (textInputView != null) {
                                i3 = C26106R.id.scroll;
                                ContentScrollView contentScrollView = (ContentScrollView) ViewBindings.m41259a(view, i3);
                                if (contentScrollView != null) {
                                    i3 = C26106R.id.title;
                                    TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                                    if (textTitle1View != null) {
                                        i3 = C26106R.id.warning;
                                        TextBodyView textBodyView2 = (TextBodyView) ViewBindings.m41259a(view, i3);
                                        if (textBodyView2 != null) {
                                            return new AuthPasswordEnterBinding((CoordinatorLayout) view, itemImageRoundIconServicesView, primaryButtonView, topBarDefault, textBodyView, constraintLayout, textInputView, contentScrollView, textTitle1View, textBodyView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthPasswordEnterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPasswordEnterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_password_enter, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
