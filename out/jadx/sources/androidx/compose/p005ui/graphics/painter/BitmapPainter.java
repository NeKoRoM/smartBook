package androidx.compose.p005ui.graphics.painter;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.FilterQuality;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010&R(\u0010.\u001a\u00020(8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00105\u001a\u0002038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b'\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, m150671d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(JJ)J", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "Landroidx/compose/ui/graphics/ImageBitmap;", "h", "J", "i", "Landroidx/compose/ui/graphics/FilterQuality;", "j", "I", "getFilterQuality-f-v9h1I$ui_graphics_release", "setFilterQuality-vDHp3xo$ui_graphics_release", "(I)V", "filterQuality", "size", "F", "m", "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/geometry/Size;", "()J", "intrinsicSize", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BitmapPainter extends Painter {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final ImageBitmap image;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final long srcOffset;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final long srcSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private int filterQuality;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private ColorFilter colorFilter;

    private BitmapPainter(ImageBitmap imageBitmap, long j3, long j4) {
        this.image = imageBitmap;
        this.srcOffset = j3;
        this.srcSize = j4;
        this.filterQuality = FilterQuality.INSTANCE.m17894a();
        this.size = m18743l(j3, j4);
        this.alpha = 1.0f;
    }

    public /* synthetic */ BitmapPainter(ImageBitmap imageBitmap, long j3, long j4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageBitmap, (i3 & 2) != 0 ? IntOffset.INSTANCE.m23609a() : j3, (i3 & 4) != 0 ? IntSizeKt.m23642a(imageBitmap.getWidth(), imageBitmap.getHeight()) : j4, null);
    }

    public /* synthetic */ BitmapPainter(ImageBitmap imageBitmap, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageBitmap, j3, j4);
    }

    /* JADX INFO: renamed from: l */
    private final long m18743l(long srcOffset, long srcSize) {
        if (IntOffset.m23601h(srcOffset) < 0 || IntOffset.m23602i(srcOffset) < 0 || IntSize.m23637g(srcSize) < 0 || IntSize.m23636f(srcSize) < 0 || IntSize.m23637g(srcSize) > this.image.getWidth() || IntSize.m23636f(srcSize) > this.image.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return srcSize;
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: a */
    protected boolean mo18744a(float alpha) {
        this.alpha = alpha;
        return true;
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: b */
    protected boolean mo18745b(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) other;
        return Intrinsics.m151739e(this.image, bitmapPainter.image) && IntOffset.m23600g(this.srcOffset, bitmapPainter.srcOffset) && IntSize.m23635e(this.srcSize, bitmapPainter.srcSize) && FilterQuality.m17890e(this.filterQuality, bitmapPainter.filterQuality);
    }

    public int hashCode() {
        return (((((this.image.hashCode() * 31) + IntOffset.m23603j(this.srcOffset)) * 31) + IntSize.m23638h(this.srcSize)) * 31) + FilterQuality.m17891f(this.filterQuality);
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: i */
    public long getIntrinsicSize() {
        return IntSizeKt.m23646e(this.size);
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: k */
    protected void mo18747k(DrawScope drawScope) {
        DrawScope.CC.m18465g(drawScope, this.image, this.srcOffset, this.srcSize, 0L, IntSizeKt.m23642a(Math.round(Size.m17537i(drawScope.mo18415b())), Math.round(Size.m17535g(drawScope.mo18415b()))), this.alpha, null, this.colorFilter, 0, this.filterQuality, 328, null);
    }

    public String toString() {
        return "BitmapPainter(image=" + this.image + ", srcOffset=" + ((Object) IntOffset.m23606m(this.srcOffset)) + ", srcSize=" + ((Object) IntSize.m23639i(this.srcSize)) + ", filterQuality=" + ((Object) FilterQuality.m17892g(this.filterQuality)) + ')';
    }
}
