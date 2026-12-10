package com.google.android.gms.internal.drive;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class zzlc extends zzla {
    private static final Class<?> zzto = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzlc() {
        super();
    }

    private static <E> List<E> zzb(Object obj, long j3) {
        return (List) zznd.zzo(obj, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzla
    final void zza(Object obj, long j3) {
        Object objUnmodifiableList;
        List list = (List) zznd.zzo(obj, j3);
        if (list instanceof zzkz) {
            objUnmodifiableList = ((zzkz) list).zzds();
        } else {
            if (zzto.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzmc) && (list instanceof zzkp)) {
                zzkp zzkpVar = (zzkp) list;
                if (zzkpVar.zzbo()) {
                    zzkpVar.zzbp();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zznd.zza(obj, j3, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.drive.zzla
    final <E> void zza(Object obj, Object obj2, long j3) {
        List list;
        List list2;
        List listZzr;
        List listZzb = zzb(obj2, j3);
        int size = listZzb.size();
        List listZzb2 = zzb(obj, j3);
        if (listZzb2.isEmpty()) {
            if (listZzb2 instanceof zzkz) {
                listZzr = new zzky(size);
            } else {
                listZzr = ((listZzb2 instanceof zzmc) && (listZzb2 instanceof zzkp)) ? ((zzkp) listZzb2).zzr(size) : new ArrayList(size);
            }
            zznd.zza(obj, j3, listZzr);
            list2 = listZzr;
        } else {
            if (zzto.isAssignableFrom(listZzb2.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb2.size() + size);
                arrayList.addAll(listZzb2);
                zznd.zza(obj, j3, arrayList);
                list = arrayList;
            } else if (listZzb2 instanceof zzna) {
                zzky zzkyVar = new zzky(listZzb2.size() + size);
                zzkyVar.addAll((zzna) listZzb2);
                zznd.zza(obj, j3, zzkyVar);
                list = zzkyVar;
            } else {
                boolean z2 = listZzb2 instanceof zzmc;
                list2 = listZzb2;
                if (z2) {
                    boolean z3 = listZzb2 instanceof zzkp;
                    list2 = listZzb2;
                    if (z3) {
                        zzkp zzkpVar = (zzkp) listZzb2;
                        list2 = listZzb2;
                        if (!zzkpVar.zzbo()) {
                            zzkp<E> zzkpVarZzr = zzkpVar.zzr(listZzb2.size() + size);
                            zznd.zza(obj, j3, zzkpVarZzr);
                            list2 = zzkpVarZzr;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = listZzb.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzb);
        }
        if (size2 > 0) {
            listZzb = list2;
        }
        zznd.zza(obj, j3, listZzb);
    }
}
