package android.support.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public interface IEngagementSignalsCallback extends IInterface {

    /* JADX INFO: renamed from: R7 */
    public static final String f1372R7 = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');

    /* JADX INFO: loaded from: classes5.dex */
    public static class Default implements IEngagementSignalsCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(int i3, Bundle bundle) {
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(boolean z2, Bundle bundle) {
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(boolean z2, Bundle bundle) {
        }
    }

    public static abstract class Stub extends Binder implements IEngagementSignalsCallback {

        /* JADX INFO: loaded from: classes6.dex */
        private static class Proxy implements IEngagementSignalsCallback {

            /* JADX INFO: renamed from: b */
            private IBinder f1373b;

            Proxy(IBinder iBinder) {
                this.f1373b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1373b;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onGreatestScrollPercentageIncreased(int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f1372R7);
                    parcelObtain.writeInt(i3);
                    _Parcel.m206d(parcelObtain, bundle, 0);
                    this.f1373b.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onSessionEnded(boolean z2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f1372R7);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    _Parcel.m206d(parcelObtain, bundle, 0);
                    this.f1373b.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onVerticalScrollEvent(boolean z2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f1372R7);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    _Parcel.m206d(parcelObtain, bundle, 0);
                    this.f1373b.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IEngagementSignalsCallback.f1372R7);
        }

        /* JADX INFO: renamed from: h0 */
        public static IEngagementSignalsCallback m202h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEngagementSignalsCallback.f1372R7);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IEngagementSignalsCallback)) ? new Proxy(iBinder) : (IEngagementSignalsCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IEngagementSignalsCallback.f1372R7;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i3 == 2) {
                onVerticalScrollEvent(parcel.readInt() != 0, (Bundle) _Parcel.m205c(parcel, Bundle.CREATOR));
            } else if (i3 == 3) {
                onGreatestScrollPercentageIncreased(parcel.readInt(), (Bundle) _Parcel.m205c(parcel, Bundle.CREATOR));
            } else {
                if (i3 != 4) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                onSessionEnded(parcel.readInt() != 0, (Bundle) _Parcel.m205c(parcel, Bundle.CREATOR));
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Object m205c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m206d(Parcel parcel, Parcelable parcelable, int i3) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i3);
            }
        }
    }

    void onGreatestScrollPercentageIncreased(int i3, Bundle bundle);

    void onSessionEnded(boolean z2, Bundle bundle);

    void onVerticalScrollEvent(boolean z2, Bundle bundle);
}
