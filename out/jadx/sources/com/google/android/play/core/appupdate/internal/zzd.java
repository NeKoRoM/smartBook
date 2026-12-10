package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes12.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.appupdate.internal.zzf
    /* JADX INFO: renamed from: B */
    public final void mo78935B(String str, Bundle bundle, zzh zzhVar) {
        Parcel parcelM78924h0 = m78924h0();
        parcelM78924h0.writeString(str);
        zzc.m78934c(parcelM78924h0, bundle);
        parcelM78924h0.writeStrongBinder(zzhVar);
        m78925i0(2, parcelM78924h0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.appupdate.internal.zzf
    /* JADX INFO: renamed from: z */
    public final void mo78936z(String str, Bundle bundle, zzh zzhVar) {
        Parcel parcelM78924h0 = m78924h0();
        parcelM78924h0.writeString(str);
        zzc.m78934c(parcelM78924h0, bundle);
        parcelM78924h0.writeStrongBinder(zzhVar);
        m78925i0(3, parcelM78924h0);
    }
}
