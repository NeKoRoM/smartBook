package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public final class zzb {

    /* JADX INFO: renamed from: a */
    private static zza f85585a;

    /* JADX INFO: renamed from: a */
    static synchronized zza m78983a(Context context) {
        try {
            if (f85585a == null) {
                zzab zzabVar = new zzab(null);
                zzabVar.m78982b(new zzi(com.google.android.play.core.appupdate.internal.zzz.m78977a(context)));
                f85585a = zzabVar.m78981a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f85585a;
    }
}
