package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzll extends zzhn {
    public static final /* synthetic */ int zzb = 0;
    private final int zzc;
    private final int zzd;
    private final int[] zze;
    private final int[] zzf;
    private final zzbv[] zzg;
    private final Object[] zzh;
    private final HashMap zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzll(Collection collection, zzwj zzwjVar) {
        zzbv[] zzbvVarArr = new zzbv[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            zzbvVarArr[i4] = ((zzku) it.next()).zza();
            i4++;
        }
        Object[] objArr = new Object[collection.size()];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr[i3] = ((zzku) it2.next()).zzb();
            i3++;
        }
        this(zzbvVarArr, objArr, zzwjVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzll(zzbv[] zzbvVarArr, Object[] objArr, zzwj zzwjVar) {
        super(false, zzwjVar);
        int i3 = 0;
        this.zzg = zzbvVarArr;
        int length = zzbvVarArr.length;
        this.zze = new int[length];
        this.zzf = new int[length];
        this.zzh = objArr;
        this.zzi = new HashMap();
        int iZzc = 0;
        int iZzb = 0;
        int i4 = 0;
        while (i3 < zzbvVarArr.length) {
            zzbv zzbvVar = zzbvVarArr[i3];
            this.zzg[i4] = zzbvVar;
            this.zzf[i4] = iZzc;
            this.zze[i4] = iZzb;
            iZzc += zzbvVar.zzc();
            iZzb += this.zzg[i4].zzb();
            this.zzi.put(objArr[i4], Integer.valueOf(i4));
            i3++;
            i4++;
        }
        this.zzc = iZzc;
        this.zzd = iZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final int zzp(Object obj) {
        Integer num = (Integer) this.zzi.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final int zzq(int i3) {
        return zzen.zzc(this.zze, i3 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final int zzr(int i3) {
        return zzen.zzc(this.zzf, i3 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final int zzs(int i3) {
        return this.zze[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final int zzt(int i3) {
        return this.zzf[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final zzbv zzu(int i3) {
        return this.zzg[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzhn
    protected final Object zzv(int i3) {
        return this.zzh[i3];
    }

    final List zzw() {
        return Arrays.asList(this.zzg);
    }

    public final zzll zzx(zzwj zzwjVar) {
        zzbv[] zzbvVarArr = new zzbv[this.zzg.length];
        int i3 = 0;
        while (true) {
            zzbv[] zzbvVarArr2 = this.zzg;
            if (i3 >= zzbvVarArr2.length) {
                return new zzll(zzbvVarArr, this.zzh, zzwjVar);
            }
            zzbvVarArr[i3] = new zzlk(this, zzbvVarArr2[i3]);
            i3++;
        }
    }
}
