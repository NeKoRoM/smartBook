package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.node.LookaheadCapablePlaceable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"androidx/compose/ui/layout/MeasureScope$layout$1", "Landroidx/compose/ui/layout/MeasureResult;", "", TtmlNode.TAG_P, "()V", "", "a", "I", "getWidth", "()I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHeight", "height", "", "Landroidx/compose/ui/layout/AlignmentLine;", "c", "Ljava/util/Map;", C13832nb.f102296q, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "Lkotlin/ExtensionFunctionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MeasureScope$layout$1 implements MeasureResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map alignmentLines;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 rulers;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ int f28135e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ MeasureScope f28136f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f28137g;

    @Override // androidx.compose.p005ui.layout.MeasureResult
    public int getHeight() {
        return this.height;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    public int getWidth() {
        return this.width;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: n, reason: from getter */
    public Map getAlignmentLines() {
        return this.alignmentLines;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: o, reason: from getter */
    public Function1 getRulers() {
        return this.rulers;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: p */
    public void mo5798p() {
        MeasureScope measureScope = this.f28136f;
        if (measureScope instanceof LookaheadCapablePlaceable) {
            this.f28137g.invoke(((LookaheadCapablePlaceable) measureScope).getPlacementScope());
        } else {
            this.f28137g.invoke(new SimplePlacementScope(this.f28135e, this.f28136f.getLayoutDirection()));
        }
    }
}
