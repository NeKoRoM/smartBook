package androidx.compose.p005ui.draw;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\u000b\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b0\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, m150671d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "Landroidx/compose/ui/unit/Dp;", "elevation", "Landroidx/compose/ui/graphics/Shape;", "shape", "", "clip", "Landroidx/compose/ui/graphics/Color;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/Shape;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function1;", "c", "()Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "node", "j", "(Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "g", "()F", "Landroidx/compose/ui/graphics/Shape;", "h", "()Landroidx/compose/ui/graphics/Shape;", "Z", "f", "()Z", "J", "e", "()J", "i", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ShadowGraphicsLayerElement extends ModifierNodeElement<BlockGraphicsLayerModifier> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float elevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Shape shape;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean clip;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long ambientColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long spotColor;

    private ShadowGraphicsLayerElement(float f3, Shape shape, boolean z2, long j3, long j4) {
        this.elevation = f3;
        this.shape = shape;
        this.clip = z2;
        this.ambientColor = j3;
        this.spotColor = j4;
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f3, Shape shape, boolean z2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, shape, z2, j3, j4);
    }

    /* JADX INFO: renamed from: d */
    private final Function1 m17173d() {
        return new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.ui.draw.ShadowGraphicsLayerElement$createBlock$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m17181b(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.mo17938u(graphicsLayerScope.mo4383D1(this.f26235g.getElevation()));
                graphicsLayerScope.mo17914B0(this.f26235g.getShape());
                graphicsLayerScope.mo17937s(this.f26235g.getClip());
                graphicsLayerScope.mo17917G(this.f26235g.getAmbientColor());
                graphicsLayerScope.mo17918H(this.f26235g.getSpotColor());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m17181b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        };
    }

    @Override // androidx.compose.p005ui.node.ModifierNodeElement
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BlockGraphicsLayerModifier mo2836a() {
        return new BlockGraphicsLayerModifier(m17173d());
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getAmbientColor() {
        return this.ambientColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) other;
        return C1840Dp.m23555j(this.elevation, shadowGraphicsLayerElement.elevation) && Intrinsics.m151739e(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && Color.m17828n(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && Color.m17828n(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    public int hashCode() {
        return (((((((C1840Dp.m23556k(this.elevation) * 31) + this.shape.hashCode()) * 31) + AbstractC0536a.m3176a(this.clip)) * 31) + Color.m17834t(this.ambientColor)) * 31) + Color.m17834t(this.spotColor);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSpotColor() {
        return this.spotColor;
    }

    @Override // androidx.compose.p005ui.node.ModifierNodeElement
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo2837b(BlockGraphicsLayerModifier node) {
        node.m17790t2(m17173d());
        node.m17789s2();
    }

    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) C1840Dp.m23557l(this.elevation)) + ", shape=" + this.shape + ", clip=" + this.clip + ", ambientColor=" + ((Object) Color.m17835u(this.ambientColor)) + ", spotColor=" + ((Object) Color.m17835u(this.spotColor)) + ')';
    }
}
