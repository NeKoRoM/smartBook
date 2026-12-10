package androidx.compose.p005ui.layout;

import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR'\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0002\b\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m150671d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1", "Landroidx/compose/ui/layout/MeasureResult;", "", TtmlNode.TAG_P, "()V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", C13832nb.f102296q, "()Ljava/util/Map;", "alignmentLines", "getHeight", "()I", "height", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "Lkotlin/ExtensionFunctionType;", "o", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", "width", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNodeSubcompositionsState$createMeasureResult$1 implements MeasureResult {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ MeasureResult f28113a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f28114b;

    @Override // androidx.compose.p005ui.layout.MeasureResult
    public int getHeight() {
        return this.f28113a.getHeight();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    public int getWidth() {
        return this.f28113a.getWidth();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: n */
    public Map mo5796n() {
        return this.f28113a.mo5796n();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: o */
    public Function1 mo5797o() {
        return this.f28113a.mo5797o();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: p */
    public void mo5798p() {
        this.f28114b.invoke();
    }
}
