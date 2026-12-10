package com.kursx.smartbook.auth;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/auth/EmailClientLauncher;", "", "<init>", "()V", "Landroid/app/Activity;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "", "a", "(Landroid/app/Activity;Ljava/lang/String;)Z", "activity", "email", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Ljava/lang/String;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "supportedEmailClients", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EmailClientLauncher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LinkedHashMap supportedEmailClients = MapsKt.m151209n(TuplesKt.m150704a("@gmail.", "com.google.android.gm"), TuplesKt.m150704a("@outlook.", "com.microsoft.office.outlook"), TuplesKt.m150704a("@mail.", "ru.mail.mailapp"), TuplesKt.m150704a("@yandex.", "ru.yandex.mail"), TuplesKt.m150704a("@rambler.", "ru.rambler.mail"), TuplesKt.m150704a("@vk.", "com.vk.mail"));

    /* JADX INFO: renamed from: a */
    private final boolean m100126a(Activity activity, String str) {
        try {
            Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                return true;
            }
            launchIntentForPackage.addFlags(DriveFile.MODE_READ_ONLY);
            activity.startActivity(launchIntentForPackage);
            return true;
        } catch (ActivityNotFoundException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m100127b(Activity activity, String email) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(email, "email");
        for (Object obj : this.supportedEmailClients.keySet()) {
            Intrinsics.m151743i(obj, "next(...)");
            String str = (String) obj;
            if (StringsKt.m158007W(email, str, false, 2, null) && m100126a(activity, (String) MapsKt.m151207l(this.supportedEmailClients, str))) {
                return;
            }
        }
        for (Object obj2 : this.supportedEmailClients.values()) {
            Intrinsics.m151743i(obj2, "next(...)");
            if (m100126a(activity, (String) obj2)) {
                return;
            }
        }
        for (Object obj3 : this.supportedEmailClients.values()) {
            Intrinsics.m151743i(obj3, "next(...)");
            if (m100126a(activity, (String) obj3)) {
                return;
            }
        }
    }
}
