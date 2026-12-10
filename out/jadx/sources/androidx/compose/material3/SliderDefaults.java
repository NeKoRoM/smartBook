package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.RotateKt;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.geometry.RoundRectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PointMode;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.DpSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÄ\u0001\u0010\u001e\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u001f\u0010\u0019\u001a\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015¢\u0006\u0002\b\u00182#\u0010\u001b\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ>\u0010&\u001a\u00020\u0017*\u00020\u00042\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'J2\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-JB\u00106\u001a\u00020\u00172\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020+2\b\b\u0002\u00103\u001a\u00020\u001c2\b\b\u0002\u00105\u001a\u000204H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J5\u0010:\u001a\u00020\u00172\u0006\u00109\u001a\u0002082\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020+2\b\b\u0002\u00103\u001a\u00020\u001cH\u0007¢\u0006\u0004\b:\u0010;J5\u0010>\u001a\u00020\u00172\u0006\u0010=\u001a\u00020<2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020+2\b\b\u0002\u00103\u001a\u00020\u001cH\u0007¢\u0006\u0004\b>\u0010?J\u0096\u0001\u0010@\u001a\u00020\u00172\u0006\u0010=\u001a\u00020<2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u00020\u001c2\b\b\u0002\u00102\u001a\u00020+2!\b\u0002\u0010\u0019\u001a\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015¢\u0006\u0002\b\u00182%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ5\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u00020B2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020+2\b\b\u0002\u00103\u001a\u00020\u001cH\u0007¢\u0006\u0004\bD\u0010EJ\u0096\u0001\u0010F\u001a\u00020\u00172\u0006\u0010C\u001a\u00020B2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u00020\u001c2\b\b\u0002\u00102\u001a\u00020+2!\b\u0002\u0010\u0019\u001a\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015¢\u0006\u0002\b\u00182%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\bF\u0010GR\u001d\u0010K\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bD\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010M\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b:\u0010H\u001a\u0004\bL\u0010JR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010OR\u0018\u0010T\u001a\u00020+*\u00020Q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m150671d2 = {"Landroidx/compose/material3/SliderDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "tickFractions", "", "activeRangeStart", "activeRangeEnd", "Landroidx/compose/ui/graphics/Color;", "inactiveTrackColor", "activeTrackColor", "inactiveTickColor", "activeTickColor", "Landroidx/compose/ui/unit/Dp;", "height", "startThumbWidth", "endThumbWidth", "thumbTrackGapSize", "trackInsideCornerSize", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Offset;", "", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "Lkotlin/Function3;", "drawTick", "", "isRangeSlider", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;[FFFJJJJFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Z)V", "offset", "Landroidx/compose/ui/geometry/Size;", "size", "color", "startCornerRadius", "endCornerRadius", "l", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFF)V", "drawScope", "j", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJ)V", "Landroidx/compose/material3/SliderColors;", "i", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SliderColors;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/ui/Modifier;", "modifier", "colors", "enabled", "Landroidx/compose/ui/unit/DpSize;", "thumbSize", "a", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/SliderPositions;", "sliderPositions", "c", "(Landroidx/compose/material3/SliderPositions;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/SliderState;", "sliderState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/RangeSliderState;", "rangeSliderState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "e", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "F", "o", "()F", "TrackStopIndicatorSize", C13832nb.f102296q, "TickSize", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Path;", "trackPath", "Landroidx/compose/material3/ColorScheme;", "m", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SliderColors;", "defaultSliderColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SliderDefaults {

    /* JADX INFO: renamed from: a */
    public static final SliderDefaults f20212a = new SliderDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float TrackStopIndicatorSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float TickSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Path trackPath;

    static {
        SliderTokens sliderTokens = SliderTokens.f24157a;
        TrackStopIndicatorSize = sliderTokens.m14614o();
        TickSize = sliderTokens.m14614o();
        trackPath = AndroidPath_androidKt.m17686a();
    }

    private SliderDefaults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m12729j(DrawScope drawScope, long offset, float size, long color) {
        DrawScope.CC.m18464f(drawScope, color, drawScope.mo4383D1(size) / 2.0f, offset, 0.0f, null, null, 0, 120, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x01c3  */
    /* JADX INFO: renamed from: k */
    public final void m12730k(DrawScope drawScope, float[] fArr, float f3, float f4, long j3, long j4, long j5, long j6, float f5, float f6, float f7, float f8, float f9, Function2 function2, Function3 function3, boolean z2) {
        float fMo4383D1;
        float fMo4383D2;
        float f10;
        float f11;
        long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
        float fMo4383D3 = drawScope.mo4383D1(f5);
        long jM17475a3 = OffsetKt.m17475a(Offset.m17462m(jM17475a) + ((Offset.m17462m(jM17475a2) - Offset.m17462m(jM17475a)) * f4), Offset.m17463n(drawScope.mo18411E0()));
        long jM17475a4 = OffsetKt.m17475a(Offset.m17462m(jM17475a) + ((Offset.m17462m(jM17475a2) - Offset.m17462m(jM17475a)) * f3), Offset.m17463n(drawScope.mo18411E0()));
        float f12 = 2;
        float f13 = fMo4383D3 / f12;
        float fMo4383D4 = drawScope.mo4383D1(f9);
        if (C1840Dp.m23552g(f8, C1840Dp.m23553h(0)) > 0) {
            fMo4383D1 = (drawScope.mo4383D1(f6) / f12) + drawScope.mo4383D1(f8);
            fMo4383D2 = (drawScope.mo4383D1(f7) / f12) + drawScope.mo4383D1(f8);
        } else {
            fMo4383D1 = 0.0f;
            fMo4383D2 = 0.0f;
        }
        if (!z2 || Offset.m17462m(jM17475a4) <= Offset.m17462m(jM17475a) + fMo4383D1 + f13) {
            f10 = fMo4383D3;
        } else {
            float fM17462m = Offset.m17462m(jM17475a);
            f10 = fMo4383D3;
            m12731l(drawScope, Offset.INSTANCE.m17474c(), SizeKt.m17544a((Offset.m17462m(jM17475a4) - fMo4383D1) - fM17462m, fMo4383D3), j3, f13, fMo4383D4);
            if (function2 != null) {
                function2.invoke(drawScope, Offset.m17453d(OffsetKt.m17475a(fM17462m + f13, Offset.m17463n(drawScope.mo18411E0()))));
            }
        }
        if (Offset.m17462m(jM17475a3) < (Offset.m17462m(jM17475a2) - fMo4383D2) - f13) {
            float fM17462m2 = Offset.m17462m(jM17475a3) + fMo4383D2;
            float fM17462m3 = Offset.m17462m(jM17475a2);
            float f14 = f10;
            f11 = f14;
            m12731l(drawScope, OffsetKt.m17475a(fM17462m2, 0.0f), SizeKt.m17544a(fM17462m3 - fM17462m2, f14), j3, fMo4383D4, f13);
            if (function2 != null) {
                function2.invoke(drawScope, Offset.m17453d(OffsetKt.m17475a(fM17462m3 - f13, Offset.m17463n(drawScope.mo18411E0()))));
            }
        } else {
            f11 = f10;
        }
        float fM17462m4 = z2 ? Offset.m17462m(jM17475a4) + fMo4383D1 : 0.0f;
        float fM17462m5 = Offset.m17462m(jM17475a3) - fMo4383D2;
        float f15 = z2 ? fMo4383D4 : f13;
        float f16 = fM17462m5 - fM17462m4;
        if (f16 > f15) {
            m12731l(drawScope, OffsetKt.m17475a(fM17462m4, 0.0f), SizeKt.m17544a(f16, f11), j4, f15, fMo4383D4);
        }
        long jM17475a5 = OffsetKt.m17475a(Offset.m17462m(jM17475a) + f13, Offset.m17463n(jM17475a));
        long jM17475a6 = OffsetKt.m17475a(Offset.m17462m(jM17475a2) - f13, Offset.m17463n(jM17475a2));
        ClosedFloatingPointRange closedFloatingPointRangeB = RangesKt.m151901b(Offset.m17462m(jM17475a4) - fMo4383D1, Offset.m17462m(jM17475a4) + fMo4383D1);
        ClosedFloatingPointRange closedFloatingPointRangeB2 = RangesKt.m151901b(Offset.m17462m(jM17475a3) - fMo4383D2, Offset.m17462m(jM17475a3) + fMo4383D2);
        int length = fArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            float f17 = fArr[i4];
            int i5 = i3 + 1;
            boolean z3 = true;
            if (function2 == null || ((!z2 || i3 != 0) && i3 != fArr.length - 1)) {
                if (f17 <= f4 && f17 >= f3) {
                    z3 = false;
                }
                long jM17475a7 = OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(jM17475a5, jM17475a6, f17)), Offset.m17463n(drawScope.mo18411E0()));
                if ((!z2 || !closedFloatingPointRangeB.mo151865b(Float.valueOf(Offset.m17462m(jM17475a7)))) && !closedFloatingPointRangeB2.mo151865b(Float.valueOf(Offset.m17462m(jM17475a7)))) {
                    function3.invoke(drawScope, Offset.m17453d(jM17475a7), Color.m17822h(z3 ? j5 : j6));
                }
            }
            i4++;
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m12731l(DrawScope drawScope, long j3, long j4, long j5, float f3, float f4) {
        long jM17434a = CornerRadiusKt.m17434a(f3, f3);
        long jM17434a2 = CornerRadiusKt.m17434a(f4, f4);
        RoundRect roundRectM17524c = RoundRectKt.m17524c(RectKt.m17511c(OffsetKt.m17475a(Offset.m17462m(j3), 0.0f), SizeKt.m17544a(Size.m17537i(j4), Size.m17535g(j4))), jM17434a, jM17434a2, jM17434a2, jM17434a);
        Path path = trackPath;
        AbstractC1568q2.m18762d(path, roundRectM17524c, null, 2, null);
        DrawScope.CC.m18470l(drawScope, path, j5, 0.0f, null, null, 0, 60, null);
        path.rewind();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x0131  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0162  */
    /* JADX WARN: Code duplicated, block: B:112:0x0188  */
    /* JADX WARN: Code duplicated, block: B:115:0x0193  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0119  */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x00c7, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final void m12732a(final MutableInteractionSource mutableInteractionSource, Modifier modifier, SliderColors sliderColors, boolean z2, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        SliderColors sliderColors2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        long j4;
        int i9;
        int i10;
        Object objMo14909L;
        Composer.Companion companion;
        SnapshotStateList snapshotStateList;
        boolean z4;
        Object objMo14909L2;
        long jM23582f;
        final Modifier modifier3;
        final SliderColors sliderColors3;
        final boolean z5;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-290277409);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(mutableInteractionSource) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i12 = composerMo14944y.mo14935p(sliderColors2) ? 256 : 128;
                    i5 |= i12;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i12;
            } else {
                sliderColors2 = sliderColors;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                SliderColors sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 15) & 14);
                                i5 &= -897;
                                sliderColors2 = sliderColorsM12738i;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if (i8 != 0) {
                                j4 = SliderKt.f20303d;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt.m15823f();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        snapshotStateList = (SnapshotStateList) objMo14909L;
                        int i13 = i5 & 14;
                        z4 = i13 == 4;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z4 || objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i13);
                        if (snapshotStateList.isEmpty()) {
                            jM23582f = j4;
                        } else {
                            jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                        }
                        SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                    }
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    z5 = z3;
                    j5 = j4;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12743b(Composer composer2, int i14) {
                                this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12743b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                j4 = j3;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
                if ((i5 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i2 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i3 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i3;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i14 = i5 & 14;
                    if (i14 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i14);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i4 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i4;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i5 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i5;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i15 = i5 & 14;
                    if (i15 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i15);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                z5 = z3;
                j5 = j4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12743b(Composer composer2, int i16) {
                            this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12743b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
                if ((i5 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i6 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i6;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i7 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i7;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i16 = i5 & 14;
                    if (i16 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i16);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i8 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i8;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i9 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i9;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i17 = i5 & 14;
                    if (i17 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i17);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                z5 = z3;
                j5 = j4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12743b(Composer composer2, int i18) {
                            this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12743b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            j4 = j3;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
            if ((i5 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i10 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i10;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i11 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i11;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i18 = i5 & 14;
                if (i18 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i18);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i12 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i12;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i13 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i13;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i19 = i5 & 14;
                if (i19 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i19);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            modifier3 = modifier2;
            sliderColors3 = sliderColors2;
            z5 = z3;
            j5 = j4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12743b(Composer composer2, int i110) {
                        this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12743b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i12;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i12;
        } else {
            sliderColors2 = sliderColors;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
                if ((i5 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i14 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i14;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i15 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i15;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i110 = i5 & 14;
                    if (i110 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i110);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i16 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i16;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i17 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i17;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            j4 = SliderKt.f20303d;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15823f();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    snapshotStateList = (SnapshotStateList) objMo14909L;
                    int i111 = i5 & 14;
                    if (i111 == 4) {
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i111);
                    if (snapshotStateList.isEmpty()) {
                        jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                    } else {
                        jM23582f = j4;
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                z5 = z3;
                j5 = j4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12743b(Composer composer2, int i112) {
                            this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12743b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            j4 = j3;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
            if ((i5 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i18 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i18;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i19 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i19;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i112 = i5 & 14;
                if (i112 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i112);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i110 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i110;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i111 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i111;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i113 = i5 & 14;
                if (i113 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i113);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            modifier3 = modifier2;
            sliderColors3 = sliderColors2;
            z5 = z3;
            j5 = j4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12743b(Composer composer2, int i114) {
                        this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12743b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
            if ((i5 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i112 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i112;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i113 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i113;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i114 = i5 & 14;
                if (i114 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i114);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i114 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i114;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i115 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i115;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        j4 = SliderKt.f20303d;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15823f();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                snapshotStateList = (SnapshotStateList) objMo14909L;
                int i115 = i5 & 14;
                if (i115 == 4) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i115);
                if (snapshotStateList.isEmpty()) {
                    jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
                } else {
                    jM23582f = j4;
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            modifier3 = modifier2;
            sliderColors3 = sliderColors2;
            z5 = z3;
            j5 = j4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12743b(Composer composer2, int i116) {
                        this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12743b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        j4 = j3;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i5 |= i10;
        }
        if ((i5 & 74899) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i116 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i116;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    j4 = SliderKt.f20303d;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i117 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i117;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    j4 = SliderKt.f20303d;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt.m15823f();
                composerMo14944y.mo14902E(objMo14909L);
            }
            snapshotStateList = (SnapshotStateList) objMo14909L;
            int i116 = i5 & 14;
            if (i116 == 4) {
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i116);
            if (snapshotStateList.isEmpty()) {
                jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
            } else {
                jM23582f = j4;
            }
            SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i118 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i118;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    j4 = SliderKt.f20303d;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i119 = m12738i(composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i119;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    j4 = SliderKt.f20303d;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-290277409, i5, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt.m15823f();
                composerMo14944y.mo14902E(objMo14909L);
            }
            snapshotStateList = (SnapshotStateList) objMo14909L;
            int i117 = i5 & 14;
            if (i117 == 4) {
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i117);
            if (snapshotStateList.isEmpty()) {
                jM23582f = DpSize.m23582f(j4, C1840Dp.m23553h(DpSize.m23586j(j4) / 2), 0.0f, 2, null);
            } else {
                jM23582f = j4;
            }
            SpacerKt.m5502a(BackgroundKt.m3851a(HoverableKt.m4084b(androidx.compose.foundation.layout.SizeKt.m5475u(modifier2, jM23582f), mutableInteractionSource, false, 2, null), sliderColors2.m12723a(z3), ShapesKt.m12687e(SliderTokens.f24157a.m14610k(), composerMo14944y, 6)), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        modifier3 = modifier2;
        sliderColors3 = sliderColors2;
        z5 = z3;
        j5 = j4;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12743b(Composer composer2, int i118) {
                    this.f20220g.m12732a(mutableInteractionSource, modifier3, sliderColors3, z5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12743b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x013d  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m12733b(final RangeSliderState rangeSliderState, Modifier modifier, SliderColors sliderColors, boolean z2, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        final SliderColors sliderColors2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        Modifier modifier3;
        SliderColors sliderColorsM12738i;
        Modifier modifier4;
        SliderColors sliderColors3;
        boolean z4;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1617869097);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(rangeSliderState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i4 & 2;
        if (i9 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i10 = composerMo14944y.mo14935p(sliderColors2) ? 256 : 128;
                    i5 |= i10;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i10;
            } else {
                sliderColors2 = sliderColors;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                            i5 &= -897;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if (i6 != 0) {
                            modifier4 = modifier3;
                            sliderColors3 = sliderColorsM12738i;
                            z4 = true;
                        } else {
                            modifier4 = modifier3;
                            sliderColors3 = sliderColorsM12738i;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                        }
                        m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        sliderColors2 = sliderColors3;
                        z5 = z4;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        modifier4 = modifier2;
                        sliderColors3 = sliderColors2;
                    }
                    z4 = z3;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                    }
                    m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    sliderColors2 = sliderColors3;
                    z5 = z4;
                } else {
                    composerMo14944y.mo14930k();
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12754b(Composer composer2, int i11) {
                            this.f20291g.m12733b(rangeSliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12754b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                }
                m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                }
                m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12754b(Composer composer2, int i11) {
                        this.f20291g.m12733b(rangeSliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12754b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i10;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i10;
        } else {
            sliderColors2 = sliderColors;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                }
                m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
                }
                m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12754b(Composer composer2, int i11) {
                        this.f20291g.m12733b(rangeSliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12754b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
            }
            m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            sliderColors2 = sliderColors3;
            z5 = z4;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1617869097, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
            }
            m12736e(rangeSliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            sliderColors2 = sliderColors3;
            z5 = z4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12754b(Composer composer2, int i11) {
                    this.f20291g.m12733b(rangeSliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12754b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0176  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[PHI: r4 r5 r9
      0x00c2: PHI (r4v20 int) = (r4v14 int), (r4v21 int) binds: [B:79:0x00de, B:70:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r5v6 androidx.compose.ui.Modifier) = (r5v2 androidx.compose.ui.Modifier), (r5v8 androidx.compose.ui.Modifier) binds: [B:79:0x00de, B:70:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r9v19 androidx.compose.material3.SliderColors) = (r9v7 androidx.compose.material3.SliderColors), (r9v6 androidx.compose.material3.SliderColors) binds: [B:79:0x00de, B:70:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x011f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX INFO: renamed from: c */
    public final void m12734c(final SliderPositions sliderPositions, Modifier modifier, SliderColors sliderColors, boolean z2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        SliderColors sliderColors2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        Modifier modifier3;
        boolean z4;
        int i9;
        final long jM12725c;
        final long jM12725c2;
        final long jM12724b;
        final long jM12724b2;
        boolean z5;
        boolean zMo14941v;
        Object objMo14909L;
        Composer composer2;
        final Modifier modifier4;
        final boolean z6;
        final SliderColors sliderColors3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1546713545);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(sliderPositions) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i11 = composerMo14944y.mo14935p(sliderColors2) ? 256 : 128;
                    i5 |= i11;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i11;
            } else {
                sliderColors2 = sliderColors;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            SliderColors sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                            i5 &= -897;
                            sliderColors2 = sliderColorsM12738i;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        SliderColors sliderColors4 = sliderColors2;
                        i9 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                        }
                        jM12725c = sliderColors4.m12725c(z4, false);
                        jM12725c2 = sliderColors4.m12725c(z4, true);
                        jM12724b = sliderColors4.m12724b(z4, false);
                        jM12724b2 = sliderColors4.m12724b(z4, true);
                        Modifier modifierM5463i = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                        boolean zMo14941v2 = composerMo14944y.mo14941v(jM12725c);
                        if ((i9 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        Modifier modifier5 = modifier3;
                        zMo14941v = zMo14941v2 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (!zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
                            composer2 = composerMo14944y;
                            Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12744b(DrawScope drawScope) {
                                    boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                                    long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                                    long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                                    long j3 = z7 ? jM17475a2 : jM17475a;
                                    long j4 = z7 ? jM17475a : jM17475a2;
                                    float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                                    float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                                    long j5 = jM12725c;
                                    StrokeCap.Companion companion = StrokeCap.INSTANCE;
                                    long j6 = j4;
                                    long j7 = j3;
                                    DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                    DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                    float[] fArrM12835b = sliderPositions.m12835b();
                                    SliderPositions sliderPositions2 = sliderPositions;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    int length = fArrM12835b.length;
                                    for (int i12 = 0; i12 < length; i12++) {
                                        float f3 = fArrM12835b[i12];
                                        Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                        Object arrayList = linkedHashMap.get(boolValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            linkedHashMap.put(boolValueOf, arrayList);
                                        }
                                        ((List) arrayList).add(Float.valueOf(f3));
                                    }
                                    long j8 = jM12724b;
                                    long j9 = jM12724b2;
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                        List list = (List) entry.getValue();
                                        ArrayList arrayList2 = new ArrayList(list.size());
                                        int size = list.size();
                                        for (int i13 = 0; i13 < size; i13++) {
                                            arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                        }
                                        long j10 = j7;
                                        long j11 = j6;
                                        DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                        j9 = j9;
                                        j6 = j11;
                                        j7 = j10;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12744b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(function1);
                            objMo14909L = function1;
                        } else {
                            composer2 = composerMo14944y;
                        }
                        CanvasKt.m3938b(modifierM5463i, (Function1) objMo14909L, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier5;
                        z6 = z4;
                        sliderColors3 = sliderColors4;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        modifier3 = modifier2;
                    }
                    z4 = z3;
                    SliderColors sliderColors5 = sliderColors2;
                    i9 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                    }
                    jM12725c = sliderColors5.m12725c(z4, false);
                    jM12725c2 = sliderColors5.m12725c(z4, true);
                    jM12724b = sliderColors5.m12724b(z4, false);
                    jM12724b2 = sliderColors5.m12724b(z4, true);
                    Modifier modifierM5463i2 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                    boolean zMo14941v3 = composerMo14944y.mo14941v(jM12725c);
                    if ((i9 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Modifier modifier6 = modifier3;
                    zMo14941v = zMo14941v3 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        composer2 = composerMo14944y;
                        Function1<DrawScope, Unit> function2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12744b(DrawScope drawScope) {
                                boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                                long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                                long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                                long j3 = z7 ? jM17475a2 : jM17475a;
                                long j4 = z7 ? jM17475a : jM17475a2;
                                float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                                float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                                long j5 = jM12725c;
                                StrokeCap.Companion companion = StrokeCap.INSTANCE;
                                long j6 = j4;
                                long j7 = j3;
                                DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                float[] fArrM12835b = sliderPositions.m12835b();
                                SliderPositions sliderPositions2 = sliderPositions;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                int length = fArrM12835b.length;
                                for (int i12 = 0; i12 < length; i12++) {
                                    float f3 = fArrM12835b[i12];
                                    Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                    Object arrayList = linkedHashMap.get(boolValueOf);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        linkedHashMap.put(boolValueOf, arrayList);
                                    }
                                    ((List) arrayList).add(Float.valueOf(f3));
                                }
                                long j8 = jM12724b;
                                long j9 = jM12724b2;
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                    List list = (List) entry.getValue();
                                    ArrayList arrayList2 = new ArrayList(list.size());
                                    int size = list.size();
                                    for (int i13 = 0; i13 < size; i13++) {
                                        arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                    }
                                    long j10 = j7;
                                    long j11 = j6;
                                    DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                    j9 = j9;
                                    j6 = j11;
                                    j7 = j10;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12744b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(function2);
                        objMo14909L = function2;
                    } else {
                        composer2 = composerMo14944y;
                        Function1<DrawScope, Unit> function3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12744b(DrawScope drawScope) {
                                boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                                long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                                long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                                long j3 = z7 ? jM17475a2 : jM17475a;
                                long j4 = z7 ? jM17475a : jM17475a2;
                                float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                                float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                                long j5 = jM12725c;
                                StrokeCap.Companion companion = StrokeCap.INSTANCE;
                                long j6 = j4;
                                long j7 = j3;
                                DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                                float[] fArrM12835b = sliderPositions.m12835b();
                                SliderPositions sliderPositions2 = sliderPositions;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                int length = fArrM12835b.length;
                                for (int i12 = 0; i12 < length; i12++) {
                                    float f3 = fArrM12835b[i12];
                                    Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                    Object arrayList = linkedHashMap.get(boolValueOf);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        linkedHashMap.put(boolValueOf, arrayList);
                                    }
                                    ((List) arrayList).add(Float.valueOf(f3));
                                }
                                long j8 = jM12724b;
                                long j9 = jM12724b2;
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                    List list = (List) entry.getValue();
                                    ArrayList arrayList2 = new ArrayList(list.size());
                                    int size = list.size();
                                    for (int i13 = 0; i13 < size; i13++) {
                                        arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                    }
                                    long j10 = j7;
                                    long j11 = j6;
                                    DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                    j9 = j9;
                                    j6 = j11;
                                    j7 = j10;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12744b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(function3);
                        objMo14909L = function3;
                    }
                    CanvasKt.m3938b(modifierM5463i2, (Function1) objMo14909L, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier6;
                    z6 = z4;
                    sliderColors3 = sliderColors5;
                } else {
                    composerMo14944y.mo14930k();
                    composer2 = composerMo14944y;
                    modifier4 = modifier2;
                    sliderColors3 = sliderColors2;
                    z6 = z3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12748b(Composer composer3, int i12) {
                            this.f20254g.m12734c(sliderPositions, modifier4, sliderColors3, z6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12748b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i2 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i3 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i3;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                }
                SliderColors sliderColors6 = sliderColors2;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                }
                jM12725c = sliderColors6.m12725c(z4, false);
                jM12725c2 = sliderColors6.m12725c(z4, true);
                jM12724b = sliderColors6.m12724b(z4, false);
                jM12724b2 = sliderColors6.m12724b(z4, true);
                Modifier modifierM5463i3 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                boolean zMo14941v4 = composerMo14944y.mo14941v(jM12725c);
                if ((i9 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Modifier modifier7 = modifier3;
                zMo14941v = zMo14941v4 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function4);
                    objMo14909L = function4;
                } else {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function5 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function5);
                    objMo14909L = function5;
                }
                CanvasKt.m3938b(modifierM5463i3, (Function1) objMo14909L, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier7;
                z6 = z4;
                sliderColors3 = sliderColors6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i4 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i4;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i5 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i5;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                }
                SliderColors sliderColors7 = sliderColors2;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                }
                jM12725c = sliderColors7.m12725c(z4, false);
                jM12725c2 = sliderColors7.m12725c(z4, true);
                jM12724b = sliderColors7.m12724b(z4, false);
                jM12724b2 = sliderColors7.m12724b(z4, true);
                Modifier modifierM5463i4 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                boolean zMo14941v5 = composerMo14944y.mo14941v(jM12725c);
                if ((i9 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Modifier modifier8 = modifier3;
                zMo14941v = zMo14941v5 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function6 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function6);
                    objMo14909L = function6;
                } else {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function7 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function7);
                    objMo14909L = function7;
                }
                CanvasKt.m3938b(modifierM5463i4, (Function1) objMo14909L, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier8;
                z6 = z4;
                sliderColors3 = sliderColors7;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12748b(Composer composer3, int i12) {
                        this.f20254g.m12734c(sliderPositions, modifier4, sliderColors3, z6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12748b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i11;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i11;
        } else {
            sliderColors2 = sliderColors;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i6 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i6;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i7 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i7;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                }
                SliderColors sliderColors8 = sliderColors2;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                }
                jM12725c = sliderColors8.m12725c(z4, false);
                jM12725c2 = sliderColors8.m12725c(z4, true);
                jM12724b = sliderColors8.m12724b(z4, false);
                jM12724b2 = sliderColors8.m12724b(z4, true);
                Modifier modifierM5463i5 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                boolean zMo14941v6 = composerMo14944y.mo14941v(jM12725c);
                if ((i9 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Modifier modifier9 = modifier3;
                zMo14941v = zMo14941v6 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function8 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function8);
                    objMo14909L = function8;
                } else {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function9 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function9);
                    objMo14909L = function9;
                }
                CanvasKt.m3938b(modifierM5463i5, (Function1) objMo14909L, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier9;
                z6 = z4;
                sliderColors3 = sliderColors8;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i8 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i8;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        SliderColors sliderColorsM12738i9 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                        sliderColors2 = sliderColorsM12738i9;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                }
                SliderColors sliderColors9 = sliderColors2;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
                }
                jM12725c = sliderColors9.m12725c(z4, false);
                jM12725c2 = sliderColors9.m12725c(z4, true);
                jM12724b = sliderColors9.m12724b(z4, false);
                jM12724b2 = sliderColors9.m12724b(z4, true);
                Modifier modifierM5463i6 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
                boolean zMo14941v7 = composerMo14944y.mo14941v(jM12725c);
                if ((i9 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Modifier modifier10 = modifier3;
                zMo14941v = zMo14941v7 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function10 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function10);
                    objMo14909L = function10;
                } else {
                    composer2 = composerMo14944y;
                    Function1<DrawScope, Unit> function11 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12744b(DrawScope drawScope) {
                            boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                            long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                            long j3 = z7 ? jM17475a2 : jM17475a;
                            long j4 = z7 ? jM17475a : jM17475a2;
                            float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                            float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                            long j5 = jM12725c;
                            StrokeCap.Companion companion = StrokeCap.INSTANCE;
                            long j6 = j4;
                            long j7 = j3;
                            DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                            float[] fArrM12835b = sliderPositions.m12835b();
                            SliderPositions sliderPositions2 = sliderPositions;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int length = fArrM12835b.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                float f3 = fArrM12835b[i12];
                                Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                                Object arrayList = linkedHashMap.get(boolValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(boolValueOf, arrayList);
                                }
                                ((List) arrayList).add(Float.valueOf(f3));
                            }
                            long j8 = jM12724b;
                            long j9 = jM12724b2;
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                                List list = (List) entry.getValue();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int size = list.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                                }
                                long j10 = j7;
                                long j11 = j6;
                                DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                                j9 = j9;
                                j6 = j11;
                                j7 = j10;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12744b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(function11);
                    objMo14909L = function11;
                }
                CanvasKt.m3938b(modifierM5463i6, (Function1) objMo14909L, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier10;
                z6 = z4;
                sliderColors3 = sliderColors9;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12748b(Composer composer3, int i12) {
                        this.f20254g.m12734c(sliderPositions, modifier4, sliderColors3, z6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12748b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i10 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i10;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i11 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i11;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
            }
            SliderColors sliderColors10 = sliderColors2;
            i9 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
            }
            jM12725c = sliderColors10.m12725c(z4, false);
            jM12725c2 = sliderColors10.m12725c(z4, true);
            jM12724b = sliderColors10.m12724b(z4, false);
            jM12724b2 = sliderColors10.m12724b(z4, true);
            Modifier modifierM5463i7 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
            boolean zMo14941v8 = composerMo14944y.mo14941v(jM12725c);
            if ((i9 & 14) == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            Modifier modifier11 = modifier3;
            zMo14941v = zMo14941v8 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14941v) {
                composer2 = composerMo14944y;
                Function1<DrawScope, Unit> function12 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12744b(DrawScope drawScope) {
                        boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                        long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                        long j3 = z7 ? jM17475a2 : jM17475a;
                        long j4 = z7 ? jM17475a : jM17475a2;
                        float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                        float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                        long j5 = jM12725c;
                        StrokeCap.Companion companion = StrokeCap.INSTANCE;
                        long j6 = j4;
                        long j7 = j3;
                        DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        float[] fArrM12835b = sliderPositions.m12835b();
                        SliderPositions sliderPositions2 = sliderPositions;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int length = fArrM12835b.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            float f3 = fArrM12835b[i12];
                            Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(Float.valueOf(f3));
                        }
                        long j8 = jM12724b;
                        long j9 = jM12724b2;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list.size());
                            int size = list.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                            }
                            long j10 = j7;
                            long j11 = j6;
                            DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                            j9 = j9;
                            j6 = j11;
                            j7 = j10;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12744b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(function12);
                objMo14909L = function12;
            } else {
                composer2 = composerMo14944y;
                Function1<DrawScope, Unit> function13 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12744b(DrawScope drawScope) {
                        boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                        long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                        long j3 = z7 ? jM17475a2 : jM17475a;
                        long j4 = z7 ? jM17475a : jM17475a2;
                        float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                        float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                        long j5 = jM12725c;
                        StrokeCap.Companion companion = StrokeCap.INSTANCE;
                        long j6 = j4;
                        long j7 = j3;
                        DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        float[] fArrM12835b = sliderPositions.m12835b();
                        SliderPositions sliderPositions2 = sliderPositions;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int length = fArrM12835b.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            float f3 = fArrM12835b[i12];
                            Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(Float.valueOf(f3));
                        }
                        long j8 = jM12724b;
                        long j9 = jM12724b2;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list.size());
                            int size = list.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                            }
                            long j10 = j7;
                            long j11 = j6;
                            DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                            j9 = j9;
                            j6 = j11;
                            j7 = j10;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12744b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(function13);
                objMo14909L = function13;
            }
            CanvasKt.m3938b(modifierM5463i7, (Function1) objMo14909L, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier11;
            z6 = z4;
            sliderColors3 = sliderColors10;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i12 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i12;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    SliderColors sliderColorsM12738i13 = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                    sliderColors2 = sliderColorsM12738i13;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
            }
            SliderColors sliderColors11 = sliderColors2;
            i9 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1546713545, i9, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
            }
            jM12725c = sliderColors11.m12725c(z4, false);
            jM12725c2 = sliderColors11.m12725c(z4, true);
            jM12724b = sliderColors11.m12724b(z4, false);
            jM12724b2 = sliderColors11.m12724b(z4, true);
            Modifier modifierM5463i8 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier3, 0.0f, 1, null), SliderKt.m12785w());
            boolean zMo14941v9 = composerMo14944y.mo14941v(jM12725c);
            if ((i9 & 14) == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            Modifier modifier12 = modifier3;
            zMo14941v = zMo14941v9 | z5 | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14941v) {
                composer2 = composerMo14944y;
                Function1<DrawScope, Unit> function14 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12744b(DrawScope drawScope) {
                        boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                        long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                        long j3 = z7 ? jM17475a2 : jM17475a;
                        long j4 = z7 ? jM17475a : jM17475a2;
                        float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                        float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                        long j5 = jM12725c;
                        StrokeCap.Companion companion = StrokeCap.INSTANCE;
                        long j6 = j4;
                        long j7 = j3;
                        DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        float[] fArrM12835b = sliderPositions.m12835b();
                        SliderPositions sliderPositions2 = sliderPositions;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int length = fArrM12835b.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            float f3 = fArrM12835b[i12];
                            Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(Float.valueOf(f3));
                        }
                        long j8 = jM12724b;
                        long j9 = jM12724b2;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list.size());
                            int size = list.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                            }
                            long j10 = j7;
                            long j11 = j6;
                            DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                            j9 = j9;
                            j6 = j11;
                            j7 = j10;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12744b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(function14);
                objMo14909L = function14;
            } else {
                composer2 = composerMo14944y;
                Function1<DrawScope, Unit> function15 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12744b(DrawScope drawScope) {
                        boolean z7 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                        long jM17475a = OffsetKt.m17475a(0.0f, Offset.m17463n(drawScope.mo18411E0()));
                        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), Offset.m17463n(drawScope.mo18411E0()));
                        long j3 = z7 ? jM17475a2 : jM17475a;
                        long j4 = z7 ? jM17475a : jM17475a2;
                        float fMo4383D1 = drawScope.mo4383D1(SliderDefaults.f20212a.m12740n());
                        float fMo4383D2 = drawScope.mo4383D1(SliderKt.m12785w());
                        long j5 = jM12725c;
                        StrokeCap.Companion companion = StrokeCap.INSTANCE;
                        long j6 = j4;
                        long j7 = j3;
                        DrawScope.CC.m18468j(drawScope, j5, j3, j4, fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        DrawScope.CC.m18468j(drawScope, jM12725c2, OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getStart()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j7) + ((Offset.m17462m(j6) - Offset.m17462m(j7)) * ((Number) sliderPositions.m12834a().getEndInclusive()).floatValue()), Offset.m17463n(drawScope.mo18411E0())), fMo4383D2, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        float[] fArrM12835b = sliderPositions.m12835b();
                        SliderPositions sliderPositions2 = sliderPositions;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int length = fArrM12835b.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            float f3 = fArrM12835b[i12];
                            Boolean boolValueOf = Boolean.valueOf(f3 > ((Number) sliderPositions2.m12834a().getEndInclusive()).floatValue() || f3 < ((Number) sliderPositions2.m12834a().getStart()).floatValue());
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(Float.valueOf(f3));
                        }
                        long j8 = jM12724b;
                        long j9 = jM12724b2;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list.size());
                            int size = list.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j7, j6, ((Number) list.get(i13)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                            }
                            long j10 = j7;
                            long j11 = j6;
                            DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), zBooleanValue ? j8 : j9, fMo4383D1, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                            j9 = j9;
                            j6 = j11;
                            j7 = j10;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12744b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(function15);
                objMo14909L = function15;
            }
            CanvasKt.m3938b(modifierM5463i8, (Function1) objMo14909L, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier12;
            z6 = z4;
            sliderColors3 = sliderColors11;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12748b(Composer composer3, int i12) {
                    this.f20254g.m12734c(sliderPositions, modifier4, sliderColors3, z6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12748b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x013d  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m12735d(final SliderState sliderState, Modifier modifier, SliderColors sliderColors, boolean z2, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        final SliderColors sliderColors2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        Modifier modifier3;
        SliderColors sliderColorsM12738i;
        Modifier modifier4;
        SliderColors sliderColors3;
        boolean z4;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(593554206);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(sliderState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i4 & 2;
        if (i9 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i10 = composerMo14944y.mo14935p(sliderColors2) ? 256 : 128;
                    i5 |= i10;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i10;
            } else {
                sliderColors2 = sliderColors;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                            i5 &= -897;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if (i6 != 0) {
                            modifier4 = modifier3;
                            sliderColors3 = sliderColorsM12738i;
                            z4 = true;
                        } else {
                            modifier4 = modifier3;
                            sliderColors3 = sliderColorsM12738i;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                        }
                        m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        sliderColors2 = sliderColors3;
                        z5 = z4;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        modifier4 = modifier2;
                        sliderColors3 = sliderColors2;
                    }
                    z4 = z3;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                    }
                    m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    sliderColors2 = sliderColors3;
                    z5 = z4;
                } else {
                    composerMo14944y.mo14930k();
                    z5 = z3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12749b(Composer composer2, int i11) {
                            this.f20261g.m12735d(sliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12749b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                }
                m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                }
                m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12749b(Composer composer2, int i11) {
                        this.f20261g.m12735d(sliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12749b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i10;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i10;
        } else {
            sliderColors2 = sliderColors;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                }
                m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -897;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if (i6 != 0) {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = true;
                    } else {
                        modifier4 = modifier3;
                        sliderColors3 = sliderColorsM12738i;
                        z4 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
                }
                m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                sliderColors2 = sliderColors3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12749b(Composer composer2, int i11) {
                        this.f20261g.m12735d(sliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12749b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
            }
            m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            sliderColors2 = sliderColors3;
            z5 = z4;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -897;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if (i6 != 0) {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = true;
                } else {
                    modifier4 = modifier3;
                    sliderColors3 = sliderColorsM12738i;
                    z4 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(593554206, i5, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
            }
            m12737f(sliderState, modifier4, z4, sliderColors3, null, null, SliderKt.f20304e, SliderKt.f20305f, composerMo14944y, (i5 & 14) | 14155776 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896) | ((i5 << 3) & 7168) | ((i5 << 12) & 234881024), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            sliderColors2 = sliderColors3;
            z5 = z4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12749b(Composer composer2, int i11) {
                    this.f20261g.m12735d(sliderState, modifier2, sliderColors2, z5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12749b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0152  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:119:0x0159  */
    /* JADX WARN: Code duplicated, block: B:122:0x015e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0169  */
    /* JADX WARN: Code duplicated, block: B:126:0x016e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x017c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0189  */
    /* JADX WARN: Code duplicated, block: B:137:0x018b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0193  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:160:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x020f  */
    /* JADX WARN: Code duplicated, block: B:164:0x023d  */
    /* JADX WARN: Code duplicated, block: B:165:0x023f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0248  */
    /* JADX WARN: Code duplicated, block: B:169:0x024a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0256  */
    /* JADX WARN: Code duplicated, block: B:175:0x025f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0262  */
    /* JADX WARN: Code duplicated, block: B:179:0x026a A[PHI: r2 r29
      0x026a: PHI (r2v12 kotlin.jvm.functions.Function2) = (r2v10 kotlin.jvm.functions.Function2), (r2v13 kotlin.jvm.functions.Function2) binds: [B:178:0x0268, B:175:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x026a: PHI (r29v4 boolean) = (r29v2 boolean), (r29v5 boolean) binds: [B:178:0x0268, B:175:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x026c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0275  */
    /* JADX WARN: Code duplicated, block: B:184:0x0278  */
    /* JADX WARN: Code duplicated, block: B:187:0x0282  */
    /* JADX WARN: Code duplicated, block: B:189:0x028a  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x0111  */
    /* JADX INFO: renamed from: e */
    public final void m12736e(final RangeSliderState rangeSliderState, Modifier modifier, boolean z2, SliderColors sliderColors, Function2 function2, Function3 function3, float f3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final boolean z3;
        int i7;
        SliderColors sliderColors2;
        Function2 function4;
        int i8;
        Function3 function5;
        int i9;
        int i10;
        int i11;
        int i12;
        float f5;
        int i13;
        int i14;
        Modifier modifier2;
        final SliderColors sliderColorsM12738i;
        Function2 function6;
        Function3 function7;
        float f6;
        float f7;
        int i15;
        float f8;
        boolean z4;
        boolean z5;
        Object objMo14909L;
        final long jM12725c;
        final long jM12725c2;
        Function2 function8;
        final float f9;
        final long jM12724b;
        final long jM12724b2;
        float f10;
        boolean z6;
        final Function3 function9;
        boolean z7;
        boolean z8;
        Function2 function10;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objMo14909L2;
        final boolean z13;
        final float f11;
        final SliderColors sliderColors3;
        final Function3 function11;
        final Function2 function12;
        final float f12;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        Composer composerMo14944y = composer.mo14944y(-541824132);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(rangeSliderState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        sliderColors2 = sliderColors;
                        int i18 = composerMo14944y.mo14935p(sliderColors2) ? C13781a.f101803n : 1024;
                        i5 |= i18;
                    } else {
                        sliderColors2 = sliderColors;
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        function4 = function2;
                        if (composerMo14944y.mo14911N(function4)) {
                            i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i16;
                    } else {
                        function4 = function2;
                    }
                    i16 = Segment.SIZE;
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= 196608;
                    function5 = function3;
                } else {
                    function5 = function3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 12582912;
                    f5 = f4;
                } else {
                    f5 = f4;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                }
                if ((i4 & 256) != 0) {
                    if ((100663296 & i3) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                    }
                    if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                                i5 &= -7169;
                            } else {
                                sliderColorsM12738i = sliderColors2;
                            }
                            if ((i4 & 16) != 0) {
                                boolean z14 = (((i5 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14935p(sliderColorsM12738i)) || (i5 & 3072) == 2048;
                                if ((i5 & 896) == 256) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z14 | z4;
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12755b(DrawScope drawScope, long j3) {
                                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                function6 = (Function2) objMo14909L;
                                i5 &= -57345;
                            } else {
                                function6 = function4;
                            }
                            if (i8 != 0) {
                                function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                    /* JADX INFO: renamed from: b */
                                    public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                            } else {
                                function7 = function5;
                            }
                            if (i10 != 0) {
                                f6 = SliderKt.f20304e;
                            } else {
                                f6 = f3;
                            }
                            if (i12 != 0) {
                                f7 = SliderKt.f20305f;
                            } else {
                                f7 = f5;
                            }
                            i15 = i5;
                            f8 = f6;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            modifier2 = modifier;
                            sliderColorsM12738i = sliderColors2;
                            f7 = f5;
                            function6 = function4;
                            function7 = function5;
                            i15 = i5;
                            f8 = f3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                        }
                        jM12725c = sliderColorsM12738i.m12725c(z3, false);
                        jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                        function8 = function6;
                        f9 = f7;
                        jM12724b = sliderColorsM12738i.m12724b(z3, false);
                        jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                        SliderColors sliderColors4 = sliderColorsM12738i;
                        Modifier modifierM5463i = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                        if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                            f10 = 180.0f;
                        } else {
                            f10 = 0.0f;
                        }
                        Modifier modifierM17165a = RotateKt.m17165a(modifierM5463i, f10);
                        z6 = z3;
                        function9 = function7;
                        boolean zMo14911N = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                        Modifier modifier4 = modifier2;
                        if ((i15 & 3670016) == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z15 = z7 | zMo14911N;
                        if ((29360128 & i15) == 8388608) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z16 = z15 | z8;
                        if (((57344 & i15) ^ 24576) > 16384) {
                            function10 = function8;
                            if (composerMo14944y.mo14935p(function10)) {
                                z9 = z6;
                            }
                            z10 = true;
                            boolean z17 = z16 | z10;
                            if ((458752 & i15) == 131072) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z17 | z11;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z12 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                final float f13 = f8;
                                final Function2 function13 = function10;
                                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12746b(DrawScope drawScope) {
                                        SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f13, f9, function13, function9, true);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12746b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            CanvasKt.m3938b(modifierM17165a, (Function1) objMo14909L2, composerMo14944y, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z13 = z9;
                            f11 = f9;
                            sliderColors3 = sliderColors4;
                            function11 = function9;
                            function12 = function10;
                            f12 = f8;
                            modifier3 = modifier4;
                        } else {
                            function10 = function8;
                        }
                        z9 = z6;
                        if ((i15 & 24576) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z18 = z16 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z18 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f14 = f8;
                            final Function2 function14 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f14, f9, function14, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f15 = f8;
                            final Function2 function15 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f15, f9, function15, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors4;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier4;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        z13 = z3;
                        sliderColors3 = sliderColors2;
                        f11 = f5;
                        function12 = function4;
                        function11 = function5;
                        f12 = f3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12747b(Composer composer2, int i19) {
                                this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12747b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i14 = 100663296;
                i5 |= i14;
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors5 = sliderColorsM12738i;
                    Modifier modifierM5463i2 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a2 = RotateKt.m17165a(modifierM5463i2, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N2 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier5 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z19 = z7 | zMo14911N2;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z110 = z19 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z111 = z110 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z111 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f16 = f8;
                            final Function2 function16 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f16, f9, function16, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f17 = f8;
                            final Function2 function17 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f17, f9, function17, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a2, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors5;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier5;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z112 = z110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z112 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f18 = f8;
                        final Function2 function18 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f18, f9, function18, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f19 = f8;
                        final Function2 function19 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f19, f9, function19, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a2, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors5;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors6 = sliderColorsM12738i;
                    Modifier modifierM5463i3 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a3 = RotateKt.m17165a(modifierM5463i3, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N3 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier6 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z113 = z7 | zMo14911N3;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z114 = z113 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z115 = z114 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z115 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f110 = f8;
                            final Function2 function110 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f110, f9, function110, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f111 = f8;
                            final Function2 function111 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111, f9, function111, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a3, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors6;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier6;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z116 = z114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z116 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f112 = f8;
                        final Function2 function112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f112, f9, function112, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f113 = f8;
                        final Function2 function113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f113, f9, function113, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a3, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors6;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12747b(Composer composer2, int i19) {
                            this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12747b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    sliderColors2 = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColors2)) {
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    function4 = function2;
                    if (composerMo14944y.mo14911N(function4)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                f5 = f4;
            } else {
                f5 = f4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((100663296 & i3) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                }
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors7 = sliderColorsM12738i;
                    Modifier modifierM5463i4 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a4 = RotateKt.m17165a(modifierM5463i4, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N4 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier7 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z117 = z7 | zMo14911N4;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z118 = z117 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z119 = z118 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z119 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f114 = f8;
                            final Function2 function114 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f114, f9, function114, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f115 = f8;
                            final Function2 function115 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f115, f9, function115, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a4, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors7;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier7;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1110 = z118 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1110 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f116 = f8;
                        final Function2 function116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f116, f9, function116, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f117 = f8;
                        final Function2 function117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f117, f9, function117, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a4, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors7;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors8 = sliderColorsM12738i;
                    Modifier modifierM5463i5 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a5 = RotateKt.m17165a(modifierM5463i5, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N5 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier8 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1111 = z7 | zMo14911N5;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z1112 = z1111 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z1113 = z1112 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z1113 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f118 = f8;
                            final Function2 function118 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f118, f9, function118, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f119 = f8;
                            final Function2 function119 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f119, f9, function119, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a5, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors8;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier8;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1114 = z1112 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1114 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1110 = f8;
                        final Function2 function1110 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1110, f9, function1110, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1111 = f8;
                        final Function2 function1111 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111, f9, function1111, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a5, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors8;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12747b(Composer composer2, int i19) {
                            this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12747b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i14 = 100663296;
            i5 |= i14;
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors9 = sliderColorsM12738i;
                Modifier modifierM5463i6 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a6 = RotateKt.m17165a(modifierM5463i6, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N6 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier9 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1115 = z7 | zMo14911N6;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1116 = z1115 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1117 = z1116 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1117 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1112 = f8;
                        final Function2 function1112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1112, f9, function1112, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1113 = f8;
                        final Function2 function1113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1113, f9, function1113, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a6, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors9;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier9;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1118 = z1116 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1118 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1114 = f8;
                    final Function2 function1114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1114, f9, function1114, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1115 = f8;
                    final Function2 function1115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1115, f9, function1115, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a6, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors9;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier9;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors10 = sliderColorsM12738i;
                Modifier modifierM5463i7 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a7 = RotateKt.m17165a(modifierM5463i7, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N7 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier10 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1119 = z7 | zMo14911N7;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z11110 = z1119 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z11111 = z11110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11111 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1116 = f8;
                        final Function2 function1116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1116, f9, function1116, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1117 = f8;
                        final Function2 function1117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1117, f9, function1117, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a7, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors10;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier10;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z11112 = z11110 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11112 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1118 = f8;
                    final Function2 function1118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1118, f9, function1118, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1119 = f8;
                    final Function2 function1119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1119, f9, function1119, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a7, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors10;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier10;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12747b(Composer composer2, int i19) {
                        this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12747b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    sliderColors2 = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColors2)) {
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    function4 = function2;
                    if (composerMo14944y.mo14911N(function4)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                f5 = f4;
            } else {
                f5 = f4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((100663296 & i3) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                }
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors11 = sliderColorsM12738i;
                    Modifier modifierM5463i8 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a8 = RotateKt.m17165a(modifierM5463i8, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N8 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier11 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11113 = z7 | zMo14911N8;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z11114 = z11113 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z11115 = z11114 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11115 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f11110 = f8;
                            final Function2 function11110 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11110, f9, function11110, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f11111 = f8;
                            final Function2 function11111 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11111, f9, function11111, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a8, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors11;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier11;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z11116 = z11114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11116 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11112 = f8;
                        final Function2 function11112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11112, f9, function11112, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11113 = f8;
                        final Function2 function11113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11113, f9, function11113, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a8, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors11;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12755b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                                /* JADX INFO: renamed from: b */
                                public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors12 = sliderColorsM12738i;
                    Modifier modifierM5463i9 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a9 = RotateKt.m17165a(modifierM5463i9, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N9 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier12 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11117 = z7 | zMo14911N9;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z11118 = z11117 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z11119 = z11118 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11119 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f11114 = f8;
                            final Function2 function11114 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11114, f9, function11114, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f11115 = f8;
                            final Function2 function11115 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12746b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11115, f9, function11115, function9, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12746b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a9, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors12;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier12;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z111110 = z11118 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111110 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11116 = f8;
                        final Function2 function11116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11116, f9, function11116, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11117 = f8;
                        final Function2 function11117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11117, f9, function11117, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a9, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors12;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier12;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12747b(Composer composer2, int i19) {
                            this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12747b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i14 = 100663296;
            i5 |= i14;
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors13 = sliderColorsM12738i;
                Modifier modifierM5463i10 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a10 = RotateKt.m17165a(modifierM5463i10, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N10 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier13 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111111 = z7 | zMo14911N10;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z111112 = z111111 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z111113 = z111112 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111113 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11118 = f8;
                        final Function2 function11118 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11118, f9, function11118, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11119 = f8;
                        final Function2 function11119 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11119, f9, function11119, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a10, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors13;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier13;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111114 = z111112 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z111114 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111110 = f8;
                    final Function2 function111110 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111110, f9, function111110, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111111 = f8;
                    final Function2 function111111 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111111, f9, function111111, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a10, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors13;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier13;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors14 = sliderColorsM12738i;
                Modifier modifierM5463i11 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a11 = RotateKt.m17165a(modifierM5463i11, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N11 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier14 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111115 = z7 | zMo14911N11;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z111116 = z111115 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z111117 = z111116 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111117 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f111112 = f8;
                        final Function2 function111112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111112, f9, function111112, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f111113 = f8;
                        final Function2 function111113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111113, f9, function111113, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a11, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors14;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier14;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111118 = z111116 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z111118 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111114 = f8;
                    final Function2 function111114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111114, f9, function111114, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111115 = f8;
                    final Function2 function111115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111115, f9, function111115, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a11, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors14;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier14;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12747b(Composer composer2, int i19) {
                        this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12747b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i18;
        } else {
            sliderColors2 = sliderColors;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                function4 = function2;
                if (composerMo14944y.mo14911N(function4)) {
                    i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i16 = Segment.SIZE;
            i5 |= i16;
        } else {
            function4 = function2;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            i5 |= 196608;
            function5 = function3;
        } else {
            function5 = function3;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i11 = 524288;
            }
            i5 |= i11;
        }
        i12 = i4 & 128;
        if (i12 != 0) {
            i5 |= 12582912;
            f5 = f4;
        } else {
            f5 = f4;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f5)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
        }
        if ((i4 & 256) != 0) {
            if ((100663296 & i3) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors15 = sliderColorsM12738i;
                Modifier modifierM5463i12 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a12 = RotateKt.m17165a(modifierM5463i12, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N12 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier15 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111119 = z7 | zMo14911N12;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1111110 = z111119 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1111111 = z1111110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1111111 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f111116 = f8;
                        final Function2 function111116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111116, f9, function111116, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f111117 = f8;
                        final Function2 function111117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111117, f9, function111117, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a12, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors15;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier15;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1111112 = z1111110 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111112 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111118 = f8;
                    final Function2 function111118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111118, f9, function111118, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111119 = f8;
                    final Function2 function111119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f111119, f9, function111119, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a12, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors15;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier15;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12755b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                            /* JADX INFO: renamed from: b */
                            public final void m12745b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors16 = sliderColorsM12738i;
                Modifier modifierM5463i13 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a13 = RotateKt.m17165a(modifierM5463i13, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N13 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier16 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1111113 = z7 | zMo14911N13;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1111114 = z1111113 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1111115 = z1111114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1111115 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1111110 = f8;
                        final Function2 function1111110 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111110, f9, function1111110, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1111111 = f8;
                        final Function2 function1111111 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12746b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111111, f9, function1111111, function9, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12746b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a13, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors16;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier16;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1111116 = z1111114 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111116 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111112 = f8;
                    final Function2 function1111112 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111112, f9, function1111112, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111113 = f8;
                    final Function2 function1111113 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111113, f9, function1111113, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a13, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors16;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier16;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12747b(Composer composer2, int i19) {
                        this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12747b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i14 = 100663296;
        i5 |= i14;
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                        /* JADX INFO: renamed from: b */
                        public final void m12745b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                        /* JADX INFO: renamed from: b */
                        public final void m12745b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
            }
            jM12725c = sliderColorsM12738i.m12725c(z3, false);
            jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
            function8 = function6;
            f9 = f7;
            jM12724b = sliderColorsM12738i.m12724b(z3, false);
            jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
            SliderColors sliderColors17 = sliderColorsM12738i;
            Modifier modifierM5463i14 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            Modifier modifierM17165a14 = RotateKt.m17165a(modifierM5463i14, f10);
            z6 = z3;
            function9 = function7;
            boolean zMo14911N14 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            Modifier modifier17 = modifier2;
            if ((i15 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z1111117 = z7 | zMo14911N14;
            if ((29360128 & i15) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z1111118 = z1111117 | z8;
            if (((57344 & i15) ^ 24576) > 16384) {
                function10 = function8;
                if (composerMo14944y.mo14935p(function10)) {
                    z9 = z6;
                }
                z10 = true;
                boolean z1111119 = z1111118 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111119 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111114 = f8;
                    final Function2 function1111114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111114, f9, function1111114, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111115 = f8;
                    final Function2 function1111115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111115, f9, function1111115, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a14, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors17;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier17;
            } else {
                function10 = function8;
            }
            z9 = z6;
            if ((i15 & 24576) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11111110 = z1111118 | z10;
            if ((458752 & i15) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11111110 | z11;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z12) {
                final float f1111116 = f8;
                final Function2 function1111116 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12746b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111116, f9, function1111116, function9, true);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12746b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f1111117 = f8;
                final Function2 function1111117 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12746b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111117, f9, function1111117, function9, true);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12746b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            CanvasKt.m3938b(modifierM17165a14, (Function1) objMo14909L2, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z13 = z9;
            f11 = f9;
            sliderColors3 = sliderColors17;
            function11 = function9;
            function12 = function10;
            f12 = f8;
            modifier3 = modifier17;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                        /* JADX INFO: renamed from: b */
                        public final void m12745b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12755b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12755b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$10
                        /* JADX INFO: renamed from: b */
                        public final void m12745b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12745b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-541824132, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
            }
            jM12725c = sliderColorsM12738i.m12725c(z3, false);
            jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
            function8 = function6;
            f9 = f7;
            jM12724b = sliderColorsM12738i.m12724b(z3, false);
            jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
            SliderColors sliderColors18 = sliderColorsM12738i;
            Modifier modifierM5463i15 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            Modifier modifierM17165a15 = RotateKt.m17165a(modifierM5463i15, f10);
            z6 = z3;
            function9 = function7;
            boolean zMo14911N15 = composerMo14944y.mo14911N(rangeSliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            Modifier modifier18 = modifier2;
            if ((i15 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z11111111 = z7 | zMo14911N15;
            if ((29360128 & i15) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z11111112 = z11111111 | z8;
            if (((57344 & i15) ^ 24576) > 16384) {
                function10 = function8;
                if (composerMo14944y.mo14935p(function10)) {
                    z9 = z6;
                }
                z10 = true;
                boolean z11111113 = z11111112 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11111113 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111118 = f8;
                    final Function2 function1111118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111118, f9, function1111118, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111119 = f8;
                    final Function2 function1111119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12746b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f1111119, f9, function1111119, function9, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12746b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a15, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors18;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier18;
            } else {
                function10 = function8;
            }
            z9 = z6;
            if ((i15 & 24576) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11111114 = z11111112 | z10;
            if ((458752 & i15) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11111114 | z11;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z12) {
                final float f11111110 = f8;
                final Function2 function11111110 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12746b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11111110, f9, function11111110, function9, true);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12746b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f11111111 = f8;
                final Function2 function11111111 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12746b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.m12502f(), rangeSliderState.m12501e(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(rangeSliderState.m12515u()), drawScope.mo4395z0(rangeSliderState.m12511q()), drawScope.mo4395z0(rangeSliderState.m12504h()), f11111111, f9, function11111111, function9, true);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12746b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            CanvasKt.m3938b(modifierM17165a15, (Function1) objMo14909L2, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z13 = z9;
            f11 = f9;
            sliderColors3 = sliderColors18;
            function11 = function9;
            function12 = function10;
            f12 = f8;
            modifier3 = modifier18;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12747b(Composer composer2, int i19) {
                    this.f20243g.m12736e(rangeSliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12747b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0152  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:119:0x0159  */
    /* JADX WARN: Code duplicated, block: B:122:0x015e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0169  */
    /* JADX WARN: Code duplicated, block: B:126:0x016e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x017c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0189  */
    /* JADX WARN: Code duplicated, block: B:137:0x018b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0193  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:160:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x020f  */
    /* JADX WARN: Code duplicated, block: B:164:0x023d  */
    /* JADX WARN: Code duplicated, block: B:165:0x023f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0248  */
    /* JADX WARN: Code duplicated, block: B:169:0x024a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0256  */
    /* JADX WARN: Code duplicated, block: B:175:0x025f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0262  */
    /* JADX WARN: Code duplicated, block: B:179:0x026a A[PHI: r2 r29
      0x026a: PHI (r2v12 kotlin.jvm.functions.Function2) = (r2v10 kotlin.jvm.functions.Function2), (r2v13 kotlin.jvm.functions.Function2) binds: [B:178:0x0268, B:175:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x026a: PHI (r29v4 boolean) = (r29v2 boolean), (r29v5 boolean) binds: [B:178:0x0268, B:175:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x026c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0275  */
    /* JADX WARN: Code duplicated, block: B:184:0x0278  */
    /* JADX WARN: Code duplicated, block: B:187:0x0282  */
    /* JADX WARN: Code duplicated, block: B:189:0x028a  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x0111  */
    /* JADX INFO: renamed from: f */
    public final void m12737f(final SliderState sliderState, Modifier modifier, boolean z2, SliderColors sliderColors, Function2 function2, Function3 function3, float f3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final boolean z3;
        int i7;
        SliderColors sliderColors2;
        Function2 function4;
        int i8;
        Function3 function5;
        int i9;
        int i10;
        int i11;
        int i12;
        float f5;
        int i13;
        int i14;
        Modifier modifier2;
        final SliderColors sliderColorsM12738i;
        Function2 function6;
        Function3 function7;
        float f6;
        float f7;
        int i15;
        float f8;
        boolean z4;
        boolean z5;
        Object objMo14909L;
        final long jM12725c;
        final long jM12725c2;
        Function2 function8;
        final float f9;
        final long jM12724b;
        final long jM12724b2;
        float f10;
        boolean z6;
        final Function3 function9;
        boolean z7;
        boolean z8;
        Function2 function10;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objMo14909L2;
        final boolean z13;
        final float f11;
        final SliderColors sliderColors3;
        final Function3 function11;
        final Function2 function12;
        final float f12;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        Composer composerMo14944y = composer.mo14944y(49984771);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(sliderState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        sliderColors2 = sliderColors;
                        int i18 = composerMo14944y.mo14935p(sliderColors2) ? C13781a.f101803n : 1024;
                        i5 |= i18;
                    } else {
                        sliderColors2 = sliderColors;
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        function4 = function2;
                        if (composerMo14944y.mo14911N(function4)) {
                            i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i16;
                    } else {
                        function4 = function2;
                    }
                    i16 = Segment.SIZE;
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= 196608;
                    function5 = function3;
                } else {
                    function5 = function3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 12582912;
                    f5 = f4;
                } else {
                    f5 = f4;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                }
                if ((i4 & 256) != 0) {
                    if ((100663296 & i3) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                    }
                    if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                                i5 &= -7169;
                            } else {
                                sliderColorsM12738i = sliderColors2;
                            }
                            if ((i4 & 16) != 0) {
                                boolean z14 = (((i5 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14935p(sliderColorsM12738i)) || (i5 & 3072) == 2048;
                                if ((i5 & 896) == 256) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z14 | z4;
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12750b(DrawScope drawScope, long j3) {
                                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                function6 = (Function2) objMo14909L;
                                i5 &= -57345;
                            } else {
                                function6 = function4;
                            }
                            if (i8 != 0) {
                                function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                    /* JADX INFO: renamed from: b */
                                    public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                            } else {
                                function7 = function5;
                            }
                            if (i10 != 0) {
                                f6 = SliderKt.f20304e;
                            } else {
                                f6 = f3;
                            }
                            if (i12 != 0) {
                                f7 = SliderKt.f20305f;
                            } else {
                                f7 = f5;
                            }
                            i15 = i5;
                            f8 = f6;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            modifier2 = modifier;
                            sliderColorsM12738i = sliderColors2;
                            f7 = f5;
                            function6 = function4;
                            function7 = function5;
                            i15 = i5;
                            f8 = f3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                        }
                        jM12725c = sliderColorsM12738i.m12725c(z3, false);
                        jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                        function8 = function6;
                        f9 = f7;
                        jM12724b = sliderColorsM12738i.m12724b(z3, false);
                        jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                        SliderColors sliderColors4 = sliderColorsM12738i;
                        Modifier modifierM5463i = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                        if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                            f10 = 180.0f;
                        } else {
                            f10 = 0.0f;
                        }
                        Modifier modifierM17165a = RotateKt.m17165a(modifierM5463i, f10);
                        z6 = z3;
                        function9 = function7;
                        boolean zMo14911N = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                        Modifier modifier4 = modifier2;
                        if ((i15 & 3670016) == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z15 = z7 | zMo14911N;
                        if ((29360128 & i15) == 8388608) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z16 = z15 | z8;
                        if (((57344 & i15) ^ 24576) > 16384) {
                            function10 = function8;
                            if (composerMo14944y.mo14935p(function10)) {
                                z9 = z6;
                            }
                            z10 = true;
                            boolean z17 = z16 | z10;
                            if ((458752 & i15) == 131072) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z17 | z11;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z12 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                final float f13 = f8;
                                final Function2 function13 = function10;
                                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12752b(DrawScope drawScope) {
                                        SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f13, f9, function13, function9, false);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12752b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            CanvasKt.m3938b(modifierM17165a, (Function1) objMo14909L2, composerMo14944y, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z13 = z9;
                            f11 = f9;
                            sliderColors3 = sliderColors4;
                            function11 = function9;
                            function12 = function10;
                            f12 = f8;
                            modifier3 = modifier4;
                        } else {
                            function10 = function8;
                        }
                        z9 = z6;
                        if ((i15 & 24576) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z18 = z16 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z18 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f14 = f8;
                            final Function2 function14 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f14, f9, function14, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f15 = f8;
                            final Function2 function15 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f15, f9, function15, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors4;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier4;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        z13 = z3;
                        sliderColors3 = sliderColors2;
                        f11 = f5;
                        function12 = function4;
                        function11 = function5;
                        f12 = f3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12753b(Composer composer2, int i19) {
                                this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12753b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i14 = 100663296;
                i5 |= i14;
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors5 = sliderColorsM12738i;
                    Modifier modifierM5463i2 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a2 = RotateKt.m17165a(modifierM5463i2, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N2 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier5 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z19 = z7 | zMo14911N2;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z110 = z19 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z111 = z110 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z111 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f16 = f8;
                            final Function2 function16 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f16, f9, function16, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f17 = f8;
                            final Function2 function17 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f17, f9, function17, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a2, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors5;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier5;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z112 = z110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z112 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f18 = f8;
                        final Function2 function18 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f18, f9, function18, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f19 = f8;
                        final Function2 function19 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f19, f9, function19, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a2, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors5;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors6 = sliderColorsM12738i;
                    Modifier modifierM5463i3 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a3 = RotateKt.m17165a(modifierM5463i3, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N3 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier6 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z113 = z7 | zMo14911N3;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z114 = z113 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z115 = z114 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z115 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f110 = f8;
                            final Function2 function110 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f110, f9, function110, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f111 = f8;
                            final Function2 function111 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111, f9, function111, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a3, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors6;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier6;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z116 = z114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z116 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f112 = f8;
                        final Function2 function112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f112, f9, function112, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f113 = f8;
                        final Function2 function113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f113, f9, function113, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a3, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors6;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12753b(Composer composer2, int i19) {
                            this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12753b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    sliderColors2 = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColors2)) {
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    function4 = function2;
                    if (composerMo14944y.mo14911N(function4)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                f5 = f4;
            } else {
                f5 = f4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((100663296 & i3) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                }
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors7 = sliderColorsM12738i;
                    Modifier modifierM5463i4 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a4 = RotateKt.m17165a(modifierM5463i4, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N4 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier7 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z117 = z7 | zMo14911N4;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z118 = z117 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z119 = z118 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z119 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f114 = f8;
                            final Function2 function114 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f114, f9, function114, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f115 = f8;
                            final Function2 function115 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f115, f9, function115, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a4, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors7;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier7;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1110 = z118 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1110 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f116 = f8;
                        final Function2 function116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f116, f9, function116, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f117 = f8;
                        final Function2 function117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f117, f9, function117, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a4, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors7;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors8 = sliderColorsM12738i;
                    Modifier modifierM5463i5 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a5 = RotateKt.m17165a(modifierM5463i5, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N5 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier8 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1111 = z7 | zMo14911N5;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z1112 = z1111 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z1113 = z1112 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z1113 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f118 = f8;
                            final Function2 function118 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f118, f9, function118, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f119 = f8;
                            final Function2 function119 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f119, f9, function119, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a5, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors8;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier8;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1114 = z1112 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1114 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1110 = f8;
                        final Function2 function1110 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1110, f9, function1110, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1111 = f8;
                        final Function2 function1111 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111, f9, function1111, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a5, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors8;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12753b(Composer composer2, int i19) {
                            this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12753b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i14 = 100663296;
            i5 |= i14;
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors9 = sliderColorsM12738i;
                Modifier modifierM5463i6 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a6 = RotateKt.m17165a(modifierM5463i6, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N6 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier9 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1115 = z7 | zMo14911N6;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1116 = z1115 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1117 = z1116 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1117 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1112 = f8;
                        final Function2 function1112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1112, f9, function1112, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1113 = f8;
                        final Function2 function1113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1113, f9, function1113, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a6, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors9;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier9;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1118 = z1116 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1118 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1114 = f8;
                    final Function2 function1114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1114, f9, function1114, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1115 = f8;
                    final Function2 function1115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1115, f9, function1115, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a6, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors9;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier9;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors10 = sliderColorsM12738i;
                Modifier modifierM5463i7 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a7 = RotateKt.m17165a(modifierM5463i7, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N7 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier10 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1119 = z7 | zMo14911N7;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z11110 = z1119 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z11111 = z11110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11111 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1116 = f8;
                        final Function2 function1116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1116, f9, function1116, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1117 = f8;
                        final Function2 function1117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1117, f9, function1117, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a7, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors10;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier10;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z11112 = z11110 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11112 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1118 = f8;
                    final Function2 function1118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1118, f9, function1118, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1119 = f8;
                    final Function2 function1119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1119, f9, function1119, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a7, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors10;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier10;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12753b(Composer composer2, int i19) {
                        this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12753b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    sliderColors2 = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColors2)) {
                    }
                    i5 |= i18;
                } else {
                    sliderColors2 = sliderColors;
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    function4 = function2;
                    if (composerMo14944y.mo14911N(function4)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    function4 = function2;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                f5 = f4;
            } else {
                f5 = f4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((100663296 & i3) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                }
                if ((38347923 & i5) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors11 = sliderColorsM12738i;
                    Modifier modifierM5463i8 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a8 = RotateKt.m17165a(modifierM5463i8, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N8 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier11 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11113 = z7 | zMo14911N8;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z11114 = z11113 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z11115 = z11114 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11115 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f11110 = f8;
                            final Function2 function11110 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11110, f9, function11110, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f11111 = f8;
                            final Function2 function11111 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11111, f9, function11111, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a8, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors11;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier11;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z11116 = z11114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11116 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11112 = f8;
                        final Function2 function11112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11112, f9, function11112, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11113 = f8;
                        final Function2 function11113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11113, f9, function11113, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a8, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors11;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                            i5 &= -7169;
                        } else {
                            sliderColorsM12738i = sliderColors2;
                        }
                        if ((i4 & 16) != 0) {
                            if (((i5 & 7168) ^ 3072) <= 2048) {
                            }
                            if ((i5 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z14 | z4;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z5) {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12750b(DrawScope drawScope, long j3) {
                                        SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                        sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function6 = (Function2) objMo14909L;
                            i5 &= -57345;
                        } else {
                            function6 = function4;
                        }
                        if (i8 != 0) {
                            function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                                /* JADX INFO: renamed from: b */
                                public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                    return Unit.f175455a;
                                }
                            };
                        } else {
                            function7 = function5;
                        }
                        if (i10 != 0) {
                            f6 = SliderKt.f20304e;
                        } else {
                            f6 = f3;
                        }
                        if (i12 != 0) {
                            f7 = SliderKt.f20305f;
                        } else {
                            f7 = f5;
                        }
                        i15 = i5;
                        f8 = f6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                    }
                    jM12725c = sliderColorsM12738i.m12725c(z3, false);
                    jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                    function8 = function6;
                    f9 = f7;
                    jM12724b = sliderColorsM12738i.m12724b(z3, false);
                    jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                    SliderColors sliderColors12 = sliderColorsM12738i;
                    Modifier modifierM5463i9 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    Modifier modifierM17165a9 = RotateKt.m17165a(modifierM5463i9, f10);
                    z6 = z3;
                    function9 = function7;
                    boolean zMo14911N9 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                    Modifier modifier12 = modifier2;
                    if ((i15 & 3670016) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11117 = z7 | zMo14911N9;
                    if ((29360128 & i15) == 8388608) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z11118 = z11117 | z8;
                    if (((57344 & i15) ^ 24576) > 16384) {
                        function10 = function8;
                        if (composerMo14944y.mo14935p(function10)) {
                            z9 = z6;
                        }
                        z10 = true;
                        boolean z11119 = z11118 | z10;
                        if ((458752 & i15) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11119 | z11;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z12) {
                            final float f11114 = f8;
                            final Function2 function11114 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11114, f9, function11114, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final float f11115 = f8;
                            final Function2 function11115 = function10;
                            objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12752b(DrawScope drawScope) {
                                    SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11115, f9, function11115, function9, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12752b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        CanvasKt.m3938b(modifierM17165a9, (Function1) objMo14909L2, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z13 = z9;
                        f11 = f9;
                        sliderColors3 = sliderColors12;
                        function11 = function9;
                        function12 = function10;
                        f12 = f8;
                        modifier3 = modifier12;
                    } else {
                        function10 = function8;
                    }
                    z9 = z6;
                    if ((i15 & 24576) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z111110 = z11118 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111110 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11116 = f8;
                        final Function2 function11116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11116, f9, function11116, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11117 = f8;
                        final Function2 function11117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11117, f9, function11117, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a9, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors12;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier12;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12753b(Composer composer2, int i19) {
                            this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12753b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i14 = 100663296;
            i5 |= i14;
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors13 = sliderColorsM12738i;
                Modifier modifierM5463i10 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a10 = RotateKt.m17165a(modifierM5463i10, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N10 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier13 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111111 = z7 | zMo14911N10;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z111112 = z111111 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z111113 = z111112 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111113 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f11118 = f8;
                        final Function2 function11118 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11118, f9, function11118, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11119 = f8;
                        final Function2 function11119 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11119, f9, function11119, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a10, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors13;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier13;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111114 = z111112 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z111114 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111110 = f8;
                    final Function2 function111110 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111110, f9, function111110, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111111 = f8;
                    final Function2 function111111 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111111, f9, function111111, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a10, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors13;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier13;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors14 = sliderColorsM12738i;
                Modifier modifierM5463i11 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a11 = RotateKt.m17165a(modifierM5463i11, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N11 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier14 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111115 = z7 | zMo14911N11;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z111116 = z111115 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z111117 = z111116 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111117 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f111112 = f8;
                        final Function2 function111112 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111112, f9, function111112, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f111113 = f8;
                        final Function2 function111113 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111113, f9, function111113, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a11, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors14;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier14;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111118 = z111116 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z111118 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111114 = f8;
                    final Function2 function111114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111114, f9, function111114, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111115 = f8;
                    final Function2 function111115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111115, f9, function111115, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a11, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors14;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier14;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12753b(Composer composer2, int i19) {
                        this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12753b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                sliderColors2 = sliderColors;
                if (composerMo14944y.mo14935p(sliderColors2)) {
                }
                i5 |= i18;
            } else {
                sliderColors2 = sliderColors;
            }
            i5 |= i18;
        } else {
            sliderColors2 = sliderColors;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                function4 = function2;
                if (composerMo14944y.mo14911N(function4)) {
                    i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i16;
            } else {
                function4 = function2;
            }
            i16 = Segment.SIZE;
            i5 |= i16;
        } else {
            function4 = function2;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            i5 |= 196608;
            function5 = function3;
        } else {
            function5 = function3;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i11 = 524288;
            }
            i5 |= i11;
        }
        i12 = i4 & 128;
        if (i12 != 0) {
            i5 |= 12582912;
            f5 = f4;
        } else {
            f5 = f4;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f5)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
        }
        if ((i4 & 256) != 0) {
            if ((100663296 & i3) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors15 = sliderColorsM12738i;
                Modifier modifierM5463i12 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a12 = RotateKt.m17165a(modifierM5463i12, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N12 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier15 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111119 = z7 | zMo14911N12;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1111110 = z111119 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1111111 = z1111110 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1111111 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f111116 = f8;
                        final Function2 function111116 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111116, f9, function111116, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f111117 = f8;
                        final Function2 function111117 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111117, f9, function111117, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a12, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors15;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier15;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1111112 = z1111110 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111112 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f111118 = f8;
                    final Function2 function111118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111118, f9, function111118, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111119 = f8;
                    final Function2 function111119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f111119, f9, function111119, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a12, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors15;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier15;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -7169;
                    } else {
                        sliderColorsM12738i = sliderColors2;
                    }
                    if ((i4 & 16) != 0) {
                        if (((i5 & 7168) ^ 3072) <= 2048) {
                        }
                        if ((i5 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z14 | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z5) {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12750b(DrawScope drawScope, long j3) {
                                    SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                    sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function6 = (Function2) objMo14909L;
                        i5 &= -57345;
                    } else {
                        function6 = function4;
                    }
                    if (i8 != 0) {
                        function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                            /* JADX INFO: renamed from: b */
                            public final void m12751b(DrawScope drawScope, long j3, long j4) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                                return Unit.f175455a;
                            }
                        };
                    } else {
                        function7 = function5;
                    }
                    if (i10 != 0) {
                        f6 = SliderKt.f20304e;
                    } else {
                        f6 = f3;
                    }
                    if (i12 != 0) {
                        f7 = SliderKt.f20305f;
                    } else {
                        f7 = f5;
                    }
                    i15 = i5;
                    f8 = f6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                jM12725c = sliderColorsM12738i.m12725c(z3, false);
                jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
                function8 = function6;
                f9 = f7;
                jM12724b = sliderColorsM12738i.m12724b(z3, false);
                jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
                SliderColors sliderColors16 = sliderColorsM12738i;
                Modifier modifierM5463i13 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                Modifier modifierM17165a13 = RotateKt.m17165a(modifierM5463i13, f10);
                z6 = z3;
                function9 = function7;
                boolean zMo14911N13 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
                Modifier modifier16 = modifier2;
                if ((i15 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1111113 = z7 | zMo14911N13;
                if ((29360128 & i15) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1111114 = z1111113 | z8;
                if (((57344 & i15) ^ 24576) > 16384) {
                    function10 = function8;
                    if (composerMo14944y.mo14935p(function10)) {
                        z9 = z6;
                    }
                    z10 = true;
                    boolean z1111115 = z1111114 | z10;
                    if ((458752 & i15) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z1111115 | z11;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z12) {
                        final float f1111110 = f8;
                        final Function2 function1111110 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111110, f9, function1111110, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f1111111 = f8;
                        final Function2 function1111111 = function10;
                        objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12752b(DrawScope drawScope) {
                                SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111111, f9, function1111111, function9, false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12752b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    CanvasKt.m3938b(modifierM17165a13, (Function1) objMo14909L2, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z13 = z9;
                    f11 = f9;
                    sliderColors3 = sliderColors16;
                    function11 = function9;
                    function12 = function10;
                    f12 = f8;
                    modifier3 = modifier16;
                } else {
                    function10 = function8;
                }
                z9 = z6;
                if ((i15 & 24576) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1111116 = z1111114 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111116 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111112 = f8;
                    final Function2 function1111112 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111112, f9, function1111112, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111113 = f8;
                    final Function2 function1111113 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111113, f9, function1111113, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a13, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors16;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier16;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12753b(Composer composer2, int i19) {
                        this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12753b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i14 = 100663296;
        i5 |= i14;
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                        /* JADX INFO: renamed from: b */
                        public final void m12751b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                        /* JADX INFO: renamed from: b */
                        public final void m12751b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
            }
            jM12725c = sliderColorsM12738i.m12725c(z3, false);
            jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
            function8 = function6;
            f9 = f7;
            jM12724b = sliderColorsM12738i.m12724b(z3, false);
            jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
            SliderColors sliderColors17 = sliderColorsM12738i;
            Modifier modifierM5463i14 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            Modifier modifierM17165a14 = RotateKt.m17165a(modifierM5463i14, f10);
            z6 = z3;
            function9 = function7;
            boolean zMo14911N14 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            Modifier modifier17 = modifier2;
            if ((i15 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z1111117 = z7 | zMo14911N14;
            if ((29360128 & i15) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z1111118 = z1111117 | z8;
            if (((57344 & i15) ^ 24576) > 16384) {
                function10 = function8;
                if (composerMo14944y.mo14935p(function10)) {
                    z9 = z6;
                }
                z10 = true;
                boolean z1111119 = z1111118 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z1111119 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111114 = f8;
                    final Function2 function1111114 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111114, f9, function1111114, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111115 = f8;
                    final Function2 function1111115 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111115, f9, function1111115, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a14, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors17;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier17;
            } else {
                function10 = function8;
            }
            z9 = z6;
            if ((i15 & 24576) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11111110 = z1111118 | z10;
            if ((458752 & i15) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11111110 | z11;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z12) {
                final float f1111116 = f8;
                final Function2 function1111116 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12752b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111116, f9, function1111116, function9, false);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12752b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f1111117 = f8;
                final Function2 function1111117 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12752b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111117, f9, function1111117, function9, false);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12752b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            CanvasKt.m3938b(modifierM17165a14, (Function1) objMo14909L2, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z13 = z9;
            f11 = f9;
            sliderColors3 = sliderColors17;
            function11 = function9;
            function12 = function10;
            f12 = f8;
            modifier3 = modifier17;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                        /* JADX INFO: renamed from: b */
                        public final void m12751b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    sliderColorsM12738i = m12738i(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -7169;
                } else {
                    sliderColorsM12738i = sliderColors2;
                }
                if ((i4 & 16) != 0) {
                    if (((i5 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z14 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5) {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12750b(DrawScope drawScope, long j3) {
                                SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                                sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12741o(), sliderColorsM12738i.m12725c(z3, true));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12750b((DrawScope) obj, ((Offset) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function6 = (Function2) objMo14909L;
                    i5 &= -57345;
                } else {
                    function6 = function4;
                }
                if (i8 != 0) {
                    function7 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5
                        /* JADX INFO: renamed from: b */
                        public final void m12751b(DrawScope drawScope, long j3, long j4) {
                            SliderDefaults sliderDefaults = SliderDefaults.f20212a;
                            sliderDefaults.m12729j(drawScope, j3, sliderDefaults.m12740n(), j4);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12751b((DrawScope) obj, ((Offset) obj2).getPackedValue(), ((Color) obj3).getValue());
                            return Unit.f175455a;
                        }
                    };
                } else {
                    function7 = function5;
                }
                if (i10 != 0) {
                    f6 = SliderKt.f20304e;
                } else {
                    f6 = f3;
                }
                if (i12 != 0) {
                    f7 = SliderKt.f20305f;
                } else {
                    f7 = f5;
                }
                i15 = i5;
                f8 = f6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(49984771, i15, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
            }
            jM12725c = sliderColorsM12738i.m12725c(z3, false);
            jM12725c2 = sliderColorsM12738i.m12725c(z3, true);
            function8 = function6;
            f9 = f7;
            jM12724b = sliderColorsM12738i.m12724b(z3, false);
            jM12724b2 = sliderColorsM12738i.m12724b(z3, true);
            SliderColors sliderColors18 = sliderColorsM12738i;
            Modifier modifierM5463i15 = androidx.compose.foundation.layout.SizeKt.m5463i(androidx.compose.foundation.layout.SizeKt.m5462h(modifier2, 0.0f, 1, null), SliderKt.m12785w());
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            Modifier modifierM17165a15 = RotateKt.m17165a(modifierM5463i15, f10);
            z6 = z3;
            function9 = function7;
            boolean zMo14911N15 = composerMo14944y.mo14911N(sliderState) | composerMo14944y.mo14941v(jM12725c) | composerMo14944y.mo14941v(jM12725c2) | composerMo14944y.mo14941v(jM12724b) | composerMo14944y.mo14941v(jM12724b2);
            Modifier modifier18 = modifier2;
            if ((i15 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z11111111 = z7 | zMo14911N15;
            if ((29360128 & i15) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z11111112 = z11111111 | z8;
            if (((57344 & i15) ^ 24576) > 16384) {
                function10 = function8;
                if (composerMo14944y.mo14935p(function10)) {
                    z9 = z6;
                }
                z10 = true;
                boolean z11111113 = z11111112 | z10;
                if ((458752 & i15) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11111113 | z11;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z12) {
                    final float f1111118 = f8;
                    final Function2 function1111118 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111118, f9, function1111118, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f1111119 = f8;
                    final Function2 function1111119 = function10;
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12752b(DrawScope drawScope) {
                            SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f1111119, f9, function1111119, function9, false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12752b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM17165a15, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z13 = z9;
                f11 = f9;
                sliderColors3 = sliderColors18;
                function11 = function9;
                function12 = function10;
                f12 = f8;
                modifier3 = modifier18;
            } else {
                function10 = function8;
            }
            z9 = z6;
            if ((i15 & 24576) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11111114 = z11111112 | z10;
            if ((458752 & i15) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11111114 | z11;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z12) {
                final float f11111110 = f8;
                final Function2 function11111110 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12752b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11111110, f9, function11111110, function9, false);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12752b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f11111111 = f8;
                final Function2 function11111111 = function10;
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12752b(DrawScope drawScope) {
                        SliderDefaults.f20212a.m12730k(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.m12867f(), jM12725c, jM12725c2, jM12724b, jM12724b2, drawScope.mo4395z0(sliderState.m12874p()), drawScope.mo4394w(0), drawScope.mo4395z0(sliderState.m12872m()), f11111111, f9, function11111111, function9, false);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12752b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            CanvasKt.m3938b(modifierM17165a15, (Function1) objMo14909L2, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z13 = z9;
            f11 = f9;
            sliderColors3 = sliderColors18;
            function11 = function9;
            function12 = function10;
            f12 = f8;
            modifier3 = modifier18;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12753b(Composer composer2, int i19) {
                    this.f20280g.m12737f(sliderState, modifier3, z13, sliderColors3, function12, function11, f12, f11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12753b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final SliderColors m12738i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1376295968, i3, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:845)");
        }
        SliderColors sliderColorsM12739m = m12739m(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return sliderColorsM12739m;
    }

    /* JADX INFO: renamed from: m */
    public final SliderColors m12739m(ColorScheme colorScheme) {
        SliderColors defaultSliderColorsCached = colorScheme.getDefaultSliderColorsCached();
        if (defaultSliderColorsCached != null) {
            return defaultSliderColorsCached;
        }
        SliderTokens sliderTokens = SliderTokens.f24157a;
        SliderColors sliderColors = new SliderColors(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14608i()), ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14601b()), ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14612m()), ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14612m()), ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14601b()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14604e()), sliderTokens.m14605f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14602c()), sliderTokens.m14603d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14606g()), sliderTokens.m14607h(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14606g()), sliderTokens.m14607h(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, sliderTokens.m14602c()), sliderTokens.m14603d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11200g1(sliderColors);
        return sliderColors;
    }

    /* JADX INFO: renamed from: n */
    public final float m12740n() {
        return TickSize;
    }

    /* JADX INFO: renamed from: o */
    public final float m12741o() {
        return TrackStopIndicatorSize;
    }
}
