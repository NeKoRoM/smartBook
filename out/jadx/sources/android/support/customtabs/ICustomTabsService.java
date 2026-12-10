package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public interface ICustomTabsService extends IInterface {

    /* JADX INFO: renamed from: Q7 */
    public static final String f1370Q7 = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: loaded from: classes11.dex */
    public static class Default implements ICustomTabsService {
        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: H */
        public boolean mo183H(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: I */
        public boolean mo184I(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: Z */
        public boolean mo185Z(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: b */
        public boolean mo186b(ICustomTabsCallback iCustomTabsCallback, int i3, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: e0 */
        public boolean mo188e0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: j */
        public boolean mo189j(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: p */
        public boolean mo191p(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: q */
        public boolean mo192q(long j3) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: t */
        public int mo193t(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: v */
        public boolean mo194v(ICustomTabsCallback iCustomTabsCallback) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static abstract class Stub extends Binder implements ICustomTabsService {

        /* JADX INFO: loaded from: classes8.dex */
        private static class Proxy implements ICustomTabsService {

            /* JADX INFO: renamed from: b */
            private IBinder f1371b;

            Proxy(IBinder iBinder) {
                this.f1371b = iBinder;
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: H */
            public boolean mo183H(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m201f(parcelObtain, uri, 0);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: I */
            public boolean mo184I(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: Z */
            public boolean mo185Z(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m201f(parcelObtain, uri, 0);
                    this.f1371b.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1371b;
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: b */
            public boolean mo186b(ICustomTabsCallback iCustomTabsCallback, int i3, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    parcelObtain.writeInt(i3);
                    _Parcel.m201f(parcelObtain, uri, 0);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: e0 */
            public boolean mo188e0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: j */
            public boolean mo189j(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    parcelObtain.writeStrongBinder(iBinder);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: p */
            public boolean mo191p(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    _Parcel.m201f(parcelObtain, uri, 0);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    _Parcel.m200e(parcelObtain, list, 0);
                    this.f1371b.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: q */
            public boolean mo192q(long j3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeLong(j3);
                    this.f1371b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: t */
            public int mo193t(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    parcelObtain.writeString(str);
                    _Parcel.m201f(parcelObtain, bundle, 0);
                    this.f1371b.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            /* JADX INFO: renamed from: v */
            public boolean mo194v(ICustomTabsCallback iCustomTabsCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsService.f1370Q7);
                    parcelObtain.writeStrongInterface(iCustomTabsCallback);
                    this.f1371b.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: h0 */
        public static ICustomTabsService m195h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICustomTabsService.f1370Q7);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICustomTabsService)) ? new Proxy(iBinder) : (ICustomTabsService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = ICustomTabsService.f1370Q7;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i3) {
                case 2:
                    boolean zMo192q = mo192q(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo192q ? 1 : 0);
                    return true;
                case 3:
                    boolean zMo194v = mo194v(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo194v ? 1 : 0);
                    return true;
                case 4:
                    ICustomTabsCallback iCustomTabsCallbackM177h0 = ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder());
                    Uri uri = (Uri) _Parcel.m199d(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zMo191p = mo191p(iCustomTabsCallbackM177h0, uri, (Bundle) _Parcel.m199d(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo191p ? 1 : 0);
                    return true;
                case 5:
                    Bundle bundleMo182E = mo182E(parcel.readString(), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.m201f(parcel2, bundleMo182E, 1);
                    return true;
                case 6:
                    boolean zMo190l = mo190l(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo190l ? 1 : 0);
                    return true;
                case 7:
                    boolean zMo185Z = mo185Z(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Uri) _Parcel.m199d(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo185Z ? 1 : 0);
                    return true;
                case 8:
                    int iMo193t = mo193t(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), parcel.readString(), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo193t);
                    return true;
                case 9:
                    boolean zMo186b = mo186b(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), parcel.readInt(), (Uri) _Parcel.m199d(parcel, Uri.CREATOR), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo186b ? 1 : 0);
                    return true;
                case 10:
                    boolean zMo184I = mo184I(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo184I ? 1 : 0);
                    return true;
                case 11:
                    boolean zMo183H = mo183H(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Uri) _Parcel.m199d(parcel, Uri.CREATOR), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo183H ? 1 : 0);
                    return true;
                case 12:
                    boolean zMo187e = mo187e(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Uri) _Parcel.m199d(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo187e ? 1 : 0);
                    return true;
                case 13:
                    boolean zMo188e0 = mo188e0(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo188e0 ? 1 : 0);
                    return true;
                case 14:
                    boolean zMo189j = mo189j(ICustomTabsCallback.Stub.m177h0(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) _Parcel.m199d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo189j ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i3, parcel, parcel2, i4);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Object m199d(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static void m200e(Parcel parcel, List list, int i3) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i4 = 0; i4 < size; i4++) {
                m201f(parcel, (Parcelable) list.get(i4), i3);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static void m201f(Parcel parcel, Parcelable parcelable, int i3) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i3);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    Bundle mo182E(String str, Bundle bundle);

    /* JADX INFO: renamed from: H */
    boolean mo183H(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: I */
    boolean mo184I(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    /* JADX INFO: renamed from: Z */
    boolean mo185Z(ICustomTabsCallback iCustomTabsCallback, Uri uri);

    /* JADX INFO: renamed from: b */
    boolean mo186b(ICustomTabsCallback iCustomTabsCallback, int i3, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: e */
    boolean mo187e(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i3, Bundle bundle);

    /* JADX INFO: renamed from: e0 */
    boolean mo188e0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    /* JADX INFO: renamed from: j */
    boolean mo189j(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle);

    /* JADX INFO: renamed from: l */
    boolean mo190l(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    /* JADX INFO: renamed from: p */
    boolean mo191p(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: q */
    boolean mo192q(long j3);

    /* JADX INFO: renamed from: t */
    int mo193t(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle);

    /* JADX INFO: renamed from: v */
    boolean mo194v(ICustomTabsCallback iCustomTabsCallback);
}
