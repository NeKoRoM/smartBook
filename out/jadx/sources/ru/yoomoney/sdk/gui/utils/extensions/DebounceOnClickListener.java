package ru.yoomoney.sdk.gui.utils.extensions;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/gui/utils/extensions/DebounceOnClickListener;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "intervalMillis", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "doClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DebounceOnClickListener implements View.OnClickListener {

    /* JADX INFO: renamed from: f */
    private static boolean f190285f = true;

    /* JADX INFO: renamed from: g */
    private static final Runnable f190286g = new Runnable() { // from class: ru.yoomoney.sdk.gui.utils.extensions.a
        @Override // java.lang.Runnable
        public final void run() {
            DebounceOnClickListener.m166255b();
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long intervalMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 doClick;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m166255b() {
        f190285f = true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        if (f190285f) {
            f190285f = false;
            v2.postDelayed(f190286g, this.intervalMillis);
            this.doClick.invoke(v2);
        }
    }
}
