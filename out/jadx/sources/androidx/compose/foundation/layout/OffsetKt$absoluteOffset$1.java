package androidx.compose.foundation.layout;

import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class OffsetKt$absoluteOffset$1 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ float f7646g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f7647h;

    /* JADX INFO: renamed from: b */
    public final void m5353b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("absoluteOffset");
        inspectorInfo.getProperties().m21411c("x", C1840Dp.m23551d(this.f7646g));
        inspectorInfo.getProperties().m21411c("y", C1840Dp.m23551d(this.f7647h));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m5353b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
