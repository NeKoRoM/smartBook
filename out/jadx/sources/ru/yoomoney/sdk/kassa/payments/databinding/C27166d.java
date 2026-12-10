package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ViewAnimator;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.gui.widget.ConfirmCodeInputView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.FlatButtonView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C27166d implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ViewAnimator f192296a;

    /* JADX INFO: renamed from: b */
    public final TextCaption2View f192297b;

    /* JADX INFO: renamed from: c */
    public final ConfirmCodeInputView f192298c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f192299d;

    /* JADX INFO: renamed from: e */
    public final ErrorView f192300e;

    /* JADX INFO: renamed from: f */
    public final LoadingView f192301f;

    /* JADX INFO: renamed from: g */
    public final FlatButtonView f192302g;

    /* JADX INFO: renamed from: h */
    public final ViewAnimator f192303h;

    /* JADX INFO: renamed from: i */
    public final TextTitle1View f192304i;

    /* JADX INFO: renamed from: j */
    public final DialogTopBar f192305j;

    /* JADX INFO: renamed from: k */
    public final FrameLayout f192306k;

    public C27166d(ViewAnimator viewAnimator, TextCaption2View textCaption2View, ConfirmCodeInputView confirmCodeInputView, LinearLayout linearLayout, ErrorView errorView, LoadingView loadingView, FlatButtonView flatButtonView, ViewAnimator viewAnimator2, TextTitle1View textTitle1View, DialogTopBar dialogTopBar, FrameLayout frameLayout) {
        this.f192296a = viewAnimator;
        this.f192297b = textCaption2View;
        this.f192298c = confirmCodeInputView;
        this.f192299d = linearLayout;
        this.f192300e = errorView;
        this.f192301f = loadingView;
        this.f192302g = flatButtonView;
        this.f192303h = viewAnimator2;
        this.f192304i = textTitle1View;
        this.f192305j = dialogTopBar;
        this.f192306k = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192296a;
    }
}
