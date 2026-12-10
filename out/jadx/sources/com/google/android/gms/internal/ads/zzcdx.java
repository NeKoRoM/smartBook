package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;

/* JADX INFO: loaded from: classes11.dex */
public final class zzcdx extends zzcdr implements zzhd {
    private static final AtomicInteger zzd = new AtomicInteger(0);
    private String zze;
    private final zzcce zzf;
    private boolean zzg;
    private final zzcdw zzh;
    private final zzcdb zzi;
    private ByteBuffer zzj;
    private boolean zzk;
    private final Object zzl;
    private final String zzm;
    private final int zzn;
    private boolean zzo;

    public zzcdx(zzccf zzccfVar, zzcce zzcceVar) {
        super(zzccfVar);
        this.zzf = zzcceVar;
        this.zzh = new zzcdw();
        this.zzi = new zzcdb();
        this.zzl = new Object();
        this.zzm = (String) zzfwo.zzd(zzccfVar != null ? zzccfVar.zzr() : null).zzb("");
        this.zzn = zzccfVar != null ? zzccfVar.zzf() : 0;
        zzd.incrementAndGet();
    }

    public static int zzi() {
        return zzd.get();
    }

    protected static final String zzv(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzf(str)));
    }

    private final void zzx() {
        int iZza = (int) this.zzh.zza();
        int iZza2 = (int) this.zzi.zza(this.zzj);
        int iPosition = this.zzj.position();
        int iRound = Math.round(iZza2 * (iPosition / iZza));
        int iZzs = zzcbw.zzs();
        int iZzu = zzcbw.zzu();
        String str = this.zze;
        zzn(str, zzv(str), iPosition, iZza, iRound, iZza2, iRound > 0, iZzs, iZzu);
    }

    @Override // com.google.android.gms.internal.ads.zzcdr, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzd.decrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.zzhd
    public final void zza(zzgd zzgdVar, zzgi zzgiVar, boolean z2, int i3) {
    }

    @Override // com.google.android.gms.internal.ads.zzhd
    public final void zzb(zzgd zzgdVar, zzgi zzgiVar, boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzhd
    public final void zzc(zzgd zzgdVar, zzgi zzgiVar, boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzhd
    public final void zzd(zzgd zzgdVar, zzgi zzgiVar, boolean z2) {
        if (zzgdVar instanceof zzgq) {
            this.zzh.zzb((zzgq) zzgdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdr
    public final void zzf() {
        this.zzg = true;
    }

    public final String zzk() {
        return this.zze;
    }

    public final ByteBuffer zzl() {
        synchronized (this.zzl) {
            try {
                ByteBuffer byteBuffer = this.zzj;
                if (byteBuffer != null && !this.zzk) {
                    byteBuffer.flip();
                    this.zzk = true;
                }
                this.zzg = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.zzj;
    }

    public final boolean zzm() {
        return this.zzo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:? -> B:23:0x00d6). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzcdr
    public final boolean zzt(String str) throws Throwable {
        String str2;
        this.zze = str;
        String str3 = "error";
        String strZzv = zzv(str);
        int i3 = 0;
        try {
            zzgl zzglVar = new zzgl();
            zzglVar.zzf(this.zzb);
            zzglVar.zzc(this.zzf.zzd);
            zzglVar.zzd(this.zzf.zze);
            zzglVar.zzb(true);
            zzglVar.zze(this);
            zzgd zzgdVarZza = zzglVar.zza();
            if (this.zzf.zzi) {
                zzgdVarZza = new zzccz(this.zza, zzgdVarZza, this.zzm, this.zzn, null, null);
            }
            zzgdVarZza.zzb(new zzgi(Uri.parse(str), 0L, -1L, null));
            zzccf zzccfVar = (zzccf) this.zzc.get();
            if (zzccfVar != null) {
                zzccfVar.zzt(strZzv, this);
            }
            Clock clockZzC = com.google.android.gms.ads.internal.zzv.zzC();
            long jCurrentTimeMillis = clockZzC.currentTimeMillis();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzI)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzH)).longValue();
            this.zzj = ByteBuffer.allocate(this.zzf.zzc);
            int i4 = Segment.SIZE;
            byte[] bArr = new byte[Segment.SIZE];
            long j3 = jCurrentTimeMillis;
            while (true) {
                int iZza = zzgdVarZza.zza(bArr, i3, Math.min(this.zzj.remaining(), i4));
                if (iZza == -1) {
                    this.zzo = true;
                    zzj(str, strZzv, (int) this.zzi.zza(this.zzj));
                    break;
                }
                synchronized (this.zzl) {
                    try {
                        if (!this.zzg) {
                            try {
                                this.zzj.put(bArr, 0, iZza);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                        try {
                            if (this.zzj.remaining() <= 0) {
                                zzx();
                                break;
                            }
                            str2 = 1;
                            try {
                                if (this.zzg) {
                                    throw new IOException("Precache abort at " + this.zzj.limit() + " bytes");
                                }
                                long jCurrentTimeMillis2 = clockZzC.currentTimeMillis();
                                if (jCurrentTimeMillis2 - j3 >= jLongValue) {
                                    zzx();
                                    j3 = jCurrentTimeMillis2;
                                }
                                if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000 * jLongValue2) {
                                    throw new IOException("Timeout exceeded. Limit: " + jLongValue2 + " sec");
                                }
                                str3 = str3;
                                i3 = 0;
                                i4 = Segment.SIZE;
                            } catch (Exception e3) {
                                e = e3;
                                String str4 = e.getClass().getCanonicalName() + StringUtils.PROCESS_POSTFIX_DELIMITER + e.getMessage();
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + str + " Exception: " + str4);
                                zzg(str, strZzv, str2, str4);
                                return false;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str2 = str3;
                            String str5 = e.getClass().getCanonicalName() + StringUtils.PROCESS_POSTFIX_DELIMITER + e.getMessage();
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + str + " Exception: " + str5);
                            zzg(str, strZzv, str2, str5);
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            }
            return true;
        } catch (Exception e5) {
            e = e5;
            str3 = str3;
        }
    }
}
