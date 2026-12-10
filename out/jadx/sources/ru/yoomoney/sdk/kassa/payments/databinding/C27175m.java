package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ViewAnimator;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.m */
/* JADX INFO: loaded from: classes9.dex */
public final class C27175m implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ViewAnimator f192337a;

    /* JADX INFO: renamed from: b */
    public final ErrorView f192338b;

    /* JADX INFO: renamed from: c */
    public final LoadingView f192339c;

    /* JADX INFO: renamed from: d */
    public final ViewAnimator f192340d;

    public C27175m(ViewAnimator viewAnimator, ErrorView errorView, LoadingView loadingView, ViewAnimator viewAnimator2) {
        this.f192337a = viewAnimator;
        this.f192338b = errorView;
        this.f192339c = loadingView;
        this.f192340d = viewAnimator2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192337a;
    }
}
