package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbd implements Parcelable {
    public static final Parcelable.Creator<zzbd> CREATOR = new zzbb();
    public final long zza;
    private final zzbc[] zzb;

    public zzbd(long j3, zzbc... zzbcVarArr) {
        this.zza = j3;
        this.zzb = zzbcVarArr;
    }

    zzbd(Parcel parcel) {
        this.zzb = new zzbc[parcel.readInt()];
        int i3 = 0;
        while (true) {
            zzbc[] zzbcVarArr = this.zzb;
            if (i3 >= zzbcVarArr.length) {
                this.zza = parcel.readLong();
                return;
            } else {
                zzbcVarArr[i3] = (zzbc) parcel.readParcelable(zzbc.class.getClassLoader());
                i3++;
            }
        }
    }

    public zzbd(List list) {
        this(C16907C.TIME_UNSET, (zzbc[]) list.toArray(new zzbc[0]));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbd.class == obj.getClass()) {
            zzbd zzbdVar = (zzbd) obj;
            if (Arrays.equals(this.zzb, zzbdVar.zzb) && this.zza == zzbdVar.zza) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.zzb) * 31;
        long j3 = this.zza;
        return iHashCode + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        String str;
        long j3 = this.zza;
        String string = Arrays.toString(this.zzb);
        if (j3 == C16907C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j3;
        }
        return "entries=" + string + str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.zzb.length);
        for (zzbc zzbcVar : this.zzb) {
            parcel.writeParcelable(zzbcVar, 0);
        }
        parcel.writeLong(this.zza);
    }

    public final int zza() {
        return this.zzb.length;
    }

    public final zzbc zzb(int i3) {
        return this.zzb[i3];
    }

    public final zzbd zzc(zzbc... zzbcVarArr) {
        int length = zzbcVarArr.length;
        if (length == 0) {
            return this;
        }
        long j3 = this.zza;
        zzbc[] zzbcVarArr2 = this.zzb;
        int i3 = zzen.zza;
        int length2 = zzbcVarArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(zzbcVarArr2, length2 + length);
        System.arraycopy(zzbcVarArr, 0, objArrCopyOf, length2, length);
        return new zzbd(j3, (zzbc[]) objArrCopyOf);
    }

    public final zzbd zzd(@Nullable zzbd zzbdVar) {
        return zzbdVar == null ? this : zzc(zzbdVar.zzb);
    }
}
