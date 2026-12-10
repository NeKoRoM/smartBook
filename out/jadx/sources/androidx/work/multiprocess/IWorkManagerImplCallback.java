package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public interface IWorkManagerImplCallback extends IInterface {

    /* JADX INFO: renamed from: l8 */
    public static final String f49451l8 = "androidx$work$multiprocess$IWorkManagerImplCallback".replace('$', '.');

    /* JADX INFO: loaded from: classes6.dex */
    public static class Default implements IWorkManagerImplCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class Stub extends Binder implements IWorkManagerImplCallback {

        private static class Proxy implements IWorkManagerImplCallback {

            /* JADX INFO: renamed from: b */
            private IBinder f49452b;

            Proxy(IBinder iBinder) {
                this.f49452b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49452b;
            }
        }

        /* JADX INFO: renamed from: h0 */
        public static IWorkManagerImplCallback m42575h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWorkManagerImplCallback.f49451l8);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWorkManagerImplCallback)) ? new Proxy(iBinder) : (IWorkManagerImplCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IWorkManagerImplCallback.f49451l8;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i3 == 1) {
                m42574y(parcel.createByteArray());
            } else {
                if (i3 != 2) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                onFailure(parcel.readString());
            }
            return true;
        }
    }

    void onFailure(String str);

    /* JADX INFO: renamed from: y */
    void m42574y(byte[] bArr);
}
