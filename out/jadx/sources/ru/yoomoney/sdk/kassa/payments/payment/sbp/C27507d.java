package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import android.widget.ViewAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.d */
/* JADX INFO: loaded from: classes.dex */
public final class C27507d extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27506c f193098g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27507d(C27506c c27506c) {
        super(0);
        this.f193098g = c27506c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewAnimator viewAnimator = this.f193098g.f193080m;
        LoadingView loadingView = null;
        if (viewAnimator == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator = null;
        }
        LoadingView loadingView2 = this.f193098g.f193081n;
        if (loadingView2 == null) {
            Intrinsics.m151734B("loadingView");
        } else {
            loadingView = loadingView2;
        }
        C27269j.m167007a(viewAnimator, loadingView);
        return Unit.f175455a;
    }
}
