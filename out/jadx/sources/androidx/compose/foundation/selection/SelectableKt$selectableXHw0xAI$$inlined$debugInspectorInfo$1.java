package androidx.compose.foundation.selection;

import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.Role;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.SelectableKt$selectable-XHw0xAI$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class SelectableKt$selectableXHw0xAI$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f9450g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ boolean f9451h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Role f9452i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f9453j;

    /* JADX INFO: renamed from: b */
    public final void m6839b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("selectable");
        inspectorInfo.getProperties().m21411c("selected", Boolean.valueOf(this.f9450g));
        inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(this.f9451h));
        inspectorInfo.getProperties().m21411c("role", this.f9452i);
        inspectorInfo.getProperties().m21411c("onClick", this.f9453j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m6839b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
