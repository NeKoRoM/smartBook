package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fi */
/* JADX INFO: loaded from: classes4.dex */
public final class C24109fi {

    /* JADX INFO: renamed from: a */
    public final Context f164805a;

    /* JADX INFO: renamed from: b */
    public final SafePackageManager f164806b;

    public C24109fi(Context context, SafePackageManager safePackageManager) {
        this.f164805a = context;
        this.f164806b = safePackageManager;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m145145a() {
        ArrayList arrayList = new ArrayList();
        SafePackageManager safePackageManager = this.f164806b;
        Context context = this.f164805a;
        PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 4096);
        if (packageInfo == null) {
            return arrayList;
        }
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr == null) {
            return arrayList;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (iArr == null || iArr.length <= i3 || (iArr[i3] & 2) == 0) {
                arrayList.add(new PermissionState(str, false));
            } else {
                arrayList.add(new PermissionState(str, true));
            }
        }
        return arrayList;
    }
}
