package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.n */
/* JADX INFO: loaded from: classes13.dex */
public final class C27670n implements YmAlertDialog.DialogListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C27666m f193656a;

    public C27670n(C27666m c27666m) {
        this.f193656a = c27666m;
    }

    @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
    public final void onDismiss() {
        YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
    }

    @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
    public final void onNegativeClick() {
        YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
    }

    @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
    public final void onPositiveClick() {
        C27666m c27666m = this.f193656a;
        int i3 = C27666m.f193633n;
        c27666m.m167131a0().m167267j(AbstractC27646h.g.f193540a);
    }
}
