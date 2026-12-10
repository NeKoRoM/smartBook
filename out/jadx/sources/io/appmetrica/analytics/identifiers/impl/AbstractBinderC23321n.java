package io.appmetrica.analytics.identifiers.impl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.n */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractBinderC23321n extends Binder implements InterfaceC23322o {
    public AbstractBinderC23321n() {
        attachInterface(this, "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23322o m143927a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23322o)) ? new C23320m(iBinder) : (InterfaceC23322o) iInterfaceQueryLocalInterface;
    }

    /* JADX INFO: renamed from: a */
    public abstract /* synthetic */ String m143928a() throws RemoteException;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public abstract /* synthetic */ boolean m143929b() throws RemoteException;

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            String strM143928a = m143928a();
            parcel2.writeNoException();
            parcel2.writeString(strM143928a);
            return true;
        }
        if (i3 != 2) {
            if (i3 != 1598968902) {
                return super.onTransact(i3, parcel, parcel2, i4);
            }
            parcel2.writeString("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return true;
        }
        parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        boolean zM143929b = m143929b();
        parcel2.writeNoException();
        parcel2.writeInt(zM143929b ? 1 : 0);
        return true;
    }
}
