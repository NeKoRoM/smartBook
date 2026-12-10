package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.p196a.BinderC9630b;
import com.google.android.p196a.C9629a;
import com.google.android.p196a.C9631c;

/* JADX INFO: loaded from: classes8.dex */
public interface IGetInstallReferrerService extends IInterface {

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class Stub extends BinderC9630b implements IGetInstallReferrerService {

        /* JADX INFO: loaded from: classes8.dex */
        public static class Proxy extends C9629a implements IGetInstallReferrerService {
            Proxy(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            /* JADX INFO: renamed from: g */
            public final Bundle mo74370g(Bundle bundle) {
                Parcel parcelM66570h0 = m66570h0();
                C9631c.m66574b(parcelM66570h0, bundle);
                Parcel parcelM66571i0 = m66571i0(parcelM66570h0);
                Bundle bundle2 = (Bundle) C9631c.m66573a(parcelM66571i0, Bundle.CREATOR);
                parcelM66571i0.recycle();
                return bundle2;
            }
        }

        /* JADX INFO: renamed from: i0 */
        public static IGetInstallReferrerService m74371i0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.p196a.BinderC9630b
        /* JADX INFO: renamed from: h0 */
        protected final boolean mo66572h0(int i3, Parcel parcel, Parcel parcel2) {
            if (i3 != 1) {
                return false;
            }
            Bundle bundleMo74370g = mo74370g((Bundle) C9631c.m66573a(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            C9631c.m66575c(parcel2, bundleMo74370g);
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    Bundle mo74370g(Bundle bundle);
}
