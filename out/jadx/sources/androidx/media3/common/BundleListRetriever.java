package androidx.media3.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class BundleListRetriever extends Binder {

    /* JADX INFO: renamed from: c */
    private static final int f38835c;

    /* JADX INFO: renamed from: b */
    private final ImmutableList f38836b;

    static {
        f38835c = Util.f39943a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BundleListRetriever(List list) {
        this.f38836b = ImmutableList.m80205u(list);
    }

    /* JADX INFO: renamed from: a */
    public static ImmutableList m31780a(IBinder iBinder) {
        return iBinder instanceof BundleListRetriever ? ((BundleListRetriever) iBinder).f38836b : m31781b(iBinder);
    }

    /* JADX INFO: renamed from: b */
    static ImmutableList m31781b(IBinder iBinder) {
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
                            builderM80202o.mo80186a((Bundle) Assertions.m32644e(parcelObtain2.readBundle()));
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
        int size = this.f38836b.size();
        int i5 = parcel.readInt();
        while (i5 < size && parcel2.dataSize() < f38835c) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f38836b.get(i5));
            i5++;
        }
        parcel2.writeInt(i5 < size ? 2 : 0);
        return true;
    }
}
