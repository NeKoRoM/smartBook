package androidx.p507navigation;

import android.app.Activity;
import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavDeepLinkBuilder$activity$2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroid/content/Context;", "it", "Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroid/app/Activity;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class C28427NavDeepLinkBuilder$activity$2 extends Lambda implements Function1<Context, Activity> {

    /* JADX INFO: renamed from: g */
    public static final C28427NavDeepLinkBuilder$activity$2 f45807g = new C28427NavDeepLinkBuilder$activity$2();

    C28427NavDeepLinkBuilder$activity$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Activity invoke(Context it) {
        Intrinsics.m151744j(it, "it");
        if (it instanceof Activity) {
            return (Activity) it;
        }
        return null;
    }
}
