package androidx.compose.p005ui.graphics;

import android.graphics.Shader;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/ui/graphics/SweepGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/geometry/Offset;", TtmlNode.CENTER, "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stops", "<init>", "(JLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "J", "f", "Ljava/util/List;", "g", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SweepGradient extends ShaderBrush {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long center;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List colors;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List stops;

    private SweepGradient(long j3, List list, List list2) {
        this.center = j3;
        this.colors = list;
        this.stops = list2;
    }

    public /* synthetic */ SweepGradient(long j3, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, list, list2);
    }

    @Override // androidx.compose.p005ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: c */
    public Shader mo17800c(long size) {
        long jM17475a;
        if (OffsetKt.m17478d(this.center)) {
            jM17475a = SizeKt.m17545b(size);
        } else {
            jM17475a = OffsetKt.m17475a(Offset.m17462m(this.center) == Float.POSITIVE_INFINITY ? Size.m17537i(size) : Offset.m17462m(this.center), Offset.m17463n(this.center) == Float.POSITIVE_INFINITY ? Size.m17535g(size) : Offset.m17463n(this.center));
        }
        return ShaderKt.m18114c(jM17475a, this.colors, this.stops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepGradient)) {
            return false;
        }
        SweepGradient sweepGradient = (SweepGradient) other;
        return Offset.m17459j(this.center, sweepGradient.center) && Intrinsics.m151739e(this.colors, sweepGradient.colors) && Intrinsics.m151739e(this.stops, sweepGradient.stops);
    }

    public int hashCode() {
        int iM17464o = ((Offset.m17464o(this.center) * 31) + this.colors.hashCode()) * 31;
        List list = this.stops;
        return iM17464o + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str;
        if (OffsetKt.m17477c(this.center)) {
            str = "center=" + ((Object) Offset.m17469t(this.center)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.colors + ", stops=" + this.stops + ')';
    }
}
