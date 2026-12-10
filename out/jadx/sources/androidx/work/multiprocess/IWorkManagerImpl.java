package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public interface IWorkManagerImpl extends IInterface {

    /* JADX INFO: renamed from: k8 */
    public static final String f49449k8 = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', '.');

    /* JADX INFO: loaded from: classes6.dex */
    public static class Default implements IWorkManagerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IWorkManagerImpl {

        /* JADX INFO: loaded from: classes13.dex */
        private static class Proxy implements IWorkManagerImpl {

            /* JADX INFO: renamed from: b */
            private IBinder f49450b;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49450b;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
            String str = IWorkManagerImpl.f49449k8;
            if (i3 >= 1 && i3 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i3 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i3) {
                case 1:
                    m42565C(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 2:
                    m42571m(parcel.readString(), parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 3:
                    m42573o(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 4:
                    m42567J(parcel.readString(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 5:
                    m42564A(parcel.readString(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 6:
                    m42570a(parcel.readString(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 7:
                    m42566D(IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 8:
                    m42568R(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 9:
                    m42572n(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                case 10:
                    m42569Y(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m42575h0(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i3, parcel, parcel2, i4);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    void m42564A(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: C */
    void m42565C(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: D */
    void m42566D(IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: J */
    void m42567J(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: R */
    void m42568R(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: Y */
    void m42569Y(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: a */
    void m42570a(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: m */
    void m42571m(String str, byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: n */
    void m42572n(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: o */
    void m42573o(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);
}
