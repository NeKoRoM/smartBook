package com.afollestad.materialdialogs;

import android.content.Context;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroid/content/Context;", "context", "Lcom/afollestad/materialdialogs/DialogBehavior;", "dialogBehavior", "", "a", "(Landroid/content/Context;Lcom/afollestad/materialdialogs/DialogBehavior;)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Z", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class ThemeKt {
    /* JADX INFO: renamed from: a */
    public static final int m43425a(Context context, DialogBehavior dialogBehavior) {
        Intrinsics.m151745k(context, "context");
        Intrinsics.m151745k(dialogBehavior, "dialogBehavior");
        return dialogBehavior.mo43391a(!m43426b(context));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m43426b(Context context) {
        Intrinsics.m151745k(context, "context");
        MDUtil mDUtil = MDUtil.f50860a;
        return MDUtil.m43534h(mDUtil, MDUtil.m43536l(mDUtil, context, null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null), 0.0d, 1, null);
    }
}
