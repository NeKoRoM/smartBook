package com.yandex.metrica.identifiers.impl;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.a */
/* JADX INFO: loaded from: classes4.dex */
class C19819a implements InterfaceC19821c {

    /* JADX INFO: renamed from: b */
    private IBinder f144749b;

    C19819a(IBinder iBinder) {
        this.f144749b = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f144749b;
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19821c
    /* JADX INFO: renamed from: b */
    public String mo129989b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            if (!this.f144749b.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i3 = AbstractBinderC19820b.f144750b;
            }
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19821c
    /* JADX INFO: renamed from: d */
    public boolean mo129990d() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            if (!this.f144749b.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i3 = AbstractBinderC19820b.f144750b;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
