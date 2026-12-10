package androidx.compose.foundation.layout;

import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class PaddingKt$absolutePadding$1 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ float f7673g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f7674h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ float f7675i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ float f7676j;

    /* JADX INFO: renamed from: b */
    public final void m5396b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("absolutePadding");
        inspectorInfo.getProperties().m21411c(TtmlNode.LEFT, C1840Dp.m23551d(this.f7673g));
        inspectorInfo.getProperties().m21411c("top", C1840Dp.m23551d(this.f7674h));
        inspectorInfo.getProperties().m21411c(TtmlNode.RIGHT, C1840Dp.m23551d(this.f7675i));
        inspectorInfo.getProperties().m21411c("bottom", C1840Dp.m23551d(this.f7676j));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m5396b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
