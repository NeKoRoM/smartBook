package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzvn implements zzzb, zzug {
    final /* synthetic */ zzvs zza;
    private final Uri zzc;
    private final zzhc zzd;
    private final zzvh zze;
    private final zzacu zzf;
    private final zzdf zzg;
    private volatile boolean zzi;
    private long zzk;

    @Nullable
    private zzadx zzm;
    private boolean zzn;
    private final zzadn zzh = new zzadn();
    private boolean zzj = true;
    private final long zzb = zzui.zza();
    private zzgi zzl = zzi(0);

    public zzvn(zzvs zzvsVar, Uri uri, zzgd zzgdVar, zzvh zzvhVar, zzacu zzacuVar, zzdf zzdfVar) {
        this.zza = zzvsVar;
        this.zzc = uri;
        this.zzd = new zzhc(zzgdVar);
        this.zze = zzvhVar;
        this.zzf = zzacuVar;
        this.zzg = zzdfVar;
    }

    static /* bridge */ /* synthetic */ void zzf(zzvn zzvnVar, long j3, long j4) {
        zzvnVar.zzh.zza = j3;
        zzvnVar.zzk = j4;
        zzvnVar.zzj = true;
        zzvnVar.zzn = false;
    }

    private final zzgi zzi(long j3) {
        zzgg zzggVar = new zzgg();
        zzggVar.zzd(this.zzc);
        zzggVar.zzc(j3);
        zzggVar.zza(6);
        zzggVar.zzb(zzvs.zzb);
        return zzggVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzug
    public final void zza(zzed zzedVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(zzvs.zzr(this.zza, true), this.zzk);
        int iZzb = zzedVar.zzb();
        zzadx zzadxVar = this.zzm;
        zzadxVar.getClass();
        zzadxVar.zzq(zzedVar, iZzb);
        zzadxVar.zzs(jMax, 1, iZzb, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzzb
    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01dc */
    @Override // com.google.android.gms.internal.ads.zzzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh() throws Throwable {
        boolean z2;
        int i3;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i4;
        zzn zznVar;
        int i5;
        int i6;
        int i7;
        int i8;
        while (!this.zzi) {
            try {
                long j3 = this.zzh.zza;
                zzgi zzgiVarZzi = zzi(j3);
                this.zzl = zzgiVarZzi;
                long jZzb = this.zzd.zzb(zzgiVarZzi);
                if (this.zzi) {
                    zzvh zzvhVar = this.zze;
                    if (zzvhVar.zzb() != -1) {
                        this.zzh.zza = zzvhVar.zzb();
                    }
                    zzgf.zza(this.zzd);
                    return;
                }
                if (jZzb != -1) {
                    jZzb += j3;
                    zzvs.zzC(this.zza);
                }
                long j4 = jZzb;
                zzvs zzvsVar = this.zza;
                Map mapZze = this.zzd.zze();
                List list = (List) mapZze.get("icy-br");
                if (list != null) {
                    String str4 = (String) list.get(0);
                    try {
                        i8 = Integer.parseInt(str4) * 1000;
                        if (i8 > 0) {
                            i3 = i8;
                            z2 = true;
                        } else {
                            try {
                                zzdt.zzf("IcyHeaders", "Invalid bitrate: " + str4);
                                z2 = false;
                                i3 = -1;
                            } catch (NumberFormatException unused) {
                                zzdt.zzf("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str4)));
                                i3 = i8;
                                z2 = false;
                            }
                        }
                    } catch (NumberFormatException unused2) {
                        i8 = -1;
                    }
                } else {
                    z2 = false;
                    i3 = -1;
                }
                List list2 = (List) mapZze.get("icy-genre");
                if (list2 != null) {
                    str = (String) list2.get(0);
                    z2 = true;
                } else {
                    str = null;
                }
                List list3 = (List) mapZze.get("icy-name");
                if (list3 != null) {
                    str2 = (String) list3.get(0);
                    z2 = true;
                } else {
                    str2 = null;
                }
                List list4 = (List) mapZze.get("icy-url");
                if (list4 != null) {
                    str3 = (String) list4.get(0);
                    z2 = true;
                } else {
                    str3 = null;
                }
                List list5 = (List) mapZze.get("icy-pub");
                if (list5 != null) {
                    zEquals = ((String) list5.get(0)).equals("1");
                    z2 = true;
                } else {
                    zEquals = false;
                }
                List list6 = (List) mapZze.get("icy-metaint");
                if (list6 != null) {
                    String str5 = (String) list6.get(0);
                    try {
                        i7 = Integer.parseInt(str5);
                        if (i7 > 0) {
                            i4 = i7;
                            z2 = true;
                        } else {
                            try {
                                zzdt.zzf("IcyHeaders", "Invalid metadata interval: " + str5);
                                i4 = -1;
                            } catch (NumberFormatException unused3) {
                                zzdt.zzf("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str5)));
                                i4 = i7;
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        i7 = -1;
                    }
                } else {
                    i4 = -1;
                }
                zzvsVar.zzs = z2 ? new zzafv(i3, str, str2, str3, zEquals, i4) : null;
                zzhc zzhcVar = this.zzd;
                zzvs zzvsVar2 = this.zza;
                if (zzvsVar2.zzs == null || zzvsVar2.zzs.zzf == -1) {
                    zznVar = zzhcVar;
                } else {
                    zzuh zzuhVar = new zzuh(zzhcVar, zzvsVar2.zzs.zzf, this);
                    zzadx zzadxVarZzv = this.zza.zzv();
                    this.zzm = zzadxVarZzv;
                    zzadxVarZzv.zzl(zzvs.zzc);
                    zznVar = zzuhVar;
                }
                this.zze.zzd(zznVar, this.zzc, this.zzd.zze(), j3, j4, this.zzf);
                if (this.zza.zzs != null) {
                    this.zze.zzc();
                }
                if (this.zzj) {
                    this.zze.zzf(j3, this.zzk);
                    try {
                        this.zzj = false;
                    } catch (Throwable th) {
                        th = th;
                        int i9 = 1;
                        int i10 = 0;
                        if (i10 != i9) {
                            zzvh zzvhVar2 = this.zze;
                            if (zzvhVar2.zzb() != -1) {
                                this.zzh.zza = zzvhVar2.zzb();
                            }
                        }
                        zzgf.zza(this.zzd);
                        throw th;
                    }
                }
                long j5 = j3;
                int iZza = 0;
                while (true) {
                    if (iZza != 0) {
                        i5 = 1;
                        break;
                    }
                    if (this.zzi) {
                        i5 = 1;
                        iZza = 0;
                        break;
                    }
                    try {
                        this.zzg.zza();
                        iZza = this.zze.zza(this.zzh);
                        long jZzb2 = this.zze.zzb();
                        if (jZzb2 > this.zza.zzj + j5) {
                            this.zzg.zzc();
                            zzvs zzvsVar3 = this.zza;
                            zzvsVar3.zzq.post(zzvsVar3.zzp);
                            j5 = jZzb2;
                        }
                    } catch (InterruptedException unused5) {
                        throw new InterruptedIOException();
                    }
                }
                if (iZza == i5) {
                    i6 = 0;
                } else {
                    zzvh zzvhVar3 = this.zze;
                    if (zzvhVar3.zzb() != -1) {
                        this.zzh.zza = zzvhVar3.zzb();
                    }
                    i6 = iZza;
                }
                zzgf.zza(this.zzd);
                if (i6 != 0) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
