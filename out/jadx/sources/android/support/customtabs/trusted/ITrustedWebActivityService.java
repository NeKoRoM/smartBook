package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public interface ITrustedWebActivityService extends IInterface {

    /* JADX INFO: renamed from: U7 */
    public static final String f1378U7 = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

    /* JADX INFO: loaded from: classes2.dex */
    public static class Default implements ITrustedWebActivityService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Stub extends Binder implements ITrustedWebActivityService {

        private static class Proxy implements ITrustedWebActivityService {

            /* JADX INFO: renamed from: b */
            private IBinder f1379b;

            Proxy(IBinder iBinder) {
                this.f1379b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1379b;
            }
        }

        /* JADX INFO: renamed from: h0 */
        public static ITrustedWebActivityService m225h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITrustedWebActivityService.f1378U7);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITrustedWebActivityService)) ? new Proxy(iBinder) : (ITrustedWebActivityService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = ITrustedWebActivityService.f1378U7;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i3) {
                case 2:
                    Bundle bundleMo224k = mo224k((Bundle) _Parcel.m228c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.m229d(parcel2, bundleMo224k, 1);
                    return true;
                case 3:
                    mo223X((Bundle) _Parcel.m228c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iMo221V = mo221V();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo221V);
                    return true;
                case 5:
                    Bundle bundleMo220O = mo220O();
                    parcel2.writeNoException();
                    _Parcel.m229d(parcel2, bundleMo220O, 1);
                    return true;
                case 6:
                    Bundle bundleMo222W = mo222W((Bundle) _Parcel.m228c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.m229d(parcel2, bundleMo222W, 1);
                    return true;
                case 7:
                    Bundle bundleMo219G = mo219G();
                    parcel2.writeNoException();
                    _Parcel.m229d(parcel2, bundleMo219G, 1);
                    return true;
                case 8:
                default:
                    return super.onTransact(i3, parcel, parcel2, i4);
                case 9:
                    Bundle bundleMo218F = mo218F(parcel.readString(), (Bundle) _Parcel.m228c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    _Parcel.m229d(parcel2, bundleMo218F, 1);
                    return true;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Object m228c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m229d(Parcel parcel, Parcelable parcelable, int i3) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i3);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    Bundle mo218F(String str, Bundle bundle, IBinder iBinder);

    /* JADX INFO: renamed from: G */
    Bundle mo219G();

    /* JADX INFO: renamed from: O */
    Bundle mo220O();

    /* JADX INFO: renamed from: V */
    int mo221V();

    /* JADX INFO: renamed from: W */
    Bundle mo222W(Bundle bundle);

    /* JADX INFO: renamed from: X */
    void mo223X(Bundle bundle);

    /* JADX INFO: renamed from: k */
    Bundle mo224k(Bundle bundle);
}
