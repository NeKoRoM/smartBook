package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public interface IListenableWorkerImpl extends IInterface {

    /* JADX INFO: renamed from: j8 */
    public static final String f49447j8 = "androidx$work$multiprocess$IListenableWorkerImpl".replace('$', '.');

    /* JADX INFO: loaded from: classes13.dex */
    public static class Default implements IListenableWorkerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IListenableWorkerImpl {

        /* JADX INFO: loaded from: classes2.dex */
        private static class Proxy implements IListenableWorkerImpl {

            /* JADX INFO: renamed from: b */
            private IBinder f49448b;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49448b;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IListenableWorkerImpl.f49447j8;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i3 == 1) {
                m42562h(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
            } else {
                if (i3 != 2) {
                    return super.onTransact(i3, parcel, parcel2, i4);
                }
                m42563u(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: h */
    void m42562h(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: u */
    void m42563u(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);
}
