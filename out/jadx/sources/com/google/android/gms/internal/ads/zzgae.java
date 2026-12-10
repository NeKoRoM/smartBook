package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgae {
    public static ArrayList zza(int i3) {
        zzfyl.zza(i3, "initialArraySize");
        return new ArrayList(i3);
    }

    public static List zzb(List list, zzfwh zzfwhVar) {
        return list instanceof RandomAccess ? new zzgab(list, zzfwhVar) : new zzgad(list, zzfwhVar);
    }
}
