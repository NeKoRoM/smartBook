package androidx.compose.p005ui.graphics;

import androidx.annotation.RestrictTo;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002%&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\f\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\r\u0010\tJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u001f\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR8\u0010$\u001a&\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00000 j\u0012\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, m150671d2 = {"Landroidx/compose/ui/graphics/IntervalTree;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "Landroidx/compose/ui/graphics/IntervalTree$Node;", "target", "", "h", "(Landroidx/compose/ui/graphics/IntervalTree$Node;)V", "node", "i", "j", CampaignEx.JSON_KEY_AD_K, "", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/Interval;", "f", "(FF)Landroidx/compose/ui/graphics/Interval;", "value", "", "e", "(F)Z", "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFLjava/lang/Object;)V", "a", "Landroidx/compose/ui/graphics/IntervalTree$Node;", "terminator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "root", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "stack", "Node", "TreeColor", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
@SourceDebugExtension
public final class IntervalTree<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Node terminator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Node root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayList stack;

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\r\u0010\fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R,\u0010!\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001f\u0010 R,\u0010$\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010 R,\u0010'\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010 ¨\u0006("}, m150671d2 = {"Landroidx/compose/ui/graphics/IntervalTree$Node;", "Landroidx/compose/ui/graphics/Interval;", "", "start", TtmlNode.END, "data", "Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "color", "<init>", "(Landroidx/compose/ui/graphics/IntervalTree;FFLjava/lang/Object;Landroidx/compose/ui/graphics/IntervalTree$TreeColor;)V", "Landroidx/compose/ui/graphics/IntervalTree;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/graphics/IntervalTree$Node;", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "e", "()Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "m", "(Landroidx/compose/ui/graphics/IntervalTree$TreeColor;)V", "F", "h", "()F", TtmlNode.TAG_P, "(F)V", "min", "f", "g", "o", AppLovinMediationProvider.MAX, "Landroidx/compose/ui/graphics/IntervalTree$Node;", C13832nb.f102296q, "(Landroidx/compose/ui/graphics/IntervalTree$Node;)V", TtmlNode.LEFT, "j", "r", TtmlNode.RIGHT, "i", CampaignEx.JSON_KEY_AD_Q, "parent", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public final class Node extends Interval<T> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private TreeColor color;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private float min;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private float max;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Node left;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private Node right;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Node parent;

        public Node(float f3, float f4, Object obj, TreeColor treeColor) {
            super(f3, f4, obj);
            this.color = treeColor;
            this.min = f3;
            this.max = f4;
            this.left = IntervalTree.this.terminator;
            this.right = IntervalTree.this.terminator;
            this.parent = IntervalTree.this.terminator;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TreeColor getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Node getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final float getMax() {
            return this.max;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final float getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Node getParent() {
            return this.parent;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Node getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: k */
        public final Node m17982k() {
            Node node = this;
            while (node.left != IntervalTree.this.terminator) {
                node = node.left;
            }
            return node;
        }

        /* JADX INFO: renamed from: l */
        public final Node m17983l() {
            if (this.right != IntervalTree.this.terminator) {
                return this.right.m17982k();
            }
            Node node = this.parent;
            Node node2 = this;
            while (node != IntervalTree.this.terminator && node2 == node.right) {
                node2 = node;
                node = node.parent;
            }
            return node;
        }

        /* JADX INFO: renamed from: m */
        public final void m17984m(TreeColor treeColor) {
            this.color = treeColor;
        }

        /* JADX INFO: renamed from: n */
        public final void m17985n(Node node) {
            this.left = node;
        }

        /* JADX INFO: renamed from: o */
        public final void m17986o(float f3) {
            this.max = f3;
        }

        /* JADX INFO: renamed from: p */
        public final void m17987p(float f3) {
            this.min = f3;
        }

        /* JADX INFO: renamed from: q */
        public final void m17988q(Node node) {
            this.parent = node;
        }

        /* JADX INFO: renamed from: r */
        public final void m17989r(Node node) {
            this.right = node;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum TreeColor {
        Red,
        Black
    }

    public IntervalTree() {
        Node node = new Node(Float.MAX_VALUE, Float.MIN_VALUE, null, TreeColor.Black);
        this.terminator = node;
        this.root = node;
        this.stack = new ArrayList();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Interval m17968g(IntervalTree intervalTree, float f3, float f4, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f4 = f3;
        }
        return intervalTree.m17975f(f3, f4);
    }

    /* JADX INFO: renamed from: h */
    private final void m17969h(Node target) {
        while (target != this.root) {
            TreeColor color = target.getParent().getColor();
            TreeColor treeColor = TreeColor.Red;
            if (color != treeColor) {
                break;
            }
            Node parent = target.getParent().getParent();
            if (target.getParent() == parent.getLeft()) {
                Node right = parent.getRight();
                if (right.getColor() == treeColor) {
                    TreeColor treeColor2 = TreeColor.Black;
                    right.m17984m(treeColor2);
                    target.getParent().m17984m(treeColor2);
                    parent.m17984m(treeColor);
                    target = parent;
                } else {
                    if (target == target.getParent().getRight()) {
                        target = target.getParent();
                        m17970i(target);
                    }
                    target.getParent().m17984m(TreeColor.Black);
                    parent.m17984m(treeColor);
                    m17971j(parent);
                }
            } else {
                Node left = parent.getLeft();
                if (left.getColor() == treeColor) {
                    TreeColor treeColor3 = TreeColor.Black;
                    left.m17984m(treeColor3);
                    target.getParent().m17984m(treeColor3);
                    parent.m17984m(treeColor);
                    target = parent;
                } else {
                    if (target == target.getParent().getLeft()) {
                        target = target.getParent();
                        m17971j(target);
                    }
                    target.getParent().m17984m(TreeColor.Black);
                    parent.m17984m(treeColor);
                    m17970i(parent);
                }
            }
        }
        this.root.m17984m(TreeColor.Black);
    }

    /* JADX INFO: renamed from: i */
    private final void m17970i(Node node) {
        Node right = node.getRight();
        node.m17989r(right.getLeft());
        if (right.getLeft() != this.terminator) {
            right.getLeft().m17988q(node);
        }
        right.m17988q(node.getParent());
        if (node.getParent() == this.terminator) {
            this.root = right;
        } else if (node.getParent().getLeft() == node) {
            node.getParent().m17985n(right);
        } else {
            node.getParent().m17989r(right);
        }
        right.m17985n(node);
        node.m17988q(right);
        m17972k(node);
    }

    /* JADX INFO: renamed from: j */
    private final void m17971j(Node node) {
        Node left = node.getLeft();
        node.m17985n(left.getRight());
        if (left.getRight() != this.terminator) {
            left.getRight().m17988q(node);
        }
        left.m17988q(node.getParent());
        if (node.getParent() == this.terminator) {
            this.root = left;
        } else if (node.getParent().getRight() == node) {
            node.getParent().m17989r(left);
        } else {
            node.getParent().m17985n(left);
        }
        left.m17989r(node);
        node.m17988q(left);
        m17972k(node);
    }

    /* JADX INFO: renamed from: k */
    private final void m17972k(Node node) {
        while (node != this.terminator) {
            node.m17987p(Math.min(node.getStart(), Math.min(node.getLeft().getMin(), node.getRight().getMin())));
            node.m17986o(Math.max(node.getEnd(), Math.max(node.getLeft().getMax(), node.getRight().getMax())));
            node = node.getParent();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17973d(float start, float end, Object data) {
        Node node = new Node(start, end, data, TreeColor.Red);
        Node node2 = this.terminator;
        for (Node left = this.root; left != this.terminator; left = node.getStart() <= left.getStart() ? left.getLeft() : left.getRight()) {
            node2 = left;
        }
        node.m17988q(node2);
        if (node2 == this.terminator) {
            this.root = node;
        } else if (node.getStart() <= node2.getStart()) {
            node2.m17985n(node);
        } else {
            node2.m17989r(node);
        }
        m17972k(node);
        m17969h(node);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m17974e(float value) {
        return m17975f(value, value) != IntervalTreeKt.m17992a();
    }

    /* JADX INFO: renamed from: f */
    public final Interval m17975f(float start, float end) {
        if (this.root != this.terminator && this.root != this.terminator) {
            ArrayList arrayList = this.stack;
            arrayList.add(this.root);
            while (arrayList.size() > 0) {
                Node node = (Node) CollectionsKt.m151071P(arrayList);
                if (node.m17964d(start, end)) {
                    return node;
                }
                if (node.getLeft() != this.terminator && node.getLeft().getMax() >= start) {
                    arrayList.add(node.getLeft());
                }
                if (node.getRight() != this.terminator && node.getRight().getMin() <= end) {
                    arrayList.add(node.getRight());
                }
            }
            arrayList.clear();
        }
        Interval intervalM17992a = IntervalTreeKt.m17992a();
        Intrinsics.m151742h(intervalM17992a, "null cannot be cast to non-null type androidx.compose.ui.graphics.Interval<T of androidx.compose.ui.graphics.IntervalTree>");
        return intervalM17992a;
    }
}
