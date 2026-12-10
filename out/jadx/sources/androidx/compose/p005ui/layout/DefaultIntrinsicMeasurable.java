package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/layout/DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMinMax;", "minMax", "Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMinMax;Landroidx/compose/ui/layout/IntrinsicWidthHeight;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/Placeable;", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "", "height", "a0", "(I)I", "c0", "width", "W", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getMeasurable", "()Landroidx/compose/ui/layout/IntrinsicMeasurable;", "c", "Landroidx/compose/ui/layout/IntrinsicMinMax;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "", "v", "()Ljava/lang/Object;", "parentData", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DefaultIntrinsicMeasurable implements Measurable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final IntrinsicMeasurable measurable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final IntrinsicMinMax minMax;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final IntrinsicWidthHeight widthHeight;

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
        this.measurable = intrinsicMeasurable;
        this.minMax = intrinsicMinMax;
        this.widthHeight = intrinsicWidthHeight;
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: I */
    public int mo19633I(int width) {
        return this.measurable.mo19633I(width);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: W */
    public int mo19634W(int width) {
        return this.measurable.mo19634W(width);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: a0 */
    public int mo19635a0(int height) {
        return this.measurable.mo19635a0(height);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: c0 */
    public int mo19636c0(int height) {
        return this.measurable.mo19636c0(height);
    }

    @Override // androidx.compose.p005ui.layout.Measurable
    /* JADX INFO: renamed from: f0 */
    public Placeable mo19637f0(long constraints) {
        if (this.widthHeight == IntrinsicWidthHeight.Width) {
            return new FixedSizeIntrinsicsPlaceable(this.minMax == IntrinsicMinMax.Max ? this.measurable.mo19636c0(Constraints.m23517k(constraints)) : this.measurable.mo19635a0(Constraints.m23517k(constraints)), Constraints.m23513g(constraints) ? Constraints.m23517k(constraints) : 32767);
        }
        return new FixedSizeIntrinsicsPlaceable(Constraints.m23514h(constraints) ? Constraints.m23518l(constraints) : 32767, this.minMax == IntrinsicMinMax.Max ? this.measurable.mo19633I(Constraints.m23518l(constraints)) : this.measurable.mo19634W(Constraints.m23518l(constraints)));
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: v */
    public Object mo19638v() {
        return this.measurable.mo19638v();
    }
}
