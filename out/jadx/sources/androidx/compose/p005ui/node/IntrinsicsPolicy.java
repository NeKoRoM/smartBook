package androidx.compose.p005ui.node;

import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e\"\u0004\b\u001f\u0010\u000b¨\u0006!"}, m150671d2 = {"Landroidx/compose/ui/node/IntrinsicsPolicy;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/MeasurePolicy;", "policy", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/MeasurePolicy;)V", "measurePolicy", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "", "height", "g", "(I)I", "width", "f", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "h", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "<set-?>", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/ui/layout/MeasurePolicy;", "j", "measurePolicyState", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntrinsicsPolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode layoutNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState measurePolicyState;

    public IntrinsicsPolicy(LayoutNode layoutNode, MeasurePolicy measurePolicy) {
        this.layoutNode = layoutNode;
        this.measurePolicyState = SnapshotStateKt__SnapshotStateKt.m15856e(measurePolicy, null, 2, null);
    }

    /* JADX INFO: renamed from: a */
    private final MeasurePolicy m20083a() {
        return (MeasurePolicy) this.measurePolicyState.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final void m20084j(MeasurePolicy measurePolicy) {
        this.measurePolicyState.setValue(measurePolicy);
    }

    /* JADX INFO: renamed from: b */
    public final int m20085b(int width) {
        return m20083a().mo2696d(this.layoutNode.m20220n0(), this.layoutNode.m20156G(), width);
    }

    /* JADX INFO: renamed from: c */
    public final int m20086c(int height) {
        return m20083a().mo2698g(this.layoutNode.m20220n0(), this.layoutNode.m20156G(), height);
    }

    /* JADX INFO: renamed from: d */
    public final int m20087d(int width) {
        return m20083a().mo2696d(this.layoutNode.m20220n0(), this.layoutNode.m20154F(), width);
    }

    /* JADX INFO: renamed from: e */
    public final int m20088e(int height) {
        return m20083a().mo2698g(this.layoutNode.m20220n0(), this.layoutNode.m20154F(), height);
    }

    /* JADX INFO: renamed from: f */
    public final int m20089f(int width) {
        return m20083a().mo2694b(this.layoutNode.m20220n0(), this.layoutNode.m20156G(), width);
    }

    /* JADX INFO: renamed from: g */
    public final int m20090g(int height) {
        return m20083a().mo2695c(this.layoutNode.m20220n0(), this.layoutNode.m20156G(), height);
    }

    /* JADX INFO: renamed from: h */
    public final int m20091h(int width) {
        return m20083a().mo2694b(this.layoutNode.m20220n0(), this.layoutNode.m20154F(), width);
    }

    /* JADX INFO: renamed from: i */
    public final int m20092i(int height) {
        return m20083a().mo2695c(this.layoutNode.m20220n0(), this.layoutNode.m20154F(), height);
    }

    /* JADX INFO: renamed from: k */
    public final void m20093k(MeasurePolicy measurePolicy) {
        m20084j(measurePolicy);
    }
}
