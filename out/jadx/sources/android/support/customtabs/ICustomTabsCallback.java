package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public interface ICustomTabsCallback extends IInterface {

    /* JADX INFO: renamed from: P7 */
    public static final String f1368P7 = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: loaded from: classes2.dex */
    public static class Default implements ICustomTabsCallback {
        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: K */
        public void mo166K(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: L */
        public void mo167L(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: S */
        public void mo168S(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: T */
        public void mo169T(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: a0 */
        public void mo170a0(String str, Bundle bundle) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: c */
        public void mo171c(int i3, int i4, int i5, int i6, int i7, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: c0 */
        public void mo172c0(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: d0 */
        public void mo173d0(int i3, Uri uri, boolean z2, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: f */
        public Bundle mo174f(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: s */
        public void mo175s(int i3, int i4, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: x */
        public void mo176x(int i3, Bundle bundle) {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ICustomTabsCallback {

        /* JADX INFO: loaded from: classes12.dex */
        private static class Proxy implements ICustomTabsCallback {

            /* JADX INFO: renamed from: b */
            private IBinder f1369b;

            Proxy(IBinder iBinder) {
                this.f1369b = iBinder;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: K */
            public void mo166K(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeString(str);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: L */
            public void mo167L(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: S */
            public void mo168S(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: T */
            public void mo169T(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: a0 */
            public void mo170a0(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeString(str);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1369b;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: c */
            public void mo171c(int i3, int i4, int i5, int i6, int i7, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(i6);
                    parcelObtain.writeInt(i7);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: c0 */
            public void mo172c0(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: d0 */
            public void mo173d0(int i3, Uri uri, boolean z2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeInt(i3);
                    _Parcel.m181d(parcelObtain, uri, 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: f */
            public Bundle mo174f(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeString(str);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.m180c(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: s */
            public void mo175s(int i3, int i4, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: x */
            public void mo176x(int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICustomTabsCallback.f1368P7);
                    parcelObtain.writeInt(i3);
                    _Parcel.m181d(parcelObtain, bundle, 0);
                    this.f1369b.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ICustomTabsCallback.f1368P7);
        }

        /* JADX INFO: renamed from: h0 */
        public static ICustomTabsCallback m177h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICustomTabsCallback.f1368P7);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICustomTabsCallback)) ? new Proxy(iBinder) : (ICustomTabsCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = ICustomTabsCallback.f1368P7;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i3) {
                case 2:
                    mo176x(parcel.readInt(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo166K(parcel.readString(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo172c0((Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo170a0(parcel.readString(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo173d0(parcel.readInt(), (Uri) _Parcel.m180c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo174f = mo174f(parcel.readString(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.m181d(parcel2, bundleMo174f, 1);
                    return true;
                case 8:
                    mo175s(parcel.readInt(), parcel.readInt(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 9:
                    mo167L((Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 10:
                    mo171c(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 11:
                    mo168S((Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                case 12:
                    mo169T((Bundle) _Parcel.m180c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i3, parcel, parcel2, i4);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Object m180c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m181d(Parcel parcel, Parcelable parcelable, int i3) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i3);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    void mo166K(String str, Bundle bundle);

    /* JADX INFO: renamed from: L */
    void mo167L(Bundle bundle);

    /* JADX INFO: renamed from: S */
    void mo168S(Bundle bundle);

    /* JADX INFO: renamed from: T */
    void mo169T(Bundle bundle);

    /* JADX INFO: renamed from: a0 */
    void mo170a0(String str, Bundle bundle);

    /* JADX INFO: renamed from: c */
    void mo171c(int i3, int i4, int i5, int i6, int i7, Bundle bundle);

    /* JADX INFO: renamed from: c0 */
    void mo172c0(Bundle bundle);

    /* JADX INFO: renamed from: d0 */
    void mo173d0(int i3, Uri uri, boolean z2, Bundle bundle);

    /* JADX INFO: renamed from: f */
    Bundle mo174f(String str, Bundle bundle);

    /* JADX INFO: renamed from: s */
    void mo175s(int i3, int i4, Bundle bundle);

    /* JADX INFO: renamed from: x */
    void mo176x(int i3, Bundle bundle);
}
