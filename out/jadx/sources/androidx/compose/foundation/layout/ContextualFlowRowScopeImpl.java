package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0014\u001a\u00020\u000b*\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Landroidx/compose/foundation/layout/ContextualFlowRowScopeImpl;", "Landroidx/compose/foundation/layout/FlowRowScope;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "", "lineIndex", "indexInLine", "Landroidx/compose/ui/unit/Dp;", "maxWidthInLine", "maxHeight", "<init>", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Alignment$Vertical;", "alignment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/ui/Modifier;", "", "weight", "", "fill", "a", "(Landroidx/compose/ui/Modifier;FZ)Landroidx/compose/ui/Modifier;", "I", "getLineIndex", "()I", "getIndexInLine", "c", "F", "getMaxWidthInLine-D9Ej5fM", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMaxHeight-D9Ej5fM", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContextualFlowRowScopeImpl implements FlowRowScope, ContextualFlowRowScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int lineIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int indexInLine;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float maxWidthInLine;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float maxHeight;

    /* JADX INFO: renamed from: e */
    private final /* synthetic */ FlowRowScopeInstance f7389e;

    private ContextualFlowRowScopeImpl(int i3, int i4, float f3, float f4) {
        this.lineIndex = i3;
        this.indexInLine = i4;
        this.maxWidthInLine = f3;
        this.maxHeight = f4;
        this.f7389e = FlowRowScopeInstance.f7592b;
    }

    public /* synthetic */ ContextualFlowRowScopeImpl(int i3, int i4, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i4, f3, f4);
    }

    @Override // androidx.compose.foundation.layout.RowScope
    /* JADX INFO: renamed from: a */
    public Modifier mo5139a(Modifier modifier, float f3, boolean z2) {
        return this.f7389e.mo5139a(modifier, f3, z2);
    }

    @Override // androidx.compose.foundation.layout.RowScope
    /* JADX INFO: renamed from: b */
    public Modifier mo5140b(Modifier modifier, Alignment.Vertical vertical) {
        return this.f7389e.mo5140b(modifier, vertical);
    }
}
