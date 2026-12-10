package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgcp implements Serializable {
    private final int[] zza;
    private final int zzb;

    private zzgcp(int[] iArr, int i3, int i4) {
        this.zza = iArr;
        this.zzb = i4;
    }

    public static zzgcp zzb(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        return new zzgcp(iArrCopyOf, 0, iArrCopyOf.length);
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgcp)) {
            return false;
        }
        zzgcp zzgcpVar = (zzgcp) obj;
        if (this.zzb != zzgcpVar.zzb) {
            return false;
        }
        for (int i3 = 0; i3 < this.zzb; i3++) {
            if (zza(i3) != zzgcpVar.zza(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            i3 = (i3 * 31) + this.zza[i4];
        }
        return i3;
    }

    public final String toString() {
        int i3 = this.zzb;
        if (i3 == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(i3 * 5);
        sb.append('[');
        sb.append(this.zza[0]);
        for (int i4 = 1; i4 < this.zzb; i4++) {
            sb.append(", ");
            sb.append(this.zza[i4]);
        }
        sb.append(']');
        return sb.toString();
    }

    public final int zza(int i3) {
        zzfwq.zza(i3, this.zzb, "index");
        return this.zza[i3];
    }
}
