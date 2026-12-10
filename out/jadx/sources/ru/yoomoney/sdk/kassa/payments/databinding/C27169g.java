package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ViewAnimator;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.InformerView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.g */
/* JADX INFO: loaded from: classes13.dex */
public final class C27169g implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ViewAnimator f192314a;

    /* JADX INFO: renamed from: b */
    public final BankCardView f192315b;

    /* JADX INFO: renamed from: c */
    public final InformerView f192316c;

    /* JADX INFO: renamed from: d */
    public final ViewAnimator f192317d;

    /* JADX INFO: renamed from: e */
    public final DialogTopBar f192318e;

    /* JADX INFO: renamed from: f */
    public final PrimaryButtonView f192319f;

    public C27169g(ViewAnimator viewAnimator, BankCardView bankCardView, InformerView informerView, ViewAnimator viewAnimator2, DialogTopBar dialogTopBar, PrimaryButtonView primaryButtonView) {
        this.f192314a = viewAnimator;
        this.f192315b = bankCardView;
        this.f192316c = informerView;
        this.f192317d = viewAnimator2;
        this.f192318e = dialogTopBar;
        this.f192319f = primaryButtonView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192314a;
    }
}
