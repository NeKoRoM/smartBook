package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k5 */
/* JADX INFO: loaded from: classes13.dex */
public class C20771k5 extends AbstractC20690h5 {
    public C20771k5(C20471Z3 c20471z3) {
        super(c20471z3);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20690h5
    /* JADX INFO: renamed from: a */
    public boolean mo132213a(@NonNull C20766k0 c20766k0, @NonNull C20023H4 c20023h4) {
        Bundle bundleM132428k = c20766k0.m132428k();
        m132212a().m131702a(bundleM132428k != null ? (ResultReceiver) bundleM132428k.getParcelable("com.yandex.metrica.impl.referrer.common.ReferrerResultReceiver") : null);
        return false;
    }
}
