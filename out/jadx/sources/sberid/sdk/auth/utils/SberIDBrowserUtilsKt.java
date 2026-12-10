package sberid.sdk.auth.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Log;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import sberid.sdk.auth.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Landroid/content/Context;", "context", "Landroid/net/Uri;", "merchantUri", "", "e", "(Landroid/content/Context;Landroid/net/Uri;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "a", "(Landroid/content/Context;)Ljava/lang/String;", "", "intentFlags", "", "Landroid/content/pm/ResolveInfo;", "c", "(Landroid/content/Context;I)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "SberIdSDK_release"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class SberIDBrowserUtilsKt {
    /* JADX INFO: renamed from: a */
    private static final String m167415a(Context context) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.m151152w0(m167417c(context, 65536));
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        List listM167417c = m167417c(context, 131072);
        if (CollectionsKt.m151126j0(listM167417c, "com.android.chrome")) {
            return "com.android.chrome";
        }
        ResolveInfo resolveInfo2 = (ResolveInfo) CollectionsKt.m151152w0(listM167417c);
        if (resolveInfo2 == null || (activityInfo = resolveInfo2.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    /* JADX INFO: renamed from: b */
    private static final List m167416b(Context context, int i3) {
        PackageManager packageManager = context.getPackageManager();
        Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts(HttpRequest.DEFAULT_SCHEME, "", null));
        Intrinsics.m151743i(data, "Intent()\n        .setAct…StringUtils.EMPTY, null))");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(data, i3);
        Intrinsics.m151743i(listQueryIntentActivities, "packageManager.queryInte…ivityIntent, intentFlags)");
        return listQueryIntentActivities;
    }

    /* JADX INFO: renamed from: c */
    private static final List m167417c(Context context, int i3) {
        List<ResolveInfo> listM167416b = m167416b(context, i3);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listM167416b) {
            Intent intent = new Intent();
            intent.setAction("android.support.customtabs.action.CustomTabsService");
            intent.setPackage(resolveInfo.activityInfo.packageName);
            if (context.getPackageManager().resolveService(intent, 131072) != null && !Intrinsics.m151739e(resolveInfo.activityInfo.packageName, "com.yandex.browser")) {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m167418d(Context context, Uri merchantUri) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(merchantUri, "merchantUri");
        if (CollectionUtils.m165877a(m167416b(context, 131072))) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(merchantUri);
        Unit unit = Unit.f175455a;
        context.startActivity(intent);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m167419e(Context context, Uri merchantUri) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(merchantUri, "merchantUri");
        String strM167415a = m167415a(context);
        if (strM167415a != null) {
            try {
                CustomTabColorSchemeParams customTabColorSchemeParamsM1994a = new CustomTabColorSchemeParams.Builder().m1995b(ContextCompat.getColor(context, R.color.f194389a)).m1994a();
                Intrinsics.m151743i(customTabColorSchemeParamsM1994a, "CustomTabColorSchemePara…ry))\n            .build()");
                CustomTabsIntent customTabsIntentM2012a = new CustomTabsIntent.Builder().m2014d(customTabColorSchemeParamsM1994a).m2019k(true).m2012a();
                Intrinsics.m151743i(customTabsIntentM2012a, "CustomTabsIntent.Builder…rue)\n            .build()");
                customTabsIntentM2012a.f3736a.setPackage(strM167415a);
                Log.d("CustomTabsUtils", "CustomTabs was launched with URL: " + merchantUri);
                customTabsIntentM2012a.m2003a(context, merchantUri);
                return true;
            } catch (Throwable th) {
                Log.e("CustomTabsUtils", String.valueOf(th.getMessage()), th);
            }
        }
        return false;
    }
}
