package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zbo extends com.google.android.gms.internal.p502authapi.zbb implements zbp {
    public zbo() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // com.google.android.gms.internal.p502authapi.zbb
    protected final boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            zbc();
        } else {
            if (i3 != 2) {
                return false;
            }
            zbb();
        }
        return true;
    }
}
