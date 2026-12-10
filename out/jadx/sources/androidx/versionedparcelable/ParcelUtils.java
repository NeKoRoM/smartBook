package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes14.dex */
public class ParcelUtils {
    /* JADX INFO: renamed from: a */
    public static VersionedParcelable m41214a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return ((ParcelImpl) parcelable).m41211c();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* JADX INFO: renamed from: b */
    public static VersionedParcelable m41215b(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(ParcelUtils.class.getClassLoader());
            return m41214a(bundle2.getParcelable("a"));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m41216c(Bundle bundle, String str, VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("a", m41217d(versionedParcelable));
        bundle.putParcelable(str, bundle2);
    }

    /* JADX INFO: renamed from: d */
    public static Parcelable m41217d(VersionedParcelable versionedParcelable) {
        return new ParcelImpl(versionedParcelable);
    }
}
