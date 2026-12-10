package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kk */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public class C20786kk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C20166Mm f148104a;

    public C20786kk() {
        this(new C20166Mm());
    }

    @VisibleForTesting
    C20786kk(@NonNull C20166Mm c20166Mm) {
        this.f148104a = c20166Mm;
    }

    /* JADX INFO: renamed from: a */
    public void m132523a(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        long timeStamp = cellInfo.getTimeStamp();
        Long lValueOf = null;
        if (timeStamp > 0) {
            C20166Mm c20166Mm = this.f148104a;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jM130807c = c20166Mm.m130807c(timeStamp, timeUnit);
            if (jM130807c > 0 && jM130807c < TimeUnit.HOURS.toSeconds(1L)) {
                lValueOf = Long.valueOf(jM130807c);
            }
            if (lValueOf == null) {
                long jM130805a = this.f148104a.m130805a(timeStamp, timeUnit);
                if (jM130805a > 0 && jM130805a < TimeUnit.HOURS.toSeconds(1L)) {
                    lValueOf = Long.valueOf(jM130805a);
                }
            }
        }
        aVar.m131538a(lValueOf).m131540a(cellInfo.isRegistered());
    }
}
