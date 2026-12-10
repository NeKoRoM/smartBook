package com.google.android.gms.drive;

import android.os.Parcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzu extends AbstractSafeParcelable {
    private volatile transient boolean zzbt = false;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        Preconditions.checkState(!this.zzbt);
        this.zzbt = true;
        zza(parcel, i3);
    }

    protected abstract void zza(Parcel parcel, int i3);
}
