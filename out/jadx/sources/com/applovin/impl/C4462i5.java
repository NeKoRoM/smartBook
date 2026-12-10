package com.applovin.impl;

import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.i5 */
/* JADX INFO: loaded from: classes12.dex */
public class C4462i5 extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f55106a;

    public C4462i5(int i3) {
        this.f55106a = i3;
    }

    public C4462i5(String str, int i3) {
        super(str);
        this.f55106a = i3;
    }

    public C4462i5(String str, Throwable th, int i3) {
        super(str, th);
        this.f55106a = i3;
    }

    public C4462i5(Throwable th, int i3) {
        super(th);
        this.f55106a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m48695a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C4462i5) && ((C4462i5) cause).f55106a == 2008) {
                return true;
            }
        }
        return false;
    }
}
