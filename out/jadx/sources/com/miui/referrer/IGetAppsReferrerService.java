package com.miui.referrer;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes10.dex */
public interface IGetAppsReferrerService extends IInterface {

    public static class Default implements IGetAppsReferrerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class Stub extends Binder implements IGetAppsReferrerService {

        private static class Proxy implements IGetAppsReferrerService {

            /* JADX INFO: renamed from: b */
            private IBinder f127288b;

            Proxy(IBinder iBinder) {
                this.f127288b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f127288b;
            }
        }

        /* JADX INFO: renamed from: h0 */
        public static IGetAppsReferrerService m116034h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.miui.referrer.IGetAppsReferrerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGetAppsReferrerService)) ? new Proxy(iBinder) : (IGetAppsReferrerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            if (i3 != 1) {
                if (i3 != 1598968902) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                parcel2.writeString("com.miui.referrer.IGetAppsReferrerService");
                return true;
            }
            parcel.enforceInterface("com.miui.referrer.IGetAppsReferrerService");
            Bundle bundleM116033w = m116033w(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            if (bundleM116033w != null) {
                parcel2.writeInt(1);
                bundleM116033w.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: w */
    Bundle m116033w(Bundle bundle);
}
