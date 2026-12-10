package androidx.compose.foundation;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.platform.InspectorInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class BackgroundKt$background$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ float f5500g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Brush f5501h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Shape f5502i;

    /* JADX INFO: renamed from: b */
    public final void m3853b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b(C23480G2.f163257g);
        inspectorInfo.getProperties().m21411c("alpha", Float.valueOf(this.f5500g));
        inspectorInfo.getProperties().m21411c("brush", this.f5501h);
        inspectorInfo.getProperties().m21411c("shape", this.f5502i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m3853b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
