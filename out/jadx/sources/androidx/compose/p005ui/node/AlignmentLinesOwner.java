package androidx.compose.p005ui.node;

import androidx.compose.p005ui.layout.Measurable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/layout/Measurable;", "", "V", "()V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "Lkotlin/Function1;", "block", "h0", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "D", "", TtmlNode.TAG_P, "()Z", "isPlaced", "Landroidx/compose/ui/node/NodeCoordinator;", "X", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerCoordinator", "Landroidx/compose/ui/node/AlignmentLines;", C13832nb.f102296q, "()Landroidx/compose/ui/node/AlignmentLines;", "alignmentLines", "O", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "parentAlignmentLinesOwner", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface AlignmentLinesOwner extends Measurable {
    /* JADX INFO: renamed from: D */
    void mo19925D();

    /* JADX INFO: renamed from: O */
    AlignmentLinesOwner mo19926O();

    /* JADX INFO: renamed from: V */
    void mo19927V();

    /* JADX INFO: renamed from: X */
    NodeCoordinator mo19928X();

    /* JADX INFO: renamed from: h0 */
    void mo19929h0(Function1 block);

    /* JADX INFO: renamed from: n */
    AlignmentLines getAlignmentLines();

    /* JADX INFO: renamed from: p */
    boolean getIsPlaced();

    /* JADX INFO: renamed from: q */
    Map mo19932q();

    void requestLayout();
}
