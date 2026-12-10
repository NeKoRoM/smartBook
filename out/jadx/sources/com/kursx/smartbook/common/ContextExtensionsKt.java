package com.kursx.smartbook.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.Toast;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Z", "", "messageId", IronSourceConstants.EVENTS_DURATION, "", "c", "(Landroid/content/Context;II)V", "", PglCryptUtils.KEY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Ljava/lang/String;I)V", "g", "(Landroid/content/Context;)I", "h", "(Landroid/content/Context;)Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "flag", "Landroid/content/pm/PackageInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/String;I)Landroid/content/pm/PackageInfo;", "common_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ContextExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m101029a(Context context) {
        Intrinsics.m151744j(context, "<this>");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: b */
    public static final PackageInfo m101030b(Context context, String packageName, int i3) throws PackageManager.NameNotFoundException {
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(i3));
            Intrinsics.m151741g(packageInfo);
            return packageInfo;
        }
        PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(packageName, i3);
        Intrinsics.m151741g(packageInfo2);
        return packageInfo2;
    }

    /* JADX INFO: renamed from: c */
    public static final void m101031c(Context context, int i3, int i4) {
        Intrinsics.m151744j(context, "<this>");
        Toast.makeText(context, context.getString(i3), i4).show();
    }

    /* JADX INFO: renamed from: d */
    public static final void m101032d(Context context, String message, int i3) {
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(message, "message");
        Toast.makeText(context, message, i3).show();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m101033e(Context context, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        m101031c(context, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m101034f(Context context, String str, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        m101032d(context, str, i3);
    }

    /* JADX INFO: renamed from: g */
    public static final int m101035g(Context context) {
        Intrinsics.m151744j(context, "<this>");
        if (Build.VERSION.SDK_INT >= 28) {
            String packageName = context.getPackageName();
            Intrinsics.m151743i(packageName, "getPackageName(...)");
            return (int) m101030b(context, packageName, 0).getLongVersionCode();
        }
        String packageName2 = context.getPackageName();
        Intrinsics.m151743i(packageName2, "getPackageName(...)");
        return m101030b(context, packageName2, 0).versionCode;
    }

    /* JADX INFO: renamed from: h */
    public static final String m101036h(Context context) {
        Intrinsics.m151744j(context, "<this>");
        String packageName = context.getPackageName();
        Intrinsics.m151743i(packageName, "getPackageName(...)");
        String versionName = m101030b(context, packageName, 0).versionName;
        Intrinsics.m151743i(versionName, "versionName");
        return versionName;
    }
}
