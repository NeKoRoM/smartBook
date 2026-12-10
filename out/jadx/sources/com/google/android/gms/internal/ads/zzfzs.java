package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfzs extends zzfzh {

    @CheckForNull
    Object[] zzd;
    private int zze;

    public zzfzs() {
        super(4);
    }

    zzfzs(int i3, boolean z2) {
        super(i3);
        this.zzd = new Object[zzfzt.zzh(i3)];
    }

    @Override // com.google.android.gms.internal.ads.zzfzh, com.google.android.gms.internal.ads.zzfzi
    public final /* bridge */ /* synthetic */ zzfzi zzb(Object obj) {
        zzf(obj);
        return this;
    }

    public final zzfzs zzf(Object obj) {
        obj.getClass();
        if (this.zzd != null) {
            int iZzh = zzfzt.zzh(this.zzb);
            Object[] objArr = this.zzd;
            if (iZzh <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iZza = zzfzg.zza(iHashCode);
                while (true) {
                    int i3 = iZza & length;
                    Object[] objArr2 = this.zzd;
                    Object obj2 = objArr2[i3];
                    if (obj2 != null) {
                        if (obj2.equals(obj)) {
                            break;
                        }
                        iZza = i3 + 1;
                    } else {
                        objArr2[i3] = obj;
                        this.zze += iHashCode;
                        super.zza(obj);
                        break;
                    }
                }
                return this;
            }
        }
        this.zzd = null;
        super.zza(obj);
        return this;
    }

    public final zzfzs zzg(Object... objArr) {
        if (this.zzd != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                zzf(objArr[i3]);
            }
        } else {
            zzd(objArr, 2);
        }
        return this;
    }

    public final zzfzs zzh(Iterable iterable) {
        iterable.getClass();
        if (this.zzd != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                zzf(it.next());
            }
        } else {
            super.zzc(iterable);
        }
        return this;
    }

    public final zzfzt zzi() {
        zzfzt zzfztVarZzv;
        int i3 = this.zzb;
        if (i3 == 0) {
            return zzgbg.zza;
        }
        if (i3 == 1) {
            Object obj = this.zza[0];
            Objects.requireNonNull(obj);
            return new zzgbr(obj);
        }
        if (this.zzd == null || zzfzt.zzh(i3) != this.zzd.length) {
            zzfztVarZzv = zzfzt.zzv(this.zzb, this.zza);
            this.zzb = zzfztVarZzv.size();
        } else {
            int i4 = this.zzb;
            Object[] objArrCopyOf = this.zza;
            if (zzfzt.zzw(i4, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            }
            int i5 = this.zze;
            Object[] objArr = this.zzd;
            zzfztVarZzv = new zzgbg(objArrCopyOf, i5, objArr, objArr.length - 1, this.zzb);
        }
        this.zzc = true;
        this.zzd = null;
        return zzfztVarZzv;
    }
}
