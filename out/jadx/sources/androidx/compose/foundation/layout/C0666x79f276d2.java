package androidx.compose.foundation.layout;

import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.TextUnit;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-Y_r0B1c$$inlined$debugInspectorInfo$1 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0666x79f276d2 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AlignmentLine f7205g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ long f7206h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ long f7207i;

    /* JADX INFO: renamed from: b */
    public final void m4993b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("paddingFrom");
        inspectorInfo.getProperties().m21411c("alignmentLine", this.f7205g);
        inspectorInfo.getProperties().m21411c("before", TextUnit.m23651b(this.f7206h));
        inspectorInfo.getProperties().m21411c("after", TextUnit.m23651b(this.f7207i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m4993b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
