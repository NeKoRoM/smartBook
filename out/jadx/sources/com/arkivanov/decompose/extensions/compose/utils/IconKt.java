package com.arkivanov.decompose.extensions.compose.utils;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.PainterModifierKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a.\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0016\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/graphics/painter/Painter;", "painter", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "tint", "", "a", "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/painter/Painter;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/geometry/Size;", "", "c", "(J)Z", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconKt {
    /* JADX INFO: renamed from: a */
    public static final void m54870a(final Painter painter, Modifier modifier, long j3, Composer composer, final int i3, final int i4) {
        Intrinsics.m151744j(painter, "painter");
        Composer composerMo14944y = composer.mo14944y(-1547148365);
        Modifier modifier2 = (i4 & 2) != 0 ? Modifier.INSTANCE : modifier;
        long jM17842f = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1547148365, i3, -1, "com.arkivanov.decompose.extensions.compose.utils.IconCompat (Icon.kt:21)");
        }
        BoxKt.m5073a(PainterModifierKt.m17150b(m54871b(GraphicsLayerModifierKt.m17912d(modifier2), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, Color.m17828n(jM17842f, Color.INSTANCE.m17842f()) ? null : ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17842f, 0, 2, null), 22, null), composerMo14944y, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier3 = modifier2;
            final long j4 = jM17842f;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.utils.IconKt$IconCompat$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54873b(Composer composer2, int i5) {
                    IconKt.m54870a(painter, modifier3, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54873b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    private static final Modifier m54871b(Modifier modifier, Painter painter) {
        return (Size.m17534f(painter.getIntrinsicSize(), Size.INSTANCE.m17542a()) || m54872c(painter.getIntrinsicSize())) ? modifier.mo2732j0(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(24))) : modifier;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m54872c(long j3) {
        return Float.isInfinite(Size.m17537i(j3)) && Float.isInfinite(Size.m17535g(j3));
    }
}
