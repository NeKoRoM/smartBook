package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.events.ChangeEvent;
import com.google.android.gms.drive.events.CompletionEvent;
import com.google.android.gms.drive.events.DriveEvent;

/* JADX INFO: loaded from: classes6.dex */
@SafeParcelable.Class(creator = "OnEventResponseCreator")
@SafeParcelable.Reserved({1, 4, 8})
public final class zzfp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfp> CREATOR = new zzfq();

    @SafeParcelable.Field(m74627id = 2)
    private final int zzda;

    @SafeParcelable.Field(m74627id = 3)
    private final ChangeEvent zzib;

    @SafeParcelable.Field(m74627id = 5)
    private final CompletionEvent zzic;

    @SafeParcelable.Field(m74627id = 6)
    private final com.google.android.gms.drive.events.zzo zzid;

    @SafeParcelable.Field(m74627id = 7)
    private final com.google.android.gms.drive.events.zzb zzie;

    @SafeParcelable.Field(m74627id = 9)
    private final com.google.android.gms.drive.events.zzv zzif;

    @SafeParcelable.Field(m74627id = 10)
    private final com.google.android.gms.drive.events.zzr zzig;

    @SafeParcelable.Constructor
    zzfp(@SafeParcelable.Param(m74628id = 2) int i3, @SafeParcelable.Param(m74628id = 3) ChangeEvent changeEvent, @SafeParcelable.Param(m74628id = 5) CompletionEvent completionEvent, @SafeParcelable.Param(m74628id = 6) com.google.android.gms.drive.events.zzo zzoVar, @SafeParcelable.Param(m74628id = 7) com.google.android.gms.drive.events.zzb zzbVar, @SafeParcelable.Param(m74628id = 9) com.google.android.gms.drive.events.zzv zzvVar, @SafeParcelable.Param(m74628id = 10) com.google.android.gms.drive.events.zzr zzrVar) {
        this.zzda = i3;
        this.zzib = changeEvent;
        this.zzic = completionEvent;
        this.zzid = zzoVar;
        this.zzie = zzbVar;
        this.zzif = zzvVar;
        this.zzig = zzrVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zzda);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzib, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzic, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzid, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzie, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzif, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzig, i3, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final DriveEvent zzat() {
        int i3 = this.zzda;
        if (i3 == 1) {
            return this.zzib;
        }
        if (i3 == 2) {
            return this.zzic;
        }
        if (i3 == 3) {
            return this.zzid;
        }
        if (i3 == 4) {
            return this.zzie;
        }
        if (i3 == 7) {
            return this.zzif;
        }
        if (i3 == 8) {
            return this.zzig;
        }
        int i4 = this.zzda;
        StringBuilder sb = new StringBuilder(33);
        sb.append("Unexpected event type ");
        sb.append(i4);
        throw new IllegalStateException(sb.toString());
    }
}
