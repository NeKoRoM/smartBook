package com.kursx.smartbook.server.security;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.server.security.D */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/security/D;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/pm/Signature;", "a", "(Landroid/content/Context;)Landroid/content/pm/Signature;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class C15349D {

    /* JADX INFO: renamed from: a */
    public static final C15349D f114997a = new C15349D();

    private C15349D() {
    }

    /* JADX INFO: renamed from: b */
    private final String m106512b(Context context) {
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: a */
    public final Signature m106513a(Context context) {
        Object objM150685b;
        Signature[] apkContentsSigners;
        Intrinsics.m151744j(context, "context");
        C15348A.f114995a.m106510a(new String[0]);
        if (Build.VERSION.SDK_INT >= 28) {
            String strM106512b = m106512b(context);
            Intrinsics.m151743i(strM106512b, "packageName(...)");
            apkContentsSigners = ContextExtensionsKt.m101030b(context, strM106512b, 134217728).signingInfo.getApkContentsSigners();
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                String strM106512b2 = m106512b(context);
                Intrinsics.m151743i(strM106512b2, "packageName(...)");
                objM150685b = Result.m150685b(ContextExtensionsKt.m101030b(context, strM106512b2, 64).signatures);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            if (Result.m150690g(objM150685b)) {
                objM150685b = null;
            }
            apkContentsSigners = (Signature[]) objM150685b;
        }
        if (apkContentsSigners != null) {
            return (Signature) ArraysKt.m150996q0(apkContentsSigners);
        }
        return null;
    }
}
