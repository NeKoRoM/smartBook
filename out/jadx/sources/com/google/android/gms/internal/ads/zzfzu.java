package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfzu {
    public static Object zza(Iterable iterable, Object obj) {
        zzgbj zzgbjVar = new zzgbj((zzgbk) iterable);
        return zzgbjVar.hasNext() ? zzgbjVar.next() : obj;
    }

    public static boolean zzb(Iterable iterable, zzfwr zzfwrVar) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            zzfwrVar.getClass();
            return zzd((List) iterable, zzfwrVar);
        }
        Iterator it = iterable.iterator();
        zzfwrVar.getClass();
        boolean z2 = false;
        while (it.hasNext()) {
            if (zzfwrVar.zza(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    private static void zzc(List list, zzfwr zzfwrVar, int i3, int i4) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i4) {
                break;
            } else if (zzfwrVar.zza(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i4--;
            if (i4 < i3) {
                return;
            } else {
                list.remove(i4);
            }
        }
    }

    private static boolean zzd(List list, zzfwr zzfwrVar) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < list.size()) {
            Object obj = list.get(i3);
            if (!zzfwrVar.zza(obj)) {
                if (i3 > i4) {
                    try {
                        list.set(i4, obj);
                    } catch (IllegalArgumentException unused) {
                        zzc(list, zzfwrVar, i4, i3);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        zzc(list, zzfwrVar, i4, i3);
                        return true;
                    }
                }
                i4++;
            }
            i3++;
        }
        list.subList(i4, list.size()).clear();
        return i3 != i4;
    }
}
