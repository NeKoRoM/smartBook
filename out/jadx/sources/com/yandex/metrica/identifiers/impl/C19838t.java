package com.yandex.metrica.identifiers.impl;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.t */
/* JADX INFO: loaded from: classes11.dex */
class C19838t implements InterfaceC19840v {

    /* JADX INFO: renamed from: b */
    private IBinder f144775b;

    C19838t(IBinder iBinder) {
        this.f144775b = iBinder;
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19840v
    /* JADX INFO: renamed from: a */
    public String mo130006a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f144775b.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f144775b;
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19840v
    /* JADX INFO: renamed from: c */
    public boolean mo130007c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f144775b.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
