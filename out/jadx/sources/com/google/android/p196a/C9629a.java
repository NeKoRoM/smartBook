package com.google.android.p196a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.a.a */
/* JADX INFO: loaded from: classes4.dex */
public class C9629a implements IInterface {

    /* JADX INFO: renamed from: b */
    private final IBinder f72726b;

    /* JADX INFO: renamed from: c */
    private final String f72727c = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected C9629a(IBinder iBinder) {
        this.f72726b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f72726b;
    }

    /* JADX INFO: renamed from: h0 */
    protected final Parcel m66570h0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f72727c);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: i0 */
    protected final Parcel m66571i0(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f72726b.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e3) {
                parcelObtain.recycle();
                throw e3;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }
}
