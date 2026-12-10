package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class BundleListRetriever extends Binder {

    /* JADX INFO: renamed from: c */
    private static final int f73340c;

    /* JADX INFO: renamed from: b */
    private final ImmutableList f73341b;

    static {
        f73340c = Util.f80617a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BundleListRetriever(List list) {
        this.f73341b = ImmutableList.m80205u(list);
    }

    /* JADX INFO: renamed from: a */
    public static ImmutableList m67229a(IBinder iBinder) {
        int i3;
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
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
                            builderM80202o.mo80186a((Bundle) Assertions.m73586e(parcelObtain2.readBundle()));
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
        return builderM80202o.m80218m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    protected boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 1) {
            return super.onTransact(i3, parcel, parcel2, i4);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f73341b.size();
        int i5 = parcel.readInt();
        while (i5 < size && parcel2.dataSize() < f73340c) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f73341b.get(i5));
            i5++;
        }
        parcel2.writeInt(i5 < size ? 2 : 0);
        return true;
    }
}
