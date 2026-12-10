package androidx.compose.foundation.selection;

import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.state.ToggleableState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-XHw0xAI$$inlined$debugInspectorInfo$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/platform/InspectorInfo;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0790xe307cea3 extends Lambda implements Function1<InspectorInfo, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ToggleableState f9483g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ boolean f9484h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Role f9485i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f9486j;

    /* JADX INFO: renamed from: b */
    public final void m6853b(InspectorInfo inspectorInfo) {
        inspectorInfo.m21305b("triStateToggleable");
        inspectorInfo.getProperties().m21411c("state", this.f9483g);
        inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(this.f9484h));
        inspectorInfo.getProperties().m21411c("role", this.f9485i);
        inspectorInfo.getProperties().m21411c("onClick", this.f9486j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m6853b((InspectorInfo) obj);
        return Unit.f175455a;
    }
}
