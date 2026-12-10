package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u6 */
/* JADX INFO: loaded from: classes6.dex */
public class C21042u6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20052I8 f148855a;

    public C21042u6(@NonNull C20052I8 c20052i8) {
        this.f148855a = c20052i8;
    }

    /* JADX INFO: renamed from: a */
    public long m133096a() {
        long jM130473j = this.f148855a.m130473j();
        long j3 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
        if (jM130473j >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
            j3 = 1 + jM130473j;
        }
        this.f148855a.m130458a(j3);
        return j3;
    }
}
