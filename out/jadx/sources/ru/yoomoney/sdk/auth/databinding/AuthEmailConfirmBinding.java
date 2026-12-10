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
import ru.yoomoney.sdk.auth.p464ui.FlatButtonView;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes11.dex */
public final class AuthEmailConfirmBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final TextInputView code;

    @NonNull
    public final FlatButtonView forgotAction;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    public final FlatButtonView retryAction;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final TextTitle1View title;

    private AuthEmailConfirmBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TopBarDefault topBarDefault, @NonNull TextInputView textInputView, @NonNull FlatButtonView flatButtonView, @NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar, @NonNull FlatButtonView flatButtonView2, @NonNull TextTitle1View textTitle1View) {
        this.rootView = coordinatorLayout;
        this.action = primaryButtonView;
        this.appBar = topBarDefault;
        this.code = textInputView;
        this.forgotAction = flatButtonView;
        this.parent = constraintLayout;
        this.progressBar = progressBar;
        this.retryAction = flatButtonView2;
        this.title = textTitle1View;
    }

    @NonNull
    public static AuthEmailConfirmBinding bind(@NonNull View view) {
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.appBar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null) {
                i3 = C26106R.id.code;
                TextInputView textInputView = (TextInputView) ViewBindings.m41259a(view, i3);
                if (textInputView != null) {
                    i3 = C26106R.id.forgotAction;
                    FlatButtonView flatButtonView = (FlatButtonView) ViewBindings.m41259a(view, i3);
                    if (flatButtonView != null) {
                        i3 = C26106R.id.parent;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                        if (constraintLayout != null) {
                            i3 = C26106R.id.progress_bar;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                            if (progressBar != null) {
                                i3 = C26106R.id.retryAction;
                                FlatButtonView flatButtonView2 = (FlatButtonView) ViewBindings.m41259a(view, i3);
                                if (flatButtonView2 != null) {
                                    i3 = C26106R.id.title;
                                    TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                                    if (textTitle1View != null) {
                                        return new AuthEmailConfirmBinding((CoordinatorLayout) view, primaryButtonView, topBarDefault, textInputView, flatButtonView, constraintLayout, progressBar, flatButtonView2, textTitle1View);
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
    public static AuthEmailConfirmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthEmailConfirmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_email_confirm, viewGroup, false);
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
