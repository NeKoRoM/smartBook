package com.yandex.metrica;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface IMetricaService extends IInterface {

    /* JADX INFO: renamed from: com.yandex.metrica.IMetricaService$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class AbstractBinderC19768a extends Binder implements IMetricaService {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int f144479b = 0;

        /* JADX INFO: renamed from: com.yandex.metrica.IMetricaService$a$a */
        /* JADX INFO: loaded from: classes4.dex */
        private static class a implements IMetricaService {

            /* JADX INFO: renamed from: b */
            private IBinder f144480b;

            a(IBinder iBinder) {
                this.f144480b = iBinder;
            }

            @Override // com.yandex.metrica.IMetricaService
            /* JADX INFO: renamed from: a */
            public void mo129867a(int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(i3);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f144480b.transact(5, parcelObtain, null, 1)) {
                        int i4 = AbstractBinderC19768a.f144479b;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.yandex.metrica.IMetricaService
            /* JADX INFO: renamed from: a */
            public void mo129868a(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f144480b.transact(4, parcelObtain, null, 1)) {
                        int i3 = AbstractBinderC19768a.f144479b;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f144480b;
            }

            @Override // com.yandex.metrica.IMetricaService
            /* JADX INFO: renamed from: b */
            public void mo129869b(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f144480b.transact(3, parcelObtain, null, 1)) {
                        int i3 = AbstractBinderC19768a.f144479b;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.yandex.metrica.IMetricaService
            public void reportData(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f144480b.transact(2, parcelObtain, null, 1)) {
                        int i3 = AbstractBinderC19768a.f144479b;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC19768a() {
            attachInterface(this, "com.yandex.metrica.IMetricaService");
        }

        /* JADX INFO: renamed from: h0 */
        public static IMetricaService m129870h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.metrica.IMetricaService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMetricaService)) ? new a(iBinder) : (IMetricaService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
            if (i3 == 1598968902) {
                parcel2.writeString("com.yandex.metrica.IMetricaService");
                return true;
            }
            if (i3 == 1) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.f144481d.mo130076a(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i3 == 2) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.f144481d.reportData(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i3 == 3) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.f144481d.mo130079b(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i3 == 4) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.f144481d.mo130073a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i3 != 5) {
                return super.onTransact(i3, parcel, parcel2, i4);
            }
            parcel.enforceInterface("com.yandex.metrica.IMetricaService");
            MetricaService.f144481d.mo130069a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo129867a(int i3, Bundle bundle);

    /* JADX INFO: renamed from: a */
    void mo129868a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    void mo129869b(Bundle bundle);

    void reportData(Bundle bundle);
}
