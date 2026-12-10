package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Kf */
/* JADX INFO: loaded from: classes10.dex */
public final class ResultReceiverC23589Kf extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24500uf f163501a;

    public ResultReceiverC23589Kf(Handler handler, InterfaceC24500uf interfaceC24500uf) {
        super(handler);
        this.f163501a = interfaceC24500uf;
    }

    /* JADX INFO: renamed from: a */
    public static void m144308a(ResultReceiver resultReceiver, C23445Ef c23445Ef) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("referrer", c23445Ef == null ? null : c23445Ef.m144109a());
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        if (i3 == 1) {
            C23445Ef c23445Ef = null;
            try {
                byte[] byteArray = bundle.getByteArray("referrer");
                if (byteArray != null && byteArray.length != 0) {
                    c23445Ef = new C23445Ef(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.f163501a.mo143952a(c23445Ef);
        }
    }
}
