package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
interface zzns {
    void zza(int i3, double d3) throws IOException;

    void zza(int i3, float f3) throws IOException;

    void zza(int i3, long j3) throws IOException;

    void zza(int i3, zzjc zzjcVar) throws IOException;

    <K, V> void zza(int i3, zzlj<K, V> zzljVar, Map<K, V> map) throws IOException;

    void zza(int i3, Object obj) throws IOException;

    void zza(int i3, Object obj, zzmf zzmfVar) throws IOException;

    void zza(int i3, String str) throws IOException;

    void zza(int i3, List<String> list) throws IOException;

    void zza(int i3, List<?> list, zzmf zzmfVar) throws IOException;

    void zza(int i3, List<Integer> list, boolean z2) throws IOException;

    @Deprecated
    void zzak(int i3) throws IOException;

    @Deprecated
    void zzal(int i3) throws IOException;

    void zzb(int i3, long j3) throws IOException;

    @Deprecated
    void zzb(int i3, Object obj, zzmf zzmfVar) throws IOException;

    void zzb(int i3, List<zzjc> list) throws IOException;

    @Deprecated
    void zzb(int i3, List<?> list, zzmf zzmfVar) throws IOException;

    void zzb(int i3, List<Integer> list, boolean z2) throws IOException;

    void zzb(int i3, boolean z2) throws IOException;

    void zzc(int i3, int i4) throws IOException;

    void zzc(int i3, long j3) throws IOException;

    void zzc(int i3, List<Long> list, boolean z2) throws IOException;

    int zzcd();

    void zzd(int i3, int i4) throws IOException;

    void zzd(int i3, List<Long> list, boolean z2) throws IOException;

    void zze(int i3, int i4) throws IOException;

    void zze(int i3, List<Long> list, boolean z2) throws IOException;

    void zzf(int i3, int i4) throws IOException;

    void zzf(int i3, List<Float> list, boolean z2) throws IOException;

    void zzg(int i3, List<Double> list, boolean z2) throws IOException;

    void zzh(int i3, List<Integer> list, boolean z2) throws IOException;

    void zzi(int i3, long j3) throws IOException;

    void zzi(int i3, List<Boolean> list, boolean z2) throws IOException;

    void zzj(int i3, long j3) throws IOException;

    void zzj(int i3, List<Integer> list, boolean z2) throws IOException;

    void zzk(int i3, List<Integer> list, boolean z2) throws IOException;

    void zzl(int i3, List<Long> list, boolean z2) throws IOException;

    void zzm(int i3, int i4) throws IOException;

    void zzm(int i3, List<Integer> list, boolean z2) throws IOException;

    void zzn(int i3, int i4) throws IOException;

    void zzn(int i3, List<Long> list, boolean z2) throws IOException;
}
