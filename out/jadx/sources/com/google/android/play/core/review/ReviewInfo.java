package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"RestrictedApi"})
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = new zzb();

    /* JADX INFO: renamed from: d */
    public static ReviewInfo m79022d(PendingIntent pendingIntent, boolean z2) {
        return new zza(pendingIntent, false);
    }

    /* JADX INFO: renamed from: c */
    abstract PendingIntent mo79023c();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(mo79023c(), 0);
        parcel.writeInt(zzb() ? 1 : 0);
    }

    abstract boolean zzb();
}
