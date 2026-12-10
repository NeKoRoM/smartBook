package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C16504b {

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.b$a */
    /* JADX INFO: loaded from: classes4.dex */
    public final class a {

        /* JADX INFO: renamed from: b */
        private final String f123574b;

        /* JADX INFO: renamed from: c */
        private final boolean f123575c;

        a(String str, boolean z2) {
            this.f123574b = str;
            this.f123575c = z2;
        }

        /* JADX INFO: renamed from: a */
        public final String m113119a() {
            return this.f123574b;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m113120b() {
            return this.f123575c;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    private final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f123576a;

        /* JADX INFO: renamed from: c */
        private final LinkedBlockingQueue<IBinder> f123578c;

        private b() {
            this.f123578c = new LinkedBlockingQueue<>(1);
            this.f123576a = false;
        }

        /* JADX INFO: renamed from: a */
        public final IBinder m113121a() throws InterruptedException {
            if (this.f123576a) {
                throw new IllegalStateException();
            }
            this.f123576a = true;
            return this.f123578c.take();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f123578c.put(iBinder);
            } catch (InterruptedException e3) {
                C16489af.m112967b("AdvertisingIdClient", e3.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.b$c */
    private final class c implements IInterface {

        /* JADX INFO: renamed from: b */
        private IBinder f123580b;

        public c(IBinder iBinder) {
            this.f123580b = iBinder;
        }

        /* JADX INFO: renamed from: a */
        public final String m113122a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f123580b.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String string = parcelObtain2.readString();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return string;
            } catch (Throwable th) {
                try {
                    C16489af.m112967b("AdvertisingIdClient", th.getMessage());
                    return null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m113123a(boolean z2) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            boolean z3 = false;
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z2 ? 1 : 0);
                this.f123580b.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                if (parcelObtain2.readInt() != 0) {
                    z3 = true;
                }
            } catch (Throwable th) {
                try {
                    C16489af.m112967b("AdvertisingIdClient", th.getMessage());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
            return z3;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f123580b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m113118a(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, bVar, 1)) {
            throw new IOException("Google Play connection failed");
        }
        try {
            try {
                c cVar = new c(bVar.m113121a());
                a aVar = new a(cVar.m113122a(), cVar.m113123a(true));
                context.unbindService(bVar);
                return aVar;
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Throwable th) {
            context.unbindService(bVar);
            throw th;
        }
    }
}
