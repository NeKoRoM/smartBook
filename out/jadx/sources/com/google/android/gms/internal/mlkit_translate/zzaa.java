package com.google.android.gms.internal.mlkit_translate;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaa {
    static Object zza(@CheckForNull Object obj, int i3) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i3);
    }

    static Object[] zzb(Object[] objArr, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            zza(objArr[i4], i4);
        }
        return objArr;
    }
}
