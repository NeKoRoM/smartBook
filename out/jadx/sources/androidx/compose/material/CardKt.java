package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/ui/unit/Dp;", "elevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CardKt {
    /* JADX INFO: renamed from: a */
    public static final void m9345a(Modifier modifier, Shape shape, long j3, long j4, BorderStroke borderStroke, float f3, Function2 function2, Composer composer, int i3, int i4) {
        Modifier modifier2 = (i4 & 1) != 0 ? Modifier.INSTANCE : modifier;
        Shape medium = (i4 & 2) != 0 ? MaterialTheme.f13391a.m9757b(composer, 6).getMedium() : shape;
        long jM9420n = (i4 & 4) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9420n() : j3;
        long jM9434b = (i4 & 8) != 0 ? ColorsKt.m9434b(jM9420n, composer, (i3 >> 6) & 14) : j4;
        BorderStroke borderStroke2 = (i4 & 16) != 0 ? null : borderStroke;
        float fM23553h = (i4 & 32) != 0 ? C1840Dp.m23553h(1) : f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1956755640, i3, -1, "androidx.compose.material.Card (Card.kt:62)");
        }
        SurfaceKt.m10177a(modifier2, medium, jM9420n, jM9434b, borderStroke2, fM23553h, function2, composer, 4194302 & i3, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }
}
