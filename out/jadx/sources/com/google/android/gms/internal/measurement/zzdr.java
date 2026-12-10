package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdr extends zzbu implements zzdp {
    zzdr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzdp
    public final int zza() throws RemoteException {
        Parcel parcelZza = zza(2, m74687a_());
        int i3 = parcelZza.readInt();
        parcelZza.recycle();
        return i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzdp
    public final void zza(String str, String str2, Bundle bundle, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, bundle);
        parcelM74687a_.writeLong(j3);
        zzb(1, parcelM74687a_);
    }
}
