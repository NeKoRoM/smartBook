package com.google.android.play.core.review.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes8.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.review.internal.zzf
    /* JADX INFO: renamed from: g0 */
    public final void mo79030g0(String str, Bundle bundle, zzh zzhVar) {
        Parcel parcelM79027h0 = m79027h0();
        parcelM79027h0.writeString(str);
        int i3 = zzc.f85676a;
        parcelM79027h0.writeInt(1);
        bundle.writeToParcel(parcelM79027h0, 0);
        parcelM79027h0.writeStrongBinder(zzhVar);
        m79028i0(2, parcelM79027h0);
    }
}
