package androidx.compose.p005ui.node;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.HorizontalAlignmentLine;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\b*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010J\u001e\u0010\u001b\u001a\u00020\u0019*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H$ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010.\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u00102\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\"\u00105\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R\"\u00108\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u0018\u00109\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0014\u0010>\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010%R\u0014\u0010@\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010%R$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011*\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b/\u0010A\u0082\u0001\u0002CD\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m150671d2 = {"Landroidx/compose/ui/node/AlignmentLines;", "", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "alignmentLinesOwner", "<init>", "(Landroidx/compose/ui/node/AlignmentLinesOwner;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "initialPosition", "Landroidx/compose/ui/node/NodeCoordinator;", "initialCoordinator", "", "c", "(Landroidx/compose/ui/layout/AlignmentLine;ILandroidx/compose/ui/node/NodeCoordinator;)V", "o", "()V", "", "h", "()Ljava/util/Map;", "i", "(Landroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/layout/AlignmentLine;)I", C13832nb.f102296q, TtmlNode.TAG_P, "m", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "a", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "f", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "g", "()Z", "setDirty$ui_release", "(Z)V", "dirty", "getUsedDuringParentMeasurement$ui_release", "u", "usedDuringParentMeasurement", "l", "t", "usedDuringParentLayout", "e", "getPreviousUsedDuringParentLayout$ui_release", CampaignEx.JSON_KEY_AD_Q, "previousUsedDuringParentLayout", "getUsedByModifierMeasurement$ui_release", "s", "usedByModifierMeasurement", "getUsedByModifierLayout$ui_release", "r", "usedByModifierLayout", "queryOwner", "", "Ljava/util/Map;", "alignmentLineMap", "j", "queried", CampaignEx.JSON_KEY_AD_K, "required", "(Landroidx/compose/ui/node/NodeCoordinator;)Ljava/util/Map;", "alignmentLinesMap", "Landroidx/compose/ui/node/LayoutNodeAlignmentLines;", "Landroidx/compose/ui/node/LookaheadAlignmentLines;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AlignmentLines {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AlignmentLinesOwner alignmentLinesOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean dirty;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean usedDuringParentMeasurement;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean usedDuringParentLayout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean previousUsedDuringParentLayout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean usedByModifierMeasurement;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean usedByModifierLayout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private AlignmentLinesOwner queryOwner;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Map alignmentLineMap;

    private AlignmentLines(AlignmentLinesOwner alignmentLinesOwner) {
        this.alignmentLinesOwner = alignmentLinesOwner;
        this.dirty = true;
        this.alignmentLineMap = new HashMap();
    }

    public /* synthetic */ AlignmentLines(AlignmentLinesOwner alignmentLinesOwner, DefaultConstructorMarker defaultConstructorMarker) {
        this(alignmentLinesOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m19905c(AlignmentLine alignmentLine, int initialPosition, NodeCoordinator initialCoordinator) {
        float f3 = initialPosition;
        long jM17475a = OffsetKt.m17475a(f3, f3);
        while (true) {
            jM17475a = mo19906d(initialCoordinator, jM17475a);
            initialCoordinator = initialCoordinator.getWrappedBy();
            Intrinsics.m151741g(initialCoordinator);
            if (Intrinsics.m151739e(initialCoordinator, this.alignmentLinesOwner.mo19928X())) {
                break;
            } else if (mo19907e(initialCoordinator).containsKey(alignmentLine)) {
                float fMo19911i = mo19911i(initialCoordinator, alignmentLine);
                jM17475a = OffsetKt.m17475a(fMo19911i, fMo19911i);
            }
        }
        int iRound = Math.round(alignmentLine instanceof HorizontalAlignmentLine ? Offset.m17463n(jM17475a) : Offset.m17462m(jM17475a));
        Map map = this.alignmentLineMap;
        if (map.containsKey(alignmentLine)) {
            iRound = AlignmentLineKt.m19574c(alignmentLine, ((Number) MapsKt.m151207l(this.alignmentLineMap, alignmentLine)).intValue(), iRound);
        }
        map.put(alignmentLine, Integer.valueOf(iRound));
    }

    /* JADX INFO: renamed from: d */
    protected abstract long mo19906d(NodeCoordinator nodeCoordinator, long j3);

    /* JADX INFO: renamed from: e */
    protected abstract Map mo19907e(NodeCoordinator nodeCoordinator);

    /* JADX INFO: renamed from: f, reason: from getter */
    public final AlignmentLinesOwner getAlignmentLinesOwner() {
        return this.alignmentLinesOwner;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getDirty() {
        return this.dirty;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Map getAlignmentLineMap() {
        return this.alignmentLineMap;
    }

    /* JADX INFO: renamed from: i */
    protected abstract int mo19911i(NodeCoordinator nodeCoordinator, AlignmentLine alignmentLine);

    /* JADX INFO: renamed from: j */
    public final boolean m19912j() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m19913k() {
        m19917o();
        return this.queryOwner != null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getUsedDuringParentLayout() {
        return this.usedDuringParentLayout;
    }

    /* JADX INFO: renamed from: m */
    public final void m19915m() {
        this.dirty = true;
        AlignmentLinesOwner alignmentLinesOwnerMo19926O = this.alignmentLinesOwner.mo19926O();
        if (alignmentLinesOwnerMo19926O == null) {
            return;
        }
        if (this.usedDuringParentMeasurement) {
            alignmentLinesOwnerMo19926O.mo19925D();
        } else if (this.previousUsedDuringParentLayout || this.usedDuringParentLayout) {
            alignmentLinesOwnerMo19926O.requestLayout();
        }
        if (this.usedByModifierMeasurement) {
            this.alignmentLinesOwner.mo19925D();
        }
        if (this.usedByModifierLayout) {
            this.alignmentLinesOwner.requestLayout();
        }
        alignmentLinesOwnerMo19926O.getAlignmentLines().m19915m();
    }

    /* JADX INFO: renamed from: n */
    public final void m19916n() {
        this.alignmentLineMap.clear();
        this.alignmentLinesOwner.mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.AlignmentLines$recalculate$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m19924b(AlignmentLinesOwner alignmentLinesOwner) {
                if (alignmentLinesOwner.getIsPlaced()) {
                    if (alignmentLinesOwner.getAlignmentLines().getDirty()) {
                        alignmentLinesOwner.mo19927V();
                    }
                    Map map = alignmentLinesOwner.getAlignmentLines().alignmentLineMap;
                    AlignmentLines alignmentLines = this.f28237g;
                    for (Map.Entry entry : map.entrySet()) {
                        alignmentLines.m19905c((AlignmentLine) entry.getKey(), ((Number) entry.getValue()).intValue(), alignmentLinesOwner.mo19928X());
                    }
                    NodeCoordinator wrappedBy = alignmentLinesOwner.mo19928X().getWrappedBy();
                    Intrinsics.m151741g(wrappedBy);
                    while (!Intrinsics.m151739e(wrappedBy, this.f28237g.getAlignmentLinesOwner().mo19928X())) {
                        Set<AlignmentLine> setKeySet = this.f28237g.mo19907e(wrappedBy).keySet();
                        AlignmentLines alignmentLines2 = this.f28237g;
                        for (AlignmentLine alignmentLine : setKeySet) {
                            alignmentLines2.m19905c(alignmentLine, alignmentLines2.mo19911i(wrappedBy, alignmentLine), wrappedBy);
                        }
                        wrappedBy = wrappedBy.getWrappedBy();
                        Intrinsics.m151741g(wrappedBy);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19924b((AlignmentLinesOwner) obj);
                return Unit.f175455a;
            }
        });
        this.alignmentLineMap.putAll(mo19907e(this.alignmentLinesOwner.mo19928X()));
        this.dirty = false;
    }

    /* JADX INFO: renamed from: o */
    public final void m19917o() {
        AlignmentLinesOwner alignmentLinesOwner;
        AlignmentLines alignmentLinesMo19930n;
        AlignmentLines alignmentLinesMo19930n2;
        if (m19912j()) {
            alignmentLinesOwner = this.alignmentLinesOwner;
        } else {
            AlignmentLinesOwner alignmentLinesOwnerMo19926O = this.alignmentLinesOwner.mo19926O();
            if (alignmentLinesOwnerMo19926O == null) {
                return;
            }
            alignmentLinesOwner = alignmentLinesOwnerMo19926O.getAlignmentLines().queryOwner;
            if (alignmentLinesOwner == null || !alignmentLinesOwner.getAlignmentLines().m19912j()) {
                AlignmentLinesOwner alignmentLinesOwner2 = this.queryOwner;
                if (alignmentLinesOwner2 == null || alignmentLinesOwner2.getAlignmentLines().m19912j()) {
                    return;
                }
                AlignmentLinesOwner alignmentLinesOwnerMo19926O2 = alignmentLinesOwner2.mo19926O();
                if (alignmentLinesOwnerMo19926O2 != null && (alignmentLinesMo19930n2 = alignmentLinesOwnerMo19926O2.getAlignmentLines()) != null) {
                    alignmentLinesMo19930n2.m19917o();
                }
                AlignmentLinesOwner alignmentLinesOwnerMo19926O3 = alignmentLinesOwner2.mo19926O();
                alignmentLinesOwner = (alignmentLinesOwnerMo19926O3 == null || (alignmentLinesMo19930n = alignmentLinesOwnerMo19926O3.getAlignmentLines()) == null) ? null : alignmentLinesMo19930n.queryOwner;
            }
        }
        this.queryOwner = alignmentLinesOwner;
    }

    /* JADX INFO: renamed from: p */
    public final void m19918p() {
        this.dirty = true;
        this.usedDuringParentMeasurement = false;
        this.previousUsedDuringParentLayout = false;
        this.usedDuringParentLayout = false;
        this.usedByModifierMeasurement = false;
        this.usedByModifierLayout = false;
        this.queryOwner = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m19919q(boolean z2) {
        this.previousUsedDuringParentLayout = z2;
    }

    /* JADX INFO: renamed from: r */
    public final void m19920r(boolean z2) {
        this.usedByModifierLayout = z2;
    }

    /* JADX INFO: renamed from: s */
    public final void m19921s(boolean z2) {
        this.usedByModifierMeasurement = z2;
    }

    /* JADX INFO: renamed from: t */
    public final void m19922t(boolean z2) {
        this.usedDuringParentLayout = z2;
    }

    /* JADX INFO: renamed from: u */
    public final void m19923u(boolean z2) {
        this.usedDuringParentMeasurement = z2;
    }
}
