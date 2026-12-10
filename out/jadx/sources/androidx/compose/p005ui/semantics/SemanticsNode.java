package androidx.compose.p005ui.semantics;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.AbstractC1623a;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.LayoutInfo;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.SemanticsModifierNodeKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\r*\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010!\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0002\b\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\b$\u0010%J3\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\b\b\u0002\u0010&\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0000H\u0000¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b5\u00106R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\"\u0010=\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u00103R\u0014\u0010I\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u00103R\u0011\u0010M\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010Q\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0017\u0010U\u001a\u00020R8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bV\u0010PR\u0017\u0010Z\u001a\u00020X8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bY\u0010TR\u0011\u0010\\\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\b[\u0010PR\u0014\u0010^\u001a\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b]\u0010PR\u0014\u0010`\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u00103R\u0011\u0010b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\ba\u00109R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00000\u00158F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00000\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0013\u0010i\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\bh\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006j"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "", "Landroidx/compose/ui/Modifier$Node;", "outerSemanticsNode", "", "mergingEnabled", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "unmergedConfig", "<init>", "(Landroidx/compose/ui/Modifier$Node;ZLandroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/semantics/SemanticsConfiguration;)V", "mergedConfig", "", "B", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)V", "", "list", "includeDeactivatedNodes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/node/LayoutNode;Ljava/util/List;Z)V", "", "f", "(Ljava/util/List;)Ljava/util/List;", "unmergedChildren", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "Lkotlin/ExtensionFunctionType;", "properties", "c", "(Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/SemanticsNode;", "includeFakeNodes", "C", "(ZZ)Ljava/util/List;", "includeReplacedSemantics", "l", "(ZZZ)Ljava/util/List;", "Landroidx/compose/ui/node/NodeCoordinator;", "e", "()Landroidx/compose/ui/node/NodeCoordinator;", "a", "()Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/Modifier$Node;", "getOuterSemanticsNode$ui_release", "()Landroidx/compose/ui/Modifier$Node;", "Z", "getMergingEnabled", "()Z", "Landroidx/compose/ui/node/LayoutNode;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "w", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "x", "setFake$ui_release", "(Z)V", "isFake", "Landroidx/compose/ui/semantics/SemanticsNode;", "fakeNodeParent", "", "g", "I", "o", "()I", "id", "y", "isMergingSemanticsOfDescendants", "A", "isUnmergedLeafNode", "Landroidx/compose/ui/layout/LayoutInfo;", TtmlNode.TAG_P, "()Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "Landroidx/compose/ui/geometry/Rect;", "v", "()Landroidx/compose/ui/geometry/Rect;", "touchBoundsInRoot", "Landroidx/compose/ui/unit/IntSize;", "u", "()J", "size", "i", "boundsInRoot", "Landroidx/compose/ui/geometry/Offset;", "s", "positionInRoot", "j", "boundsInWindow", "h", "boundsInParent", "z", "isTransparent", C13832nb.f102296q, "config", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "children", "t", "replacedChildren", "r", "parent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SemanticsNode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Modifier.Node outerSemanticsNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean mergingEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LayoutNode layoutNode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SemanticsConfiguration unmergedConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isFake;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private SemanticsNode fakeNodeParent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int id;

    public SemanticsNode(Modifier.Node node, boolean z2, LayoutNode layoutNode, SemanticsConfiguration semanticsConfiguration) {
        this.outerSemanticsNode = node;
        this.mergingEnabled = z2;
        this.layoutNode = layoutNode;
        this.unmergedConfig = semanticsConfiguration;
        this.id = layoutNode.getSemanticsId();
    }

    /* JADX INFO: renamed from: B */
    private final void m21749B(SemanticsConfiguration mergedConfig) {
        if (this.unmergedConfig.getIsClearingSemantics()) {
            return;
        }
        List listM21750D = m21750D(this, false, false, 3, null);
        int size = listM21750D.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM21750D.get(i3);
            if (!semanticsNode.m21757y()) {
                mergedConfig.m21741n(semanticsNode.unmergedConfig);
                semanticsNode.m21749B(mergedConfig);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ List m21750D(SemanticsNode semanticsNode, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        return semanticsNode.m21759C(z2, z3);
    }

    /* JADX INFO: renamed from: b */
    private final void m21751b(List unmergedChildren) {
        final Role roleM21791h = SemanticsNodeKt.m21791h(this);
        if (roleM21791h != null && this.unmergedConfig.getIsMergingSemanticsOfDescendants() && !unmergedChildren.isEmpty()) {
            unmergedChildren.add(m21752c(roleM21791h, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m21779b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, roleM21791h.getValue());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21779b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }));
        }
        SemanticsConfiguration semanticsConfiguration = this.unmergedConfig;
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (semanticsConfiguration.m21733d(semanticsProperties.m21806d()) && !unmergedChildren.isEmpty() && this.unmergedConfig.getIsMergingSemanticsOfDescendants()) {
            List list = (List) SemanticsConfigurationKt.m21744a(this.unmergedConfig, semanticsProperties.m21806d());
            final String str = list != null ? (String) CollectionsKt.m151152w0(list) : null;
            if (str != null) {
                unmergedChildren.add(0, m21752c(null, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21780b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m21780b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final SemanticsNode m21752c(Role role, Function1 properties) {
        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        semanticsConfiguration.m21743p(false);
        semanticsConfiguration.m21742o(false);
        properties.invoke(semanticsConfiguration);
        SemanticsNode semanticsNode = new SemanticsNode(new SemanticsNode$fakeSemanticsNode$fakeNode$1(properties), false, new LayoutNode(true, role != null ? SemanticsNodeKt.m21792i(this) : SemanticsNodeKt.m21788e(this)), semanticsConfiguration);
        semanticsNode.isFake = true;
        semanticsNode.fakeNodeParent = this;
        return semanticsNode;
    }

    /* JADX INFO: renamed from: d */
    private final void m21753d(LayoutNode layoutNode, List list, boolean z2) {
        MutableVector mutableVectorM20236w0 = layoutNode.m20236w0();
        int size = mutableVectorM20236w0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20236w0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) content[i3];
                if (layoutNode2.m20171L0() && (z2 || !layoutNode2.getIsDeactivated())) {
                    if (layoutNode2.getNodes().m20520q(NodeKind.m20631a(8))) {
                        list.add(SemanticsNodeKt.m21784a(layoutNode2, this.mergingEnabled));
                    } else {
                        m21753d(layoutNode2, list, z2);
                    }
                }
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: f */
    private final List m21754f(List list) {
        List listM21750D = m21750D(this, false, false, 3, null);
        int size = listM21750D.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM21750D.get(i3);
            if (semanticsNode.m21757y()) {
                list.add(semanticsNode);
            } else if (!semanticsNode.unmergedConfig.getIsClearingSemantics()) {
                semanticsNode.m21754f(list);
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ List m21755g(SemanticsNode semanticsNode, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = new ArrayList();
        }
        return semanticsNode.m21754f(list);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ List m21756m(SemanticsNode semanticsNode, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = !semanticsNode.mergingEnabled;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        if ((i3 & 4) != 0) {
            z4 = false;
        }
        return semanticsNode.m21766l(z2, z3, z4);
    }

    /* JADX INFO: renamed from: y */
    private final boolean m21757y() {
        return this.mergingEnabled && this.unmergedConfig.getIsMergingSemanticsOfDescendants();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21758A() {
        return !this.isFake && m21773t().isEmpty() && SemanticsNodeKt.m21789f(this.layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                SemanticsConfiguration semanticsConfigurationM20162I = layoutNode.m20162I();
                boolean z2 = false;
                if (semanticsConfigurationM20162I != null && semanticsConfigurationM20162I.getIsMergingSemanticsOfDescendants()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        }) == null;
    }

    /* JADX INFO: renamed from: C */
    public final List m21759C(boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (this.isFake) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        m21753d(this.layoutNode, arrayList, includeDeactivatedNodes);
        if (includeFakeNodes) {
            m21751b(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsNode m21760a() {
        return new SemanticsNode(this.outerSemanticsNode, true, this.layoutNode, this.unmergedConfig);
    }

    /* JADX INFO: renamed from: e */
    public final NodeCoordinator m21761e() {
        if (this.isFake) {
            SemanticsNode semanticsNodeM21771r = m21771r();
            if (semanticsNodeM21771r != null) {
                return semanticsNodeM21771r.m21761e();
            }
            return null;
        }
        DelegatableNode delegatableNodeM21790g = SemanticsNodeKt.m21790g(this.layoutNode);
        if (delegatableNodeM21790g == null) {
            delegatableNodeM21790g = this.outerSemanticsNode;
        }
        return DelegatableNodeKt.m19991h(delegatableNodeM21790g, NodeKind.m20631a(8));
    }

    /* JADX INFO: renamed from: h */
    public final Rect m21762h() {
        LayoutCoordinates layoutCoordinatesMo20407Z0;
        SemanticsNode semanticsNodeM21771r = m21771r();
        if (semanticsNodeM21771r == null) {
            return Rect.INSTANCE.m17508a();
        }
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        if (nodeCoordinatorM21761e != null) {
            if (!nodeCoordinatorM21761e.mo19647P()) {
                nodeCoordinatorM21761e = null;
            }
            if (nodeCoordinatorM21761e != null && (layoutCoordinatesMo20407Z0 = nodeCoordinatorM21761e.mo20407Z0()) != null) {
                return AbstractC1623a.m19861a(DelegatableNodeKt.m19991h(semanticsNodeM21771r.outerSemanticsNode, NodeKind.m20631a(8)), layoutCoordinatesMo20407Z0, false, 2, null);
            }
        }
        return Rect.INSTANCE.m17508a();
    }

    /* JADX INFO: renamed from: i */
    public final Rect m21763i() {
        Rect rectM19657b;
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        if (nodeCoordinatorM21761e != null) {
            if (!nodeCoordinatorM21761e.mo19647P()) {
                nodeCoordinatorM21761e = null;
            }
            if (nodeCoordinatorM21761e != null && (rectM19657b = LayoutCoordinatesKt.m19657b(nodeCoordinatorM21761e)) != null) {
                return rectM19657b;
            }
        }
        return Rect.INSTANCE.m17508a();
    }

    /* JADX INFO: renamed from: j */
    public final Rect m21764j() {
        Rect rectM19658c;
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        if (nodeCoordinatorM21761e != null) {
            if (!nodeCoordinatorM21761e.mo19647P()) {
                nodeCoordinatorM21761e = null;
            }
            if (nodeCoordinatorM21761e != null && (rectM19658c = LayoutCoordinatesKt.m19658c(nodeCoordinatorM21761e)) != null) {
                return rectM19658c;
            }
        }
        return Rect.INSTANCE.m17508a();
    }

    /* JADX INFO: renamed from: k */
    public final List m21765k() {
        return m21756m(this, false, false, false, 7, null);
    }

    /* JADX INFO: renamed from: l */
    public final List m21766l(boolean includeReplacedSemantics, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (includeReplacedSemantics || !this.unmergedConfig.getIsClearingSemantics()) {
            return m21757y() ? m21755g(this, null, 1, null) : m21759C(includeFakeNodes, includeDeactivatedNodes);
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: n */
    public final SemanticsConfiguration m21767n() {
        if (!m21757y()) {
            return this.unmergedConfig;
        }
        SemanticsConfiguration semanticsConfigurationM21735g = this.unmergedConfig.m21735g();
        m21749B(semanticsConfigurationM21735g);
        return semanticsConfigurationM21735g;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: p */
    public final LayoutInfo m21769p() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: r */
    public final SemanticsNode m21771r() {
        SemanticsNode semanticsNode = this.fakeNodeParent;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        LayoutNode layoutNodeM21789f = this.mergingEnabled ? SemanticsNodeKt.m21789f(this.layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                SemanticsConfiguration semanticsConfigurationM20162I = layoutNode.m20162I();
                boolean z2 = false;
                if (semanticsConfigurationM20162I != null && semanticsConfigurationM20162I.getIsMergingSemanticsOfDescendants()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        }) : null;
        if (layoutNodeM21789f == null) {
            layoutNodeM21789f = SemanticsNodeKt.m21789f(this.layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(LayoutNode layoutNode) {
                    return Boolean.valueOf(layoutNode.getNodes().m20520q(NodeKind.m20631a(8)));
                }
            });
        }
        if (layoutNodeM21789f == null) {
            return null;
        }
        return SemanticsNodeKt.m21784a(layoutNodeM21789f, this.mergingEnabled);
    }

    /* JADX INFO: renamed from: s */
    public final long m21772s() {
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        if (nodeCoordinatorM21761e != null) {
            if (!nodeCoordinatorM21761e.mo19647P()) {
                nodeCoordinatorM21761e = null;
            }
            if (nodeCoordinatorM21761e != null) {
                return LayoutCoordinatesKt.m19660e(nodeCoordinatorM21761e);
            }
        }
        return Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: t */
    public final List m21773t() {
        return m21756m(this, false, true, false, 4, null);
    }

    /* JADX INFO: renamed from: u */
    public final long m21774u() {
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        return nodeCoordinatorM21761e != null ? nodeCoordinatorM21761e.mo19651a() : IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: v */
    public final Rect m21775v() {
        DelegatableNode delegatableNodeM21790g;
        if (!this.unmergedConfig.getIsMergingSemanticsOfDescendants() || (delegatableNodeM21790g = SemanticsNodeKt.m21790g(this.layoutNode)) == null) {
            delegatableNodeM21790g = this.outerSemanticsNode;
        }
        return SemanticsModifierNodeKt.m20727c(delegatableNodeM21790g.getNode(), SemanticsModifierNodeKt.m20725a(this.unmergedConfig));
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final SemanticsConfiguration getUnmergedConfig() {
        return this.unmergedConfig;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsFake() {
        return this.isFake;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21778z() {
        NodeCoordinator nodeCoordinatorM21761e = m21761e();
        if (nodeCoordinatorM21761e != null) {
            return nodeCoordinatorM21761e.m20581E2();
        }
        return false;
    }
}
