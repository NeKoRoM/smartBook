package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes9.dex */
public final class zzeom implements zzevz {
    private final zzevz zza;
    private final zzffo zzb;
    private final Context zzc;
    private final zzbzz zzd;

    public zzeom(zzeqp zzeqpVar, zzffo zzffoVar, Context context, zzbzz zzbzzVar) {
        this.zza = zzeqpVar;
        this.zzb = zzffoVar;
        this.zzc = context;
        this.zzd = zzbzzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 7;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return zzgei.zzm(this.zza.zzb(), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzeol
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return this.zza.zzc((zzewi) obj);
            }
        }, zzcaj.zzf);
    }

    final /* synthetic */ zzeon zzc(zzewi zzewiVar) {
        String str;
        boolean z2;
        String strZzj;
        int i3;
        float f3;
        int i4;
        int i5;
        DisplayMetrics displayMetrics;
        com.google.android.gms.ads.internal.client.zzs zzsVar = this.zzb.zze;
        com.google.android.gms.ads.internal.client.zzs[] zzsVarArr = zzsVar.zzg;
        if (zzsVarArr != null) {
            str = null;
            boolean z3 = false;
            boolean z4 = false;
            z2 = false;
            for (com.google.android.gms.ads.internal.client.zzs zzsVar2 : zzsVarArr) {
                boolean z5 = zzsVar2.zzi;
                if (!z5 && !z3) {
                    str = zzsVar2.zza;
                    z3 = true;
                }
                if (z5) {
                    if (z4) {
                        z4 = true;
                    } else {
                        z4 = true;
                        z2 = true;
                    }
                }
                if (z3 && z4) {
                    break;
                }
            }
        } else {
            str = zzsVar.zza;
            z2 = zzsVar.zzi;
        }
        Resources resources = this.zzc.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            strZzj = null;
            i3 = 0;
            f3 = 0.0f;
            i4 = 0;
        } else {
            zzbzz zzbzzVar = this.zzd;
            f3 = displayMetrics.density;
            i4 = displayMetrics.widthPixels;
            i3 = displayMetrics.heightPixels;
            strZzj = zzbzzVar.zzi().zzj();
        }
        StringBuilder sb = new StringBuilder();
        com.google.android.gms.ads.internal.client.zzs[] zzsVarArr2 = zzsVar.zzg;
        if (zzsVarArr2 != null) {
            boolean z6 = false;
            for (com.google.android.gms.ads.internal.client.zzs zzsVar3 : zzsVarArr2) {
                if (zzsVar3.zzi) {
                    z6 = true;
                } else {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    int i6 = zzsVar3.zze;
                    if (i6 == -1) {
                        i6 = f3 != 0.0f ? (int) (zzsVar3.zzf / f3) : -1;
                    }
                    sb.append(i6);
                    sb.append("x");
                    int i7 = zzsVar3.zzb;
                    if (i7 == -2) {
                        i7 = f3 != 0.0f ? (int) (zzsVar3.zzc / f3) : -2;
                    }
                    sb.append(i7);
                }
            }
            if (z6) {
                if (sb.length() != 0) {
                    i5 = 0;
                    sb.insert(0, "|");
                } else {
                    i5 = 0;
                }
                sb.insert(i5, "320x50");
            }
        }
        return new zzeon(zzsVar, str, z2, sb.toString(), f3, i4, i3, strZzj, this.zzb.zzq);
    }
}
