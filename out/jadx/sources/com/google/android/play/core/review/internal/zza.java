package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes7.dex */
public class zza implements IInterface {

    /* JADX INFO: renamed from: b */
    private final IBinder f85674b;

    /* JADX INFO: renamed from: c */
    private final String f85675c = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected zza(IBinder iBinder, String str) {
        this.f85674b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f85674b;
    }

    /* JADX INFO: renamed from: h0 */
    protected final Parcel m79027h0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f85675c);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: i0 */
    protected final void m79028i0(int i3, Parcel parcel) {
        try {
            this.f85674b.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
