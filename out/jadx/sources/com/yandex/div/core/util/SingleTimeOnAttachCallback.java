package com.yandex.div.core.util;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/util/SingleTimeOnAttachCallback;", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function0;", "", "onAttachAction", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "Lkotlin/jvm/functions/Function0;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SingleTimeOnAttachCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Function0 onAttachAction;

    public SingleTimeOnAttachCallback(View view, Function0 function0) {
        Intrinsics.m151744j(view, "view");
        this.onAttachAction = function0;
        if (view.isAttachedToWindow()) {
            m120810b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m120809a() {
        this.onAttachAction = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m120810b() {
        Function0 function0 = this.onAttachAction;
        if (function0 != null) {
            function0.invoke();
        }
        this.onAttachAction = null;
    }
}
