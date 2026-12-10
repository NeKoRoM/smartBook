package androidx.compose.p005ui.graphics;

import android.graphics.Shader;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\u00020\u000e8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m150671d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stops", "Landroidx/compose/ui/geometry/Offset;", TtmlNode.CENTER, "radius", "Landroidx/compose/ui/graphics/TileMode;", "tileMode", "<init>", "(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", "f", "g", "J", "h", "F", "i", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "intrinsicSize", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RadialGradient extends ShaderBrush {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List colors;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List stops;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long center;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int tileMode;

    private RadialGradient(List list, List list2, long j3, float f3, int i3) {
        this.colors = list;
        this.stops = list2;
        this.center = j3;
        this.radius = f3;
        this.tileMode = i3;
    }

    public /* synthetic */ RadialGradient(List list, List list2, long j3, float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j3, f3, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Brush
    /* JADX INFO: renamed from: b */
    public long getIntrinsicSize() {
        float f3 = this.radius;
        if (Float.isInfinite(f3) || Float.isNaN(f3)) {
            return Size.INSTANCE.m17542a();
        }
        float f4 = this.radius;
        float f5 = 2;
        return SizeKt.m17544a(f4 * f5, f4 * f5);
    }

    @Override // androidx.compose.p005ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: c */
    public Shader mo17800c(long size) {
        float fM17537i;
        float fM17535g;
        if (OffsetKt.m17478d(this.center)) {
            long jM17545b = SizeKt.m17545b(size);
            fM17537i = Offset.m17462m(jM17545b);
            fM17535g = Offset.m17463n(jM17545b);
        } else {
            fM17537i = Offset.m17462m(this.center) == Float.POSITIVE_INFINITY ? Size.m17537i(size) : Offset.m17462m(this.center);
            fM17535g = Offset.m17463n(this.center) == Float.POSITIVE_INFINITY ? Size.m17535g(size) : Offset.m17463n(this.center);
        }
        List list = this.colors;
        List list2 = this.stops;
        long jM17475a = OffsetKt.m17475a(fM17537i, fM17535g);
        float f3 = this.radius;
        return ShaderKt.m18113b(jM17475a, f3 == Float.POSITIVE_INFINITY ? Size.m17536h(size) / 2 : f3, list, list2, this.tileMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) other;
        return Intrinsics.m151739e(this.colors, radialGradient.colors) && Intrinsics.m151739e(this.stops, radialGradient.stops) && Offset.m17459j(this.center, radialGradient.center) && this.radius == radialGradient.radius && TileMode.m18198g(this.tileMode, radialGradient.tileMode);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Offset.m17464o(this.center)) * 31) + Float.floatToIntBits(this.radius)) * 31) + TileMode.m18199h(this.tileMode);
    }

    public String toString() {
        String str;
        String str2 = "";
        if (OffsetKt.m17477c(this.center)) {
            str = "center=" + ((Object) Offset.m17469t(this.center)) + ", ";
        } else {
            str = "";
        }
        float f3 = this.radius;
        if (!Float.isInfinite(f3) && !Float.isNaN(f3)) {
            str2 = "radius=" + this.radius + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) TileMode.m18200i(this.tileMode)) + ')';
    }
}
