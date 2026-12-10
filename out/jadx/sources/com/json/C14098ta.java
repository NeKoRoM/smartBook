package com.json;

import java.util.Date;

/* JADX INFO: renamed from: com.ironsource.ta */
/* JADX INFO: loaded from: classes8.dex */
public class C14098ta {

    /* JADX INFO: renamed from: a */
    private long f103654a = new Date().getTime();

    /* JADX INFO: renamed from: a */
    public static long m98377a(C14098ta c14098ta) {
        if (c14098ta == null) {
            return 0L;
        }
        return new Date().getTime() - c14098ta.f103654a;
    }
}
