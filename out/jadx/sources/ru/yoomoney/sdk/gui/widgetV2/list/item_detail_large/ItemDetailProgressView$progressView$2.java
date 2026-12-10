package ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.progress.HorizontalProgressBar;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ItemDetailProgressView$progressView$2 extends Lambda implements Function0<HorizontalProgressBar> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ItemDetailProgressView f190917g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final HorizontalProgressBar invoke() {
        return (HorizontalProgressBar) this.f190917g.findViewById(R.id.f189879U);
    }
}
