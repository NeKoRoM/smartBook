package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.ProgressIndicatorTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aH\u0010\u000b\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001am\u0010\u0013\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a:\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aD\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aB\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a8\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a0\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a>\u0010\"\u001a\u00020\n*\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001aR\u0010$\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\\\u0010&\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001aD\u0010(\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001aL\u0010*\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a8\u0010,\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a0\u0010.\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a6\u00104\u001a\u00020\n*\u00020\u00102\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a&\u00106\u001a\u00020\n*\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a6\u00108\u001a\u00020\n*\u00020\u00102\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00105\u001a>\u00109\u001a\u00020\n*\u00020\u00102\u0006\u00100\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\"\u0014\u0010<\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010;\"\u0014\u0010>\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010=\"\u001a\u0010A\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010;\u001a\u0004\b?\u0010@\"\u001a\u0010C\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010;\u001a\u0004\bB\u0010@\"\u001a\u0010E\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010;\u001a\u0004\bD\u0010@\"\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010G\"\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010G\"\u0014\u0010J\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010G\"\u0014\u0010K\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010G\"\u0014\u0010L\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010G\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M"}, m150671d2 = {"Lkotlin/Function0;", "", NotificationCompat.CATEGORY_PROGRESS, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "color", "trackColor", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeCap", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "gapSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "g", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "m", "(Landroidx/compose/ui/Modifier;JJIFLandroidx/compose/runtime/Composer;II)V", "j", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "l", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "startFraction", "endFraction", "strokeWidth", "C", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFJIFLandroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "a", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "e", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "startAngle", "sweep", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "stroke", "y", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "z", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "A", "B", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "F", "SemanticsBoundsPadding", "Landroidx/compose/ui/Modifier;", "IncreaseSemanticsBounds", "getLinearIndicatorWidth", "()F", "LinearIndicatorWidth", "getLinearIndicatorHeight", "LinearIndicatorHeight", "getCircularIndicatorDiameter", "CircularIndicatorDiameter", "Landroidx/compose/animation/core/CubicBezierEasing;", "Landroidx/compose/animation/core/CubicBezierEasing;", "FirstLineHeadEasing", "FirstLineTailEasing", "SecondLineHeadEasing", "SecondLineTailEasing", "CircularEasing", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ProgressIndicatorKt {

    /* JADX INFO: renamed from: a */
    private static final float f19450a;

    /* JADX INFO: renamed from: b */
    private static final Modifier f19451b;

    /* JADX INFO: renamed from: c */
    private static final float f19452c;

    /* JADX INFO: renamed from: d */
    private static final float f19453d;

    /* JADX INFO: renamed from: e */
    private static final float f19454e;

    /* JADX INFO: renamed from: f */
    private static final CubicBezierEasing f19455f;

    /* JADX INFO: renamed from: g */
    private static final CubicBezierEasing f19456g;

    /* JADX INFO: renamed from: h */
    private static final CubicBezierEasing f19457h;

    /* JADX INFO: renamed from: i */
    private static final CubicBezierEasing f19458i;

    /* JADX INFO: renamed from: j */
    private static final CubicBezierEasing f19459j;

    static {
        float fM23553h = C1840Dp.m23553h(10);
        f19450a = fM23553h;
        f19451b = PaddingKt.m5393k(SemanticsModifierKt.m21747c(LayoutModifierKt.m19681a(Modifier.INSTANCE, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1
            /* JADX INFO: renamed from: b */
            public final MeasureResult m12446b(MeasureScope measureScope, Measurable measurable, long j3) {
                final int iMo4391b1 = measureScope.mo4391b1(ProgressIndicatorKt.f19450a);
                int i3 = iMo4391b1 * 2;
                final Placeable placeableMo19637f0 = measurable.mo19637f0(ConstraintsKt.m23544o(j3, 0, i3));
                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight() - i3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12447b(Placeable.PlacementScope placementScope) {
                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, -iMo4391b1, 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12447b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m12446b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        }), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$2
            /* JADX INFO: renamed from: b */
            public final void m12448b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12448b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }), 0.0f, fM23553h, 1, null);
        f19452c = C1840Dp.m23553h(PsExtractor.VIDEO_STREAM_MASK);
        ProgressIndicatorTokens progressIndicatorTokens = ProgressIndicatorTokens.f24008a;
        f19453d = progressIndicatorTokens.m14559f();
        f19454e = C1840Dp.m23553h(progressIndicatorTokens.m14556c() - C1840Dp.m23553h(progressIndicatorTokens.m14559f() * 2));
        f19455f = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
        f19456g = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        f19457h = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
        f19458i = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
        f19459j = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m12404A(DrawScope drawScope, float f3, float f4, long j3, Stroke stroke) {
        m12431y(drawScope, f3, f4, j3, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final void m12405B(DrawScope drawScope, float f3, float f4, float f5, long j3, Stroke stroke) {
        m12431y(drawScope, f3 + (StrokeCap.m18172g(stroke.getCap(), StrokeCap.INSTANCE.m18176a()) ? 0.0f : ((f4 / C1840Dp.m23553h(f19454e / 2)) * 57.29578f) / 2.0f), Math.max(f5, 0.1f), j3, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final void m12406C(DrawScope drawScope, float f3, float f4, long j3, float f5, int i3) {
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        float fM17535g = Size.m17535g(drawScope.mo18415b());
        float f6 = 2;
        float f7 = fM17535g / f6;
        boolean z2 = drawScope.getLayoutDirection() == LayoutDirection.Ltr;
        float f8 = (z2 ? f3 : 1.0f - f4) * fM17537i;
        float f9 = (z2 ? f4 : 1.0f - f3) * fM17537i;
        if (StrokeCap.m18172g(i3, StrokeCap.INSTANCE.m18176a()) || fM17535g > fM17537i) {
            DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(f8, f7), OffsetKt.m17475a(f9, f7), f5, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f10 = f5 / f6;
        ClosedFloatingPointRange closedFloatingPointRangeB = RangesKt.m151901b(f10, fM17537i - f10);
        float fFloatValue = ((Number) RangesKt.m151916q(Float.valueOf(f8), closedFloatingPointRangeB)).floatValue();
        float fFloatValue2 = ((Number) RangesKt.m151916q(Float.valueOf(f9), closedFloatingPointRangeB)).floatValue();
        if (Math.abs(f4 - f3) > 0.0f) {
            DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(fFloatValue, f7), OffsetKt.m17475a(fFloatValue2, f7), f5, i3, null, 0.0f, null, 0, 480, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:104:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x016b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0178  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:63:0x009d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4 A[PHI: r3 r6 r7 r11 r12
      0x00e4: PHI (r3v24 int) = (r3v18 int), (r3v26 int), (r3v27 int) binds: [B:96:0x0111, B:83:0x00e1, B:84:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r6v6 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:96:0x0111, B:83:0x00e1, B:84:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r7v10 long) = (r7v7 long), (r7v6 long), (r7v6 long) binds: [B:96:0x0111, B:83:0x00e1, B:84:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r11v16 float) = (r11v3 float), (r11v2 float), (r11v2 float) binds: [B:96:0x0111, B:83:0x00e1, B:84:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r12v17 long) = (r12v7 long), (r12v6 long), (r12v6 long) binds: [B:96:0x0111, B:83:0x00e1, B:84:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX INFO: renamed from: a */
    public static final void m12407a(final float f3, Modifier modifier, long j3, float f4, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM12391b;
        int i7;
        float fM12397h;
        int i8;
        long jM12398i;
        int i9;
        int i10;
        int i11;
        int iM12392c;
        int i12;
        float f5;
        long j5;
        boolean z2;
        Object objMo14909L;
        final long j6;
        final int i13;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i14;
        Composer composerMo14944y = composer.mo14944y(-1472321743);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i15 = i5 & 2;
        if (i15 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if ((i5 & 4) == 0) {
                    jM12391b = j3;
                    int i16 = composerMo14944y.mo14941v(jM12391b) ? 256 : 128;
                    i6 |= i16;
                } else {
                    jM12391b = j3;
                }
                i6 |= i16;
            } else {
                jM12391b = j3;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    fM12397h = f4;
                    if (composerMo14944y.mo14939t(fM12397h)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i4 & 24576) == 0) {
                    if ((i5 & 16) == 0) {
                        jM12398i = j4;
                        if (composerMo14944y.mo14941v(jM12398i)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i6 |= i14;
                    } else {
                        jM12398i = j4;
                    }
                    i14 = Segment.SIZE;
                    i6 |= i14;
                } else {
                    jM12398i = j4;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    if ((196608 & i4) == 0) {
                        i10 = i3;
                        if (composerMo14944y.mo14940u(i10)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                    if ((i6 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                                i6 &= -897;
                            }
                            if (i7 != 0) {
                                fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                            }
                            if ((i5 & 16) != 0) {
                                jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                                i6 &= -57345;
                            }
                            if (i9 != 0) {
                                iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                                i12 = i6;
                                f5 = fM12397h;
                                j5 = jM12398i;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                            }
                            if ((i12 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(f3);
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            jM12398i = j5;
                            j6 = jM12391b;
                            i13 = iM12392c;
                            f6 = f5;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                            }
                            if ((i5 & 16) != 0) {
                                i6 &= -57345;
                            }
                        }
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                        }
                        if ((i12 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(f3);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(f3);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM12398i = j5;
                        j6 = jM12391b;
                        i13 = iM12392c;
                        f6 = f5;
                    } else {
                        composerMo14944y.mo14930k();
                        j6 = jM12391b;
                        f6 = fM12397h;
                        i13 = i10;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier3 = modifier2;
                        final long j7 = jM12398i;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12441b(Composer composer2, int i17) {
                                ProgressIndicatorKt.m12407a(f3, modifier3, j6, f6, j7, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12441b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 196608;
                i10 = i3;
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final long j8 = jM12398i;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12441b(Composer composer2, int i17) {
                            ProgressIndicatorKt.m12407a(f3, modifier4, j6, f6, j8, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12441b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            fM12397h = f4;
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    jM12398i = j4;
                    if (composerMo14944y.mo14941v(jM12398i)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i14;
                } else {
                    jM12398i = j4;
                }
                i14 = Segment.SIZE;
                i6 |= i14;
            } else {
                jM12398i = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final long j9 = jM12398i;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12441b(Composer composer2, int i17) {
                            ProgressIndicatorKt.m12407a(f3, modifier5, j6, f6, j9, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12441b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final long j10 = jM12398i;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12441b(Composer composer2, int i17) {
                        ProgressIndicatorKt.m12407a(f3, modifier6, j6, f6, j10, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12441b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            if ((i5 & 4) == 0) {
                jM12391b = j3;
                if (composerMo14944y.mo14941v(jM12391b)) {
                }
                i6 |= i16;
            } else {
                jM12391b = j3;
            }
            i6 |= i16;
        } else {
            jM12391b = j3;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                fM12397h = f4;
                if (composerMo14944y.mo14939t(fM12397h)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    jM12398i = j4;
                    if (composerMo14944y.mo14941v(jM12398i)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i14;
                } else {
                    jM12398i = j4;
                }
                i14 = Segment.SIZE;
                i6 |= i14;
            } else {
                jM12398i = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                        } else {
                            i12 = i6;
                            f5 = fM12397h;
                            j5 = jM12398i;
                            iM12392c = i10;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                    }
                    if ((i12 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12398i = j5;
                    j6 = jM12391b;
                    i13 = iM12392c;
                    f6 = f5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier2;
                    final long j11 = jM12398i;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12441b(Composer composer2, int i17) {
                            ProgressIndicatorKt.m12407a(f3, modifier7, j6, f6, j11, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12441b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                final long j12 = jM12398i;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12441b(Composer composer2, int i17) {
                        ProgressIndicatorKt.m12407a(f3, modifier8, j6, f6, j12, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12441b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        fM12397h = f4;
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                jM12398i = j4;
                if (composerMo14944y.mo14941v(jM12398i)) {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i14;
            } else {
                jM12398i = j4;
            }
            i14 = Segment.SIZE;
            i6 |= i14;
        } else {
            jM12398i = j4;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                i10 = i3;
                if (composerMo14944y.mo14940u(i10)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                    } else {
                        i12 = i6;
                        f5 = fM12397h;
                        j5 = jM12398i;
                        iM12392c = i10;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
                }
                if ((i12 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12398i = j5;
                j6 = jM12391b;
                i13 = iM12392c;
                f6 = f5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                final long j13 = jM12398i;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12441b(Composer composer2, int i17) {
                        ProgressIndicatorKt.m12407a(f3, modifier9, j6, f6, j13, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12441b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        i10 = i3;
        if ((i6 & 74899) == 74898) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                } else {
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                    iM12392c = i10;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                } else {
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                    iM12392c = i10;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
            }
            if ((i12 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12398i = j5;
            j6 = jM12391b;
            i13 = iM12392c;
            f6 = f5;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                } else {
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                    iM12392c = i10;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12398i = ProgressIndicatorDefaults.f19441a.m12398i(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                } else {
                    i12 = i6;
                    f5 = fM12397h;
                    j5 = jM12398i;
                    iM12392c = i10;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1472321743, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)");
            }
            if ((i12 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            m12409c((Function0) objMo14909L, modifier2, jM12391b, f5, j5, iM12392c, 0.0f, composerMo14944y, i12 & 524272, 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12398i = j5;
            j6 = jM12391b;
            i13 = iM12392c;
            f6 = f5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier10 = modifier2;
            final long j14 = jM12398i;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12441b(Composer composer2, int i17) {
                    ProgressIndicatorKt.m12407a(f3, modifier10, j6, f6, j14, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12441b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x0164  */
    /* JADX WARN: Code duplicated, block: B:108:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7 A[PHI: r3 r5 r6 r10 r11
      0x00e7: PHI (r3v22 int) = (r3v16 int), (r3v23 int), (r3v24 int) binds: [B:97:0x0114, B:83:0x00e4, B:84:0x00e6] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r5v6 androidx.compose.ui.Modifier) = (r5v3 androidx.compose.ui.Modifier), (r5v2 androidx.compose.ui.Modifier), (r5v2 androidx.compose.ui.Modifier) binds: [B:97:0x0114, B:83:0x00e4, B:84:0x00e6] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r6v11 long) = (r6v7 long), (r6v6 long), (r6v6 long) binds: [B:97:0x0114, B:83:0x00e4, B:84:0x00e6] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r10v10 float) = (r10v3 float), (r10v2 float), (r10v2 float) binds: [B:97:0x0114, B:83:0x00e4, B:84:0x00e6] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r11v20 long) = (r11v7 long), (r11v6 long), (r11v6 long) binds: [B:97:0x0114, B:83:0x00e4, B:84:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m12408b(final Function0 function0, Modifier modifier, long j3, float f3, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM12391b;
        int i7;
        float fM12397h;
        int i8;
        long jM12393d;
        int i9;
        int i10;
        int i11;
        final int iM12392c;
        float f4;
        int i12;
        final long j5;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        Composer composerMo14944y = composer.mo14944y(-761680467);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i14 = i5 & 2;
        if (i14 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if ((i5 & 4) == 0) {
                    jM12391b = j3;
                    int i15 = composerMo14944y.mo14941v(jM12391b) ? 256 : 128;
                    i6 |= i15;
                } else {
                    jM12391b = j3;
                }
                i6 |= i15;
            } else {
                jM12391b = j3;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    fM12397h = f3;
                    if (composerMo14944y.mo14939t(fM12397h)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i4 & 24576) == 0) {
                    if ((i5 & 16) == 0) {
                        jM12393d = j4;
                        if (composerMo14944y.mo14941v(jM12393d)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i6 |= i13;
                    } else {
                        jM12393d = j4;
                    }
                    i13 = Segment.SIZE;
                    i6 |= i13;
                } else {
                    jM12393d = j4;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    if ((196608 & i4) == 0) {
                        i10 = i3;
                        if (composerMo14944y.mo14940u(i10)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                    if ((74899 & i6) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                                i6 &= -897;
                            }
                            if (i7 != 0) {
                                fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                            }
                            if ((i5 & 16) != 0) {
                                jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                                i6 &= -57345;
                            }
                            if (i9 != 0) {
                                iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                                f4 = fM12397h;
                            }
                            i12 = i6;
                            long j7 = jM12393d;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                            }
                            m12409c(function0, modifier2, jM12391b, f4, j7, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            fM12397h = f4;
                            j5 = jM12391b;
                            j6 = j7;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                            }
                            if ((i5 & 16) != 0) {
                                i6 &= -57345;
                            }
                        }
                        f4 = fM12397h;
                        iM12392c = i10;
                        i12 = i6;
                        long j8 = jM12393d;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                        }
                        m12409c(function0, modifier2, jM12391b, f4, j8, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        fM12397h = f4;
                        j5 = jM12391b;
                        j6 = j8;
                    } else {
                        composerMo14944y.mo14930k();
                        j5 = jM12391b;
                        j6 = jM12393d;
                        iM12392c = i10;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier3 = modifier2;
                        final float f5 = fM12397h;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12433b(Composer composer2, int i16) {
                                ProgressIndicatorKt.m12408b(function0, modifier3, j5, f5, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12433b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 196608;
                i10 = i3;
                if ((74899 & i6) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j9 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j9, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j9;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j10 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j10, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final float f6 = fM12397h;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12433b(Composer composer2, int i16) {
                            ProgressIndicatorKt.m12408b(function0, modifier4, j5, f6, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12433b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            fM12397h = f3;
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    jM12393d = j4;
                    if (composerMo14944y.mo14941v(jM12393d)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i13;
                } else {
                    jM12393d = j4;
                }
                i13 = Segment.SIZE;
                i6 |= i13;
            } else {
                jM12393d = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((74899 & i6) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j11 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j11, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j12 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j12, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j12;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final float f7 = fM12397h;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12433b(Composer composer2, int i16) {
                            ProgressIndicatorKt.m12408b(function0, modifier5, j5, f7, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12433b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            if ((74899 & i6) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j13 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j13, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j13;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j14 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j14, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j14;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final float f8 = fM12397h;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12433b(Composer composer2, int i16) {
                        ProgressIndicatorKt.m12408b(function0, modifier6, j5, f8, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12433b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            if ((i5 & 4) == 0) {
                jM12391b = j3;
                if (composerMo14944y.mo14941v(jM12391b)) {
                }
                i6 |= i15;
            } else {
                jM12391b = j3;
            }
            i6 |= i15;
        } else {
            jM12391b = j3;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                fM12397h = f3;
                if (composerMo14944y.mo14939t(fM12397h)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    jM12393d = j4;
                    if (composerMo14944y.mo14941v(jM12393d)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i13;
                } else {
                    jM12393d = j4;
                }
                i13 = Segment.SIZE;
                i6 |= i13;
            } else {
                jM12393d = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((74899 & i6) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j15 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j15, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j15;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                            f4 = fM12397h;
                        } else {
                            f4 = fM12397h;
                            iM12392c = i10;
                        }
                    }
                    i12 = i6;
                    long j16 = jM12393d;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                    }
                    m12409c(function0, modifier2, jM12391b, f4, j16, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM12397h = f4;
                    j5 = jM12391b;
                    j6 = j16;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier2;
                    final float f9 = fM12397h;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12433b(Composer composer2, int i16) {
                            ProgressIndicatorKt.m12408b(function0, modifier7, j5, f9, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12433b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            if ((74899 & i6) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j17 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j17, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j17;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j18 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j18, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j18;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                final float f10 = fM12397h;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12433b(Composer composer2, int i16) {
                        ProgressIndicatorKt.m12408b(function0, modifier8, j5, f10, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12433b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        fM12397h = f3;
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                jM12393d = j4;
                if (composerMo14944y.mo14941v(jM12393d)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i13;
            } else {
                jM12393d = j4;
            }
            i13 = Segment.SIZE;
            i6 |= i13;
        } else {
            jM12393d = j4;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                i10 = i3;
                if (composerMo14944y.mo14940u(i10)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            if ((74899 & i6) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j19 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j19, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j19;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        f4 = fM12397h;
                    } else {
                        f4 = fM12397h;
                        iM12392c = i10;
                    }
                }
                i12 = i6;
                long j110 = jM12393d;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
                }
                m12409c(function0, modifier2, jM12391b, f4, j110, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM12397h = f4;
                j5 = jM12391b;
                j6 = j110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                final float f11 = fM12397h;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12433b(Composer composer2, int i16) {
                        ProgressIndicatorKt.m12408b(function0, modifier9, j5, f11, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12433b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        i10 = i3;
        if ((74899 & i6) == 74898) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    f4 = fM12397h;
                } else {
                    f4 = fM12397h;
                    iM12392c = i10;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    f4 = fM12397h;
                } else {
                    f4 = fM12397h;
                    iM12392c = i10;
                }
            }
            i12 = i6;
            long j111 = jM12393d;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
            }
            m12409c(function0, modifier2, jM12391b, f4, j111, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM12397h = f4;
            j5 = jM12391b;
            j6 = j111;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    f4 = fM12397h;
                } else {
                    f4 = fM12397h;
                    iM12392c = i10;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    f4 = fM12397h;
                } else {
                    f4 = fM12397h;
                    iM12392c = i10;
                }
            }
            i12 = i6;
            long j112 = jM12393d;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-761680467, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)");
            }
            m12409c(function0, modifier2, jM12391b, f4, j112, iM12392c, ProgressIndicatorDefaults.f19441a.m12396g(), composerMo14944y, (i12 & 14) | 1572864 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM12397h = f4;
            j5 = jM12391b;
            j6 = j112;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier10 = modifier2;
            final float f12 = fM12397h;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12433b(Composer composer2, int i16) {
                    ProgressIndicatorKt.m12408b(function0, modifier10, j5, f12, j6, iM12392c, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12433b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x0157  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:117:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:122:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:147:0x0213  */
    /* JADX WARN: Code duplicated, block: B:149:0x0219  */
    /* JADX WARN: Code duplicated, block: B:155:0x0227  */
    /* JADX WARN: Code duplicated, block: B:157:0x022f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0253  */
    /* JADX WARN: Code duplicated, block: B:164:0x0261  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m12409c(final Function0 function0, Modifier modifier, long j3, float f3, long j4, int i3, float f4, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM12391b;
        int i7;
        float fM12397h;
        int i8;
        long j5;
        int i9;
        int iM12392c;
        int i10;
        int i11;
        float fM12396g;
        int i12;
        long jM12393d;
        boolean z2;
        Object objMo14909L;
        final Function0 function1;
        final Stroke stroke;
        boolean zMo14935p;
        Object objMo14909L2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zMo14911N;
        Object objMo14909L3;
        final long j6;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        int i14;
        Composer composerMo14944y = composer.mo14944y(-1798883595);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i15 = i5 & 2;
        if (i15 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                jM12391b = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM12391b)) {
                    i14 = 128;
                } else {
                    i14 = 256;
                }
                i6 |= i14;
            } else {
                jM12391b = j3;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    fM12397h = f3;
                    if (composerMo14944y.mo14939t(fM12397h)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i4 & 24576) == 0) {
                    j5 = j4;
                    if ((i5 & 16) == 0 || !composerMo14944y.mo14941v(j5)) {
                        i13 = Segment.SIZE;
                    } else {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i13;
                } else {
                    j5 = j4;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                    iM12392c = i3;
                } else {
                    iM12392c = i3;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(iM12392c)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i6 |= i10;
                    }
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                    fM12396g = f4;
                } else {
                    fM12396g = f4;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(fM12396g)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i6 |= i12;
                    }
                }
                if ((i6 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 16) != 0) {
                            jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            jM12393d = j5;
                        }
                        if (i9 != 0) {
                            iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                        }
                        if (i11 != 0) {
                            fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        if ((i5 & 16) != 0) {
                            i6 &= -57345;
                        }
                        jM12393d = j5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                    }
                    if ((i6 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function1 = (Function0) objMo14909L;
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
                    zMo14935p = composerMo14944y.mo14935p(function1);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12435b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM5474t = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
                    boolean zMo14935p2 = composerMo14944y.mo14935p(function1);
                    Modifier modifier3 = modifier2;
                    if ((i6 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z6 = z3 | zMo14935p2;
                    if ((3670016 & i6) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = z6 | z4;
                    if ((i6 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z7 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        final int i16 = iM12392c;
                        final float f7 = fM12396g;
                        final float f8 = fM12397h;
                        final long j7 = jM12393d;
                        final long j8 = jM12391b;
                        objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12436b(DrawScope drawScope) {
                                float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                                float fM23553h = (((StrokeCap.m18172g(i16, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f7 : C1840Dp.m23553h(f7 + f8)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                                ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j7, stroke);
                                ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j8, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12436b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L3, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = jM12391b;
                    f5 = fM12397h;
                    f6 = fM12396g;
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14930k();
                    jM12393d = j5;
                    j6 = jM12391b;
                    f5 = fM12397h;
                    f6 = fM12396g;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final long j9 = jM12393d;
                    final int i17 = iM12392c;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12437b(Composer composer2, int i18) {
                            ProgressIndicatorKt.m12409c(function0, modifier4, j6, f5, j9, i17, f6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12437b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            fM12397h = f3;
            if ((i4 & 24576) == 0) {
                j5 = j4;
                if ((i5 & 16) == 0) {
                    i13 = Segment.SIZE;
                } else {
                    i13 = Segment.SIZE;
                }
                i6 |= i13;
            } else {
                j5 = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
                iM12392c = i3;
            } else {
                iM12392c = i3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(iM12392c)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                fM12396g = f4;
            } else {
                fM12396g = f4;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(fM12396g)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            if ((i6 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function1 = (Function0) objMo14909L;
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
                zMo14935p = composerMo14944y.mo14935p(function1);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM5474t2 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
                boolean zMo14935p3 = composerMo14944y.mo14935p(function1);
                Modifier modifier5 = modifier2;
                if ((i6 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = z3 | zMo14935p3;
                if ((3670016 & i6) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z9 = z8 | z4;
                if ((i6 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z9 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    final int i18 = iM12392c;
                    final float f9 = fM12396g;
                    final float f10 = fM12397h;
                    final long j10 = jM12393d;
                    final long j11 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i18, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f9 : C1840Dp.m23553h(f9 + f10)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j10, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j11, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final int i19 = iM12392c;
                    final float f11 = fM12396g;
                    final float f12 = fM12397h;
                    final long j12 = jM12393d;
                    final long j13 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i19, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f11 : C1840Dp.m23553h(f11 + f12)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j12, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j13, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierM5474t2, (Function1) objMo14909L3, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = jM12391b;
                f5 = fM12397h;
                f6 = fM12396g;
                modifier2 = modifier5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function1 = (Function0) objMo14909L;
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
                zMo14935p = composerMo14944y.mo14935p(function1);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM5474t3 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
                boolean zMo14935p4 = composerMo14944y.mo14935p(function1);
                Modifier modifier6 = modifier2;
                if ((i6 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z10 = z3 | zMo14935p4;
                if ((3670016 & i6) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z11 = z10 | z4;
                if ((i6 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z11 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    final int i110 = iM12392c;
                    final float f13 = fM12396g;
                    final float f14 = fM12397h;
                    final long j14 = jM12393d;
                    final long j15 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i110, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f13 : C1840Dp.m23553h(f13 + f14)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j14, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j15, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final int i111 = iM12392c;
                    final float f15 = fM12396g;
                    final float f16 = fM12397h;
                    final long j16 = jM12393d;
                    final long j17 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i111, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f15 : C1840Dp.m23553h(f15 + f16)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j16, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j17, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierM5474t3, (Function1) objMo14909L3, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = jM12391b;
                f5 = fM12397h;
                f6 = fM12396g;
                modifier2 = modifier6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                final long j18 = jM12393d;
                final int i112 = iM12392c;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12437b(Composer composer2, int i113) {
                        ProgressIndicatorKt.m12409c(function0, modifier7, j6, f5, j18, i112, f6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12437b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            jM12391b = j3;
            if ((i5 & 4) == 0) {
                i14 = 128;
            } else {
                i14 = 128;
            }
            i6 |= i14;
        } else {
            jM12391b = j3;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                fM12397h = f3;
                if (composerMo14944y.mo14939t(fM12397h)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i4 & 24576) == 0) {
                j5 = j4;
                if ((i5 & 16) == 0) {
                    i13 = Segment.SIZE;
                } else {
                    i13 = Segment.SIZE;
                }
                i6 |= i13;
            } else {
                j5 = j4;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
                iM12392c = i3;
            } else {
                iM12392c = i3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(iM12392c)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                fM12396g = f4;
            } else {
                fM12396g = f4;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(fM12396g)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            if ((i6 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function1 = (Function0) objMo14909L;
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
                zMo14935p = composerMo14944y.mo14935p(function1);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM5474t4 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
                boolean zMo14935p5 = composerMo14944y.mo14935p(function1);
                Modifier modifier8 = modifier2;
                if ((i6 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z12 = z3 | zMo14935p5;
                if ((3670016 & i6) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z13 = z12 | z4;
                if ((i6 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z13 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    final int i113 = iM12392c;
                    final float f17 = fM12396g;
                    final float f18 = fM12397h;
                    final long j19 = jM12393d;
                    final long j110 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i113, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f17 : C1840Dp.m23553h(f17 + f18)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j19, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j110, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final int i114 = iM12392c;
                    final float f19 = fM12396g;
                    final float f110 = fM12397h;
                    final long j111 = jM12393d;
                    final long j112 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i114, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f19 : C1840Dp.m23553h(f19 + f110)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j111, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierM5474t4, (Function1) objMo14909L3, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = jM12391b;
                f5 = fM12397h;
                f6 = fM12396g;
                modifier2 = modifier8;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 16) != 0) {
                        jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        jM12393d = j5;
                    }
                    if (i9 != 0) {
                        iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                    }
                    if (i11 != 0) {
                        fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function1 = (Function0) objMo14909L;
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
                zMo14935p = composerMo14944y.mo14935p(function1);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12435b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM5474t5 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
                boolean zMo14935p6 = composerMo14944y.mo14935p(function1);
                Modifier modifier9 = modifier2;
                if ((i6 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = z3 | zMo14935p6;
                if ((3670016 & i6) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z15 = z14 | z4;
                if ((i6 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z15 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    final int i115 = iM12392c;
                    final float f111 = fM12396g;
                    final float f112 = fM12397h;
                    final long j113 = jM12393d;
                    final long j114 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i115, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f111 : C1840Dp.m23553h(f111 + f112)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j113, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j114, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final int i116 = iM12392c;
                    final float f113 = fM12396g;
                    final float f114 = fM12397h;
                    final long j115 = jM12393d;
                    final long j116 = jM12391b;
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12436b(DrawScope drawScope) {
                            float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                            float fM23553h = (((StrokeCap.m18172g(i116, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f113 : C1840Dp.m23553h(f113 + f114)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                            ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j115, stroke);
                            ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j116, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12436b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierM5474t5, (Function1) objMo14909L3, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = jM12391b;
                f5 = fM12397h;
                f6 = fM12396g;
                modifier2 = modifier9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final long j117 = jM12393d;
                final int i117 = iM12392c;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12437b(Composer composer2, int i118) {
                        ProgressIndicatorKt.m12409c(function0, modifier10, j6, f5, j117, i117, f6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12437b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        fM12397h = f3;
        if ((i4 & 24576) == 0) {
            j5 = j4;
            if ((i5 & 16) == 0) {
                i13 = Segment.SIZE;
            } else {
                i13 = Segment.SIZE;
            }
            i6 |= i13;
        } else {
            j5 = j4;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
            iM12392c = i3;
        } else {
            iM12392c = i3;
            if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(iM12392c)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
        }
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
            fM12396g = f4;
        } else {
            fM12396g = f4;
            if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(fM12396g)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
        }
        if ((i6 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    jM12393d = j5;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                }
                if (i11 != 0) {
                    fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    jM12393d = j5;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                }
                if (i11 != 0) {
                    fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
            }
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            function1 = (Function0) objMo14909L;
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
            zMo14935p = composerMo14944y.mo14935p(function1);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12435b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12435b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM5474t6 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
            boolean zMo14935p7 = composerMo14944y.mo14935p(function1);
            Modifier modifier11 = modifier2;
            if ((i6 & 458752) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z16 = z3 | zMo14935p7;
            if ((3670016 & i6) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z17 = z16 | z4;
            if ((i6 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14911N = z17 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final int i118 = iM12392c;
                final float f115 = fM12396g;
                final float f116 = fM12397h;
                final long j118 = jM12393d;
                final long j119 = jM12391b;
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12436b(DrawScope drawScope) {
                        float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                        float fM23553h = (((StrokeCap.m18172g(i118, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f115 : C1840Dp.m23553h(f115 + f116)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                        ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j118, stroke);
                        ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j119, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12436b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                final int i119 = iM12392c;
                final float f117 = fM12396g;
                final float f118 = fM12397h;
                final long j1110 = jM12393d;
                final long j1111 = jM12391b;
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12436b(DrawScope drawScope) {
                        float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                        float fM23553h = (((StrokeCap.m18172g(i119, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f117 : C1840Dp.m23553h(f117 + f118)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                        ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j1110, stroke);
                        ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j1111, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12436b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            CanvasKt.m3938b(modifierM5474t6, (Function1) objMo14909L3, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j6 = jM12391b;
            f5 = fM12397h;
            f6 = fM12396g;
            modifier2 = modifier11;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    jM12393d = j5;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                }
                if (i11 != 0) {
                    fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 16) != 0) {
                    jM12393d = ProgressIndicatorDefaults.f19441a.m12393d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    jM12393d = j5;
                }
                if (i9 != 0) {
                    iM12392c = ProgressIndicatorDefaults.f19441a.m12392c();
                }
                if (i11 != 0) {
                    fM12396g = ProgressIndicatorDefaults.f19441a.m12396g();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1798883595, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
            }
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            function1 = (Function0) objMo14909L;
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM12397h), 0.0f, iM12392c, 0, null, 26, null);
            zMo14935p = composerMo14944y.mo14935p(function1);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12435b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12435b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12435b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM5474t7 = SizeKt.m5474t(SemanticsModifierKt.m21747c(modifier2, true, (Function1) objMo14909L2), f19454e);
            boolean zMo14935p8 = composerMo14944y.mo14935p(function1);
            Modifier modifier12 = modifier2;
            if ((i6 & 458752) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z18 = z3 | zMo14935p8;
            if ((3670016 & i6) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z19 = z18 | z4;
            if ((i6 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14911N = z19 | z5 | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM12393d)) || (i6 & 24576) == 16384) | composerMo14944y.mo14911N(stroke) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12391b)) || (i6 & 384) == 256);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final int i1110 = iM12392c;
                final float f119 = fM12396g;
                final float f1110 = fM12397h;
                final long j1112 = jM12393d;
                final long j1113 = jM12391b;
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12436b(DrawScope drawScope) {
                        float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                        float fM23553h = (((StrokeCap.m18172g(i1110, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f119 : C1840Dp.m23553h(f119 + f1110)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                        ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j1112, stroke);
                        ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j1113, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12436b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                final int i1111 = iM12392c;
                final float f1111 = fM12396g;
                final float f1112 = fM12397h;
                final long j1114 = jM12393d;
                final long j1115 = jM12391b;
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12436b(DrawScope drawScope) {
                        float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                        float fM23553h = (((StrokeCap.m18172g(i1111, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f1111 : C1840Dp.m23553h(f1111 + f1112)) / ((float) (((double) drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()))) * 3.141592653589793d))) * 360.0f;
                        ProgressIndicatorKt.m12431y(drawScope, 270.0f + fFloatValue + Math.min(fFloatValue, fM23553h), (360.0f - fFloatValue) - (Math.min(fFloatValue, fM23553h) * 2), j1114, stroke);
                        ProgressIndicatorKt.m12404A(drawScope, 270.0f, fFloatValue, j1115, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12436b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            CanvasKt.m3938b(modifierM5474t7, (Function1) objMo14909L3, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j6 = jM12391b;
            f5 = fM12397h;
            f6 = fM12396g;
            modifier2 = modifier12;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier13 = modifier2;
            final long j1116 = jM12393d;
            final int i1112 = iM12392c;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12437b(Composer composer2, int i1113) {
                    ProgressIndicatorKt.m12409c(function0, modifier13, j6, f5, j1116, i1112, f6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12437b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027c A[PHI: r14 r36
      0x027c: PHI (r14v16 int) = (r14v14 int), (r14v18 int) binds: [B:100:0x027a, B:98:0x026f] A[DONT_GENERATE, DONT_INLINE]
      0x027c: PHI (r36v9 androidx.compose.ui.Modifier) = (r36v7 androidx.compose.ui.Modifier), (r36v10 androidx.compose.ui.Modifier) binds: [B:100:0x027a, B:98:0x026f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x0280  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0306  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x0268  */
    /* JADX WARN: Code duplicated, block: B:99:0x0274  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public static final void m12410d(Modifier modifier, long j3, float f3, long j4, int i3, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        long jM12391b;
        float fM12397h;
        final long j5;
        int i7;
        int i8;
        int i9;
        Modifier modifier3;
        long jM12395f;
        int i10;
        long j6;
        float f4;
        int iM12394e;
        long j7;
        final Stroke stroke;
        int i11;
        final State stateM3398b;
        final State stateM3397a;
        final State stateM3397a2;
        final State stateM3397a3;
        Modifier modifier4;
        int i12;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objMo14909L;
        final int i13;
        final long j8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-115871647);
        int i14 = i5 & 1;
        if (i14 != 0) {
            i6 = i4 | 6;
            modifier2 = modifier;
        } else if ((i4 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i4;
        } else {
            modifier2 = modifier;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            jM12391b = j3;
            i6 |= ((i5 & 2) == 0 && composerMo14944y.mo14941v(jM12391b)) ? 32 : 16;
        } else {
            jM12391b = j3;
        }
        int i15 = i5 & 4;
        if (i15 == 0) {
            if ((i4 & 384) == 0) {
                fM12397h = f3;
                i6 |= composerMo14944y.mo14939t(fM12397h) ? 256 : 128;
            }
            if ((i4 & 3072) == 0) {
                if ((i5 & 8) == 0) {
                    j5 = j4;
                    int i16 = composerMo14944y.mo14941v(j5) ? C13781a.f101803n : 1024;
                    i6 |= i16;
                } else {
                    j5 = j4;
                }
                i6 |= i16;
            } else {
                j5 = j4;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i3;
                    if (composerMo14944y.mo14940u(i8)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i6 |= i9;
                }
                if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 2) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i6 &= -113;
                        }
                        if (i15 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        }
                        if ((i5 & 8) != 0) {
                            jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                            i6 &= -7169;
                        } else {
                            jM12395f = j5;
                        }
                        if (i7 != 0) {
                            i10 = i6;
                            j7 = jM12395f;
                            f4 = fM12397h;
                            iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        } else {
                            i10 = i6;
                            j6 = jM12391b;
                            long j9 = jM12395f;
                            f4 = fM12397h;
                            iM12394e = i8;
                            j7 = j9;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                        }
                        stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                        InfiniteTransition infiniteTransitionM3399c = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                        TwoWayConverter twoWayConverterM3697j = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                        InfiniteRepeatableSpec infiniteRepeatableSpecM3249e = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                        int i17 = InfiniteTransition.f4976f;
                        int i18 = InfiniteRepeatableSpec.f4972d;
                        boolean z5 = true;
                        i11 = i10;
                        stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c, 0, 5, twoWayConverterM3697j, infiniteRepeatableSpecM3249e, null, composerMo14944y, i17 | 432 | (i18 << 12), 16);
                        stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                        stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                            /* JADX INFO: renamed from: b */
                            public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                                keyframesSpecConfig.m3412d(1332);
                                keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                                keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                                return Unit.f175455a;
                            }
                        }), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                        stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                            /* JADX INFO: renamed from: b */
                            public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                                keyframesSpecConfig.m3412d(1332);
                                keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                                keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                                return Unit.f175455a;
                            }
                        }), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                        Modifier modifierM5474t = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                        j5 = j7;
                        if (((i11 & 7168) ^ 3072) > 2048 || !composerMo14944y.mo14941v(j5)) {
                            modifier4 = modifier3;
                            i12 = i11;
                            if ((i12 & 3072) != 2048) {
                                z2 = false;
                            }
                            boolean zMo14911N = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                            int i19 = iM12394e;
                            if ((i12 & 896) == 256) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            boolean z6 = zMo14911N | z3;
                            if ((((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 || !composerMo14944y.mo14941v(j6)) && (i12 & 48) != 32) {
                            }
                            z4 = z6 | z5;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                final float f5 = f4;
                                final long j10 = j6;
                                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12438b(DrawScope drawScope) {
                                        ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                                        ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f5, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j10, stroke);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12438b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L, composerMo14944y, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            i13 = i19;
                            j8 = j6;
                            modifier2 = modifier4;
                        } else {
                            modifier4 = modifier3;
                            i12 = i11;
                        }
                        z2 = true;
                        boolean zMo14911N2 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                        int i110 = iM12394e;
                        if ((i12 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z7 = zMo14911N2 | z3;
                        z5 = ((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 ? false : false;
                        z4 = z7 | z5;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f6 = f4;
                            final long j11 = j6;
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12438b(DrawScope drawScope) {
                                    ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                                    ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f6, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j11, stroke);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12438b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f7 = f4;
                            final long j12 = j6;
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12438b(DrawScope drawScope) {
                                    ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                                    ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f7, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j12, stroke);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12438b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        i13 = i110;
                        j8 = j6;
                        modifier2 = modifier4;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 2) != 0) {
                            i6 &= -113;
                        }
                        if ((i5 & 8) != 0) {
                            i6 &= -7169;
                        }
                        modifier3 = modifier2;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j5;
                        i10 = i6;
                    }
                    j6 = jM12391b;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                    InfiniteTransition infiniteTransitionM3399c2 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                    TwoWayConverter twoWayConverterM3697j2 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                    InfiniteRepeatableSpec infiniteRepeatableSpecM3249e2 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                    int i111 = InfiniteTransition.f4976f;
                    int i112 = InfiniteRepeatableSpec.f4972d;
                    boolean z8 = true;
                    i11 = i10;
                    stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c2, 0, 5, twoWayConverterM3697j2, infiniteRepeatableSpecM3249e2, null, composerMo14944y, i111 | 432 | (i112 << 12), 16);
                    stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
                    stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                        /* JADX INFO: renamed from: b */
                        public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1332);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                            keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
                    stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                        /* JADX INFO: renamed from: b */
                        public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1332);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                            keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
                    Modifier modifierM5474t2 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                    j5 = j7;
                    if (((i11 & 7168) ^ 3072) > 2048) {
                        modifier4 = modifier3;
                        i12 = i11;
                        if ((i12 & 3072) != 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        modifier4 = modifier3;
                        i12 = i11;
                        if ((i12 & 3072) != 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    boolean zMo14911N3 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                    int i113 = iM12394e;
                    if ((i12 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z9 = zMo14911N3 | z3;
                    if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
                    }
                    z4 = z9 | z8;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f8 = f4;
                        final long j13 = j6;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12438b(DrawScope drawScope) {
                                ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                                ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f8, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j13, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12438b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f9 = f4;
                        final long j14 = j6;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12438b(DrawScope drawScope) {
                                ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                                ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f9, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j14, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12438b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t2, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i13 = i113;
                    j8 = j6;
                    modifier2 = modifier4;
                } else {
                    composerMo14944y.mo14930k();
                    j8 = jM12391b;
                    f4 = fM12397h;
                    i13 = i8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final float f10 = f4;
                    final long j15 = j5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12439b(Composer composer2, int i20) {
                            ProgressIndicatorKt.m12410d(modifier5, j8, f10, j15, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12439b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            i8 = i3;
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j16 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j16;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j17 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j17;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                InfiniteTransition infiniteTransitionM3399c3 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                TwoWayConverter twoWayConverterM3697j3 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e3 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                int i114 = InfiniteTransition.f4976f;
                int i115 = InfiniteRepeatableSpec.f4972d;
                boolean z10 = true;
                i11 = i10;
                stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c3, 0, 5, twoWayConverterM3697j3, infiniteRepeatableSpecM3249e3, null, composerMo14944y, i114 | 432 | (i115 << 12), 16);
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i114 | 432 | (i115 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i114 | 432 | (i115 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i114 | 432 | (i115 << 9), 8);
                Modifier modifierM5474t3 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                j5 = j7;
                if (((i11 & 7168) ^ 3072) > 2048) {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                boolean zMo14911N4 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                int i116 = iM12394e;
                if ((i12 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11 = zMo14911N4 | z3;
                if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
                }
                z4 = z11 | z10;
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f11 = f4;
                    final long j18 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f11, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j18, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f12 = f4;
                    final long j19 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f12, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j19, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t3, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i13 = i116;
                j8 = j6;
                modifier2 = modifier4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j110 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j110;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j111 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j111;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                InfiniteTransition infiniteTransitionM3399c4 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                TwoWayConverter twoWayConverterM3697j4 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e4 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                int i117 = InfiniteTransition.f4976f;
                int i118 = InfiniteRepeatableSpec.f4972d;
                boolean z12 = true;
                i11 = i10;
                stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c4, 0, 5, twoWayConverterM3697j4, infiniteRepeatableSpecM3249e4, null, composerMo14944y, i117 | 432 | (i118 << 12), 16);
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                Modifier modifierM5474t4 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                j5 = j7;
                if (((i11 & 7168) ^ 3072) > 2048) {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                boolean zMo14911N5 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                int i119 = iM12394e;
                if ((i12 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z13 = zMo14911N5 | z3;
                if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
                }
                z4 = z13 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f13 = f4;
                    final long j112 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f13, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f14 = f4;
                    final long j113 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f14, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j113, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t4, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i13 = i119;
                j8 = j6;
                modifier2 = modifier4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final float f15 = f4;
                final long j114 = j5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12439b(Composer composer2, int i20) {
                        ProgressIndicatorKt.m12410d(modifier6, j8, f15, j114, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12439b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        fM12397h = f3;
        if ((i4 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                j5 = j4;
                if (composerMo14944y.mo14941v(j5)) {
                }
                i6 |= i16;
            } else {
                j5 = j4;
            }
            i6 |= i16;
        } else {
            j5 = j4;
        }
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i3;
                if (composerMo14944y.mo14940u(i8)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j115 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j115;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j116 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j116;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                InfiniteTransition infiniteTransitionM3399c5 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                TwoWayConverter twoWayConverterM3697j5 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e5 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                int i1110 = InfiniteTransition.f4976f;
                int i1111 = InfiniteRepeatableSpec.f4972d;
                boolean z14 = true;
                i11 = i10;
                stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c5, 0, 5, twoWayConverterM3697j5, infiniteRepeatableSpecM3249e5, null, composerMo14944y, i1110 | 432 | (i1111 << 12), 16);
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i1110 | 432 | (i1111 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i1110 | 432 | (i1111 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i1110 | 432 | (i1111 << 9), 8);
                Modifier modifierM5474t5 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                j5 = j7;
                if (((i11 & 7168) ^ 3072) > 2048) {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                boolean zMo14911N6 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                int i1112 = iM12394e;
                if ((i12 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z15 = zMo14911N6 | z3;
                if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
                }
                z4 = z15 | z14;
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f16 = f4;
                    final long j117 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f16, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j117, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f17 = f4;
                    final long j118 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f17, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j118, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t5, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i13 = i1112;
                j8 = j6;
                modifier2 = modifier4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j119 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j119;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if (i15 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    if ((i5 & 8) != 0) {
                        jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                        i6 &= -7169;
                    } else {
                        jM12395f = j5;
                    }
                    if (i7 != 0) {
                        i10 = i6;
                        j7 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                        j6 = jM12391b;
                    } else {
                        i10 = i6;
                        j6 = jM12391b;
                        long j1110 = jM12395f;
                        f4 = fM12397h;
                        iM12394e = i8;
                        j7 = j1110;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
                InfiniteTransition infiniteTransitionM3399c6 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                TwoWayConverter twoWayConverterM3697j6 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e6 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                int i1113 = InfiniteTransition.f4976f;
                int i1114 = InfiniteRepeatableSpec.f4972d;
                boolean z16 = true;
                i11 = i10;
                stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c6, 0, 5, twoWayConverterM3697j6, infiniteRepeatableSpecM3249e6, null, composerMo14944y, i1113 | 432 | (i1114 << 12), 16);
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i1113 | 432 | (i1114 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i1113 | 432 | (i1114 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    /* JADX INFO: renamed from: b */
                    public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i1113 | 432 | (i1114 << 9), 8);
                Modifier modifierM5474t6 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
                j5 = j7;
                if (((i11 & 7168) ^ 3072) > 2048) {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    modifier4 = modifier3;
                    i12 = i11;
                    if ((i12 & 3072) != 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                boolean zMo14911N7 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                int i1115 = iM12394e;
                if ((i12 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z17 = zMo14911N7 | z3;
                if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
                }
                z4 = z17 | z16;
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f18 = f4;
                    final long j1111 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f18, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j1111, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f19 = f4;
                    final long j1112 = j6;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12438b(DrawScope drawScope) {
                            ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                            ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f19, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j1112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12438b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t6, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i13 = i1115;
                j8 = j6;
                modifier2 = modifier4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                final float f110 = f4;
                final long j1113 = j5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12439b(Composer composer2, int i20) {
                        ProgressIndicatorKt.m12410d(modifier7, j8, f110, j1113, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12439b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i8 = i3;
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -113;
                }
                if (i15 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 8) != 0) {
                    jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                    i6 &= -7169;
                } else {
                    jM12395f = j5;
                }
                if (i7 != 0) {
                    i10 = i6;
                    j7 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                    j6 = jM12391b;
                } else {
                    i10 = i6;
                    j6 = jM12391b;
                    long j1114 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = i8;
                    j7 = j1114;
                }
            } else {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -113;
                }
                if (i15 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 8) != 0) {
                    jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                    i6 &= -7169;
                } else {
                    jM12395f = j5;
                }
                if (i7 != 0) {
                    i10 = i6;
                    j7 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                    j6 = jM12391b;
                } else {
                    i10 = i6;
                    j6 = jM12391b;
                    long j1115 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = i8;
                    j7 = j1115;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
            InfiniteTransition infiniteTransitionM3399c7 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            TwoWayConverter twoWayConverterM3697j7 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e7 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
            int i1116 = InfiniteTransition.f4976f;
            int i1117 = InfiniteRepeatableSpec.f4972d;
            boolean z18 = true;
            i11 = i10;
            stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c7, 0, 5, twoWayConverterM3697j7, infiniteRepeatableSpecM3249e7, null, composerMo14944y, i1116 | 432 | (i1117 << 12), 16);
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i1116 | 432 | (i1117 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                /* JADX INFO: renamed from: b */
                public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1116 | 432 | (i1117 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                /* JADX INFO: renamed from: b */
                public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1116 | 432 | (i1117 << 9), 8);
            Modifier modifierM5474t7 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
            j5 = j7;
            if (((i11 & 7168) ^ 3072) > 2048) {
                modifier4 = modifier3;
                i12 = i11;
                if ((i12 & 3072) != 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                modifier4 = modifier3;
                i12 = i11;
                if ((i12 & 3072) != 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            boolean zMo14911N8 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
            int i1118 = iM12394e;
            if ((i12 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z19 = zMo14911N8 | z3;
            if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
            }
            z4 = z19 | z18;
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final float f111 = f4;
                final long j1116 = j6;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12438b(DrawScope drawScope) {
                        ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                        ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f111, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j1116, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12438b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f112 = f4;
                final long j1117 = j6;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12438b(DrawScope drawScope) {
                        ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                        ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f112, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j1117, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12438b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t7, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i13 = i1118;
            j8 = j6;
            modifier2 = modifier4;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -113;
                }
                if (i15 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 8) != 0) {
                    jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                    i6 &= -7169;
                } else {
                    jM12395f = j5;
                }
                if (i7 != 0) {
                    i10 = i6;
                    j7 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                    j6 = jM12391b;
                } else {
                    i10 = i6;
                    j6 = jM12391b;
                    long j1118 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = i8;
                    j7 = j1118;
                }
            } else {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i6 &= -113;
                }
                if (i15 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                }
                if ((i5 & 8) != 0) {
                    jM12395f = ProgressIndicatorDefaults.f19441a.m12395f(composerMo14944y, 6);
                    i6 &= -7169;
                } else {
                    jM12395f = j5;
                }
                if (i7 != 0) {
                    i10 = i6;
                    j7 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = ProgressIndicatorDefaults.f19441a.m12394e();
                    j6 = jM12391b;
                } else {
                    i10 = i6;
                    j6 = jM12391b;
                    long j1119 = jM12395f;
                    f4 = fM12397h;
                    iM12394e = i8;
                    j7 = j1119;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-115871647, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM12394e, 0, null, 26, null);
            InfiniteTransition infiniteTransitionM3399c8 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            TwoWayConverter twoWayConverterM3697j8 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e8 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
            int i1119 = InfiniteTransition.f4976f;
            int i11110 = InfiniteRepeatableSpec.f4972d;
            boolean z110 = true;
            i11 = i10;
            stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c8, 0, 5, twoWayConverterM3697j8, infiniteRepeatableSpecM3249e8, null, composerMo14944y, i1119 | 432 | (i11110 << 12), 16);
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c8, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i1119 | 432 | (i11110 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c8, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                /* JADX INFO: renamed from: b */
                public final void m12444b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19459j);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12444b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1119 | 432 | (i11110 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c8, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                /* JADX INFO: renamed from: b */
                public final void m12445b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f19459j);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12445b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1119 | 432 | (i11110 << 9), 8);
            Modifier modifierM5474t8 = SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f19454e);
            j5 = j7;
            if (((i11 & 7168) ^ 3072) > 2048) {
                modifier4 = modifier3;
                i12 = i11;
                if ((i12 & 3072) != 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                modifier4 = modifier3;
                i12 = i11;
                if ((i12 & 3072) != 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            boolean zMo14911N9 = z2 | composerMo14944y.mo14911N(r30) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
            int i11111 = iM12394e;
            if ((i12 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z111 = zMo14911N9 | z3;
            if (((i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32) {
            }
            z4 = z111 | z110;
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final float f113 = f4;
                final long j11110 = j6;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12438b(DrawScope drawScope) {
                        ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                        ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f113, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j11110, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12438b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f114 = f4;
                final long j11111 = j6;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12438b(DrawScope drawScope) {
                        ProgressIndicatorKt.m12432z(drawScope, j5, stroke);
                        ProgressIndicatorKt.m12405B(drawScope, ((Number) stateM3397a3.getValue()).floatValue() + (((((Number) stateM3398b.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) stateM3397a.getValue()).floatValue(), f114, Math.abs(((Number) stateM3397a2.getValue()).floatValue() - ((Number) stateM3397a3.getValue()).floatValue()), j11111, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12438b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t8, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i13 = i11111;
            j8 = j6;
            modifier2 = modifier4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier8 = modifier2;
            final float f115 = f4;
            final long j11112 = j5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12439b(Composer composer2, int i20) {
                    ProgressIndicatorKt.m12410d(modifier8, j8, f115, j11112, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12439b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9 A[PHI: r3 r4 r7
      0x00a9: PHI (r3v16 int) = (r3v12 int), (r3v17 int) binds: [B:68:0x00bf, B:60:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r4v5 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v7 androidx.compose.ui.Modifier) binds: [B:68:0x00bf, B:60:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r7v15 long) = (r7v7 long), (r7v6 long) binds: [B:68:0x00bf, B:60:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m12411e(final float f3, Modifier modifier, long j3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM12391b;
        int i6;
        float f5;
        int i7;
        Modifier modifier3;
        final float fM12397h;
        long j4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(402841196);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    jM12391b = j3;
                    int i9 = composerMo14944y.mo14941v(jM12391b) ? 256 : 128;
                    i5 |= i9;
                } else {
                    jM12391b = j3;
                }
                i5 |= i9;
            } else {
                jM12391b = j3;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    f5 = f4;
                    if (composerMo14944y.mo14939t(f5)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i8 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                            j4 = jM12391b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                        }
                        ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                        m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults.m12398i(composerMo14944y, 6), progressIndicatorDefaults.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        modifier3 = modifier2;
                    }
                    j4 = jM12391b;
                    fM12397h = f5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                    }
                    ProgressIndicatorDefaults progressIndicatorDefaults2 = ProgressIndicatorDefaults.f19441a;
                    m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults2.m12398i(composerMo14944y, 6), progressIndicatorDefaults2.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    j4 = jM12391b;
                    fM12397h = f5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final long j5 = j4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12442b(Composer composer2, int i10) {
                            ProgressIndicatorKt.m12411e(f3, modifier4, j5, fM12397h, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12442b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            f5 = f4;
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                }
                ProgressIndicatorDefaults progressIndicatorDefaults3 = ProgressIndicatorDefaults.f19441a;
                m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults3.m12398i(composerMo14944y, 6), progressIndicatorDefaults3.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                }
                ProgressIndicatorDefaults progressIndicatorDefaults4 = ProgressIndicatorDefaults.f19441a;
                m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults4.m12398i(composerMo14944y, 6), progressIndicatorDefaults4.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final long j6 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12442b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m12411e(f3, modifier5, j6, fM12397h, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12442b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                jM12391b = j3;
                if (composerMo14944y.mo14941v(jM12391b)) {
                }
                i5 |= i9;
            } else {
                jM12391b = j3;
            }
            i5 |= i9;
        } else {
            jM12391b = j3;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                f5 = f4;
                if (composerMo14944y.mo14939t(f5)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                }
                ProgressIndicatorDefaults progressIndicatorDefaults5 = ProgressIndicatorDefaults.f19441a;
                m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults5.m12398i(composerMo14944y, 6), progressIndicatorDefaults5.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                        j4 = jM12391b;
                    } else {
                        j4 = jM12391b;
                        fM12397h = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
                }
                ProgressIndicatorDefaults progressIndicatorDefaults6 = ProgressIndicatorDefaults.f19441a;
                m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults6.m12398i(composerMo14944y, 6), progressIndicatorDefaults6.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final long j7 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12442b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m12411e(f3, modifier6, j7, fM12397h, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12442b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        f5 = f4;
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    j4 = jM12391b;
                } else {
                    j4 = jM12391b;
                    fM12397h = f5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    j4 = jM12391b;
                } else {
                    j4 = jM12391b;
                    fM12397h = f5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
            }
            ProgressIndicatorDefaults progressIndicatorDefaults7 = ProgressIndicatorDefaults.f19441a;
            m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults7.m12398i(composerMo14944y, 6), progressIndicatorDefaults7.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    j4 = jM12391b;
                } else {
                    j4 = jM12391b;
                    fM12397h = f5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    j4 = jM12391b;
                } else {
                    j4 = jM12391b;
                    fM12397h = f5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(402841196, i5, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)");
            }
            ProgressIndicatorDefaults progressIndicatorDefaults8 = ProgressIndicatorDefaults.f19441a;
            m12407a(f3, modifier3, j4, fM12397h, progressIndicatorDefaults8.m12398i(composerMo14944y, 6), progressIndicatorDefaults8.m12392c(), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final long j8 = j4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12442b(Composer composer2, int i10) {
                    ProgressIndicatorKt.m12411e(f3, modifier7, j8, fM12397h, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12442b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[PHI: r2 r4 r6
      0x008c: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v7 androidx.compose.ui.Modifier) binds: [B:58:0x00a6, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r4v13 int) = (r4v10 int), (r4v14 int) binds: [B:58:0x00a6, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r6v9 long) = (r6v3 long), (r6v2 long) binds: [B:58:0x00a6, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m12412f(Modifier modifier, long j3, float f3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM12391b;
        float f4;
        Modifier modifier3;
        float fM12397h;
        int i6;
        long j4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(947193756);
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                jM12391b = j3;
                int i8 = composerMo14944y.mo14941v(jM12391b) ? 32 : 16;
                i5 |= i8;
            } else {
                jM12391b = j3;
            }
            i5 |= i8;
        } else {
            jM12391b = j3;
        }
        int i9 = i4 & 4;
        if (i9 == 0) {
            if ((i3 & 384) == 0) {
                f4 = f3;
                i5 |= composerMo14944y.mo14939t(f4) ? 256 : 128;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                    }
                    long j5 = jM12391b;
                    i6 = i5;
                    j4 = j5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(947193756, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:770)");
                    }
                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                    m12410d(modifier3, j4, fM12397h, progressIndicatorDefaults.m12398i(composerMo14944y, 6), progressIndicatorDefaults.m12394e(), composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f4 = fM12397h;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                    }
                    modifier3 = modifier2;
                }
                fM12397h = f4;
                long j6 = jM12391b;
                i6 = i5;
                j4 = j6;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(947193756, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:770)");
                }
                ProgressIndicatorDefaults progressIndicatorDefaults2 = ProgressIndicatorDefaults.f19441a;
                m12410d(modifier3, j4, fM12397h, progressIndicatorDefaults2.m12398i(composerMo14944y, 6), progressIndicatorDefaults2.m12394e(), composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM12397h;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                j4 = jM12391b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = j4;
                final float f5 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12434b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m12412f(modifier4, j7, f5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12434b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        f4 = f3;
        if ((i5 & 147) == 146) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                } else {
                    fM12397h = f4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                } else {
                    fM12397h = f4;
                }
            }
            long j8 = jM12391b;
            i6 = i5;
            j4 = j8;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(947193756, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:770)");
            }
            ProgressIndicatorDefaults progressIndicatorDefaults3 = ProgressIndicatorDefaults.f19441a;
            m12410d(modifier3, j4, fM12397h, progressIndicatorDefaults3.m12398i(composerMo14944y, 6), progressIndicatorDefaults3.m12394e(), composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM12397h;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                } else {
                    fM12397h = f4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12391b = ProgressIndicatorDefaults.f19441a.m12391b(composerMo14944y, 6);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM12397h = ProgressIndicatorDefaults.f19441a.m12397h();
                } else {
                    fM12397h = f4;
                }
            }
            long j9 = jM12391b;
            i6 = i5;
            j4 = j9;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(947193756, i6, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:770)");
            }
            ProgressIndicatorDefaults progressIndicatorDefaults4 = ProgressIndicatorDefaults.f19441a;
            m12410d(modifier3, j4, fM12397h, progressIndicatorDefaults4.m12398i(composerMo14944y, 6), progressIndicatorDefaults4.m12394e(), composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM12397h;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j10 = j4;
            final float f6 = f4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12434b(Composer composer2, int i10) {
                    ProgressIndicatorKt.m12412f(modifier5, j10, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12434b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab A[PHI: r2 r4 r5 r8
      0x00ab: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v8 androidx.compose.ui.Modifier) binds: [B:75:0x00d3, B:63:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r4v16 int) = (r4v12 int), (r4v18 int) binds: [B:75:0x00d3, B:63:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:75:0x00d3, B:63:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r8v10 long) = (r8v3 long), (r8v2 long) binds: [B:75:0x00d3, B:63:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0112  */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ void m12413g(Modifier modifier, long j3, long j4, int i3, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        long jM12399j;
        long jM12402m;
        int i7;
        Modifier modifier3;
        int iM12401l;
        int i8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-476865359);
        int i9 = i5 & 1;
        if (i9 != 0) {
            i6 = i4 | 6;
            modifier2 = modifier;
        } else if ((i4 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i4;
        } else {
            modifier2 = modifier;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            if ((i5 & 2) == 0) {
                jM12399j = j3;
                int i10 = composerMo14944y.mo14941v(jM12399j) ? 32 : 16;
                i6 |= i10;
            } else {
                jM12399j = j3;
            }
            i6 |= i10;
        } else {
            jM12399j = j3;
        }
        if ((i4 & 384) == 0) {
            if ((i5 & 4) == 0) {
                jM12402m = j4;
                int i11 = composerMo14944y.mo14941v(jM12402m) ? 256 : 128;
                i6 |= i11;
            } else {
                jM12402m = j4;
            }
            i6 |= i11;
        } else {
            jM12402m = j4;
        }
        int i12 = i5 & 8;
        if (i12 == 0) {
            if ((i4 & 3072) == 0) {
                i7 = i3;
                i6 |= composerMo14944y.mo14940u(i7) ? C13781a.f101803n : 1024;
            }
            if ((i6 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i12 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    long j5 = jM12402m;
                    i8 = i6;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-476865359, i8, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:217)");
                    }
                    m12419m(modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), composerMo14944y, (i8 & 14) | 24576 | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 896) | (i8 & 7168), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12402m = j5;
                    i7 = iM12401l;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i5 & 2) != 0) {
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                    }
                    modifier3 = modifier2;
                }
                iM12401l = i7;
                long j6 = jM12402m;
                i8 = i6;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-476865359, i8, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:217)");
                }
                m12419m(modifier3, jM12399j, j6, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), composerMo14944y, (i8 & 14) | 24576 | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 896) | (i8 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12402m = j6;
                i7 = iM12401l;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = jM12399j;
                final long j8 = jM12402m;
                final int i13 = i7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12457b(Composer composer2, int i14) {
                        ProgressIndicatorKt.m12413g(modifier4, j7, j8, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12457b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i7 = i3;
        if ((i6 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i12 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i7;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i12 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i7;
                }
            }
            long j9 = jM12402m;
            i8 = i6;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-476865359, i8, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:217)");
            }
            m12419m(modifier3, jM12399j, j9, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), composerMo14944y, (i8 & 14) | 24576 | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 896) | (i8 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12402m = j9;
            i7 = iM12401l;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i12 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i7;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i12 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i7;
                }
            }
            long j10 = jM12402m;
            i8 = i6;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-476865359, i8, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:217)");
            }
            m12419m(modifier3, jM12399j, j10, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), composerMo14944y, (i8 & 14) | 24576 | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 896) | (i8 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12402m = j10;
            i7 = iM12401l;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j11 = jM12399j;
            final long j12 = jM12402m;
            final int i14 = i7;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12457b(Composer composer2, int i15) {
                    ProgressIndicatorKt.m12413g(modifier5, j11, j12, i14, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12457b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x0122  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:122:0x015d  */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0187  */
    /* JADX WARN: Code duplicated, block: B:135:0x0195  */
    /* JADX WARN: Code duplicated, block: B:136:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x019e  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:157:0x0203  */
    /* JADX WARN: Code duplicated, block: B:159:0x0209  */
    /* JADX WARN: Code duplicated, block: B:165:0x0219  */
    /* JADX WARN: Code duplicated, block: B:167:0x021f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x0236  */
    /* JADX WARN: Code duplicated, block: B:181:0x0244  */
    /* JADX WARN: Code duplicated, block: B:183:0x024c  */
    /* JADX WARN: Code duplicated, block: B:186:0x026e  */
    /* JADX WARN: Code duplicated, block: B:190:0x027b  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: h */
    public static final void m12414h(final Function0 function0, Modifier modifier, long j3, long j4, int i3, float f3, Function1 function1, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        final long jM12399j;
        long jM12402m;
        int i7;
        int i8;
        int i9;
        int i10;
        float fM12400k;
        int i11;
        Function1 function2;
        Modifier modifier3;
        final int iM12401l;
        boolean z2;
        boolean z3;
        Object objMo14909L;
        boolean z4;
        Object objMo14909L2;
        final Function0 function3;
        boolean zMo14935p;
        Object objMo14909L3;
        boolean z5;
        boolean z6;
        boolean zMo14935p2;
        Object objMo14909L4;
        final Function1 function4;
        final float f4;
        final int i12;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        int i14;
        int i15;
        Composer composerMo14944y = composer.mo14944y(-339970038);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i16 = i5 & 2;
        if (i16 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                jM12399j = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM12399j)) {
                    i15 = 128;
                } else {
                    i15 = 256;
                }
                i6 |= i15;
            } else {
                jM12399j = j3;
            }
            if ((i4 & 3072) == 0) {
                jM12402m = j4;
                if ((i5 & 8) == 0 || !composerMo14944y.mo14941v(jM12402m)) {
                    i14 = 1024;
                } else {
                    i14 = C13781a.f101803n;
                }
                i6 |= i14;
            } else {
                jM12402m = j4;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i3;
                    if (composerMo14944y.mo14940u(i8)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 32;
                if (i10 != 0) {
                    i6 |= 196608;
                    fM12400k = f3;
                } else {
                    fM12400k = f3;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14939t(fM12400k)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                }
                if ((i4 & 1572864) == 0) {
                    function2 = function1;
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14911N(function2)) {
                        i13 = 524288;
                    } else {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i13;
                } else {
                    function2 = function1;
                }
                if ((i6 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        } else {
                            iM12401l = i8;
                        }
                        if (i10 != 0) {
                            fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                        }
                        if ((i5 & 64) != 0) {
                            boolean z7 = (((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256;
                            if ((57344 & i6) == 16384) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = z7 | z2;
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12453b(DrawScope drawScope) {
                                        ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                        progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12453b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function2 = (Function1) objMo14909L;
                            i6 &= -3670017;
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            i6 &= -7169;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                        }
                        modifier3 = modifier2;
                        iM12401l = i8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                    }
                    if ((i6 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    function3 = (Function0) objMo14909L2;
                    Modifier modifierMo2732j0 = modifier3.mo2732j0(f19451b);
                    zMo14935p = composerMo14944y.mo14935p(function3);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12454b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM5476v = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j0, true, (Function1) objMo14909L3), f19452c, f19453d);
                    if ((57344 & i6) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((458752 & i6) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        final int i17 = iM12401l;
                        final float f5 = fM12400k;
                        final long j6 = jM12402m;
                        final long j7 = jM12399j;
                        final Function1 function5 = function2;
                        objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12455b(DrawScope drawScope) {
                                float fM17535g = Size.m17535g(drawScope.mo18415b());
                                float fM23553h = ((StrokeCap.m18172g(i17, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f5 : C1840Dp.m23553h(f5 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                                float fFloatValue = ((Number) function3.invoke()).floatValue();
                                float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                                if (fMin <= 1.0f) {
                                    ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j6, fM17535g, i17);
                                }
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j7, fM17535g, i17);
                                function5.invoke(drawScope);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12455b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    CanvasKt.m3938b(modifierM5476v, (Function1) objMo14909L4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function4 = function2;
                    f4 = fM12400k;
                    i12 = iM12401l;
                    j5 = jM12399j;
                } else {
                    composerMo14944y.mo14930k();
                    f4 = fM12400k;
                    modifier3 = modifier2;
                    i12 = i8;
                    j5 = jM12399j;
                    function4 = function2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final long j8 = jM12402m;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12456b(Composer composer2, int i18) {
                            ProgressIndicatorKt.m12414h(function0, modifier4, j5, j8, i12, f4, function4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12456b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            i8 = i3;
            i10 = i5 & 32;
            if (i10 != 0) {
                i6 |= 196608;
                fM12400k = f3;
            } else {
                fM12400k = f3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(fM12400k)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            if ((i4 & 1572864) == 0) {
                function2 = function1;
                if ((i5 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i6 |= i13;
            } else {
                function2 = function1;
            }
            if ((i6 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                function3 = (Function0) objMo14909L2;
                Modifier modifierMo2732j1 = modifier3.mo2732j0(f19451b);
                zMo14935p = composerMo14944y.mo14935p(function3);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM5476v2 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j1, true, (Function1) objMo14909L3), f19452c, f19453d);
                if ((57344 & i6) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final int i18 = iM12401l;
                    final float f6 = fM12400k;
                    final long j9 = jM12402m;
                    final long j10 = jM12399j;
                    final Function1 function6 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i18, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f6 : C1840Dp.m23553h(f6 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j9, fM17535g, i18);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j10, fM17535g, i18);
                            function6.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    final int i19 = iM12401l;
                    final float f7 = fM12400k;
                    final long j11 = jM12402m;
                    final long j12 = jM12399j;
                    final Function1 function7 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i19, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f7 : C1840Dp.m23553h(f7 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j11, fM17535g, i19);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j12, fM17535g, i19);
                            function7.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                CanvasKt.m3938b(modifierM5476v2, (Function1) objMo14909L4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function2;
                f4 = fM12400k;
                i12 = iM12401l;
                j5 = jM12399j;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                function3 = (Function0) objMo14909L2;
                Modifier modifierMo2732j2 = modifier3.mo2732j0(f19451b);
                zMo14935p = composerMo14944y.mo14935p(function3);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM5476v3 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j2, true, (Function1) objMo14909L3), f19452c, f19453d);
                if ((57344 & i6) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final int i110 = iM12401l;
                    final float f8 = fM12400k;
                    final long j13 = jM12402m;
                    final long j14 = jM12399j;
                    final Function1 function8 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i110, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f8 : C1840Dp.m23553h(f8 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j13, fM17535g, i110);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j14, fM17535g, i110);
                            function8.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    final int i111 = iM12401l;
                    final float f9 = fM12400k;
                    final long j15 = jM12402m;
                    final long j16 = jM12399j;
                    final Function1 function9 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i111, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f9 : C1840Dp.m23553h(f9 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j15, fM17535g, i111);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j16, fM17535g, i111);
                            function9.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                CanvasKt.m3938b(modifierM5476v3, (Function1) objMo14909L4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function2;
                f4 = fM12400k;
                i12 = iM12401l;
                j5 = jM12399j;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final long j17 = jM12402m;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12456b(Composer composer2, int i112) {
                        ProgressIndicatorKt.m12414h(function0, modifier5, j5, j17, i12, f4, function4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12456b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            jM12399j = j3;
            if ((i5 & 4) == 0) {
                i15 = 128;
            } else {
                i15 = 128;
            }
            i6 |= i15;
        } else {
            jM12399j = j3;
        }
        if ((i4 & 3072) == 0) {
            jM12402m = j4;
            if ((i5 & 8) == 0) {
                i14 = 1024;
            } else {
                i14 = 1024;
            }
            i6 |= i14;
        } else {
            jM12402m = j4;
        }
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i3;
                if (composerMo14944y.mo14940u(i8)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            i10 = i5 & 32;
            if (i10 != 0) {
                i6 |= 196608;
                fM12400k = f3;
            } else {
                fM12400k = f3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(fM12400k)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            if ((i4 & 1572864) == 0) {
                function2 = function1;
                if ((i5 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i6 |= i13;
            } else {
                function2 = function1;
            }
            if ((i6 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                function3 = (Function0) objMo14909L2;
                Modifier modifierMo2732j3 = modifier3.mo2732j0(f19451b);
                zMo14935p = composerMo14944y.mo14935p(function3);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM5476v4 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j3, true, (Function1) objMo14909L3), f19452c, f19453d);
                if ((57344 & i6) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final int i112 = iM12401l;
                    final float f10 = fM12400k;
                    final long j18 = jM12402m;
                    final long j19 = jM12399j;
                    final Function1 function10 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i112, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f10 : C1840Dp.m23553h(f10 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j18, fM17535g, i112);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j19, fM17535g, i112);
                            function10.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    final int i113 = iM12401l;
                    final float f11 = fM12400k;
                    final long j110 = jM12402m;
                    final long j111 = jM12399j;
                    final Function1 function11 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i113, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f11 : C1840Dp.m23553h(f11 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j110, fM17535g, i113);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j111, fM17535g, i113);
                            function11.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                CanvasKt.m3938b(modifierM5476v4, (Function1) objMo14909L4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function2;
                f4 = fM12400k;
                i12 = iM12401l;
                j5 = jM12399j;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    } else {
                        iM12401l = i8;
                    }
                    if (i10 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                    if ((i5 & 64) != 0) {
                        if (((i6 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12453b(DrawScope drawScope) {
                                    ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                    progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12453b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        i6 &= -3670017;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                function3 = (Function0) objMo14909L2;
                Modifier modifierMo2732j4 = modifier3.mo2732j0(f19451b);
                zMo14935p = composerMo14944y.mo14935p(function3);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12454b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM5476v5 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j4, true, (Function1) objMo14909L3), f19452c, f19453d);
                if ((57344 & i6) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final int i114 = iM12401l;
                    final float f12 = fM12400k;
                    final long j112 = jM12402m;
                    final long j113 = jM12399j;
                    final Function1 function12 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i114, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f12 : C1840Dp.m23553h(f12 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j112, fM17535g, i114);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j113, fM17535g, i114);
                            function12.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    final int i115 = iM12401l;
                    final float f13 = fM12400k;
                    final long j114 = jM12402m;
                    final long j115 = jM12399j;
                    final Function1 function13 = function2;
                    objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12455b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i115, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f13 : C1840Dp.m23553h(f13 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            float fFloatValue = ((Number) function3.invoke()).floatValue();
                            float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                            if (fMin <= 1.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j114, fM17535g, i115);
                            }
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j115, fM17535g, i115);
                            function13.invoke(drawScope);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12455b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                CanvasKt.m3938b(modifierM5476v5, (Function1) objMo14909L4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function2;
                f4 = fM12400k;
                i12 = iM12401l;
                j5 = jM12399j;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final long j116 = jM12402m;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12456b(Composer composer2, int i116) {
                        ProgressIndicatorKt.m12414h(function0, modifier6, j5, j116, i12, f4, function4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12456b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i8 = i3;
        i10 = i5 & 32;
        if (i10 != 0) {
            i6 |= 196608;
            fM12400k = f3;
        } else {
            fM12400k = f3;
            if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14939t(fM12400k)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
        }
        if ((i4 & 1572864) == 0) {
            function2 = function1;
            if ((i5 & 64) == 0) {
                i13 = 524288;
            } else {
                i13 = 524288;
            }
            i6 |= i13;
        } else {
            function2 = function1;
        }
        if ((i6 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i8;
                }
                if (i10 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
                if ((i5 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    i6 &= -3670017;
                }
            } else {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i8;
                }
                if (i10 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
                if ((i5 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    i6 &= -3670017;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
            }
            if ((i6 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            function3 = (Function0) objMo14909L2;
            Modifier modifierMo2732j5 = modifier3.mo2732j0(f19451b);
            zMo14935p = composerMo14944y.mo14935p(function3);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12454b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12454b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM5476v6 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j5, true, (Function1) objMo14909L3), f19452c, f19453d);
            if ((57344 & i6) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((458752 & i6) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                final int i116 = iM12401l;
                final float f14 = fM12400k;
                final long j117 = jM12402m;
                final long j118 = jM12399j;
                final Function1 function14 = function2;
                objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12455b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i116, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f14 : C1840Dp.m23553h(f14 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        float fFloatValue = ((Number) function3.invoke()).floatValue();
                        float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                        if (fMin <= 1.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j117, fM17535g, i116);
                        }
                        ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j118, fM17535g, i116);
                        function14.invoke(drawScope);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12455b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                final int i117 = iM12401l;
                final float f15 = fM12400k;
                final long j119 = jM12402m;
                final long j1110 = jM12399j;
                final Function1 function15 = function2;
                objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12455b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i117, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f15 : C1840Dp.m23553h(f15 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        float fFloatValue = ((Number) function3.invoke()).floatValue();
                        float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                        if (fMin <= 1.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j119, fM17535g, i117);
                        }
                        ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j1110, fM17535g, i117);
                        function15.invoke(drawScope);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12455b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            CanvasKt.m3938b(modifierM5476v6, (Function1) objMo14909L4, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function4 = function2;
            f4 = fM12400k;
            i12 = iM12401l;
            j5 = jM12399j;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i8;
                }
                if (i10 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
                if ((i5 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    i6 &= -3670017;
                }
            } else {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                } else {
                    iM12401l = i8;
                }
                if (i10 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
                if ((i5 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12453b(DrawScope drawScope) {
                                ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.f19441a;
                                progressIndicatorDefaults.m12390a(drawScope, progressIndicatorDefaults.m12403n(), jM12399j, iM12401l);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12453b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    i6 &= -3670017;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-339970038, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
            }
            if ((i6 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(RangesKt.m151911l(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            function3 = (Function0) objMo14909L2;
            Modifier modifierMo2732j6 = modifier3.mo2732j0(f19451b);
            zMo14935p = composerMo14944y.mo14935p(function3);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12454b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12454b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function3.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0, 4, null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12454b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM5476v7 = SizeKt.m5476v(SemanticsModifierKt.m21747c(modifierMo2732j6, true, (Function1) objMo14909L3), f19452c, f19453d);
            if ((57344 & i6) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((458752 & i6) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            zMo14935p2 = z6 | z5 | composerMo14944y.mo14935p(function3) | ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && composerMo14944y.mo14935p(function2)) || (i6 & 1572864) == 1048576);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                final int i118 = iM12401l;
                final float f16 = fM12400k;
                final long j1111 = jM12402m;
                final long j1112 = jM12399j;
                final Function1 function16 = function2;
                objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12455b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i118, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f16 : C1840Dp.m23553h(f16 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        float fFloatValue = ((Number) function3.invoke()).floatValue();
                        float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                        if (fMin <= 1.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j1111, fM17535g, i118);
                        }
                        ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j1112, fM17535g, i118);
                        function16.invoke(drawScope);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12455b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                final int i119 = iM12401l;
                final float f17 = fM12400k;
                final long j1113 = jM12402m;
                final long j1114 = jM12399j;
                final Function1 function17 = function2;
                objMo14909L4 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12455b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i119, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f17 : C1840Dp.m23553h(f17 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        float fFloatValue = ((Number) function3.invoke()).floatValue();
                        float fMin = fFloatValue + Math.min(fFloatValue, fM23553h);
                        if (fMin <= 1.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, fMin, 1.0f, j1113, fM17535g, i119);
                        }
                        ProgressIndicatorKt.m12406C(drawScope, 0.0f, fFloatValue, j1114, fM17535g, i119);
                        function17.invoke(drawScope);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12455b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            CanvasKt.m3938b(modifierM5476v7, (Function1) objMo14909L4, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function4 = function2;
            f4 = fM12400k;
            i12 = iM12401l;
            j5 = jM12399j;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final long j1115 = jM12402m;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12456b(Composer composer2, int i1110) {
                    ProgressIndicatorKt.m12414h(function0, modifier7, j5, j1115, i12, f4, function4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12456b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ void m12415i(Modifier modifier, long j3, long j4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM12399j;
        long jM12402m;
        Modifier modifier3;
        long j5;
        Composer composerMo14944y = composer.mo14944y(585576195);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            jM12399j = j3;
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14941v(jM12399j)) ? 32 : 16;
        } else {
            jM12399j = j3;
        }
        if ((i3 & 384) == 0) {
            jM12402m = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM12402m)) ? 256 : 128;
        } else {
            jM12402m = j4;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            j5 = jM12399j;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                modifier3 = modifier2;
            }
            int i7 = i5;
            j5 = jM12399j;
            long j6 = jM12402m;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(585576195, i7, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:421)");
            }
            m12419m(modifier3, j5, j6, ProgressIndicatorDefaults.f19441a.m12401l(), 0.0f, composerMo14944y, (i7 & 14) | 3072 | (i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i7 & 896), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12402m = j6;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final long j7 = j5;
            final long j8 = jM12402m;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12452b(Composer composer2, int i8) {
                    ProgressIndicatorKt.m12415i(modifier4, j7, j8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12452b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0 A[PHI: r3 r6 r9 r11
      0x00c0: PHI (r3v21 int) = (r3v16 int), (r3v22 int), (r3v23 int) binds: [B:81:0x00e4, B:70:0x00bc, B:71:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r6v6 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:81:0x00e4, B:70:0x00bc, B:71:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r9v7 long) = (r9v2 long), (r9v1 long), (r9v1 long) binds: [B:81:0x00e4, B:70:0x00bc, B:71:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r11v5 long) = (r11v2 long), (r11v1 long), (r11v1 long) binds: [B:81:0x00e4, B:70:0x00bc, B:71:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX INFO: renamed from: j */
    public static final void m12416j(final float f3, Modifier modifier, long j3, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM12399j;
        long jM12402m;
        int i7;
        int i8;
        int i9;
        int iM12401l;
        long j5;
        long j6;
        boolean z2;
        Object objMo14909L;
        final int i10;
        final long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        Composer composerMo14944y = composer.mo14944y(905419617);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i13 = i5 & 2;
        if (i13 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                jM12399j = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM12399j)) {
                    i12 = 128;
                } else {
                    i12 = 256;
                }
                i6 |= i12;
            } else {
                jM12399j = j3;
            }
            if ((i4 & 3072) == 0) {
                jM12402m = j4;
                if ((i5 & 8) == 0 || !composerMo14944y.mo14941v(jM12402m)) {
                    i11 = 1024;
                } else {
                    i11 = C13781a.f101803n;
                }
                i6 |= i11;
            } else {
                jM12402m = j4;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i3;
                    if (composerMo14944y.mo14940u(i8)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i6 |= i9;
                }
                if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                            j5 = jM12399j;
                            j6 = jM12402m;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                        }
                        if ((i6 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(f3);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        i10 = iM12401l;
                        j7 = j5;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            i6 &= -7169;
                        }
                    }
                    j5 = jM12399j;
                    j6 = jM12402m;
                    iM12401l = i8;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                    }
                    if ((i6 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(f3);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i10 = iM12401l;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14930k();
                    j7 = jM12399j;
                    j6 = jM12402m;
                    i10 = i8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier3 = modifier2;
                    final long j8 = j6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12450b(Composer composer2, int i14) {
                            ProgressIndicatorKt.m12416j(f3, modifier3, j7, j8, i10, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12450b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            i8 = i3;
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i10 = iM12401l;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i10 = iM12401l;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier2;
                final long j9 = j6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12450b(Composer composer2, int i14) {
                        ProgressIndicatorKt.m12416j(f3, modifier4, j7, j9, i10, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12450b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            jM12399j = j3;
            if ((i5 & 4) == 0) {
                i12 = 128;
            } else {
                i12 = 128;
            }
            i6 |= i12;
        } else {
            jM12399j = j3;
        }
        if ((i4 & 3072) == 0) {
            jM12402m = j4;
            if ((i5 & 8) == 0) {
                i11 = 1024;
            } else {
                i11 = 1024;
            }
            i6 |= i11;
        } else {
            jM12402m = j4;
        }
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i3;
                if (composerMo14944y.mo14940u(i8)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i10 = iM12401l;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12399j;
                        j6 = jM12402m;
                    } else {
                        j5 = jM12399j;
                        j6 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
                }
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(f3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i10 = iM12401l;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                final long j10 = j6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12450b(Composer composer2, int i14) {
                        ProgressIndicatorKt.m12416j(f3, modifier5, j7, j10, i10, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12450b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i8 = i3;
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12399j;
                    j6 = jM12402m;
                } else {
                    j5 = jM12399j;
                    j6 = jM12402m;
                    iM12401l = i8;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12399j;
                    j6 = jM12402m;
                } else {
                    j5 = jM12399j;
                    j6 = jM12402m;
                    iM12401l = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
            }
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i10 = iM12401l;
            j7 = j5;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12399j;
                    j6 = jM12402m;
                } else {
                    j5 = jM12399j;
                    j6 = jM12402m;
                    iM12401l = i8;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12399j;
                    j6 = jM12402m;
                } else {
                    j5 = jM12399j;
                    j6 = jM12402m;
                    iM12401l = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(905419617, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)");
            }
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(f3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            m12414h((Function0) objMo14909L, modifier2, j5, j6, iM12401l, 0.0f, null, composerMo14944y, i6 & 65520, 96);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i10 = iM12401l;
            j7 = j5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier6 = modifier2;
            final long j11 = j6;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12450b(Composer composer2, int i14) {
                    ProgressIndicatorKt.m12416j(f3, modifier6, j7, j11, i10, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12450b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[PHI: r3 r4 r6 r9
      0x00c6: PHI (r3v19 int) = (r3v14 int), (r3v21 int) binds: [B:85:0x00ea, B:74:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r4v5 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v8 androidx.compose.ui.Modifier) binds: [B:85:0x00ea, B:74:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r6v10 long) = (r6v7 long), (r6v6 long) binds: [B:85:0x00ea, B:74:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r9v14 long) = (r9v3 long), (r9v2 long) binds: [B:85:0x00ea, B:74:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ void m12417k(final Function0 function0, Modifier modifier, long j3, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM12399j;
        long jM12402m;
        int i7;
        int i8;
        int i9;
        Modifier modifier3;
        int iM12401l;
        long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1796992155);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i10 = i5 & 2;
        if (i10 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if ((i5 & 4) == 0) {
                    jM12399j = j3;
                    int i11 = composerMo14944y.mo14941v(jM12399j) ? 256 : 128;
                    i6 |= i11;
                } else {
                    jM12399j = j3;
                }
                i6 |= i11;
            } else {
                jM12399j = j3;
            }
            if ((i4 & 3072) == 0) {
                if ((i5 & 8) == 0) {
                    jM12402m = j4;
                    int i12 = composerMo14944y.mo14941v(jM12402m) ? C13781a.f101803n : 1024;
                    i6 |= i12;
                } else {
                    jM12402m = j4;
                }
                i6 |= i12;
            } else {
                jM12402m = j4;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i3;
                    if (composerMo14944y.mo14940u(i8)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i6 |= i9;
                }
                if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        }
                        if ((i5 & 8) != 0) {
                            jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                            j5 = jM12402m;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                        }
                        m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        i8 = iM12401l;
                        jM12402m = j5;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            i6 &= -7169;
                        }
                        modifier3 = modifier2;
                    }
                    j5 = jM12402m;
                    iM12401l = i8;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                    }
                    m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i8 = iM12401l;
                    jM12402m = j5;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final long j6 = jM12399j;
                    final long j7 = jM12402m;
                    final int i13 = i8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12449b(Composer composer2, int i14) {
                            ProgressIndicatorKt.m12417k(function0, modifier4, j6, j7, i13, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12449b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            i8 = i3;
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                }
                m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i8 = iM12401l;
                jM12402m = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                }
                m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i8 = iM12401l;
                jM12402m = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final long j8 = jM12399j;
                final long j9 = jM12402m;
                final int i14 = i8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12449b(Composer composer2, int i15) {
                        ProgressIndicatorKt.m12417k(function0, modifier5, j8, j9, i14, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12449b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            if ((i5 & 4) == 0) {
                jM12399j = j3;
                if (composerMo14944y.mo14941v(jM12399j)) {
                }
                i6 |= i11;
            } else {
                jM12399j = j3;
            }
            i6 |= i11;
        } else {
            jM12399j = j3;
        }
        if ((i4 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                jM12402m = j4;
                if (composerMo14944y.mo14941v(jM12402m)) {
                }
                i6 |= i12;
            } else {
                jM12402m = j4;
            }
            i6 |= i12;
        } else {
            jM12402m = j4;
        }
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i3;
                if (composerMo14944y.mo14940u(i8)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                }
                m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i8 = iM12401l;
                jM12402m = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    }
                    if ((i5 & 8) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        j5 = jM12402m;
                    } else {
                        j5 = jM12402m;
                        iM12401l = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
                }
                m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i8 = iM12401l;
                jM12402m = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final long j10 = jM12399j;
                final long j11 = jM12402m;
                final int i15 = i8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12449b(Composer composer2, int i16) {
                        ProgressIndicatorKt.m12417k(function0, modifier6, j10, j11, i15, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12449b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i8 = i3;
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12402m;
                } else {
                    j5 = jM12402m;
                    iM12401l = i8;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12402m;
                } else {
                    j5 = jM12402m;
                    iM12401l = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
            }
            m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i8 = iM12401l;
            jM12402m = j5;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12402m;
                } else {
                    j5 = jM12402m;
                    iM12401l = i8;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                }
                if ((i5 & 8) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    j5 = jM12402m;
                } else {
                    j5 = jM12402m;
                    iM12401l = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1796992155, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)");
            }
            m12414h(function0, modifier3, jM12399j, j5, iM12401l, ProgressIndicatorDefaults.f19441a.m12400k(), null, composerMo14944y, (i6 & 14) | 196608 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i8 = iM12401l;
            jM12402m = j5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final long j12 = jM12399j;
            final long j13 = jM12402m;
            final int i16 = i8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12449b(Composer composer2, int i17) {
                    ProgressIndicatorKt.m12417k(function0, modifier7, j12, j13, i16, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12449b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8 A[PHI: r3 r4 r8
      0x00a8: PHI (r3v16 int) = (r3v11 int), (r3v18 int) binds: [B:70:0x00c1, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r4v5 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v8 androidx.compose.ui.Modifier) binds: [B:70:0x00c1, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r8v10 long) = (r8v2 long), (r8v1 long) binds: [B:70:0x00c1, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ void m12418l(final float f3, Modifier modifier, long j3, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM12399j;
        long j5;
        Modifier modifier3;
        long jM12402m;
        long j6;
        final long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i6;
        int i7;
        Composer composerMo14944y = composer.mo14944y(-372717133);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                jM12399j = j3;
                if ((i4 & 4) == 0 || !composerMo14944y.mo14941v(jM12399j)) {
                    i7 = 128;
                } else {
                    i7 = 256;
                }
                i5 |= i7;
            } else {
                jM12399j = j3;
            }
            if ((i3 & 3072) == 0) {
                j5 = j4;
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(j5)) {
                    i6 = 1024;
                } else {
                    i6 = C13781a.f101803n;
                }
                i5 |= i6;
            } else {
                j5 = j4;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        j6 = jM12399j;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-372717133, i5, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:406)");
                    }
                    m12416j(f3, modifier3, j6, jM12402m, ProgressIndicatorDefaults.f19441a.m12401l(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM12399j = j6;
                    j7 = jM12402m;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    modifier3 = modifier2;
                }
                j6 = jM12399j;
                jM12402m = j5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-372717133, i5, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:406)");
                }
                m12416j(f3, modifier3, j6, jM12402m, ProgressIndicatorDefaults.f19441a.m12401l(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM12399j = j6;
                j7 = jM12402m;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j8 = jM12399j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$11
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12451b(Composer composer2, int i9) {
                        ProgressIndicatorKt.m12418l(f3, modifier4, j8, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12451b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            jM12399j = j3;
            if ((i4 & 4) == 0) {
                i7 = 128;
            } else {
                i7 = 128;
            }
            i5 |= i7;
        } else {
            jM12399j = j3;
        }
        if ((i3 & 3072) == 0) {
            j5 = j4;
            if ((i4 & 8) == 0) {
                i6 = 1024;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        } else {
            j5 = j4;
        }
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    j6 = jM12399j;
                } else {
                    j6 = jM12399j;
                    jM12402m = j5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    j6 = jM12399j;
                } else {
                    j6 = jM12399j;
                    jM12402m = j5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-372717133, i5, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:406)");
            }
            m12416j(f3, modifier3, j6, jM12402m, ProgressIndicatorDefaults.f19441a.m12401l(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12399j = j6;
            j7 = jM12402m;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    j6 = jM12399j;
                } else {
                    j6 = jM12399j;
                    jM12402m = j5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    j6 = jM12399j;
                } else {
                    j6 = jM12399j;
                    jM12402m = j5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-372717133, i5, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:406)");
            }
            m12416j(f3, modifier3, j6, jM12402m, ProgressIndicatorDefaults.f19441a.m12401l(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM12399j = j6;
            j7 = jM12402m;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j9 = jM12399j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12451b(Composer composer2, int i9) {
                    ProgressIndicatorKt.m12418l(f3, modifier5, j9, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12451b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0241  */
    /* JADX WARN: Code duplicated, block: B:108:0x0256  */
    /* JADX WARN: Code duplicated, block: B:110:0x025c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0277  */
    /* JADX WARN: Code duplicated, block: B:118:0x027f  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x022a  */
    /* JADX WARN: Code duplicated, block: B:97:0x022c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public static final void m12419m(Modifier modifier, long j3, long j4, int i3, float f3, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        long jM12399j;
        long jM12402m;
        int iM12401l;
        int i7;
        final float fM12400k;
        int i8;
        Modifier modifier3;
        final State stateM3397a;
        final State stateM3397a2;
        final State stateM3397a3;
        final State stateM3397a4;
        boolean z2;
        boolean z3;
        boolean zMo14935p;
        Object objMo14909L;
        final long j5;
        final int i9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(567589233);
        int i10 = i5 & 1;
        if (i10 != 0) {
            i6 = i4 | 6;
            modifier2 = modifier;
        } else if ((i4 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i4;
        } else {
            modifier2 = modifier;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            jM12399j = j3;
            i6 |= ((i5 & 2) == 0 && composerMo14944y.mo14941v(jM12399j)) ? 32 : 16;
        } else {
            jM12399j = j3;
        }
        if ((i4 & 384) == 0) {
            jM12402m = j4;
            i6 |= ((i5 & 4) == 0 && composerMo14944y.mo14941v(jM12402m)) ? 256 : 128;
        } else {
            jM12402m = j4;
        }
        int i11 = i5 & 8;
        if (i11 == 0) {
            if ((i4 & 3072) == 0) {
                iM12401l = i3;
                i6 |= composerMo14944y.mo14940u(iM12401l) ? C13781a.f101803n : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    fM12400k = f3;
                    if (composerMo14944y.mo14939t(fM12400k)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 2) != 0) {
                            jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                            i6 &= -113;
                        }
                        if ((i5 & 4) != 0) {
                            jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                            i6 &= -897;
                        }
                        if (i11 != 0) {
                            iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                        }
                        if (i7 != 0) {
                            fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 2) != 0) {
                            i6 &= -113;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                    }
                    InfiniteTransition infiniteTransitionM3399c = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                    InfiniteRepeatableSpec infiniteRepeatableSpecM3249e = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                        /* JADX INFO: renamed from: b */
                        public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1800);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                            keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null);
                    int i12 = InfiniteTransition.f4976f;
                    int i13 = InfiniteRepeatableSpec.f4972d;
                    stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, infiniteRepeatableSpecM3249e, null, composerMo14944y, i12 | 432 | (i13 << 9), 8);
                    stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                        /* JADX INFO: renamed from: b */
                        public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1800);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                            keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i12 | 432 | (i13 << 9), 8);
                    stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                        /* JADX INFO: renamed from: b */
                        public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1800);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                            keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i12 | 432 | (i13 << 9), 8);
                    stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                        /* JADX INFO: renamed from: b */
                        public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1800);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                            keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i12 | 432 | (i13 << 9), 8);
                    Modifier modifier4 = modifier3;
                    Modifier modifierM5476v = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
                    if ((i6 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((57344 & i6) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        final int i14 = iM12401l;
                        final float f4 = fM12400k;
                        final long j6 = jM12402m;
                        final long j7 = jM12399j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12458b(DrawScope drawScope) {
                                float fM17535g = Size.m17535g(drawScope.mo18415b());
                                float fM23553h = ((StrokeCap.m18172g(i14, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f4 : C1840Dp.m23553h(f4 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                                if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                    ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j6, fM17535g, i14);
                                }
                                if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                    ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j7, fM17535g, i14);
                                }
                                if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                    ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j6, fM17535g, i14);
                                }
                                if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                    ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j7, fM17535g, i14);
                                }
                                if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                    ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j6, fM17535g, i14);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12458b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5476v, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                } else {
                    composerMo14944y.mo14930k();
                }
                j5 = jM12402m;
                i9 = iM12401l;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final long j8 = jM12399j;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12459b(Composer composer2, int i15) {
                            ProgressIndicatorKt.m12419m(modifier5, j8, j5, i9, fM12400k, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12459b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            fM12400k = f3;
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                InfiniteTransition infiniteTransitionM3399c2 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e2 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null);
                int i15 = InfiniteTransition.f4976f;
                int i16 = InfiniteRepeatableSpec.f4972d;
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 1.0f, infiniteRepeatableSpecM3249e2, null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                Modifier modifier6 = modifier3;
                Modifier modifierM5476v2 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((57344 & i6) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final int i17 = iM12401l;
                    final float f5 = fM12400k;
                    final long j9 = jM12402m;
                    final long j10 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i17, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f5 : C1840Dp.m23553h(f5 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j9, fM17535g, i17);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j10, fM17535g, i17);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j9, fM17535g, i17);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j10, fM17535g, i17);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j9, fM17535g, i17);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final int i18 = iM12401l;
                    final float f6 = fM12400k;
                    final long j11 = jM12402m;
                    final long j12 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i18, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f6 : C1840Dp.m23553h(f6 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j11, fM17535g, i18);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j12, fM17535g, i18);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j11, fM17535g, i18);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j12, fM17535g, i18);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j11, fM17535g, i18);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5476v2, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier6;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                InfiniteTransition infiniteTransitionM3399c3 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e3 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null);
                int i19 = InfiniteTransition.f4976f;
                int i110 = InfiniteRepeatableSpec.f4972d;
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 1.0f, infiniteRepeatableSpecM3249e3, null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
                stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
                Modifier modifier7 = modifier3;
                Modifier modifierM5476v3 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((57344 & i6) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final int i111 = iM12401l;
                    final float f7 = fM12400k;
                    final long j13 = jM12402m;
                    final long j14 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i111, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f7 : C1840Dp.m23553h(f7 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j13, fM17535g, i111);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j14, fM17535g, i111);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j13, fM17535g, i111);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j14, fM17535g, i111);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j13, fM17535g, i111);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final int i112 = iM12401l;
                    final float f8 = fM12400k;
                    final long j15 = jM12402m;
                    final long j16 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i112, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f8 : C1840Dp.m23553h(f8 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j15, fM17535g, i112);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j16, fM17535g, i112);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j15, fM17535g, i112);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j16, fM17535g, i112);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j15, fM17535g, i112);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5476v3, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier7;
            }
            j5 = jM12402m;
            i9 = iM12401l;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                final long j17 = jM12399j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12459b(Composer composer2, int i113) {
                        ProgressIndicatorKt.m12419m(modifier8, j17, j5, i9, fM12400k, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12459b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        iM12401l = i3;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                fM12400k = f3;
                if (composerMo14944y.mo14939t(fM12400k)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i6 |= i8;
            }
            if ((i6 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                InfiniteTransition infiniteTransitionM3399c4 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e4 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null);
                int i113 = InfiniteTransition.f4976f;
                int i114 = InfiniteRepeatableSpec.f4972d;
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 1.0f, infiniteRepeatableSpecM3249e4, null, composerMo14944y, i113 | 432 | (i114 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i113 | 432 | (i114 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i113 | 432 | (i114 << 9), 8);
                stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i113 | 432 | (i114 << 9), 8);
                Modifier modifier9 = modifier3;
                Modifier modifierM5476v4 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((57344 & i6) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final int i115 = iM12401l;
                    final float f9 = fM12400k;
                    final long j18 = jM12402m;
                    final long j19 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i115, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f9 : C1840Dp.m23553h(f9 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j18, fM17535g, i115);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j19, fM17535g, i115);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j18, fM17535g, i115);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j19, fM17535g, i115);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j18, fM17535g, i115);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final int i116 = iM12401l;
                    final float f10 = fM12400k;
                    final long j110 = jM12402m;
                    final long j111 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i116, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f10 : C1840Dp.m23553h(f10 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j110, fM17535g, i116);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j111, fM17535g, i116);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j110, fM17535g, i116);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j111, fM17535g, i116);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j110, fM17535g, i116);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5476v4, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier9;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                        i6 &= -113;
                    }
                    if ((i5 & 4) != 0) {
                        jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                        i6 &= -897;
                    }
                    if (i11 != 0) {
                        iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                    }
                    if (i7 != 0) {
                        fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                InfiniteTransition infiniteTransitionM3399c5 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e5 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null);
                int i117 = InfiniteTransition.f4976f;
                int i118 = InfiniteRepeatableSpec.f4972d;
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 1.0f, infiniteRepeatableSpecM3249e5, null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    /* JADX INFO: renamed from: b */
                    public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c5, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    /* JADX INFO: renamed from: b */
                    public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1800);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                        keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i117 | 432 | (i118 << 9), 8);
                Modifier modifier10 = modifier3;
                Modifier modifierM5476v5 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((57344 & i6) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final int i119 = iM12401l;
                    final float f11 = fM12400k;
                    final long j112 = jM12402m;
                    final long j113 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i119, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f11 : C1840Dp.m23553h(f11 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j112, fM17535g, i119);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j113, fM17535g, i119);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j112, fM17535g, i119);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j113, fM17535g, i119);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j112, fM17535g, i119);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final int i1110 = iM12401l;
                    final float f12 = fM12400k;
                    final long j114 = jM12402m;
                    final long j115 = jM12399j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12458b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            float fM23553h = ((StrokeCap.m18172g(i1110, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f12 : C1840Dp.m23553h(f12 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                            if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j114, fM17535g, i1110);
                            }
                            if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j115, fM17535g, i1110);
                            }
                            if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j114, fM17535g, i1110);
                            }
                            if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                                ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j115, fM17535g, i1110);
                            }
                            if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                                ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j114, fM17535g, i1110);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12458b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5476v5, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier10;
            }
            j5 = jM12402m;
            i9 = iM12401l;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier2;
                final long j116 = jM12399j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12459b(Composer composer2, int i1111) {
                        ProgressIndicatorKt.m12419m(modifier11, j116, j5, i9, fM12400k, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12459b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        fM12400k = f3;
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i11 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                }
                if (i7 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i11 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                }
                if (i7 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
            }
            InfiniteTransition infiniteTransitionM3399c6 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e6 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                /* JADX INFO: renamed from: b */
                public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null);
            int i1111 = InfiniteTransition.f4976f;
            int i1112 = InfiniteRepeatableSpec.f4972d;
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 1.0f, infiniteRepeatableSpecM3249e6, null, composerMo14944y, i1111 | 432 | (i1112 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                /* JADX INFO: renamed from: b */
                public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1111 | 432 | (i1112 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                /* JADX INFO: renamed from: b */
                public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1111 | 432 | (i1112 << 9), 8);
            stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c6, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                /* JADX INFO: renamed from: b */
                public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1111 | 432 | (i1112 << 9), 8);
            Modifier modifier12 = modifier3;
            Modifier modifierM5476v6 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
            if ((i6 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((57344 & i6) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                final int i1113 = iM12401l;
                final float f13 = fM12400k;
                final long j117 = jM12402m;
                final long j118 = jM12399j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12458b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i1113, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f13 : C1840Dp.m23553h(f13 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j117, fM17535g, i1113);
                        }
                        if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j118, fM17535g, i1113);
                        }
                        if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j117, fM17535g, i1113);
                        }
                        if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j118, fM17535g, i1113);
                        }
                        if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j117, fM17535g, i1113);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12458b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final int i1114 = iM12401l;
                final float f14 = fM12400k;
                final long j119 = jM12402m;
                final long j1110 = jM12399j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12458b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i1114, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f14 : C1840Dp.m23553h(f14 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j119, fM17535g, i1114);
                        }
                        if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j1110, fM17535g, i1114);
                        }
                        if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j119, fM17535g, i1114);
                        }
                        if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j1110, fM17535g, i1114);
                        }
                        if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j119, fM17535g, i1114);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12458b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5476v6, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier12;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i11 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                }
                if (i7 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    jM12399j = ProgressIndicatorDefaults.f19441a.m12399j(composerMo14944y, 6);
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM12402m = ProgressIndicatorDefaults.f19441a.m12402m(composerMo14944y, 6);
                    i6 &= -897;
                }
                if (i11 != 0) {
                    iM12401l = ProgressIndicatorDefaults.f19441a.m12401l();
                }
                if (i7 != 0) {
                    fM12400k = ProgressIndicatorDefaults.f19441a.m12400k();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(567589233, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
            }
            InfiniteTransition infiniteTransitionM3399c7 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e7 = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                /* JADX INFO: renamed from: b */
                public final void m12462b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f19455f);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12462b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null);
            int i1115 = InfiniteTransition.f4976f;
            int i1116 = InfiniteRepeatableSpec.f4972d;
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 1.0f, infiniteRepeatableSpecM3249e7, null, composerMo14944y, i1115 | 432 | (i1116 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                /* JADX INFO: renamed from: b */
                public final void m12463b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f19456g);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12463b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1115 | 432 | (i1116 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                /* JADX INFO: renamed from: b */
                public final void m12464b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f19457h);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12464b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1115 | 432 | (i1116 << 9), 8);
            stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c7, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                /* JADX INFO: renamed from: b */
                public final void m12465b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f19458i);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12465b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i1115 | 432 | (i1116 << 9), 8);
            Modifier modifier13 = modifier3;
            Modifier modifierM5476v7 = SizeKt.m5476v(ProgressSemanticsKt.m4197a(modifier3.mo2732j0(f19451b)), f19452c, f19453d);
            if ((i6 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((57344 & i6) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14935p = z3 | z2 | composerMo14944y.mo14935p(stateM3397a) | ((((i6 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(jM12402m)) || (i6 & 384) == 256) | composerMo14944y.mo14935p(stateM3397a2) | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(jM12399j)) || (i6 & 48) == 32) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                final int i1117 = iM12401l;
                final float f15 = fM12400k;
                final long j1111 = jM12402m;
                final long j1112 = jM12399j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12458b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i1117, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f15 : C1840Dp.m23553h(f15 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j1111, fM17535g, i1117);
                        }
                        if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j1112, fM17535g, i1117);
                        }
                        if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j1111, fM17535g, i1117);
                        }
                        if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j1112, fM17535g, i1117);
                        }
                        if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j1111, fM17535g, i1117);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12458b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final int i1118 = iM12401l;
                final float f16 = fM12400k;
                final long j1113 = jM12402m;
                final long j1114 = jM12399j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12458b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        float fM23553h = ((StrokeCap.m18172g(i1118, StrokeCap.INSTANCE.m18176a()) || Size.m17535g(drawScope.mo18415b()) > Size.m17537i(drawScope.mo18415b())) ? f16 : C1840Dp.m23553h(f16 + drawScope.mo4395z0(fM17535g))) / drawScope.mo4395z0(Size.m17537i(drawScope.mo18415b()));
                        if (((Number) stateM3397a.getValue()).floatValue() < 1.0f - fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a.getValue()).floatValue() + fM23553h : 0.0f, 1.0f, j1113, fM17535g, i1118);
                        }
                        if (((Number) stateM3397a.getValue()).floatValue() - ((Number) stateM3397a2.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a.getValue()).floatValue(), ((Number) stateM3397a2.getValue()).floatValue(), j1114, fM17535g, i1118);
                        }
                        if (((Number) stateM3397a2.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue() > 0.0f ? ((Number) stateM3397a3.getValue()).floatValue() + fM23553h : 0.0f, ((Number) stateM3397a2.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a2.getValue()).floatValue() - fM23553h : 1.0f, j1113, fM17535g, i1118);
                        }
                        if (((Number) stateM3397a3.getValue()).floatValue() - ((Number) stateM3397a4.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m12406C(drawScope, ((Number) stateM3397a3.getValue()).floatValue(), ((Number) stateM3397a4.getValue()).floatValue(), j1114, fM17535g, i1118);
                        }
                        if (((Number) stateM3397a4.getValue()).floatValue() > fM23553h) {
                            ProgressIndicatorKt.m12406C(drawScope, 0.0f, ((Number) stateM3397a4.getValue()).floatValue() < 1.0f ? ((Number) stateM3397a4.getValue()).floatValue() - fM23553h : 1.0f, j1113, fM17535g, i1118);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12458b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5476v7, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier13;
        }
        j5 = jM12402m;
        i9 = iM12401l;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier14 = modifier2;
            final long j1115 = jM12399j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12459b(Composer composer2, int i1119) {
                    ProgressIndicatorKt.m12419m(modifier14, j1115, j5, i9, fM12400k, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12459b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final void m12431y(DrawScope drawScope, float f3, float f4, long j3, Stroke stroke) {
        float f5 = 2;
        float width = stroke.getWidth() / f5;
        float fM17537i = Size.m17537i(drawScope.mo18415b()) - (f5 * width);
        DrawScope.CC.m18463e(drawScope, j3, f3, f4, false, OffsetKt.m17475a(width, width), androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17537i), 0.0f, stroke, null, 0, 832, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final void m12432z(DrawScope drawScope, long j3, Stroke stroke) {
        m12431y(drawScope, 0.0f, 360.0f, j3, stroke);
    }
}
