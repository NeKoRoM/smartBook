package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0088\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010 \u001a\u00020\u0000*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/ui/graphics/Color;", "primary", "primaryVariant", C14170v8.h.f104161Y, "secondaryVariant", C23480G2.f163257g, "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "Landroidx/compose/material/Colors;", "e", "(JJJJJJJJJJJJ)Landroidx/compose/material/Colors;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "a", "(Landroidx/compose/material/Colors;J)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLandroidx/compose/runtime/Composer;I)J", "other", "", "g", "(Landroidx/compose/material/Colors;Landroidx/compose/material/Colors;)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "c", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalColors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material/Colors;)J", "primarySurface", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorsKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f12786a = CompositionLocalKt.m15174g(new Function0<Colors>() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Colors invoke() {
            return ColorsKt.m9437e((4095 & 1) != 0 ? ColorKt.m17850d(4284612846L) : 0L, (4095 & 2) != 0 ? ColorKt.m17850d(4281794739L) : 0L, (4095 & 4) != 0 ? ColorKt.m17850d(4278442694L) : 0L, (4095 & 8) != 0 ? ColorKt.m17850d(4278290310L) : 0L, (4095 & 16) != 0 ? Color.INSTANCE.m17843g() : 0L, (4095 & 32) != 0 ? Color.INSTANCE.m17843g() : 0L, (4095 & 64) != 0 ? ColorKt.m17850d(4289724448L) : 0L, (4095 & 128) != 0 ? Color.INSTANCE.m17843g() : 0L, (4095 & 256) != 0 ? Color.INSTANCE.m17837a() : 0L, (4095 & 512) != 0 ? Color.INSTANCE.m17837a() : 0L, (4095 & 1024) != 0 ? Color.INSTANCE.m17837a() : 0L, (4095 & C13781a.f101803n) != 0 ? Color.INSTANCE.m17843g() : 0L);
        }
    });

    /* JADX INFO: renamed from: a */
    public static final long m9433a(Colors colors, long j3) {
        if (!Color.m17828n(j3, colors.m9416j()) && !Color.m17828n(j3, colors.m9417k())) {
            if (!Color.m17828n(j3, colors.m9418l()) && !Color.m17828n(j3, colors.m9419m())) {
                if (Color.m17828n(j3, colors.m9409c())) {
                    return colors.m9411e();
                }
                if (Color.m17828n(j3, colors.m9420n())) {
                    return colors.m9415i();
                }
                return Color.m17828n(j3, colors.m9410d()) ? colors.m9412f() : Color.INSTANCE.m17842f();
            }
            return colors.m9414h();
        }
        return colors.m9413g();
    }

    /* JADX INFO: renamed from: b */
    public static final long m9434b(long j3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(441849991, i3, -1, "androidx.compose.material.contentColorFor (Colors.kt:296)");
        }
        composer.mo14936q(-702395103);
        long jM9433a = m9433a(MaterialTheme.f13391a.m9756a(composer, 6), j3);
        if (jM9433a == 16) {
            jM9433a = ((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue();
        }
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM9433a;
    }

    /* JADX INFO: renamed from: c */
    public static final ProvidableCompositionLocal m9435c() {
        return f12786a;
    }

    /* JADX INFO: renamed from: d */
    public static final long m9436d(Colors colors) {
        return colors.m9421o() ? colors.m9416j() : colors.m9420n();
    }

    /* JADX INFO: renamed from: e */
    public static final Colors m9437e(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        return new Colors(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, true, null);
    }

    /* JADX INFO: renamed from: g */
    public static final void m9439g(Colors colors, Colors colors2) {
        colors.m9430x(colors2.m9416j());
        colors.m9431y(colors2.m9417k());
        colors.m9432z(colors2.m9418l());
        colors.m9406A(colors2.m9419m());
        colors.m9422p(colors2.m9409c());
        colors.m9407B(colors2.m9420n());
        colors.m9423q(colors2.m9410d());
        colors.m9427u(colors2.m9413g());
        colors.m9428v(colors2.m9414h());
        colors.m9425s(colors2.m9411e());
        colors.m9429w(colors2.m9415i());
        colors.m9426t(colors2.m9412f());
        colors.m9424r(colors2.m9421o());
    }
}
