package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcea extends zzcdr implements zzcbv {
    public static final /* synthetic */ int zzd = 0;
    private zzcbw zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcdj zzi;
    private long zzj;
    private long zzk;

    public zzcea(zzccf zzccfVar, zzcce zzcceVar) {
        super(zzccfVar);
        zzces zzcesVar = new zzces(zzccfVar.getContext(), zzcceVar, (zzccf) this.zzc.get(), null);
        com.google.android.gms.ads.internal.util.client.zzm.zzi("ExoPlayerAdapter initialized.");
        this.zze = zzcesVar;
        zzcesVar.zzL(this);
    }

    protected static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzf(str)));
    }

    private static String zzd(String str, Exception exc) {
        return str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + exc.getClass().getCanonicalName() + StringUtils.PROCESS_POSTFIX_DELIMITER + exc.getMessage();
    }

    private final void zzx(long j3) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdz
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.zza.zzb();
            }
        }, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcbw zzcbwVar = this.zze;
        if (zzcbwVar != null) {
            zzcbwVar.zzL(null);
            this.zze.zzH();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzD(int i3, int i4) {
    }

    public final zzcbw zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzL(null);
        zzcbw zzcbwVar = this.zze;
        this.zze = null;
        return zzcbwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zzb() throws Throwable {
        String str;
        zzcea zzceaVar;
        zzcea zzceaVar2;
        zzcea zzceaVar3;
        long j3;
        String str2;
        zzcea zzceaVar4;
        long j4;
        String strZzc = zzc(this.zzf);
        try {
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzH)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzr)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbW)).booleanValue();
            try {
                synchronized (this) {
                    try {
                        if (com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis() - this.zzj > jLongValue) {
                            throw new IOException("Timeout reached. Limit: " + jLongValue + " ms");
                        }
                        if (this.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (!this.zzh) {
                            if (!this.zze.zzV()) {
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                            long jZzz = this.zze.zzz();
                            if (jZzz > 0) {
                                long jZzv = this.zze.zzv();
                                if (jZzv != this.zzk) {
                                    try {
                                        str2 = strZzc;
                                        try {
                                            zzo(this.zzf, strZzc, jZzv, jZzz, jZzv > 0, zBooleanValue ? this.zze.zzA() : -1L, zBooleanValue ? this.zze.zzx() : -1L, zBooleanValue ? this.zze.zzB() : -1L, zzcbw.zzs(), zzcbw.zzu());
                                            zzceaVar4 = this;
                                            j3 = jZzv;
                                            try {
                                                zzceaVar4.zzk = j3;
                                                j4 = jZzz;
                                                zzceaVar4 = zzceaVar4;
                                            } catch (Throwable th) {
                                                th = th;
                                                str = str2;
                                                zzceaVar = zzceaVar4;
                                                try {
                                                    throw th;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + zzceaVar.zzf + " Exception: " + e.getMessage());
                                                    com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                    release();
                                                    zzceaVar.zzg(zzceaVar.zzf, str, "error", zzd("error", e));
                                                    zzceaVar2 = zzceaVar;
                                                    com.google.android.gms.ads.internal.zzv.zzz().zzc(zzceaVar2.zzi);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            zzceaVar4 = this;
                                            str = str2;
                                            zzceaVar = zzceaVar4;
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str2 = strZzc;
                                        zzceaVar4 = this;
                                    }
                                } else {
                                    j3 = jZzv;
                                    str2 = strZzc;
                                    zzceaVar4 = this;
                                    j4 = jZzz;
                                }
                                if (j3 >= j4) {
                                    zzceaVar4.zzj(zzceaVar4.zzf, str2, j4);
                                    zzceaVar2 = zzceaVar4;
                                } else {
                                    long jZzw = zzceaVar4.zze.zzw();
                                    zzceaVar3 = zzceaVar4;
                                    if (jZzw >= jIntValue) {
                                        zzceaVar3 = zzceaVar4;
                                        if (j3 > 0) {
                                            zzceaVar2 = zzceaVar4;
                                        }
                                    }
                                }
                            } else {
                                zzceaVar3 = this;
                            }
                            zzceaVar3.zzx(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzI)).longValue());
                            return;
                        }
                        zzceaVar2 = this;
                        com.google.android.gms.ads.internal.zzv.zzz().zzc(zzceaVar2.zzi);
                    } catch (Throwable th4) {
                        th = th4;
                        str = strZzc;
                        zzceaVar = this;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                zzceaVar = zBooleanValue;
            }
        } catch (Exception e4) {
            e = e4;
            str = strZzc;
            zzceaVar = this;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzf() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzg(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzi(final boolean z2, final long j3) {
        final zzccf zzccfVar = (zzccf) this.zzc.get();
        if (zzccfVar != null) {
            zzcaj.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdy
                @Override // java.lang.Runnable
                public final void run() {
                    zzccfVar.zzv(z2, j3);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzk(String str, Exception exc) {
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Precache error", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzl(String str, Exception exc) {
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Precache exception", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzm(int i3) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzp(int i3) {
        this.zze.zzJ(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzq(int i3) {
        this.zze.zzK(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzr(int i3) {
        this.zze.zzM(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzs(int i3) {
        this.zze.zzN(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final boolean zzt(String str) {
        return zzu(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.zzccf] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcdr, com.google.android.gms.internal.ads.zzcea] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcea] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcdr] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.google.android.gms.internal.ads.zzcdr
    public final boolean zzu(String str, String[] strArr) throws Throwable {
        ?? r6;
        String str2;
        ?? r5;
        long j3;
        ?? r7;
        ?? r8;
        String str3;
        long j4;
        ?? r15 = this;
        ?? r13 = str;
        r15.zzf = r13;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i3 = 0; i3 < strArr.length; i3++) {
                uriArr[i3] = Uri.parse(strArr[i3]);
            }
            r15.zze.zzF(uriArr, r15.zzb);
            ?? r2 = (zzccf) r15.zzc.get();
            if (r2 != 0) {
                r2.zzt(strZzc, r15);
            }
            Clock clockZzC = com.google.android.gms.ads.internal.zzv.zzC();
            long jCurrentTimeMillis = clockZzC.currentTimeMillis();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzI)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzH)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzr)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbW)).booleanValue();
            long j5 = -1;
            long j6 = jIntValue;
            r13 = r13;
            r15 = r15;
            while (true) {
                synchronized (this) {
                    try {
                        if (clockZzC.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                            throw new IOException("Timeout reached. Limit: " + jLongValue2 + " ms");
                        }
                        if (r15.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (!r15.zzh) {
                            if (!r15.zze.zzV()) {
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                            long jZzz = r15.zze.zzz();
                            if (jZzz > 0) {
                                long jZzv = r15.zze.zzv();
                                if (jZzv != j5) {
                                    try {
                                        long j7 = jZzz;
                                        str3 = strZzc;
                                        try {
                                            zzo(str, strZzc, jZzv, j7, jZzv > 0, zBooleanValue ? r15.zze.zzA() : -1L, zBooleanValue ? r15.zze.zzx() : -1L, zBooleanValue ? r15.zze.zzB() : -1L, zzcbw.zzs(), zzcbw.zzu());
                                            j5 = jZzv;
                                            j4 = jZzz;
                                            r7 = j7;
                                        } catch (Throwable th) {
                                            th = th;
                                            r5 = this;
                                            r6 = str;
                                            str2 = str3;
                                            try {
                                                throw th;
                                            } catch (Exception e3) {
                                                e = e3;
                                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + r6 + " Exception: " + e.getMessage());
                                                com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                release();
                                                r5.zzg(r6, str2, "error", zzd("error", e));
                                                return false;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str3 = strZzc;
                                    }
                                } else {
                                    str3 = strZzc;
                                    j4 = jZzz;
                                    r7 = j6;
                                }
                                r8 = (jZzv > j4 ? 1 : (jZzv == j4 ? 0 : -1));
                                if (r8 >= 0) {
                                    zzj(str, str3, j4);
                                } else {
                                    try {
                                        zzcea zzceaVar = this;
                                        r7 = str;
                                        str2 = str3;
                                        if (zzceaVar.zze.zzw() < j6 || jZzv <= 0) {
                                            r8 = zzceaVar;
                                            j3 = j6;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r5 = r8;
                                        r6 = r7;
                                        throw th;
                                    }
                                }
                            } else {
                                j3 = j6;
                                jLongValue2 = jLongValue2;
                                r7 = r13;
                                str2 = strZzc;
                                r8 = r15;
                            }
                            try {
                                r8.wait(jLongValue);
                            } catch (InterruptedException unused) {
                                throw new IOException("Wait interrupted.");
                            }
                        }
                        return true;
                    } catch (Throwable th4) {
                        th = th4;
                        r6 = r13;
                        str2 = strZzc;
                        r5 = r15;
                    }
                }
                return true;
                jLongValue = jLongValue;
                r15 = r8;
                r13 = r7;
                strZzc = str2;
                j6 = j3;
                jLongValue2 = jLongValue2;
            }
        } catch (Exception e4) {
            e = e4;
            r6 = r13;
            str2 = strZzc;
            r5 = r15;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbv
    public final void zzv() {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final boolean zzw(String str, String[] strArr, zzcdj zzcdjVar) {
        this.zzf = str;
        this.zzi = zzcdjVar;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i3 = 0; i3 < strArr.length; i3++) {
                uriArr[i3] = Uri.parse(strArr[i3]);
            }
            this.zze.zzF(uriArr, this.zzb);
            zzccf zzccfVar = (zzccf) this.zzc.get();
            if (zzccfVar != null) {
                zzccfVar.zzt(strZzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            this.zzk = -1L;
            zzx(0L);
            return true;
        } catch (Exception e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + str + " Exception: " + e3.getMessage());
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e3, "VideoStreamExoPlayerCache.preload");
            release();
            zzg(str, strZzc, "error", zzd("error", e3));
            return false;
        }
    }
}
