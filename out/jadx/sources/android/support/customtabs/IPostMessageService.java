package android.support.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public interface IPostMessageService extends IInterface {

    /* JADX INFO: renamed from: S7 */
    public static final String f1374S7 = "android$support$customtabs$IPostMessageService".replace('$', '.');

    public static class Default implements IPostMessageService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.IPostMessageService
        /* JADX INFO: renamed from: i */
        public void mo208i(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        }
    }

    public static abstract class Stub extends Binder implements IPostMessageService {

        /* JADX INFO: loaded from: classes11.dex */
        private static class Proxy implements IPostMessageService {

            /* JADX INFO: renamed from: b */
            private IBinder f1375b;

            Proxy(IBinder iBinder) {
                this.f1375b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1375b;
            }

            @Override // android.support.customtabs.IPostMessageService
            /* JADX INFO: renamed from: i */
            public void mo208i(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPostMessageService.f1374S7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m213d(parcelObtain, bundle, 0);
                    this.f1375b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: h0 */
        public static IPostMessageService m209h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPostMessageService.f1374S7);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPostMessageService)) ? new Proxy(iBinder) : (IPostMessageService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IPostMessageService.f1374S7;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i3 == 2) {
                mo208i(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Bundle) _Parcel.m212c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i3 != 3) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                mo207U(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), parcel.readString(), (Bundle) _Parcel.m212c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Object m212c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m213d(Parcel parcel, Parcelable parcelable, int i3) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i3);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    void mo207U(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle);

    /* JADX INFO: renamed from: i */
    void mo208i(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);
}
