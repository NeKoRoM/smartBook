package androidx.compose.p005ui.node;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R'\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001cj\b\u0012\u0004\u0012\u00020\u0006`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/node/DepthSortedSet;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "node", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LayoutNode;)Z", "", "a", "(Landroidx/compose/ui/node/LayoutNode;)V", "f", "e", "()Landroidx/compose/ui/node/LayoutNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "", "toString", "()Ljava/lang/String;", "Z", "", "", "Lkotlin/Lazy;", "c", "()Ljava/util/Map;", "mapOfOriginalDepth", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "Ljava/util/Comparator;", "DepthComparator", "Landroidx/compose/ui/node/TreeSet;", "Landroidx/compose/ui/node/TreeSet;", "set", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DepthSortedSet {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean extraAssertions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy mapOfOriginalDepth = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<Map<LayoutNode, Integer>>() { // from class: androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Comparator DepthComparator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TreeSet set;

    public DepthSortedSet(boolean z2) {
        this.extraAssertions = z2;
        Comparator<LayoutNode> comparator = new Comparator<LayoutNode>() { // from class: androidx.compose.ui.node.DepthSortedSet$DepthComparator$1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(LayoutNode a3, LayoutNode b3) {
                int iM151746l = Intrinsics.m151746l(a3.getDepth(), b3.getDepth());
                return iM151746l != 0 ? iM151746l : Intrinsics.m151746l(a3.hashCode(), b3.hashCode());
            }
        };
        this.DepthComparator = comparator;
        this.set = new TreeSet(comparator);
    }

    /* JADX INFO: renamed from: c */
    private final Map m20005c() {
        return (Map) this.mapOfOriginalDepth.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m20006a(LayoutNode node) {
        if (!node.m20171L0()) {
            InlineClassHelperKt.m19569b("DepthSortedSet.add called on an unattached node");
        }
        if (this.extraAssertions) {
            Integer num = (Integer) m20005c().get(node);
            if (num == null) {
                m20005c().put(node, Integer.valueOf(node.getDepth()));
            } else {
                if (!(num.intValue() == node.getDepth())) {
                    InlineClassHelperKt.m19569b("invalid node depth");
                }
            }
        }
        this.set.add(node);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20007b(LayoutNode node) {
        boolean zContains = this.set.contains(node);
        if (this.extraAssertions) {
            if (!(zContains == m20005c().containsKey(node))) {
                InlineClassHelperKt.m19569b("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m20008d() {
        return this.set.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final LayoutNode m20009e() {
        LayoutNode layoutNode = (LayoutNode) this.set.first();
        m20010f(layoutNode);
        return layoutNode;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m20010f(LayoutNode node) {
        if (!node.m20171L0()) {
            InlineClassHelperKt.m19569b("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.set.remove(node);
        if (this.extraAssertions) {
            if (!Intrinsics.m151739e((Integer) m20005c().remove(node), zRemove ? Integer.valueOf(node.getDepth()) : null)) {
                InlineClassHelperKt.m19569b("invalid node depth");
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.set.toString();
    }
}
