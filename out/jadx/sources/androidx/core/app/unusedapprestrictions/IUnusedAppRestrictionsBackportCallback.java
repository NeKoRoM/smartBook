package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public interface IUnusedAppRestrictionsBackportCallback extends IInterface {

    /* JADX INFO: renamed from: g8 */
    public static final String f35375g8 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace('$', '.');

    /* JADX INFO: loaded from: classes12.dex */
    public static class Default implements IUnusedAppRestrictionsBackportCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements IUnusedAppRestrictionsBackportCallback {

        private static class Proxy implements IUnusedAppRestrictionsBackportCallback {

            /* JADX INFO: renamed from: b */
            private IBinder f35376b;

            Proxy(IBinder iBinder) {
                this.f35376b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f35376b;
            }
        }

        public Stub() {
            attachInterface(this, IUnusedAppRestrictionsBackportCallback.f35375g8);
        }

        /* JADX INFO: renamed from: h0 */
        public static IUnusedAppRestrictionsBackportCallback m26886h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUnusedAppRestrictionsBackportCallback.f35375g8);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUnusedAppRestrictionsBackportCallback)) ? new Proxy(iBinder) : (IUnusedAppRestrictionsBackportCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IUnusedAppRestrictionsBackportCallback.f35375g8;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i3 != 1) {
                return super.onTransact(i3, parcel, parcel2, i4);
            }
            mo26885M(parcel.readInt() != 0, parcel.readInt() != 0);
            return true;
        }
    }

    /* JADX INFO: renamed from: M */
    void mo26885M(boolean z2, boolean z3);
}
