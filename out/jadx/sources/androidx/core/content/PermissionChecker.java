package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.annotation.RestrictTo;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.util.ObjectsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public final class PermissionChecker {

    /* JADX INFO: loaded from: classes13.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface PermissionResult {
    }

    /* JADX INFO: renamed from: a */
    public static int m26924a(Context context, String str, int i3, int i4, String str2) {
        if (context.checkPermission(str, i3, i4) == -1) {
            return -1;
        }
        String strM26406c = AppOpsManagerCompat.m26406c(str);
        if (strM26406c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i4);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i4 || !ObjectsCompat.m27654a(context.getPackageName(), str2)) ? AppOpsManagerCompat.m26405b(context, strM26406c, str2) : AppOpsManagerCompat.m26404a(context, i4, strM26406c, str2)) == 0 ? 0 : -2;
    }

    /* JADX INFO: renamed from: b */
    public static int m26925b(Context context, String str) {
        return m26924a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
