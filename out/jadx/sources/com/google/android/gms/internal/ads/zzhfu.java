package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class zzhfu {
    static HashSet zza(int i3) {
        return new HashSet(zzd(i3));
    }

    public static LinkedHashMap zzb(int i3) {
        return new LinkedHashMap(zzd(i3));
    }

    public static List zzc(int i3) {
        return i3 == 0 ? Collections.emptyList() : new ArrayList(i3);
    }

    private static int zzd(int i3) {
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
