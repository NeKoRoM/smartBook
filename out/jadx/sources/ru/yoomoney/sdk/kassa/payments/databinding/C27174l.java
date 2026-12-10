package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ViewAnimator;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.l */
/* JADX INFO: loaded from: classes7.dex */
public final class C27174l implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ViewAnimator f192333a;

    /* JADX INFO: renamed from: b */
    public final ErrorView f192334b;

    /* JADX INFO: renamed from: c */
    public final LoadingView f192335c;

    /* JADX INFO: renamed from: d */
    public final ViewAnimator f192336d;

    public C27174l(ViewAnimator viewAnimator, ErrorView errorView, LoadingView loadingView, ViewAnimator viewAnimator2) {
        this.f192333a = viewAnimator;
        this.f192334b = errorView;
        this.f192335c = loadingView;
        this.f192336d = viewAnimator2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192333a;
    }
}
