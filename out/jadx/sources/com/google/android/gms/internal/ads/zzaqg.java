package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaqg {
    protected static final Comparator zza = new zzaqf();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList(64);
    private int zzd = 0;

    public zzaqg(int i3) {
    }

    private final synchronized void zzc() {
        while (this.zzd > 4096) {
            byte[] bArr = (byte[]) this.zzb.remove(0);
            this.zzc.remove(bArr);
            this.zzd -= bArr.length;
        }
    }

    public final synchronized void zza(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                this.zzb.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.zzc, bArr, zza);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.zzc.add(iBinarySearch, bArr);
                this.zzd += length;
                zzc();
            }
        }
    }

    public final synchronized byte[] zzb(int i3) {
        for (int i4 = 0; i4 < this.zzc.size(); i4++) {
            byte[] bArr = (byte[]) this.zzc.get(i4);
            int length = bArr.length;
            if (length >= i3) {
                this.zzd -= length;
                this.zzc.remove(i4);
                this.zzb.remove(bArr);
                return bArr;
            }
        }
        return new byte[i3];
    }
}
