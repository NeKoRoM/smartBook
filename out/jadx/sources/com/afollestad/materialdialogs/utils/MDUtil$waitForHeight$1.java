package com.afollestad.materialdialogs.utils;

import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"com/afollestad/materialdialogs/utils/MDUtil$waitForHeight$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "getLastHeight", "()Ljava/lang/Integer;", "setLastHeight", "(Ljava/lang/Integer;)V", "lastHeight", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class MDUtil$waitForHeight$1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Integer lastHeight;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ View f50863c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function1 f50864d;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Integer num = this.lastHeight;
        if (num != null) {
            int measuredHeight = this.f50863c.getMeasuredHeight();
            if (num != null && num.intValue() == measuredHeight) {
                this.f50863c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            }
        }
        if (this.f50863c.getMeasuredWidth() <= 0 || this.f50863c.getMeasuredHeight() <= 0) {
            return;
        }
        Integer num2 = this.lastHeight;
        int measuredHeight2 = this.f50863c.getMeasuredHeight();
        if (num2 != null && num2.intValue() == measuredHeight2) {
            return;
        }
        this.lastHeight = Integer.valueOf(this.f50863c.getMeasuredHeight());
        this.f50864d.invoke(this.f50863c);
    }
}
