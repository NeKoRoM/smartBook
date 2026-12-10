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
import ru.yoomoney.sdk.auth.p464ui.PasswordInputView;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.auth.view.ValidateTextView;
import ru.yoomoney.sdk.gui.widget.ContentScrollView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;

/* JADX INFO: loaded from: classes10.dex */
public final class AuthPasswordCreateBinding implements ViewBinding {

    @NonNull
    public final PrimaryButtonView action;

    @NonNull
    public final TextCaption2View agreement;

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final PasswordInputView passwordFirst;

    @NonNull
    public final PasswordInputView passwordSecond;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ContentScrollView scroll;

    @NonNull
    public final ValidateTextView validateLength;

    @NonNull
    public final ValidateTextView validateLetters;

    @NonNull
    public final ValidateTextView validateNumbersContains;

    private AuthPasswordCreateBinding(@NonNull LinearLayout linearLayout, @NonNull PrimaryButtonView primaryButtonView, @NonNull TextCaption2View textCaption2View, @NonNull TopBarDefault topBarDefault, @NonNull ConstraintLayout constraintLayout, @NonNull PasswordInputView passwordInputView, @NonNull PasswordInputView passwordInputView2, @NonNull ProgressBar progressBar, @NonNull ContentScrollView contentScrollView, @NonNull ValidateTextView validateTextView, @NonNull ValidateTextView validateTextView2, @NonNull ValidateTextView validateTextView3) {
        this.rootView = linearLayout;
        this.action = primaryButtonView;
        this.agreement = textCaption2View;
        this.appBar = topBarDefault;
        this.parent = constraintLayout;
        this.passwordFirst = passwordInputView;
        this.passwordSecond = passwordInputView2;
        this.progressBar = progressBar;
        this.scroll = contentScrollView;
        this.validateLength = validateTextView;
        this.validateLetters = validateTextView2;
        this.validateNumbersContains = validateTextView3;
    }

    @NonNull
    public static AuthPasswordCreateBinding bind(@NonNull View view) {
        int i3 = C26106R.id.action;
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
        if (primaryButtonView != null) {
            i3 = C26106R.id.agreement;
            TextCaption2View textCaption2View = (TextCaption2View) ViewBindings.m41259a(view, i3);
            if (textCaption2View != null) {
                i3 = C26106R.id.appBar;
                TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
                if (topBarDefault != null) {
                    i3 = C26106R.id.parent;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                    if (constraintLayout != null) {
                        i3 = C26106R.id.passwordFirst;
                        PasswordInputView passwordInputView = (PasswordInputView) ViewBindings.m41259a(view, i3);
                        if (passwordInputView != null) {
                            i3 = C26106R.id.passwordSecond;
                            PasswordInputView passwordInputView2 = (PasswordInputView) ViewBindings.m41259a(view, i3);
                            if (passwordInputView2 != null) {
                                i3 = C26106R.id.progress_bar;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                if (progressBar != null) {
                                    i3 = C26106R.id.scroll;
                                    ContentScrollView contentScrollView = (ContentScrollView) ViewBindings.m41259a(view, i3);
                                    if (contentScrollView != null) {
                                        i3 = C26106R.id.validateLength;
                                        ValidateTextView validateTextView = (ValidateTextView) ViewBindings.m41259a(view, i3);
                                        if (validateTextView != null) {
                                            i3 = C26106R.id.validateLetters;
                                            ValidateTextView validateTextView2 = (ValidateTextView) ViewBindings.m41259a(view, i3);
                                            if (validateTextView2 != null) {
                                                i3 = C26106R.id.validateNumbersContains;
                                                ValidateTextView validateTextView3 = (ValidateTextView) ViewBindings.m41259a(view, i3);
                                                if (validateTextView3 != null) {
                                                    return new AuthPasswordCreateBinding((LinearLayout) view, primaryButtonView, textCaption2View, topBarDefault, constraintLayout, passwordInputView, passwordInputView2, progressBar, contentScrollView, validateTextView, validateTextView2, validateTextView3);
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
    public static AuthPasswordCreateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPasswordCreateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_password_create, viewGroup, false);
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
