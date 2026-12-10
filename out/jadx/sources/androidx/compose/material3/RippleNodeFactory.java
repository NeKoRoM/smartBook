package androidx.compose.material3;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.foundation.AbstractC0657i;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Stable
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Landroidx/compose/material3/RippleNodeFactory;", "Landroidx/compose/foundation/IndicationNodeFactory;", "", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/ui/graphics/ColorProducer;", "colorProducer", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(ZFLandroidx/compose/ui/graphics/ColorProducer;J)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/ui/node/DelegatableNode;", "a", "(Landroidx/compose/foundation/interaction/InteractionSource;)Landroidx/compose/ui/node/DelegatableNode;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "Landroidx/compose/ui/graphics/ColorProducer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class RippleNodeFactory implements IndicationNodeFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ColorProducer colorProducer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long color;

    private RippleNodeFactory(boolean z2, float f3, long j3) {
        this(z2, f3, (ColorProducer) null, j3);
    }

    public /* synthetic */ RippleNodeFactory(boolean z2, float f3, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, f3, j3);
    }

    private RippleNodeFactory(boolean z2, float f3, ColorProducer colorProducer, long j3) {
        this.bounded = z2;
        this.radius = f3;
        this.colorProducer = colorProducer;
        this.color = j3;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    /* JADX INFO: renamed from: a */
    public DelegatableNode mo3992a(InteractionSource interactionSource) {
        ColorProducer colorProducer = this.colorProducer;
        if (colorProducer == null) {
            colorProducer = new ColorProducer() { // from class: androidx.compose.material3.RippleNodeFactory$create$colorProducer$1
                @Override // androidx.compose.p005ui.graphics.ColorProducer
                /* JADX INFO: renamed from: a */
                public final long mo9527a() {
                    return this.f19718a.color;
                }
            };
        }
        return new DelegatingThemeAwareRippleNode(interactionSource, this.bounded, this.radius, colorProducer, null);
    }

    @Override // androidx.compose.foundation.Indication
    /* JADX INFO: renamed from: b */
    public /* synthetic */ IndicationInstance mo3993b(InteractionSource interactionSource, Composer composer, int i3) {
        return AbstractC0657i.m4957a(this, interactionSource, composer, i3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RippleNodeFactory)) {
            return false;
        }
        RippleNodeFactory rippleNodeFactory = (RippleNodeFactory) other;
        if (this.bounded == rippleNodeFactory.bounded && C1840Dp.m23555j(this.radius, rippleNodeFactory.radius) && Intrinsics.m151739e(this.colorProducer, rippleNodeFactory.colorProducer)) {
            return Color.m17828n(this.color, rippleNodeFactory.color);
        }
        return false;
    }

    public int hashCode() {
        int iM3176a = ((AbstractC0536a.m3176a(this.bounded) * 31) + C1840Dp.m23556k(this.radius)) * 31;
        ColorProducer colorProducer = this.colorProducer;
        return ((iM3176a + (colorProducer != null ? colorProducer.hashCode() : 0)) * 31) + Color.m17834t(this.color);
    }
}
