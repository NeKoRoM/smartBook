package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.json.InterfaceC13347c3;

/* JADX INFO: loaded from: classes11.dex */
public final class zbs extends com.google.android.gms.internal.p502authapi.zba implements IInterface {
    zbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr zbrVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p502authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p502authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(InterfaceC13347c3.d.b.f99513d, parcelZba);
    }

    public final void zbd(zbr zbrVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p502authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p502authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(102, parcelZba);
    }

    public final void zbe(zbr zbrVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p502authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p502authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(101, parcelZba);
    }
}
