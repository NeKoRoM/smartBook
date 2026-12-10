package androidx.compose.p005ui.node;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "node", "affectsLookahead", "e", "(Landroidx/compose/ui/node/LayoutNode;Z)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/node/LayoutNode;)Z", "", "c", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "i", "f", "()Z", "g", "(Z)Z", "h", "Landroidx/compose/ui/node/DepthSortedSet;", "a", "Landroidx/compose/ui/node/DepthSortedSet;", "lookaheadSet", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "set", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DepthSortedSetsForDifferentPasses {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DepthSortedSet lookaheadSet;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DepthSortedSet set;

    public DepthSortedSetsForDifferentPasses(boolean z2) {
        this.lookaheadSet = new DepthSortedSet(z2);
        this.set = new DepthSortedSet(z2);
    }

    /* JADX INFO: renamed from: c */
    public final void m20015c(LayoutNode node, boolean affectsLookahead) {
        if (affectsLookahead) {
            this.lookaheadSet.m20006a(node);
            this.set.m20006a(node);
        } else {
            if (this.lookaheadSet.m20007b(node)) {
                return;
            }
            this.set.m20006a(node);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m20016d(LayoutNode node) {
        return this.lookaheadSet.m20007b(node) || this.set.m20007b(node);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m20017e(LayoutNode node, boolean affectsLookahead) {
        boolean zM20007b = this.lookaheadSet.m20007b(node);
        if (affectsLookahead) {
            return zM20007b;
        }
        return zM20007b || this.set.m20007b(node);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m20018f() {
        return this.set.m20008d() && this.lookaheadSet.m20008d();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m20019g(boolean affectsLookahead) {
        return (affectsLookahead ? this.lookaheadSet : this.set).m20008d();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m20020h() {
        return !m20018f();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m20021i(LayoutNode node) {
        return this.set.m20010f(node) || this.lookaheadSet.m20010f(node);
    }
}
