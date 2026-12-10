package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes12.dex */
public class zza implements IInterface {

    /* JADX INFO: renamed from: b */
    private final IBinder f85524b;

    /* JADX INFO: renamed from: c */
    private final String f85525c = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    protected zza(IBinder iBinder, String str) {
        this.f85524b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f85524b;
    }

    /* JADX INFO: renamed from: h0 */
    protected final Parcel m78924h0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f85525c);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: i0 */
    protected final void m78925i0(int i3, Parcel parcel) {
        try {
            this.f85524b.transact(i3, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
