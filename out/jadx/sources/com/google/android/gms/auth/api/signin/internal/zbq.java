package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.json.InterfaceC13347c3;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zbq extends com.google.android.gms.internal.p502authapi.zbb implements zbr {
    public zbq() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.p502authapi.zbb
    protected final boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        switch (i3) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) com.google.android.gms.internal.p502authapi.zbc.zba(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) com.google.android.gms.internal.p502authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p502authapi.zbc.zbb(parcel);
                zbd(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) com.google.android.gms.internal.p502authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p502authapi.zbc.zbb(parcel);
                zbc(status2);
                break;
            case InterfaceC13347c3.d.b.f99513d /* 103 */:
                Status status3 = (Status) com.google.android.gms.internal.p502authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p502authapi.zbc.zbb(parcel);
                zbb(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
