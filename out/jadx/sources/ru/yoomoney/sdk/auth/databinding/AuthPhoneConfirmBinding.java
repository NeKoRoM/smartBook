package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.FlatButtonView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.ConfirmCodeInputView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes9.dex */
public final class AuthPhoneConfirmBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final Barrier barrier;

    @NonNull
    public final ConfirmCodeInputView confirmCodeCustom;

    @NonNull
    public final TextInputView confirmCodeDefault;

    @NonNull
    public final TextBodyView descriptionCustom;

    @NonNull
    public final TextBodyView descriptionDefault;

    @NonNull
    public final TextCaption2View errorCustom;

    @NonNull
    public final FlatButtonView forgotAction;

    @NonNull
    public final LinearLayout linearForRetryAction;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    public final FlatButtonView retryAction;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextTitle1View title;

    private AuthPhoneConfirmBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TopBarDefault topBarDefault, @NonNull Barrier barrier, @NonNull ConfirmCodeInputView confirmCodeInputView, @NonNull TextInputView textInputView, @NonNull TextBodyView textBodyView, @NonNull TextBodyView textBodyView2, @NonNull TextCaption2View textCaption2View, @NonNull FlatButtonView flatButtonView, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ProgressBar progressBar, @NonNull FlatButtonView flatButtonView2, @NonNull TextTitle1View textTitle1View) {
        this.rootView = constraintLayout;
        this.appBar = topBarDefault;
        this.barrier = barrier;
        this.confirmCodeCustom = confirmCodeInputView;
        this.confirmCodeDefault = textInputView;
        this.descriptionCustom = textBodyView;
        this.descriptionDefault = textBodyView2;
        this.errorCustom = textCaption2View;
        this.forgotAction = flatButtonView;
        this.linearForRetryAction = linearLayout;
        this.parent = constraintLayout2;
        this.progressBar = progressBar;
        this.retryAction = flatButtonView2;
        this.title = textTitle1View;
    }

    @NonNull
    public static AuthPhoneConfirmBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.barrier;
            Barrier barrier = (Barrier) ViewBindings.m41259a(view, i3);
            if (barrier != null) {
                i3 = C26106R.id.confirmCodeCustom;
                ConfirmCodeInputView confirmCodeInputView = (ConfirmCodeInputView) ViewBindings.m41259a(view, i3);
                if (confirmCodeInputView != null) {
                    i3 = C26106R.id.confirmCodeDefault;
                    TextInputView textInputView = (TextInputView) ViewBindings.m41259a(view, i3);
                    if (textInputView != null) {
                        i3 = C26106R.id.descriptionCustom;
                        TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                        if (textBodyView != null) {
                            i3 = C26106R.id.descriptionDefault;
                            TextBodyView textBodyView2 = (TextBodyView) ViewBindings.m41259a(view, i3);
                            if (textBodyView2 != null) {
                                i3 = C26106R.id.errorCustom;
                                TextCaption2View textCaption2View = (TextCaption2View) ViewBindings.m41259a(view, i3);
                                if (textCaption2View != null) {
                                    i3 = C26106R.id.forgotAction;
                                    FlatButtonView flatButtonView = (FlatButtonView) ViewBindings.m41259a(view, i3);
                                    if (flatButtonView != null) {
                                        i3 = C26106R.id.linearForRetryAction;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                                        if (linearLayout != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i3 = C26106R.id.progress_bar;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                            if (progressBar != null) {
                                                i3 = C26106R.id.retryAction;
                                                FlatButtonView flatButtonView2 = (FlatButtonView) ViewBindings.m41259a(view, i3);
                                                if (flatButtonView2 != null) {
                                                    i3 = C26106R.id.title;
                                                    TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                                                    if (textTitle1View != null) {
                                                        return new AuthPhoneConfirmBinding(constraintLayout, topBarDefault, barrier, confirmCodeInputView, textInputView, textBodyView, textBodyView2, textCaption2View, flatButtonView, linearLayout, constraintLayout, progressBar, flatButtonView2, textTitle1View);
                                                    }
                                                }
                                            }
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
    public static AuthPhoneConfirmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPhoneConfirmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_phone_confirm, viewGroup, false);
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
