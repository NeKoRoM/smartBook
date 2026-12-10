package androidx.compose.material3;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.tokens.ProgressIndicatorTokens;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0013\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0018\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001a\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u001d\u0010\u001c\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R&\u0010 \u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012R&\u0010$\u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0010\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\"\u0010\u0012R&\u0010&\u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b%\u0010\u0003\u001a\u0004\b!\u0010\u0012R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00100\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0017\u00101\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010/R\u0017\u00103\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b2\u0010/R \u00105\u001a\u00020\b8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b4\u0010\u0003\u001a\u0004\b)\u0010/R\u0017\u00106\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010/R\u0017\u00107\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001d\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m150671d2 = {"Landroidx/compose/material3/ProgressIndicatorDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", "Landroidx/compose/ui/unit/Dp;", "stopSize", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeCap", "", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "h", "()F", "CircularStrokeWidth", "c", "I", "l", "()I", "LinearStrokeCap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "CircularDeterminateStrokeCap", "e", "CircularIndeterminateStrokeCap", "f", C13832nb.f102296q, "getLinearTrackStopIndicatorSize-D9Ej5fM$annotations", "LinearTrackStopIndicatorSize", "g", CampaignEx.JSON_KEY_AD_K, "getLinearIndicatorTrackGapSize-D9Ej5fM$annotations", "LinearIndicatorTrackGapSize", "getCircularIndicatorTrackGapSize-D9Ej5fM$annotations", "CircularIndicatorTrackGapSize", "Landroidx/compose/animation/core/SpringSpec;", "", "i", "Landroidx/compose/animation/core/SpringSpec;", "getProgressAnimationSpec", "()Landroidx/compose/animation/core/SpringSpec;", "ProgressAnimationSpec", "j", "(Landroidx/compose/runtime/Composer;I)J", "linearColor", "circularColor", "m", "linearTrackColor", "getCircularTrackColor$annotations", "circularTrackColor", "circularDeterminateTrackColor", "circularIndeterminateTrackColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ProgressIndicatorDefaults {

    /* JADX INFO: renamed from: a */
    public static final ProgressIndicatorDefaults f19441a = new ProgressIndicatorDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float CircularStrokeWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final int LinearStrokeCap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final int CircularDeterminateStrokeCap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final int CircularIndeterminateStrokeCap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float LinearTrackStopIndicatorSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float LinearIndicatorTrackGapSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float CircularIndicatorTrackGapSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final SpringSpec ProgressAnimationSpec;

    static {
        ProgressIndicatorTokens progressIndicatorTokens = ProgressIndicatorTokens.f24008a;
        CircularStrokeWidth = progressIndicatorTokens.m14559f();
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        LinearStrokeCap = companion.m18177b();
        CircularDeterminateStrokeCap = companion.m18177b();
        CircularIndeterminateStrokeCap = companion.m18177b();
        LinearTrackStopIndicatorSize = progressIndicatorTokens.m14557d();
        LinearIndicatorTrackGapSize = progressIndicatorTokens.m14555b();
        CircularIndicatorTrackGapSize = progressIndicatorTokens.m14555b();
        ProgressAnimationSpec = new SpringSpec(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    private ProgressIndicatorDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final void m12390a(DrawScope drawScope, float stopSize, long color, int strokeCap) {
        float fMin = Math.min(drawScope.mo4383D1(stopSize), Size.m17535g(drawScope.mo18415b()));
        float fM17535g = (Size.m17535g(drawScope.mo18415b()) - fMin) / 2;
        if (!StrokeCap.m18172g(strokeCap, StrokeCap.INSTANCE.m18177b())) {
            DrawScope.CC.m18473o(drawScope, color, OffsetKt.m17475a((Size.m17537i(drawScope.mo18415b()) - fMin) - fM17535g, (Size.m17535g(drawScope.mo18415b()) - fMin) / 2.0f), SizeKt.m17544a(fMin, fMin), 0.0f, null, null, 0, 120, null);
        } else {
            float f3 = fMin / 2.0f;
            DrawScope.CC.m18464f(drawScope, color, f3, OffsetKt.m17475a((Size.m17537i(drawScope.mo18415b()) - f3) - fM17535g, Size.m17535g(drawScope.mo18415b()) / 2.0f), 0.0f, null, null, 0, 120, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m12391b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1803349725, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:847)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ProgressIndicatorTokens.f24008a.m14554a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: c */
    public final int m12392c() {
        return CircularDeterminateStrokeCap;
    }

    /* JADX INFO: renamed from: d */
    public final long m12393d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2143778381, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularDeterminateTrackColor> (ProgressIndicator.kt:864)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ProgressIndicatorTokens.f24008a.m14558e(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: e */
    public final int m12394e() {
        return CircularIndeterminateStrokeCap;
    }

    /* JADX INFO: renamed from: f */
    public final long m12395f(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1947901123, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:868)");
        }
        long jM17841e = Color.INSTANCE.m17841e();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17841e;
    }

    /* JADX INFO: renamed from: g */
    public final float m12396g() {
        return CircularIndicatorTrackGapSize;
    }

    /* JADX INFO: renamed from: h */
    public final float m12397h() {
        return CircularStrokeWidth;
    }

    /* JADX INFO: renamed from: i */
    public final long m12398i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-404222247, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularTrackColor> (ProgressIndicator.kt:860)");
        }
        long jM17841e = Color.INSTANCE.m17841e();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17841e;
    }

    /* JADX INFO: renamed from: j */
    public final long m12399j(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-914312983, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:843)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ProgressIndicatorTokens.f24008a.m14554a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: k */
    public final float m12400k() {
        return LinearIndicatorTrackGapSize;
    }

    /* JADX INFO: renamed from: l */
    public final int m12401l() {
        return LinearStrokeCap;
    }

    /* JADX INFO: renamed from: m */
    public final long m12402m(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1677541593, i3, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:851)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ProgressIndicatorTokens.f24008a.m14558e(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: n */
    public final float m12403n() {
        return LinearTrackStopIndicatorSize;
    }
}
