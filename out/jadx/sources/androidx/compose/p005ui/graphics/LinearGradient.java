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

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\u00020\u000e8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m150671d2 = {"Landroidx/compose/ui/graphics/LinearGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stops", "Landroidx/compose/ui/geometry/Offset;", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/TileMode;", "tileMode", "<init>", "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", "f", "g", "J", "h", "i", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "intrinsicSize", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LinearGradient extends ShaderBrush {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List colors;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List stops;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long start;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long end;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int tileMode;

    private LinearGradient(List list, List list2, long j3, long j4, int i3) {
        this.colors = list;
        this.stops = list2;
        this.start = j3;
        this.end = j4;
        this.tileMode = i3;
    }

    public /* synthetic */ LinearGradient(List list, List list2, long j3, long j4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j3, j4, i3);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // androidx.compose.p005ui.graphics.Brush
    /* JADX INFO: renamed from: b */
    public long getIntrinsicSize() {
        float fAbs;
        float fM17462m = Offset.m17462m(this.start);
        float fAbs2 = Float.NaN;
        if (Float.isInfinite(fM17462m) || Float.isNaN(fM17462m)) {
            fAbs = Float.NaN;
        } else {
            float fM17462m2 = Offset.m17462m(this.end);
            if (Float.isInfinite(fM17462m2) || Float.isNaN(fM17462m2)) {
                fAbs = Float.NaN;
            } else {
                fAbs = Math.abs(Offset.m17462m(this.start) - Offset.m17462m(this.end));
            }
        }
        float fM17463n = Offset.m17463n(this.start);
        if (!Float.isInfinite(fM17463n) && !Float.isNaN(fM17463n)) {
            float fM17463n2 = Offset.m17463n(this.end);
            if (!Float.isInfinite(fM17463n2) && !Float.isNaN(fM17463n2)) {
                fAbs2 = Math.abs(Offset.m17463n(this.start) - Offset.m17463n(this.end));
            }
        }
        return SizeKt.m17544a(fAbs, fAbs2);
    }

    @Override // androidx.compose.p005ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: c */
    public Shader mo17800c(long size) {
        return ShaderKt.m18112a(OffsetKt.m17475a(Offset.m17462m(this.start) == Float.POSITIVE_INFINITY ? Size.m17537i(size) : Offset.m17462m(this.start), Offset.m17463n(this.start) == Float.POSITIVE_INFINITY ? Size.m17535g(size) : Offset.m17463n(this.start)), OffsetKt.m17475a(Offset.m17462m(this.end) == Float.POSITIVE_INFINITY ? Size.m17537i(size) : Offset.m17462m(this.end), Offset.m17463n(this.end) == Float.POSITIVE_INFINITY ? Size.m17535g(size) : Offset.m17463n(this.end)), this.colors, this.stops, this.tileMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) other;
        return Intrinsics.m151739e(this.colors, linearGradient.colors) && Intrinsics.m151739e(this.stops, linearGradient.stops) && Offset.m17459j(this.start, linearGradient.start) && Offset.m17459j(this.end, linearGradient.end) && TileMode.m18198g(this.tileMode, linearGradient.tileMode);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Offset.m17464o(this.start)) * 31) + Offset.m17464o(this.end)) * 31) + TileMode.m18199h(this.tileMode);
    }

    public String toString() {
        String str;
        String str2 = "";
        if (OffsetKt.m17476b(this.start)) {
            str = "start=" + ((Object) Offset.m17469t(this.start)) + ", ";
        } else {
            str = "";
        }
        if (OffsetKt.m17476b(this.end)) {
            str2 = "end=" + ((Object) Offset.m17469t(this.end)) + ", ";
        }
        return "LinearGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) TileMode.m18200i(this.tileMode)) + ')';
    }
}
