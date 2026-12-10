package com.json;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.na */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/na;", "", "Landroid/content/Context;", "context", "", "dimensionInPixels", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13831na {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13831na f102258a = new C13831na();

    private C13831na() {
    }

    /* JADX INFO: renamed from: a */
    private final int m97094a(Context context, int dimensionInPixels) {
        return MathKt.m151831d(dimensionInPixels / context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: a */
    public final int m97095a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return m97094a(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    /* JADX INFO: renamed from: b */
    public final int m97096b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return m97094a(context, context.getResources().getDisplayMetrics().widthPixels);
    }
}
