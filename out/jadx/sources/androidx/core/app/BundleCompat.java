package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class BundleCompat {
    /* JADX INFO: renamed from: a */
    public static IBinder m26414a(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m26415b(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
