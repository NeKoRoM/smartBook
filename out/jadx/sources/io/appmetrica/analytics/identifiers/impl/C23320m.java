package io.appmetrica.analytics.identifiers.impl;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.m */
/* JADX INFO: loaded from: classes12.dex */
public final class C23320m implements InterfaceC23322o {

    /* JADX INFO: renamed from: a */
    public final IBinder f162925a;

    public C23320m(IBinder iBinder) {
        this.f162925a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final String m143925a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f162925a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f162925a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143926b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f162925a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
