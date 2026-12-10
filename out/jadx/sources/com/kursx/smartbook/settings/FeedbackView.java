package com.kursx.smartbook.settings;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/settings/FeedbackView;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "configKey", "", "packages", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FeedbackView {

    /* JADX INFO: renamed from: a */
    public static final FeedbackView f115209a = new FeedbackView();

    private FeedbackView() {
    }

    /* JADX INFO: renamed from: a */
    private final void m106613a(Context context, String configKey, List packages, FirebaseRemoteConfig remoteConfig) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(remoteConfig.mo101051a(configKey)));
        List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.m151741g(listQueryIntentActivities);
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (packages.contains(resolveInfo.activityInfo.packageName)) {
                intent.setPackage(resolveInfo.activityInfo.packageName);
                break;
            }
        }
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m106614b(Context context, FirebaseRemoteConfig remoteConfig, RegionManagerImpl regionManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(regionManager, "regionManager");
        m106613a(context, regionManager.m108433o() ? "telegram_group" : "telegram_group_en", CollectionsKt.m151045q("org.telegram.messenger", "org.telegram.messenger.web"), remoteConfig);
    }
}
