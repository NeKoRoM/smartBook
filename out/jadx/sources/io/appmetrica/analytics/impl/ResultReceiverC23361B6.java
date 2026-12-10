package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B6 */
/* JADX INFO: loaded from: classes5.dex */
public final class ResultReceiverC23361B6 extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23336A6 f162992a;

    public ResultReceiverC23361B6(Handler handler, InterfaceC23336A6 interfaceC23336A6) {
        super(handler);
        this.f162992a = interfaceC23336A6;
    }

    /* JADX INFO: renamed from: a */
    public static void m143975a(ResultReceiver resultReceiver, EnumC23594Kk enumC23594Kk, C24149h4 c24149h4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("startup_error_key_code", enumC23594Kk.f163508a);
            c24149h4.m145238b(bundle);
            resultReceiver.send(2, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m143976a(ResultReceiver resultReceiver, C24149h4 c24149h4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            c24149h4.m145238b(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f162992a.mo143934a(i3, bundle);
    }
}
