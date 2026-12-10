package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class zzeuu implements zzevz {
    private final Context zza;
    private final zzges zzb;
    private final zzffo zzc;
    private final VersionInfoParcel zzd;

    zzeuu(Context context, zzges zzgesVar, zzffo zzffoVar, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzgesVar;
        this.zzc = zzffoVar;
        this.zzd = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 53;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeut
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:16:0x007d, B:18:0x008f, B:20:0x00a5, B:22:0x00ae, B:27:0x00d4, B:29:0x00f2, B:30:0x0116, B:32:0x0121, B:25:0x00c2, B:13:0x0047), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0059 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:16:0x007d, B:18:0x008f, B:20:0x00a5, B:22:0x00ae, B:27:0x00d4, B:29:0x00f2, B:30:0x0116, B:32:0x0121, B:25:0x00c2, B:13:0x0047), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00c2 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:16:0x007d, B:18:0x008f, B:20:0x00a5, B:22:0x00ae, B:27:0x00d4, B:29:0x00f2, B:30:0x0116, B:32:0x0121, B:25:0x00c2, B:13:0x0047), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d4 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:16:0x007d, B:18:0x008f, B:20:0x00a5, B:22:0x00ae, B:27:0x00d4, B:29:0x00f2, B:30:0x0116, B:32:0x0121, B:25:0x00c2, B:13:0x0047), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f2 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:16:0x007d, B:18:0x008f, B:20:0x00a5, B:22:0x00ae, B:27:0x00d4, B:29:0x00f2, B:30:0x0116, B:32:0x0121, B:25:0x00c2, B:13:0x0047), top: B:36:0x0000 }] */
    final /* synthetic */ zzeuv zzc() throws Exception {
        zzfth zzfthVar;
        boolean z2;
        boolean zZze;
        zzftm zzftmVarZzi;
        zzfti zzftiVarZza;
        try {
            Context context = this.zza;
            boolean zZzb = this.zzc.zzb();
            zzfth zzfthVar2 = new zzfth();
            zzfth zzfthVar3 = new zzfth();
            boolean zZzd = true;
            if (zZzb) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdh)).booleanValue()) {
                    return new zzeuv(true);
                }
            }
            if (!zZzb) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdd)).booleanValue()) {
                    zzfthVar2 = zzftl.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                } else if (zZzb) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdf)).booleanValue()) {
                        zzfthVar2 = zzftl.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                    }
                }
            } else if (zZzb) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdf)).booleanValue()) {
                    zzfthVar2 = zzftl.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdl)).booleanValue()) {
                if (this.zzd.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdk)).intValue()) {
                    zzftm.zzi(context).zzj();
                }
            }
            if (zZzb) {
                if (zZzb) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdg)).booleanValue()) {
                        zzftmVarZzi = zzftm.zzi(context);
                        zzftiVarZza = zzfti.zza(context);
                        if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdk)).intValue()) {
                            zzfthVar3 = zzftmVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdp)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                            zZzd = zzftiVarZza.zzd();
                        }
                        zZze = zzftiVarZza.zze();
                        zzfthVar = zzfthVar3;
                        z2 = zZzd;
                    }
                }
                zzfthVar = zzfthVar3;
                z2 = true;
                zZze = true;
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzde)).booleanValue()) {
                    zzftmVarZzi = zzftm.zzi(context);
                    zzftiVarZza = zzfti.zza(context);
                    if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdk)).intValue()) {
                        zzfthVar3 = zzftmVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdp)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                        zZzd = zzftiVarZza.zzd();
                    }
                    zZze = zzftiVarZza.zze();
                    zzfthVar = zzfthVar3;
                    z2 = zZzd;
                } else {
                    if (zZzb) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdg)).booleanValue()) {
                            zzftmVarZzi = zzftm.zzi(context);
                            zzftiVarZza = zzfti.zza(context);
                            if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdk)).intValue()) {
                                zzfthVar3 = zzftmVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdp)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                                zZzd = zzftiVarZza.zzd();
                            }
                            zZze = zzftiVarZza.zze();
                            zzfthVar = zzfthVar3;
                            z2 = zZzd;
                        }
                    }
                    zzfthVar = zzfthVar3;
                    z2 = true;
                    zZze = true;
                }
            }
            return new zzeuv(zzfthVar2, zzfthVar, z2, zZze, zZzb);
        } catch (IOException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "PerAppIdSignal");
            return new zzeuv(this.zzc.zzb());
        }
    }
}
