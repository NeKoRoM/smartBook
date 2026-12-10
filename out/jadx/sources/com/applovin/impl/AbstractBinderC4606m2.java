package com.applovin.impl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.applovin.impl.m2 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractBinderC4606m2 extends Binder {

    /* JADX INFO: renamed from: a */
    private static final int f56214a;

    static {
        f56214a = AbstractC5288xp.f60487a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m49624a(IBinder iBinder) {
        int i3;
        AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
        int i4 = 1;
        int i5 = 0;
        while (i4 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i5);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i3 = parcelObtain2.readInt();
                        if (i3 == 1) {
                            aVarM47270f.m47277b((Bundle) AbstractC4198b1.m46363a(parcelObtain2.readBundle()));
                            i5++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i4 = i3;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarM47270f.m47276a();
    }
}
