package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ViewAnimator;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.f */
/* JADX INFO: loaded from: classes12.dex */
public final class C27168f implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ViewAnimator f192310a;

    /* JADX INFO: renamed from: b */
    public final ErrorView f192311b;

    /* JADX INFO: renamed from: c */
    public final LoadingView f192312c;

    /* JADX INFO: renamed from: d */
    public final ViewAnimator f192313d;

    public C27168f(ViewAnimator viewAnimator, ErrorView errorView, LoadingView loadingView, ViewAnimator viewAnimator2) {
        this.f192310a = viewAnimator;
        this.f192311b = errorView;
        this.f192312c = loadingView;
        this.f192313d = viewAnimator2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192310a;
    }
}
