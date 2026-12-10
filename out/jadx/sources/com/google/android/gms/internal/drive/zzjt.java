package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzjt implements zzns {
    private final zzjr zznx;

    private zzjt(zzjr zzjrVar) {
        zzjr zzjrVar2 = (zzjr) zzkm.zza(zzjrVar, "output");
        this.zznx = zzjrVar2;
        zzjrVar2.zzoh = this;
    }

    public static zzjt zza(zzjr zzjrVar) {
        zzjt zzjtVar = zzjrVar.zzoh;
        return zzjtVar != null ? zzjtVar : new zzjt(zzjrVar);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, double d3) throws IOException {
        this.zznx.zza(i3, d3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, float f3) throws IOException {
        this.zznx.zza(i3, f3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, long j3) throws IOException {
        this.zznx.zza(i3, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, zzjc zzjcVar) throws IOException {
        this.zznx.zza(i3, zzjcVar);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final <K, V> void zza(int i3, zzlj<K, V> zzljVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zznx.zzb(i3, 2);
            this.zznx.zzy(zzli.zza(zzljVar, entry.getKey(), entry.getValue()));
            zzli.zza(this.zznx, zzljVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, Object obj) throws IOException {
        if (obj instanceof zzjc) {
            this.zznx.zzb(i3, (zzjc) obj);
        } else {
            this.zznx.zza(i3, (zzlq) obj);
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, Object obj, zzmf zzmfVar) throws IOException {
        this.zznx.zza(i3, (zzlq) obj, zzmfVar);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, String str) throws IOException {
        this.zznx.zza(i3, str);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, List<String> list) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzkz)) {
            while (i4 < list.size()) {
                this.zznx.zza(i3, list.get(i4));
                i4++;
            }
            return;
        }
        zzkz zzkzVar = (zzkz) list;
        while (i4 < list.size()) {
            Object objZzao = zzkzVar.zzao(i4);
            if (objZzao instanceof String) {
                this.zznx.zza(i3, (String) objZzao);
            } else {
                this.zznx.zza(i3, (zzjc) objZzao);
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, List<?> list, zzmf zzmfVar) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            zza(i3, list.get(i4), zzmfVar);
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zza(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzc(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzac = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzac += zzjr.zzac(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzac);
        while (i4 < list.size()) {
            this.zznx.zzx(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzak(int i3) throws IOException {
        this.zznx.zzb(i3, 3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzal(int i3) throws IOException {
        this.zznx.zzb(i3, 4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, long j3) throws IOException {
        this.zznx.zzb(i3, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, Object obj, zzmf zzmfVar) throws IOException {
        zzjr zzjrVar = this.zznx;
        zzjrVar.zzb(i3, 3);
        zzmfVar.zza((zzlq) obj, zzjrVar.zzoh);
        zzjrVar.zzb(i3, 4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, List<zzjc> list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.zznx.zza(i3, list.get(i4));
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, List<?> list, zzmf zzmfVar) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            zzb(i3, list.get(i4), zzmfVar);
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzf(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzaf = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzaf += zzjr.zzaf(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzaf);
        while (i4 < list.size()) {
            this.zznx.zzaa(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzb(int i3, boolean z2) throws IOException {
        this.zznx.zzb(i3, z2);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzc(int i3, int i4) throws IOException {
        this.zznx.zzc(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzc(int i3, long j3) throws IOException {
        this.zznx.zzc(i3, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzc(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zza(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzo = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzo += zzjr.zzo(list.get(i5).longValue());
        }
        this.zznx.zzy(iZzo);
        while (i4 < list.size()) {
            this.zznx.zzl(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final int zzcd() {
        return zzkk.zze.zzsi;
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzd(int i3, int i4) throws IOException {
        this.zznx.zzd(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzd(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zza(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzp = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzp += zzjr.zzp(list.get(i5).longValue());
        }
        this.zznx.zzy(iZzp);
        while (i4 < list.size()) {
            this.zznx.zzl(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zze(int i3, int i4) throws IOException {
        this.zznx.zze(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zze(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzc(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzr = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzr += zzjr.zzr(list.get(i5).longValue());
        }
        this.zznx.zzy(iZzr);
        while (i4 < list.size()) {
            this.zznx.zzn(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzf(int i3, int i4) throws IOException {
        this.zznx.zzf(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzf(int i3, List<Float> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zza(i3, list.get(i4).floatValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzb = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzb += zzjr.zzb(list.get(i5).floatValue());
        }
        this.zznx.zzy(iZzb);
        while (i4 < list.size()) {
            this.zznx.zza(list.get(i4).floatValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzg(int i3, List<Double> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zza(i3, list.get(i4).doubleValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzb = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzb += zzjr.zzb(list.get(i5).doubleValue());
        }
        this.zznx.zzy(iZzb);
        while (i4 < list.size()) {
            this.zznx.zza(list.get(i4).doubleValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzh(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzc(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzah = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzah += zzjr.zzah(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzah);
        while (i4 < list.size()) {
            this.zznx.zzx(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzi(int i3, long j3) throws IOException {
        this.zznx.zza(i3, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzi(int i3, List<Boolean> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzb(i3, list.get(i4).booleanValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzd = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzd += zzjr.zzd(list.get(i5).booleanValue());
        }
        this.zznx.zzy(iZzd);
        while (i4 < list.size()) {
            this.zznx.zzc(list.get(i4).booleanValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzj(int i3, long j3) throws IOException {
        this.zznx.zzc(i3, j3);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzj(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzd(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzad = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzad += zzjr.zzad(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzad);
        while (i4 < list.size()) {
            this.zznx.zzy(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzk(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzf(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzag += zzjr.zzag(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzag);
        while (i4 < list.size()) {
            this.zznx.zzaa(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzl(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzc(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzs = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzs += zzjr.zzs(list.get(i5).longValue());
        }
        this.zznx.zzy(iZzs);
        while (i4 < list.size()) {
            this.zznx.zzn(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzm(int i3, int i4) throws IOException {
        this.zznx.zzf(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzm(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zze(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzae = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzae += zzjr.zzae(list.get(i5).intValue());
        }
        this.zznx.zzy(iZzae);
        while (i4 < list.size()) {
            this.zznx.zzz(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzn(int i3, int i4) throws IOException {
        this.zznx.zzc(i3, i4);
    }

    @Override // com.google.android.gms.internal.drive.zzns
    public final void zzn(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.zznx.zzb(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.zznx.zzb(i3, 2);
        int iZzq = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iZzq += zzjr.zzq(list.get(i5).longValue());
        }
        this.zznx.zzy(iZzq);
        while (i4 < list.size()) {
            this.zznx.zzm(list.get(i4).longValue());
            i4++;
        }
    }
}
