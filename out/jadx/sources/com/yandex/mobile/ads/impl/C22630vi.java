package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vi */
/* JADX INFO: loaded from: classes8.dex */
public final class C22630vi implements y61 {

    /* JADX INFO: renamed from: a */
    private final AbstractC22006li f159882a;

    /* JADX INFO: renamed from: b */
    protected final C21937kk f159883b;

    public C22630vi(ae0 ae0Var, C21937kk c21937kk) {
        this.f159882a = ae0Var;
        this.f159883b = c21937kk;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        r12 = r3.m142713d();
        r0 = r3.m142712c();
     */
    @Override // com.yandex.mobile.ads.impl.y61
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d71 mo142008a(kj1<?> kj1Var) throws sa2 {
        IOException iOException;
        xd0 xd0Var;
        byte[] bArr;
        xd0 xd0VarMo133932a;
        int iM142713d;
        List<hb0> listM142712c;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                xd0VarMo133932a = this.f159882a.mo133932a(kj1Var, sd0.m140695a(kj1Var.m138248c()));
                try {
                    break;
                } catch (IOException e3) {
                    bArr = null;
                    xd0Var = xd0VarMo133932a;
                    iOException = e3;
                }
            } catch (IOException e4) {
                iOException = e4;
                xd0Var = null;
                bArr = null;
            }
            l71.m138488a(kj1Var, l71.m138486a(kj1Var, iOException, jElapsedRealtime, xd0Var, bArr));
        }
        if (iM142713d == 304) {
            return l71.m138485a(kj1Var, SystemClock.elapsedRealtime() - jElapsedRealtime, listM142712c);
        }
        InputStream inputStreamM142710a = xd0VarMo133932a.m142710a();
        byte[] bArrM138489a = inputStreamM142710a != null ? l71.m138489a(inputStreamM142710a, xd0VarMo133932a.m142711b(), this.f159883b) : new byte[0];
        l71.m138487a(SystemClock.elapsedRealtime() - jElapsedRealtime, kj1Var, bArrM138489a, iM142713d);
        if (iM142713d < 200 || iM142713d > 299) {
            throw new IOException();
        }
        return new d71(iM142713d, bArrM138489a, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listM142712c);
    }
}
