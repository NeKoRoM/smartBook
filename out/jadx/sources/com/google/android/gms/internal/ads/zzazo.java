package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
final class zzazo implements Comparator {
    zzazo(zzazq zzazqVar) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzazu zzazuVar = (zzazu) obj;
        zzazu zzazuVar2 = (zzazu) obj2;
        int i3 = zzazuVar.zzc - zzazuVar2.zzc;
        return i3 != 0 ? i3 : Long.compare(zzazuVar.zza, zzazuVar2.zza);
    }
}
