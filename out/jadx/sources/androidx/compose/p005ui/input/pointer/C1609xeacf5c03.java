package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.platform.InspectorInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$$inlined$debugInspectorInfo$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C1609xeacf5c03 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ RequestDisallowInterceptTouchEvent f27901g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f27902h;

    /* JADX INFO: renamed from: b */
    public final void m19455b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("pointerInteropFilter");
        inspectorInfo.getProperties().m21411c("requestDisallowInterceptTouchEvent", this.f27901g);
        inspectorInfo.getProperties().m21411c("onTouchEvent", this.f27902h);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m19455b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
