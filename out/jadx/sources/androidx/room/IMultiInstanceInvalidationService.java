package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes14.dex */
public interface IMultiInstanceInvalidationService extends IInterface {

    /* JADX INFO: loaded from: classes2.dex */
    public static class Default implements IMultiInstanceInvalidationService {
        @Override // androidx.room.IMultiInstanceInvalidationService
        /* JADX INFO: renamed from: N */
        public void mo40411N(int i3, String[] strArr) {
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        /* JADX INFO: renamed from: P */
        public int mo40412P(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMultiInstanceInvalidationService {

        /* JADX INFO: loaded from: classes8.dex */
        private static class Proxy implements IMultiInstanceInvalidationService {

            /* JADX INFO: renamed from: b */
            private IBinder f47100b;

            Proxy(IBinder iBinder) {
                this.f47100b = iBinder;
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* JADX INFO: renamed from: N */
            public void mo40411N(int i3, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeStringArray(strArr);
                    this.f47100b.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* JADX INFO: renamed from: P */
            public int mo40412P(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeStrongInterface(iMultiInstanceInvalidationCallback);
                    parcelObtain.writeString(str);
                    this.f47100b.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f47100b;
            }
        }

        public Stub() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
        }

        /* JADX INFO: renamed from: h0 */
        public static IMultiInstanceInvalidationService m40414h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationService)) ? new Proxy(iBinder) : (IMultiInstanceInvalidationService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            }
            if (i3 == 1598968902) {
                parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
                return true;
            }
            if (i3 == 1) {
                int iMo40412P = mo40412P(IMultiInstanceInvalidationCallback.Stub.m40410h0(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo40412P);
            } else if (i3 == 2) {
                mo40413f0(IMultiInstanceInvalidationCallback.Stub.m40410h0(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i3 != 3) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                mo40411N(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: N */
    void mo40411N(int i3, String[] strArr);

    /* JADX INFO: renamed from: P */
    int mo40412P(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str);

    /* JADX INFO: renamed from: f0 */
    void mo40413f0(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i3);
}
