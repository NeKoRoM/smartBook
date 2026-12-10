package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gg */
/* JADX INFO: loaded from: classes11.dex */
public class ResultReceiverC20010Gg extends ResultReceiver {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f145273b = 0;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC19960Eg f145274a;

    public ResultReceiverC20010Gg(@NonNull Handler handler, @NonNull InterfaceC19960Eg interfaceC19960Eg) {
        super(handler);
        this.f145274a = interfaceC19960Eg;
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i3, Bundle bundle) {
        C19985Fg c19985FgM130308a;
        if (i3 == 1) {
            try {
                c19985FgM130308a = C19985Fg.m130308a(bundle.getByteArray("referrer"));
            } catch (Throwable unused) {
                c19985FgM130308a = null;
            }
            this.f145274a.mo130177a(c19985FgM130308a);
        }
    }
}
