package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
final class zzkb<FieldDescriptorType extends zzkd<FieldDescriptorType>> {
    private static final zzkb zzov = new zzkb(true);
    private boolean zzot;
    private boolean zzou = false;
    final zzmi<FieldDescriptorType, Object> zzos = zzmi.zzav(16);

    private zzkb() {
    }

    private zzkb(boolean z2) {
        zzbp();
    }

    static int zza(zznm zznmVar, int i3, Object obj) {
        int iZzab = zzjr.zzab(i3);
        if (zznmVar == zznm.zzxd) {
            zzkm.zzf((zzlq) obj);
            iZzab <<= 1;
        }
        return iZzab + zzb(zznmVar, obj);
    }

    private final Object zza(FieldDescriptorType fielddescriptortype) {
        Object obj = this.zzos.get(fielddescriptortype);
        return obj instanceof zzkt ? zzkt.zzdp() : obj;
    }

    static void zza(zzjr zzjrVar, zznm zznmVar, int i3, Object obj) throws IOException {
        if (zznmVar == zznm.zzxd) {
            zzlq zzlqVar = (zzlq) obj;
            zzkm.zzf(zzlqVar);
            zzjrVar.zzb(i3, 3);
            zzlqVar.zzb(zzjrVar);
            zzjrVar.zzb(i3, 4);
        }
        zzjrVar.zzb(i3, zznmVar.zzfk());
        switch (zzkc.zzox[zznmVar.ordinal()]) {
            case 1:
                zzjrVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzjrVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzjrVar.zzl(((Long) obj).longValue());
                break;
            case 4:
                zzjrVar.zzl(((Long) obj).longValue());
                break;
            case 5:
                zzjrVar.zzx(((Integer) obj).intValue());
                break;
            case 6:
                zzjrVar.zzn(((Long) obj).longValue());
                break;
            case 7:
                zzjrVar.zzaa(((Integer) obj).intValue());
                break;
            case 8:
                zzjrVar.zzc(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzlq) obj).zzb(zzjrVar);
                break;
            case 10:
                zzjrVar.zzb((zzlq) obj);
                break;
            case 11:
                if (!(obj instanceof zzjc)) {
                    zzjrVar.zzl((String) obj);
                } else {
                    zzjrVar.zza((zzjc) obj);
                }
                break;
            case 12:
                if (!(obj instanceof zzjc)) {
                    byte[] bArr = (byte[]) obj;
                    zzjrVar.zzd(bArr, 0, bArr.length);
                } else {
                    zzjrVar.zza((zzjc) obj);
                }
                break;
            case 13:
                zzjrVar.zzy(((Integer) obj).intValue());
                break;
            case 14:
                zzjrVar.zzaa(((Integer) obj).intValue());
                break;
            case 15:
                zzjrVar.zzn(((Long) obj).longValue());
                break;
            case 16:
                zzjrVar.zzz(((Integer) obj).intValue());
                break;
            case 17:
                zzjrVar.zzm(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof zzkn)) {
                    zzjrVar.zzx(((Integer) obj).intValue());
                } else {
                    zzjrVar.zzx(((zzkn) obj).zzcp());
                }
                break;
        }
    }

    private final void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzcs()) {
            zza(fielddescriptortype.zzcq(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                zza(fielddescriptortype.zzcq(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzkt) {
            this.zzou = true;
        }
        this.zzos.put(fielddescriptortype, obj);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    private static void zza(zznm zznmVar, Object obj) {
        zzkm.checkNotNull(obj);
        boolean z2 = true;
        boolean z3 = false;
        switch (zzkc.zzow[zznmVar.zzfj().ordinal()]) {
            case 1:
                z2 = obj instanceof Integer;
                z3 = z2;
                break;
            case 2:
                z2 = obj instanceof Long;
                z3 = z2;
                break;
            case 3:
                z2 = obj instanceof Float;
                z3 = z2;
                break;
            case 4:
                z2 = obj instanceof Double;
                z3 = z2;
                break;
            case 5:
                z2 = obj instanceof Boolean;
                z3 = z2;
                break;
            case 6:
                z2 = obj instanceof String;
                z3 = z2;
                break;
            case 7:
                if (!(obj instanceof zzjc) && !(obj instanceof byte[])) {
                    z2 = false;
                }
                z3 = z2;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzkn)) {
                    z2 = false;
                }
                z3 = z2;
                break;
            case 9:
                if (!(obj instanceof zzlq) && !(obj instanceof zzkt)) {
                    z2 = false;
                }
                z3 = z2;
                break;
        }
        if (!z3) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static int zzb(zzkd<?> zzkdVar, Object obj) {
        zznm zznmVarZzcq = zzkdVar.zzcq();
        int iZzcp = zzkdVar.zzcp();
        if (!zzkdVar.zzcs()) {
            return zza(zznmVarZzcq, iZzcp, obj);
        }
        int iZza = 0;
        if (zzkdVar.zzct()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iZza += zzb(zznmVarZzcq, it.next());
            }
            return zzjr.zzab(iZzcp) + iZza + zzjr.zzaj(iZza);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iZza += zza(zznmVarZzcq, iZzcp, it2.next());
        }
        return iZza;
    }

    private static int zzb(zznm zznmVar, Object obj) {
        switch (zzkc.zzox[zznmVar.ordinal()]) {
            case 1:
                return zzjr.zzb(((Double) obj).doubleValue());
            case 2:
                return zzjr.zzb(((Float) obj).floatValue());
            case 3:
                return zzjr.zzo(((Long) obj).longValue());
            case 4:
                return zzjr.zzp(((Long) obj).longValue());
            case 5:
                return zzjr.zzac(((Integer) obj).intValue());
            case 6:
                return zzjr.zzr(((Long) obj).longValue());
            case 7:
                return zzjr.zzaf(((Integer) obj).intValue());
            case 8:
                return zzjr.zzd(((Boolean) obj).booleanValue());
            case 9:
                return zzjr.zzd((zzlq) obj);
            case 10:
                return obj instanceof zzkt ? zzjr.zza((zzkt) obj) : zzjr.zzc((zzlq) obj);
            case 11:
                return obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzm((String) obj);
            case 12:
                return obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzc((byte[]) obj);
            case 13:
                return zzjr.zzad(((Integer) obj).intValue());
            case 14:
                return zzjr.zzag(((Integer) obj).intValue());
            case 15:
                return zzjr.zzs(((Long) obj).longValue());
            case 16:
                return zzjr.zzae(((Integer) obj).intValue());
            case 17:
                return zzjr.zzq(((Long) obj).longValue());
            case 18:
                return obj instanceof zzkn ? zzjr.zzah(((zzkn) obj).zzcp()) : zzjr.zzah(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean zzb(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.zzcr() == zznr.MESSAGE) {
            if (key.zzcs()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzlq) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof zzlq)) {
                    if (value instanceof zzkt) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzlq) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void zzc(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzkt) {
            value = zzkt.zzdp();
        }
        if (key.zzcs()) {
            Object objZza = zza(key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zze(it.next()));
            }
            this.zzos.put(key, objZza);
            return;
        }
        if (key.zzcr() != zznr.MESSAGE) {
            this.zzos.put(key, zze(value));
            return;
        }
        Object objZza2 = zza(key);
        if (objZza2 == null) {
            this.zzos.put(key, zze(value));
        } else {
            this.zzos.put(key, objZza2 instanceof zzlx ? key.zza((zzlx) objZza2, (zzlx) value) : key.zza(((zzlq) objZza2).zzcy(), (zzlq) value).zzdf());
        }
    }

    public static <T extends zzkd<T>> zzkb<T> zzcn() {
        return zzov;
    }

    private static int zzd(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzcr() != zznr.MESSAGE || key.zzcs() || key.zzct()) {
            return zzb((zzkd<?>) key, value);
        }
        return value instanceof zzkt ? zzjr.zzb(entry.getKey().zzcp(), (zzkt) value) : zzjr.zzb(entry.getKey().zzcp(), (zzlq) value);
    }

    private static Object zze(Object obj) {
        if (obj instanceof zzlx) {
            return ((zzlx) obj).zzef();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzkb zzkbVar = new zzkb();
        for (int i3 = 0; i3 < this.zzos.zzer(); i3++) {
            Map.Entry<K, Object> entryZzaw = this.zzos.zzaw(i3);
            zzkbVar.zza((zzkd) entryZzaw.getKey(), entryZzaw.getValue());
        }
        Iterator it = this.zzos.zzes().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzkbVar.zza((zzkd) entry.getKey(), entry.getValue());
        }
        zzkbVar.zzou = this.zzou;
        return zzkbVar;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> descendingIterator() {
        return this.zzou ? new zzkw(this.zzos.zzet().iterator()) : this.zzos.zzet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzkb) {
            return this.zzos.equals(((zzkb) obj).zzos);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzos.hashCode();
    }

    public final boolean isImmutable() {
        return this.zzot;
    }

    public final boolean isInitialized() {
        for (int i3 = 0; i3 < this.zzos.zzer(); i3++) {
            if (!zzb(this.zzos.zzaw(i3))) {
                return false;
            }
        }
        Iterator it = this.zzos.zzes().iterator();
        while (it.hasNext()) {
            if (!zzb((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzou ? new zzkw(this.zzos.entrySet().iterator()) : this.zzos.entrySet().iterator();
    }

    public final void zza(zzkb<FieldDescriptorType> zzkbVar) {
        for (int i3 = 0; i3 < zzkbVar.zzos.zzer(); i3++) {
            zzc(zzkbVar.zzos.zzaw(i3));
        }
        Iterator it = zzkbVar.zzos.zzes().iterator();
        while (it.hasNext()) {
            zzc((Map.Entry) it.next());
        }
    }

    public final void zzbp() {
        if (this.zzot) {
            return;
        }
        this.zzos.zzbp();
        this.zzot = true;
    }

    public final int zzco() {
        int iZzd = 0;
        for (int i3 = 0; i3 < this.zzos.zzer(); i3++) {
            iZzd += zzd(this.zzos.zzaw(i3));
        }
        Iterator it = this.zzos.zzes().iterator();
        while (it.hasNext()) {
            iZzd += zzd((Map.Entry) it.next());
        }
        return iZzd;
    }
}
