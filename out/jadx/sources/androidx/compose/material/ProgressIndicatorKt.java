package androidx.compose.material;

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
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Color;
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
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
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
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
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
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001aD\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a8\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a0\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a>\u0010\u0018\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a.\u0010\u001a\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aN\u0010\u001d\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001c2\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aD\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001c2\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a8\u0010!\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a0\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a6\u0010)\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a&\u0010+\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a6\u0010-\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010*\u001a>\u0010.\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00100\"\u0014\u00102\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00100\"\u0014\u00103\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00100\"\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00105\"\u0014\u00108\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u0010:\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105\"\u0014\u0010<\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105\"\u0014\u0010>\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G²\u0006\f\u0010?\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "O", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", NotificationCompat.CATEGORY_PROGRESS, "modifier", "Landroidx/compose/ui/graphics/Color;", "color", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/StrokeCap;", "strokeCap", "", CampaignEx.JSON_KEY_AD_K, "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "l", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "j", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "startFraction", "endFraction", "strokeWidth", "M", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", "N", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFI)V", "Landroidx/compose/ui/unit/Dp;", "a", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "c", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "startAngle", "sweep", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "stroke", "I", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "J", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "K", "L", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "F", "LinearIndicatorHeight", "LinearIndicatorWidth", "CircularIndicatorDiameter", "Landroidx/compose/animation/core/CubicBezierEasing;", "Landroidx/compose/animation/core/CubicBezierEasing;", "FirstLineHeadEasing", "e", "FirstLineTailEasing", "f", "SecondLineHeadEasing", "g", "SecondLineTailEasing", "h", "CircularEasing", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "", "currentRotation", "baseRotation", "endAngle", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ProgressIndicatorKt {

    /* JADX INFO: renamed from: a */
    private static final float f13793a = ProgressIndicatorDefaults.f13790a.m9905a();

    /* JADX INFO: renamed from: b */
    private static final float f13794b = C1840Dp.m23553h(PsExtractor.VIDEO_STREAM_MASK);

    /* JADX INFO: renamed from: c */
    private static final float f13795c = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: d */
    private static final CubicBezierEasing f13796d = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);

    /* JADX INFO: renamed from: e */
    private static final CubicBezierEasing f13797e = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: f */
    private static final CubicBezierEasing f13798f = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: renamed from: g */
    private static final CubicBezierEasing f13799g = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: h */
    private static final CubicBezierEasing f13800h = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: I */
    private static final void m9914I(DrawScope drawScope, float f3, float f4, long j3, Stroke stroke) {
        float f5 = 2;
        float width = stroke.getWidth() / f5;
        float fM17537i = Size.m17537i(drawScope.mo18415b()) - (f5 * width);
        DrawScope.CC.m18463e(drawScope, j3, f3, f4, false, OffsetKt.m17475a(width, width), SizeKt.m17544a(fM17537i, fM17537i), 0.0f, stroke, null, 0, 832, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final void m9915J(DrawScope drawScope, long j3, Stroke stroke) {
        m9914I(drawScope, 0.0f, 360.0f, j3, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final void m9916K(DrawScope drawScope, float f3, float f4, long j3, Stroke stroke) {
        m9914I(drawScope, f3, f4, j3, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final void m9917L(DrawScope drawScope, float f3, float f4, float f5, long j3, Stroke stroke) {
        m9914I(drawScope, f3 + (StrokeCap.m18172g(stroke.getCap(), StrokeCap.INSTANCE.m18176a()) ? 0.0f : ((f4 / C1840Dp.m23553h(f13795c / 2)) * 57.29578f) / 2.0f), Math.max(f5, 0.1f), j3, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final void m9918M(DrawScope drawScope, float f3, float f4, long j3, float f5, int i3) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final void m9919N(DrawScope drawScope, long j3, float f3, int i3) {
        m9918M(drawScope, 0.0f, 1.0f, j3, f3, i3);
    }

    /* JADX INFO: renamed from: O */
    public static final Modifier m9920O(Modifier modifier) {
        final float fM23553h = C1840Dp.m23553h(10);
        return PaddingKt.m5393k(SemanticsModifierKt.m21747c(LayoutModifierKt.m19681a(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final MeasureResult m9965b(MeasureScope measureScope, Measurable measurable, long j3) {
                final int iMo4391b1 = measureScope.mo4391b1(fM23553h);
                int i3 = iMo4391b1 * 2;
                final Placeable placeableMo19637f0 = measurable.mo19637f0(ConstraintsKt.m23544o(j3, 0, i3));
                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight() - i3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9966b(Placeable.PlacementScope placementScope) {
                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, -iMo4391b1, 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9966b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m9965b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        }), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$2
            /* JADX INFO: renamed from: b */
            public final void m9967b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9967b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }), 0.0f, fM23553h, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x0182  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184  */
    /* JADX WARN: Code duplicated, block: B:112:0x0193  */
    /* JADX WARN: Code duplicated, block: B:114:0x0199  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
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
    /* JADX INFO: renamed from: a */
    public static final void m9921a(final float f3, Modifier modifier, long j3, float f4, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM9416j;
        int i7;
        float fM9905a;
        int i8;
        int i9;
        long jM17841e;
        int i10;
        int iM18176a;
        float f5;
        final Stroke stroke;
        boolean z2;
        boolean z3;
        Object objMo14909L;
        final long j5;
        final int i11;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        int i13;
        Composer composerMo14944y = composer.mo14944y(1746618448);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i4;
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
                jM9416j = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM9416j)) {
                    i13 = 128;
                } else {
                    i13 = 256;
                }
                i6 |= i13;
            } else {
                jM9416j = j3;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    fM9905a = f4;
                    if (composerMo14944y.mo14939t(fM9905a)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i4 & 24576) == 0) {
                        jM17841e = j4;
                        if (composerMo14944y.mo14941v(jM17841e)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i6 |= i10;
                    }
                    if ((i4 & 196608) == 0) {
                        iM18176a = i3;
                        if ((i5 & 32) == 0 || !composerMo14944y.mo14940u(iM18176a)) {
                            i12 = 65536;
                        } else {
                            i12 = 131072;
                        }
                        i6 |= i12;
                    } else {
                        iM18176a = i3;
                    }
                    if ((i6 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                                i6 &= -897;
                            }
                            if (i7 != 0) {
                                fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                            }
                            if (i9 != 0) {
                                jM17841e = Color.INSTANCE.m17841e();
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                                iM18176a = StrokeCap.INSTANCE.m18176a();
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                        }
                        f5 = f3 >= 0.0f ? f3 : 0.0f;
                        if (f5 > 1.0f) {
                            f5 = 1.0f;
                        }
                        stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                        Modifier modifierM5474t = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                        boolean zMo14939t = composerMo14944y.mo14939t(f5);
                        boolean z4 = true;
                        if ((57344 & i6) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N = z2 | zMo14939t | composerMo14944y.mo14911N(stroke);
                        if ((((i6 & 896) ^ 384) > 256 || !composerMo14944y.mo14941v(jM9416j)) && (i6 & 384) != 256) {
                        }
                        z3 = zMo14911N | z4;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                            final float f6 = f5;
                            final long j7 = jM17841e;
                            final long j8 = jM9416j;
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9947b(DrawScope drawScope) {
                                    float f7 = f6 * 360.0f;
                                    ProgressIndicatorKt.m9915J(drawScope, j7, stroke);
                                    ProgressIndicatorKt.m9916K(drawScope, 270.0f, f7, j8, stroke);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9947b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                    }
                    j5 = jM9416j;
                    i11 = iM18176a;
                    j6 = jM17841e;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier3 = modifier2;
                        final float f7 = fM9905a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9948b(Composer composer2, int i15) {
                                ProgressIndicatorKt.m9921a(f3, modifier3, j5, f7, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9948b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                jM17841e = j4;
                if ((i4 & 196608) == 0) {
                    iM18176a = i3;
                    if ((i5 & 32) == 0) {
                        i12 = 65536;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                } else {
                    iM18176a = i3;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t2 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t2 = composerMo14944y.mo14939t(f5);
                    boolean z5 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N2 = z2 | zMo14939t2 | composerMo14944y.mo14911N(stroke);
                    z5 = ((i6 & 896) ^ 384) > 256 ? false : false;
                    z3 = zMo14911N2 | z5;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f8 = f5;
                        final long j9 = jM17841e;
                        final long j10 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f9 = f8 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j9, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f9, j10, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f9 = f5;
                        final long j11 = jM17841e;
                        final long j12 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f10 = f9 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j11, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f10, j12, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t2, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t3 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t3 = composerMo14944y.mo14939t(f5);
                    boolean z6 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N3 = z2 | zMo14939t3 | composerMo14944y.mo14911N(stroke);
                    if (((i6 & 896) ^ 384) > 256) {
                    }
                    z3 = zMo14911N3 | z6;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f10 = f5;
                        final long j13 = jM17841e;
                        final long j14 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f11 = f10 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j13, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f11, j14, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f11 = f5;
                        final long j15 = jM17841e;
                        final long j16 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f12 = f11 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j15, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f12, j16, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t3, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                j5 = jM9416j;
                i11 = iM18176a;
                j6 = jM17841e;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final float f12 = fM9905a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9948b(Composer composer2, int i15) {
                            ProgressIndicatorKt.m9921a(f3, modifier4, j5, f12, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9948b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            fM9905a = f4;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    jM17841e = j4;
                    if (composerMo14944y.mo14941v(jM17841e)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i4 & 196608) == 0) {
                    iM18176a = i3;
                    if ((i5 & 32) == 0) {
                        i12 = 65536;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                } else {
                    iM18176a = i3;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t4 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t4 = composerMo14944y.mo14939t(f5);
                    boolean z7 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N4 = z2 | zMo14939t4 | composerMo14944y.mo14911N(stroke);
                    if (((i6 & 896) ^ 384) > 256) {
                    }
                    z3 = zMo14911N4 | z7;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f13 = f5;
                        final long j17 = jM17841e;
                        final long j18 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f14 = f13 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j17, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f14, j18, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f14 = f5;
                        final long j19 = jM17841e;
                        final long j110 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f15 = f14 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j19, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f15, j110, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t4, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t5 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t5 = composerMo14944y.mo14939t(f5);
                    boolean z8 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N5 = z2 | zMo14939t5 | composerMo14944y.mo14911N(stroke);
                    if (((i6 & 896) ^ 384) > 256) {
                    }
                    z3 = zMo14911N5 | z8;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f15 = f5;
                        final long j111 = jM17841e;
                        final long j112 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f16 = f15 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j111, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f16, j112, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f16 = f5;
                        final long j113 = jM17841e;
                        final long j114 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f17 = f16 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j113, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f17, j114, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t5, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                j5 = jM9416j;
                i11 = iM18176a;
                j6 = jM17841e;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final float f17 = fM9905a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9948b(Composer composer2, int i15) {
                            ProgressIndicatorKt.m9921a(f3, modifier5, j5, f17, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9948b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            jM17841e = j4;
            if ((i4 & 196608) == 0) {
                iM18176a = i3;
                if ((i5 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            } else {
                iM18176a = i3;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t6 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t6 = composerMo14944y.mo14939t(f5);
                boolean z9 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N6 = z2 | zMo14939t6 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N6 | z9;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f18 = f5;
                    final long j115 = jM17841e;
                    final long j116 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f19 = f18 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j115, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f19, j116, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f19 = f5;
                    final long j117 = jM17841e;
                    final long j118 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f110 = f19 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j117, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f110, j118, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t6, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t7 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t7 = composerMo14944y.mo14939t(f5);
                boolean z10 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N7 = z2 | zMo14939t7 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N7 | z10;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f110 = f5;
                    final long j119 = jM17841e;
                    final long j1110 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f111 = f110 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j119, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f111, j1110, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f111 = f5;
                    final long j1111 = jM17841e;
                    final long j1112 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f112 = f111 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j1111, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f112, j1112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t7, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            j5 = jM9416j;
            i11 = iM18176a;
            j6 = jM17841e;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final float f112 = fM9905a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9948b(Composer composer2, int i15) {
                        ProgressIndicatorKt.m9921a(f3, modifier6, j5, f112, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9948b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            jM9416j = j3;
            if ((i5 & 4) == 0) {
                i13 = 128;
            } else {
                i13 = 128;
            }
            i6 |= i13;
        } else {
            jM9416j = j3;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                fM9905a = f4;
                if (composerMo14944y.mo14939t(fM9905a)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    jM17841e = j4;
                    if (composerMo14944y.mo14941v(jM17841e)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i4 & 196608) == 0) {
                    iM18176a = i3;
                    if ((i5 & 32) == 0) {
                        i12 = 65536;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                } else {
                    iM18176a = i3;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t8 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t8 = composerMo14944y.mo14939t(f5);
                    boolean z11 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N8 = z2 | zMo14939t8 | composerMo14944y.mo14911N(stroke);
                    if (((i6 & 896) ^ 384) > 256) {
                    }
                    z3 = zMo14911N8 | z11;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f113 = f5;
                        final long j1113 = jM17841e;
                        final long j1114 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f114 = f113 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j1113, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f114, j1114, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f114 = f5;
                        final long j1115 = jM17841e;
                        final long j1116 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f115 = f114 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j1115, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f115, j1116, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t8, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i6 &= -897;
                        }
                        if (i7 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        }
                        if (i9 != 0) {
                            jM17841e = Color.INSTANCE.m17841e();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            iM18176a = StrokeCap.INSTANCE.m18176a();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f3 >= 0.0f) {
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                    Modifier modifierM5474t9 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                    boolean zMo14939t9 = composerMo14944y.mo14939t(f5);
                    boolean z12 = true;
                    if ((57344 & i6) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N9 = z2 | zMo14939t9 | composerMo14944y.mo14911N(stroke);
                    if (((i6 & 896) ^ 384) > 256) {
                    }
                    z3 = zMo14911N9 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        final float f115 = f5;
                        final long j1117 = jM17841e;
                        final long j1118 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f116 = f115 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j1117, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f116, j1118, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f116 = f5;
                        final long j1119 = jM17841e;
                        final long j11110 = jM9416j;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9947b(DrawScope drawScope) {
                                float f117 = f116 * 360.0f;
                                ProgressIndicatorKt.m9915J(drawScope, j1119, stroke);
                                ProgressIndicatorKt.m9916K(drawScope, 270.0f, f117, j11110, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9947b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t9, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                j5 = jM9416j;
                i11 = iM18176a;
                j6 = jM17841e;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier2;
                    final float f117 = fM9905a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9948b(Composer composer2, int i15) {
                            ProgressIndicatorKt.m9921a(f3, modifier7, j5, f117, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9948b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            jM17841e = j4;
            if ((i4 & 196608) == 0) {
                iM18176a = i3;
                if ((i5 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            } else {
                iM18176a = i3;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t10 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t10 = composerMo14944y.mo14939t(f5);
                boolean z13 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N10 = z2 | zMo14939t10 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N10 | z13;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f118 = f5;
                    final long j11111 = jM17841e;
                    final long j11112 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f119 = f118 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j11111, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f119, j11112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f119 = f5;
                    final long j11113 = jM17841e;
                    final long j11114 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1110 = f119 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j11113, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1110, j11114, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t10, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t11 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t11 = composerMo14944y.mo14939t(f5);
                boolean z14 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N11 = z2 | zMo14939t11 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N11 | z14;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f1110 = f5;
                    final long j11115 = jM17841e;
                    final long j11116 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1111 = f1110 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j11115, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1111, j11116, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1111 = f5;
                    final long j11117 = jM17841e;
                    final long j11118 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1112 = f1111 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j11117, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1112, j11118, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t11, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            j5 = jM9416j;
            i11 = iM18176a;
            j6 = jM17841e;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                final float f1112 = fM9905a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9948b(Composer composer2, int i15) {
                        ProgressIndicatorKt.m9921a(f3, modifier8, j5, f1112, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9948b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        fM9905a = f4;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i4 & 24576) == 0) {
                jM17841e = j4;
                if (composerMo14944y.mo14941v(jM17841e)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i6 |= i10;
            }
            if ((i4 & 196608) == 0) {
                iM18176a = i3;
                if ((i5 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            } else {
                iM18176a = i3;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t12 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t12 = composerMo14944y.mo14939t(f5);
                boolean z15 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N12 = z2 | zMo14939t12 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N12 | z15;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f1113 = f5;
                    final long j11119 = jM17841e;
                    final long j111110 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1114 = f1113 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j11119, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1114, j111110, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1114 = f5;
                    final long j111111 = jM17841e;
                    final long j111112 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1115 = f1114 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j111111, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1115, j111112, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t12, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if (i7 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i9 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f3 >= 0.0f) {
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
                Modifier modifierM5474t13 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
                boolean zMo14939t13 = composerMo14944y.mo14939t(f5);
                boolean z16 = true;
                if ((57344 & i6) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N13 = z2 | zMo14939t13 | composerMo14944y.mo14911N(stroke);
                if (((i6 & 896) ^ 384) > 256) {
                }
                z3 = zMo14911N13 | z16;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    final float f1115 = f5;
                    final long j111113 = jM17841e;
                    final long j111114 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1116 = f1115 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j111113, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1116, j111114, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1116 = f5;
                    final long j111115 = jM17841e;
                    final long j111116 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9947b(DrawScope drawScope) {
                            float f1117 = f1116 * 360.0f;
                            ProgressIndicatorKt.m9915J(drawScope, j111115, stroke);
                            ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1117, j111116, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9947b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t13, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            j5 = jM9416j;
            i11 = iM18176a;
            j6 = jM17841e;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                final float f1117 = fM9905a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9948b(Composer composer2, int i15) {
                        ProgressIndicatorKt.m9921a(f3, modifier9, j5, f1117, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9948b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        jM17841e = j4;
        if ((i4 & 196608) == 0) {
            iM18176a = i3;
            if ((i5 & 32) == 0) {
                i12 = 65536;
            } else {
                i12 = 65536;
            }
            i6 |= i12;
        } else {
            iM18176a = i3;
        }
        if ((i6 & 74899) == 74898) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i9 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i9 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
            }
            if (f3 >= 0.0f) {
            }
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
            Modifier modifierM5474t14 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
            boolean zMo14939t14 = composerMo14944y.mo14939t(f5);
            boolean z17 = true;
            if ((57344 & i6) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N14 = z2 | zMo14939t14 | composerMo14944y.mo14911N(stroke);
            if (((i6 & 896) ^ 384) > 256) {
            }
            z3 = zMo14911N14 | z17;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                final float f1118 = f5;
                final long j111117 = jM17841e;
                final long j111118 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9947b(DrawScope drawScope) {
                        float f1119 = f1118 * 360.0f;
                        ProgressIndicatorKt.m9915J(drawScope, j111117, stroke);
                        ProgressIndicatorKt.m9916K(drawScope, 270.0f, f1119, j111118, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9947b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f1119 = f5;
                final long j111119 = jM17841e;
                final long j1111110 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9947b(DrawScope drawScope) {
                        float f11110 = f1119 * 360.0f;
                        ProgressIndicatorKt.m9915J(drawScope, j111119, stroke);
                        ProgressIndicatorKt.m9916K(drawScope, 270.0f, f11110, j1111110, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9947b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t14, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i9 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if (i7 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i9 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1746618448, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
            }
            if (f3 >= 0.0f) {
            }
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9905a), 0.0f, iM18176a, 0, null, 26, null);
            Modifier modifierM5474t15 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4199c(modifier2, f5, null, 0, 6, null), f13795c);
            boolean zMo14939t15 = composerMo14944y.mo14939t(f5);
            boolean z18 = true;
            if ((57344 & i6) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N15 = z2 | zMo14939t15 | composerMo14944y.mo14911N(stroke);
            if (((i6 & 896) ^ 384) > 256) {
            }
            z3 = zMo14911N15 | z18;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                final float f11110 = f5;
                final long j1111111 = jM17841e;
                final long j1111112 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9947b(DrawScope drawScope) {
                        float f11111 = f11110 * 360.0f;
                        ProgressIndicatorKt.m9915J(drawScope, j1111111, stroke);
                        ProgressIndicatorKt.m9916K(drawScope, 270.0f, f11111, j1111112, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9947b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f11111 = f5;
                final long j1111113 = jM17841e;
                final long j1111114 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9947b(DrawScope drawScope) {
                        float f11112 = f11111 * 360.0f;
                        ProgressIndicatorKt.m9915J(drawScope, j1111113, stroke);
                        ProgressIndicatorKt.m9916K(drawScope, 270.0f, f11112, j1111114, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9947b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t15, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        j5 = jM9416j;
        i11 = iM18176a;
        j6 = jM17841e;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier10 = modifier2;
            final float f11112 = fM9905a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9948b(Composer composer2, int i15) {
                    ProgressIndicatorKt.m9921a(f3, modifier10, j5, f11112, j6, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9948b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0292  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca A[PHI: r2 r5 r9 r11 r14
      0x00ca: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v8 androidx.compose.ui.Modifier) binds: [B:86:0x00fd, B:72:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r5v28 int) = (r5v13 int), (r5v30 int) binds: [B:86:0x00fd, B:72:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r9v14 long) = (r9v2 long), (r9v1 long) binds: [B:86:0x00fd, B:72:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r11v15 float) = (r11v3 float), (r11v2 float) binds: [B:86:0x00fd, B:72:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r14v16 long) = (r14v2 long), (r14v1 long) binds: [B:86:0x00fd, B:72:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x025a  */
    /* JADX WARN: Code duplicated, block: B:94:0x025e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0280  */
    /* JADX WARN: Code duplicated, block: B:98:0x0282  */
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
    /* JADX INFO: renamed from: b */
    public static final void m9922b(Modifier modifier, long j3, float f3, long j4, int i3, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        long jM9416j;
        float fM9905a;
        int i7;
        long jM17841e;
        int i8;
        int i9;
        Modifier modifier3;
        int iM18178c;
        long j5;
        final long j6;
        int i10;
        final float f4;
        final Stroke stroke;
        final State stateM3398b;
        final State stateM3397a;
        final State stateM3397a2;
        final State stateM3397a3;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objMo14909L;
        final long j7;
        final int i11;
        final float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-1119119072);
        int i13 = i5 & 1;
        if (i13 != 0) {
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
            jM9416j = j3;
            i6 |= ((i5 & 2) == 0 && composerMo14944y.mo14941v(jM9416j)) ? 32 : 16;
        } else {
            jM9416j = j3;
        }
        int i14 = i5 & 4;
        if (i14 == 0) {
            if ((i4 & 384) == 0) {
                fM9905a = f3;
                i6 |= composerMo14944y.mo14939t(fM9905a) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                i6 |= 3072;
                jM17841e = j4;
            } else {
                jM17841e = j4;
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14941v(jM17841e)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    i9 = i3;
                    if (composerMo14944y.mo14940u(i9)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i12;
                } else {
                    i9 = i3;
                }
                i12 = Segment.SIZE;
                i6 |= i12;
            } else {
                i9 = i3;
            }
            if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 2) != 0) {
                        i6 &= -113;
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    }
                    if (i14 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    if (i7 != 0) {
                        jM17841e = Color.INSTANCE.m17841e();
                    }
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                        iM18178c = StrokeCap.INSTANCE.m18178c();
                        j5 = jM9416j;
                    }
                    j6 = jM17841e;
                    i10 = i6;
                    f4 = fM9905a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1119119072, i10, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                    }
                    stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM18178c, 0, null, 26, null);
                    InfiniteTransition infiniteTransitionM3399c = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                    TwoWayConverter twoWayConverterM3697j = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                    InfiniteRepeatableSpec infiniteRepeatableSpecM3249e = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                    int i15 = InfiniteTransition.f4976f;
                    int i16 = InfiniteRepeatableSpec.f4972d;
                    stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c, 0, 5, twoWayConverterM3697j, infiniteRepeatableSpecM3249e, null, composerMo14944y, i15 | 432 | (i16 << 12), 16);
                    stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                    stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2
                        /* JADX INFO: renamed from: b */
                        public final void m9953b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1332);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f13800h);
                            keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9953b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                    stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2
                        /* JADX INFO: renamed from: b */
                        public final void m9954b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                            keyframesSpecConfig.m3412d(1332);
                            keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f13800h);
                            keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9954b((KeyframesSpec.KeyframesSpecConfig) obj);
                            return Unit.f175455a;
                        }
                    }), null, 0L, 6, null), null, composerMo14944y, i15 | 432 | (i16 << 9), 8);
                    Modifier modifierM5474t = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f13795c);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N = z2 | composerMo14944y.mo14911N(r32) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                    if ((i10 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | zMo14911N | ((((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(j5)) || (i10 & 48) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        final long j8 = j5;
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9949b(DrawScope drawScope) {
                                ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                                ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j8, stroke);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9949b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM9416j = j5;
                    j7 = j6;
                    i11 = iM18178c;
                    f5 = f4;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i5 & 2) != 0) {
                        i6 &= -113;
                    }
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                    }
                    modifier3 = modifier2;
                }
                j5 = jM9416j;
                iM18178c = i9;
                j6 = jM17841e;
                i10 = i6;
                f4 = fM9905a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1119119072, i10, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                }
                stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM18178c, 0, null, 26, null);
                InfiniteTransition infiniteTransitionM3399c2 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
                TwoWayConverter twoWayConverterM3697j2 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
                InfiniteRepeatableSpec infiniteRepeatableSpecM3249e2 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
                int i17 = InfiniteTransition.f4976f;
                int i18 = InfiniteRepeatableSpec.f4972d;
                stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c2, 0, 5, twoWayConverterM3697j2, infiniteRepeatableSpecM3249e2, null, composerMo14944y, i17 | 432 | (i18 << 12), 16);
                stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2
                    /* JADX INFO: renamed from: b */
                    public final void m9953b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f13800h);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9953b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c2, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2
                    /* JADX INFO: renamed from: b */
                    public final void m9954b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                        keyframesSpecConfig.m3412d(1332);
                        keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f13800h);
                        keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9954b((KeyframesSpec.KeyframesSpecConfig) obj);
                        return Unit.f175455a;
                    }
                }), null, 0L, 6, null), null, composerMo14944y, i17 | 432 | (i18 << 9), 8);
                Modifier modifierM5474t2 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f13795c);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N2 = z2 | composerMo14944y.mo14911N(r32) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zMo14911N2 | ((((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(j5)) || (i10 & 48) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final long j9 = j5;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9949b(DrawScope drawScope) {
                            ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                            ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j9, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9949b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final long j10 = j5;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9949b(DrawScope drawScope) {
                            ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                            ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j10, stroke);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9949b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5474t2, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9416j = j5;
                j7 = j6;
                i11 = iM18178c;
                f5 = f4;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                f5 = fM9905a;
                i11 = i9;
                j7 = jM17841e;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j11 = jM9416j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9950b(Composer composer2, int i19) {
                        ProgressIndicatorKt.m9922b(modifier4, j11, f5, j7, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9950b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        fM9905a = f3;
        i7 = i5 & 8;
        if (i7 != 0) {
            i6 |= 3072;
            jM17841e = j4;
        } else {
            jM17841e = j4;
            if ((i4 & 3072) == 0) {
                if (composerMo14944y.mo14941v(jM17841e)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
        }
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                i9 = i3;
                if (composerMo14944y.mo14940u(i9)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i12;
            } else {
                i9 = i3;
            }
            i12 = Segment.SIZE;
            i6 |= i12;
        } else {
            i9 = i3;
        }
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    i6 &= -113;
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                }
                if (i14 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i7 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18178c = StrokeCap.INSTANCE.m18178c();
                    j5 = jM9416j;
                } else {
                    j5 = jM9416j;
                    iM18178c = i9;
                }
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    i6 &= -113;
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                }
                if (i14 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i7 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18178c = StrokeCap.INSTANCE.m18178c();
                    j5 = jM9416j;
                } else {
                    j5 = jM9416j;
                    iM18178c = i9;
                }
            }
            j6 = jM17841e;
            i10 = i6;
            f4 = fM9905a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1119119072, i10, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM18178c, 0, null, 26, null);
            InfiniteTransition infiniteTransitionM3399c3 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            TwoWayConverter twoWayConverterM3697j3 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e3 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
            int i19 = InfiniteTransition.f4976f;
            int i110 = InfiniteRepeatableSpec.f4972d;
            stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c3, 0, 5, twoWayConverterM3697j3, infiniteRepeatableSpecM3249e3, null, composerMo14944y, i19 | 432 | (i110 << 12), 16);
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2
                /* JADX INFO: renamed from: b */
                public final void m9953b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f13800h);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9953b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c3, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2
                /* JADX INFO: renamed from: b */
                public final void m9954b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f13800h);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9954b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i19 | 432 | (i110 << 9), 8);
            Modifier modifierM5474t3 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f13795c);
            if ((i10 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N3 = z2 | composerMo14944y.mo14911N(r32) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
            if ((i10 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zMo14911N3 | ((((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(j5)) || (i10 & 48) == 32);
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final long j12 = j5;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9949b(DrawScope drawScope) {
                        ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                        ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j12, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9949b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final long j13 = j5;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9949b(DrawScope drawScope) {
                        ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                        ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j13, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9949b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t3, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9416j = j5;
            j7 = j6;
            i11 = iM18178c;
            f5 = f4;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    i6 &= -113;
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                }
                if (i14 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i7 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18178c = StrokeCap.INSTANCE.m18178c();
                    j5 = jM9416j;
                } else {
                    j5 = jM9416j;
                    iM18178c = i9;
                }
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 2) != 0) {
                    i6 &= -113;
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                }
                if (i14 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                }
                if (i7 != 0) {
                    jM17841e = Color.INSTANCE.m17841e();
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18178c = StrokeCap.INSTANCE.m18178c();
                    j5 = jM9416j;
                } else {
                    j5 = jM9416j;
                    iM18178c = i9;
                }
            }
            j6 = jM17841e;
            i10 = i6;
            f4 = fM9905a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1119119072, i10, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
            }
            stroke = new Stroke(((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4), 0.0f, iM18178c, 0, null, 26, null);
            InfiniteTransition infiniteTransitionM3399c4 = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            TwoWayConverter twoWayConverterM3697j4 = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e4 = AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(6660, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null);
            int i111 = InfiniteTransition.f4976f;
            int i112 = InfiniteRepeatableSpec.f4972d;
            stateM3398b = InfiniteTransitionKt.m3398b(infiniteTransitionM3399c4, 0, 5, twoWayConverterM3697j4, infiniteRepeatableSpecM3249e4, null, composerMo14944y, i111 | 432 | (i112 << 12), 16);
            stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 286.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3258n(1332, 0, EasingKt.m3363e(), 2, null), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
            stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2
                /* JADX INFO: renamed from: b */
                public final void m9953b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f13800h);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9953b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
            stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c4, 0.0f, 290.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2
                /* JADX INFO: renamed from: b */
                public final void m9954b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1332);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), TTAdConstant.STYLE_SIZE_RADIO_2_3), ProgressIndicatorKt.f13800h);
                    keyframesSpecConfig.m3408f(Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9954b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i111 | 432 | (i112 << 9), 8);
            Modifier modifierM5474t4 = androidx.compose.foundation.layout.SizeKt.m5474t(ProgressSemanticsKt.m4197a(modifier3), f13795c);
            if ((i10 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N4 = z2 | composerMo14944y.mo14911N(r32) | composerMo14944y.mo14935p(stateM3398b) | composerMo14944y.mo14935p(stateM3397a2) | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a);
            if ((i10 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zMo14911N4 | ((((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 && composerMo14944y.mo14941v(j5)) || (i10 & 48) == 32);
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final long j14 = j5;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9949b(DrawScope drawScope) {
                        ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                        ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j14, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9949b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final long j15 = j5;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9949b(DrawScope drawScope) {
                        ProgressIndicatorKt.m9915J(drawScope, j6, stroke);
                        ProgressIndicatorKt.m9917L(drawScope, ProgressIndicatorKt.m9927g(stateM3397a3) + (((ProgressIndicatorKt.m9928h(stateM3398b) * 216.0f) % 360.0f) - 90.0f) + ProgressIndicatorKt.m9925e(stateM3397a), f4, Math.abs(ProgressIndicatorKt.m9926f(stateM3397a2) - ProgressIndicatorKt.m9927g(stateM3397a3)), j15, stroke);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9949b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5474t4, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9416j = j5;
            j7 = j6;
            i11 = iM18178c;
            f5 = f4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j16 = jM9416j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9950b(Composer composer2, int i113) {
                    ProgressIndicatorKt.m9922b(modifier5, j16, f5, j7, i11, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9950b((Composer) obj, ((Number) obj2).intValue());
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
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8 A[PHI: r3 r4 r7
      0x00a8: PHI (r3v16 int) = (r3v12 int), (r3v17 int) binds: [B:68:0x00c3, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r4v5 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v7 androidx.compose.ui.Modifier) binds: [B:68:0x00c3, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r7v15 long) = (r7v7 long), (r7v6 long) binds: [B:68:0x00c3, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m9923c(final float f3, Modifier modifier, long j3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM9416j;
        int i6;
        float f5;
        int i7;
        Modifier modifier3;
        final float fM9905a;
        long j4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-409649739);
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
                    jM9416j = j3;
                    int i9 = composerMo14944y.mo14941v(jM9416j) ? 256 : 128;
                    i5 |= i9;
                } else {
                    jM9416j = j3;
                }
                i5 |= i9;
            } else {
                jM9416j = j3;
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
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                            j4 = jM9416j;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                        }
                        m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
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
                    j4 = jM9416j;
                    fM9905a = f5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                    }
                    m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    j4 = jM9416j;
                    fM9905a = f5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final long j5 = j4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9951b(Composer composer2, int i10) {
                            ProgressIndicatorKt.m9923c(f3, modifier4, j5, fM9905a, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9951b((Composer) obj, ((Number) obj2).intValue());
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                }
                m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                }
                m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final long j6 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9951b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m9923c(f3, modifier5, j6, fM9905a, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9951b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                jM9416j = j3;
                if (composerMo14944y.mo14941v(jM9416j)) {
                }
                i5 |= i9;
            } else {
                jM9416j = j3;
            }
            i5 |= i9;
        } else {
            jM9416j = j3;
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                }
                m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                        j4 = jM9416j;
                    } else {
                        j4 = jM9416j;
                        fM9905a = f5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
                }
                m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final long j7 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9951b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m9923c(f3, modifier6, j7, fM9905a, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9951b((Composer) obj, ((Number) obj2).intValue());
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
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    j4 = jM9416j;
                } else {
                    j4 = jM9416j;
                    fM9905a = f5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    j4 = jM9416j;
                } else {
                    j4 = jM9416j;
                    fM9905a = f5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
            }
            m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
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
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    j4 = jM9416j;
                } else {
                    j4 = jM9416j;
                    fM9905a = f5;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    j4 = jM9416j;
                } else {
                    j4 = jM9416j;
                    fM9905a = f5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-409649739, i5, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:443)");
            }
            m9921a(f3, modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18176a(), composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final long j8 = j4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9951b(Composer composer2, int i10) {
                    ProgressIndicatorKt.m9923c(f3, modifier7, j8, fM9905a, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9951b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b A[PHI: r2 r4 r6
      0x008b: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v7 androidx.compose.ui.Modifier) binds: [B:58:0x00aa, B:49:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r4v13 int) = (r4v10 int), (r4v14 int) binds: [B:58:0x00aa, B:49:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r6v10 long) = (r6v3 long), (r6v2 long) binds: [B:58:0x00aa, B:49:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m9924d(Modifier modifier, long j3, float f3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM9416j;
        float f4;
        Modifier modifier3;
        float fM9905a;
        int i6;
        long j4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-392089979);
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
                jM9416j = j3;
                int i8 = composerMo14944y.mo14941v(jM9416j) ? 32 : 16;
                i5 |= i8;
            } else {
                jM9416j = j3;
            }
            i5 |= i8;
        } else {
            jM9416j = j3;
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                    }
                    long j5 = jM9416j;
                    i6 = i5;
                    j4 = j5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-392089979, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:458)");
                    }
                    m9922b(modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18178c(), composerMo14944y, (i6 & 14) | 3072 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f4 = fM9905a;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                    }
                    modifier3 = modifier2;
                }
                fM9905a = f4;
                long j6 = jM9416j;
                i6 = i5;
                j4 = j6;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-392089979, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:458)");
                }
                m9922b(modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18178c(), composerMo14944y, (i6 & 14) | 3072 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM9905a;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                j4 = jM9416j;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = j4;
                final float f5 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9952b(Composer composer2, int i10) {
                        ProgressIndicatorKt.m9924d(modifier4, j7, f5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9952b((Composer) obj, ((Number) obj2).intValue());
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
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                } else {
                    fM9905a = f4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                } else {
                    fM9905a = f4;
                }
            }
            long j8 = jM9416j;
            i6 = i5;
            j4 = j8;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-392089979, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:458)");
            }
            m9922b(modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18178c(), composerMo14944y, (i6 & 14) | 3072 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM9905a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                } else {
                    fM9905a = f4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM9905a = ProgressIndicatorDefaults.f13790a.m9905a();
                } else {
                    fM9905a = f4;
                }
            }
            long j9 = jM9416j;
            i6 = i5;
            j4 = j9;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-392089979, i6, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:458)");
            }
            m9922b(modifier3, j4, fM9905a, Color.INSTANCE.m17841e(), StrokeCap.INSTANCE.m18178c(), composerMo14944y, (i6 & 14) | 3072 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM9905a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j10 = j4;
            final float f6 = f4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9952b(Composer composer2, int i10) {
                    ProgressIndicatorKt.m9924d(modifier5, j10, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9952b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final float m9925e(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m9926f(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m9927g(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final int m9928h(State state) {
        return ((Number) state.getValue()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0258  */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0202 A[PHI: r10
      0x0202: PHI (r10v19 long) = (r10v17 long), (r10v20 long) binds: [B:89:0x0200, B:85:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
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
    /* JADX INFO: renamed from: i */
    public static final void m9929i(Modifier modifier, long j3, long j4, int i3, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        long jM9416j;
        long jM17826l;
        int iM18176a;
        Modifier modifier3;
        boolean z2;
        boolean zMo14935p;
        Object objMo14909L;
        Composer composerMo14944y = composer.mo14944y(1501635280);
        int i7 = i5 & 1;
        if (i7 != 0) {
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
            jM9416j = j3;
            i6 |= ((i5 & 2) == 0 && composerMo14944y.mo14941v(jM9416j)) ? 32 : 16;
        } else {
            jM9416j = j3;
        }
        if ((i4 & 384) == 0) {
            jM17826l = j4;
            i6 |= ((i5 & 4) == 0 && composerMo14944y.mo14941v(jM17826l)) ? 256 : 128;
        } else {
            jM17826l = j4;
        }
        if ((i4 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                iM18176a = i3;
                int i8 = composerMo14944y.mo14940u(iM18176a) ? C13781a.f101803n : 1024;
                i6 |= i8;
            } else {
                iM18176a = i3;
            }
            i6 |= i8;
        } else {
            iM18176a = i3;
        }
        if ((i6 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i5 & 2) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    i6 &= -7169;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i5 & 2) != 0) {
                    i6 &= -113;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    i6 &= -7169;
                }
                modifier3 = modifier2;
            }
            long j5 = jM17826l;
            int i9 = i6;
            final long j6 = jM9416j;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1501635280, i9, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:143)");
            }
            InfiniteTransition infiniteTransitionM3399c = InfiniteTransitionKt.m3399c(null, composerMo14944y, 0, 1);
            InfiniteRepeatableSpec infiniteRepeatableSpecM3249e = AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$2
                /* JADX INFO: renamed from: b */
                public final void m9961b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 0), ProgressIndicatorKt.f13796d);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 750);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9961b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null);
            int i10 = InfiniteTransition.f4976f;
            int i11 = InfiniteRepeatableSpec.f4972d;
            boolean z3 = true;
            final State stateM3397a = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, infiniteRepeatableSpecM3249e, null, composerMo14944y, i10 | 432 | (i11 << 9), 8);
            final State stateM3397a2 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$2
                /* JADX INFO: renamed from: b */
                public final void m9962b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 333), ProgressIndicatorKt.f13797e);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1183);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9962b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i10 | 432 | (i11 << 9), 8);
            final State stateM3397a3 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$2
                /* JADX INFO: renamed from: b */
                public final void m9963b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1000), ProgressIndicatorKt.f13798f);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1567);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9963b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i10 | 432 | (i11 << 9), 8);
            final State stateM3397a4 = InfiniteTransitionKt.m3397a(infiniteTransitionM3399c, 0.0f, 1.0f, AnimationSpecKt.m3249e(AnimationSpecKt.m3250f(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$2
                /* JADX INFO: renamed from: b */
                public final void m9964b(KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
                    keyframesSpecConfig.m3412d(1800);
                    keyframesSpecConfig.m3413e(keyframesSpecConfig.m3408f(Float.valueOf(0.0f), 1267), ProgressIndicatorKt.f13799g);
                    keyframesSpecConfig.m3408f(Float.valueOf(1.0f), 1800);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9964b((KeyframesSpec.KeyframesSpecConfig) obj);
                    return Unit.f175455a;
                }
            }), null, 0L, 6, null), null, composerMo14944y, i10 | 432 | (i11 << 9), 8);
            Modifier modifierM5476v = androidx.compose.foundation.layout.SizeKt.m5476v(ProgressSemanticsKt.m4197a(m9920O(modifier3)), f13794b, f13793a);
            if (((i9 & 896) ^ 384) > 256) {
                jM17826l = j5;
                if (composerMo14944y.mo14941v(jM17826l)) {
                    z2 = true;
                }
                boolean zMo14935p2 = z2 | ((((i9 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14940u(iM18176a)) || (i9 & 3072) == 2048) | composerMo14944y.mo14935p(stateM3397a) | composerMo14944y.mo14935p(stateM3397a2);
                if ((((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 || !composerMo14944y.mo14941v(j6)) && (i9 & 48) != 32) {
                }
                zMo14935p = zMo14935p2 | z3 | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    final long j7 = jM17826l;
                    final int i12 = iM18176a;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9957b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            ProgressIndicatorKt.m9919N(drawScope, j7, fM17535g, i12);
                            if (ProgressIndicatorKt.m9933m(stateM3397a) - ProgressIndicatorKt.m9934n(stateM3397a2) > 0.0f) {
                                ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9933m(stateM3397a), ProgressIndicatorKt.m9934n(stateM3397a2), j6, fM17535g, i12);
                            }
                            if (ProgressIndicatorKt.m9935o(stateM3397a3) - ProgressIndicatorKt.m9936p(stateM3397a4) > 0.0f) {
                                ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9935o(stateM3397a3), ProgressIndicatorKt.m9936p(stateM3397a4), j6, fM17535g, i12);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9957b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5476v, (Function1) objMo14909L, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9416j = j6;
            } else {
                jM17826l = j5;
            }
            if ((i9 & 384) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14935p3 = z2 | ((((i9 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14940u(iM18176a)) || (i9 & 3072) == 2048) | composerMo14944y.mo14935p(stateM3397a) | composerMo14944y.mo14935p(stateM3397a2);
            z3 = ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 ? false : false;
            zMo14935p = zMo14935p3 | z3 | composerMo14944y.mo14935p(stateM3397a3) | composerMo14944y.mo14935p(stateM3397a4);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                final long j8 = jM17826l;
                final int i13 = iM18176a;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9957b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j8, fM17535g, i13);
                        if (ProgressIndicatorKt.m9933m(stateM3397a) - ProgressIndicatorKt.m9934n(stateM3397a2) > 0.0f) {
                            ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9933m(stateM3397a), ProgressIndicatorKt.m9934n(stateM3397a2), j6, fM17535g, i13);
                        }
                        if (ProgressIndicatorKt.m9935o(stateM3397a3) - ProgressIndicatorKt.m9936p(stateM3397a4) > 0.0f) {
                            ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9935o(stateM3397a3), ProgressIndicatorKt.m9936p(stateM3397a4), j6, fM17535g, i13);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9957b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final long j9 = jM17826l;
                final int i14 = iM18176a;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9957b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j9, fM17535g, i14);
                        if (ProgressIndicatorKt.m9933m(stateM3397a) - ProgressIndicatorKt.m9934n(stateM3397a2) > 0.0f) {
                            ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9933m(stateM3397a), ProgressIndicatorKt.m9934n(stateM3397a2), j6, fM17535g, i14);
                        }
                        if (ProgressIndicatorKt.m9935o(stateM3397a3) - ProgressIndicatorKt.m9936p(stateM3397a4) > 0.0f) {
                            ProgressIndicatorKt.m9918M(drawScope, ProgressIndicatorKt.m9935o(stateM3397a3), ProgressIndicatorKt.m9936p(stateM3397a4), j6, fM17535g, i14);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9957b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5476v, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9416j = j6;
        }
        final int i15 = iM18176a;
        final long j10 = jM17826l;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final long j11 = jM9416j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9958b(Composer composer2, int i16) {
                    ProgressIndicatorKt.m9929i(modifier4, j11, j10, i15, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9958b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ void m9930j(Modifier modifier, long j3, long j4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM9416j;
        long jM17826l;
        Modifier modifier3;
        long j5;
        Composer composerMo14944y = composer.mo14944y(-819397058);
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
            jM9416j = j3;
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14941v(jM9416j)) ? 32 : 16;
        } else {
            jM9416j = j3;
        }
        if ((i3 & 384) == 0) {
            jM17826l = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM17826l)) ? 256 : 128;
        } else {
            jM17826l = j4;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            j5 = jM9416j;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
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
            j5 = jM9416j;
            long j6 = jM17826l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-819397058, i7, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:242)");
            }
            m9929i(modifier3, j5, j6, StrokeCap.INSTANCE.m18176a(), composerMo14944y, i7 & 1022, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM17826l = j6;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final long j7 = j5;
            final long j8 = jM17826l;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9960b(Composer composer2, int i8) {
                    ProgressIndicatorKt.m9930j(modifier4, j7, j8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9960b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0151  */
    /* JADX WARN: Code duplicated, block: B:103:0x0157  */
    /* JADX WARN: Code duplicated, block: B:109:0x0166  */
    /* JADX WARN: Code duplicated, block: B:111:0x016c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0181  */
    /* JADX WARN: Code duplicated, block: B:119:0x0187  */
    /* JADX WARN: Code duplicated, block: B:125:0x0196  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01be  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    /* JADX INFO: renamed from: k */
    public static final void m9931k(final float f3, Modifier modifier, long j3, long j4, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long jM9416j;
        long jM17826l;
        int iM18176a;
        Modifier modifier3;
        float f4;
        boolean z2;
        Object objMo14909L;
        int i7;
        final int i8;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        int i10;
        int i11;
        Composer composerMo14944y = composer.mo14944y(-531984864);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i12 = i5 & 2;
        if (i12 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                jM9416j = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM9416j)) {
                    i11 = 128;
                } else {
                    i11 = 256;
                }
                i6 |= i11;
            } else {
                jM9416j = j3;
            }
            if ((i4 & 3072) == 0) {
                jM17826l = j4;
                if ((i5 & 8) == 0 || !composerMo14944y.mo14941v(jM17826l)) {
                    i10 = 1024;
                } else {
                    i10 = C13781a.f101803n;
                }
                i6 |= i10;
            } else {
                jM17826l = j4;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    iM18176a = i3;
                    if (composerMo14944y.mo14940u(iM18176a)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i9;
                } else {
                    iM18176a = i3;
                }
                i9 = Segment.SIZE;
                i6 |= i9;
            } else {
                iM18176a = i3;
            }
            if ((i6 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                        iM18176a = StrokeCap.INSTANCE.m18176a();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        i6 &= -7169;
                    }
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                    }
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-531984864, i6, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:110)");
                }
                f4 = f3 >= 0.0f ? f3 : 0.0f;
                if (f4 > 1.0f) {
                    f4 = 1.0f;
                }
                Modifier modifierM5476v = androidx.compose.foundation.layout.SizeKt.m5476v(ProgressSemanticsKt.m4199c(m9920O(modifier3), f4, null, 0, 6, null), f13794b, f13793a);
                boolean z3 = true;
                boolean zMo14939t = ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM17826l)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14940u(iM18176a)) || (i6 & 24576) == 16384) | composerMo14944y.mo14939t(f4);
                if ((((i6 & 896) ^ 384) > 256 || !composerMo14944y.mo14941v(jM9416j)) && (i6 & 384) != 256) {
                }
                z2 = zMo14939t | z3;
                objMo14909L = composerMo14944y.mo14909L();
                if (!z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    i7 = 0;
                    final long j6 = jM17826l;
                    final int i13 = iM18176a;
                    final float f5 = f4;
                    final long j7 = jM9416j;
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9955b(DrawScope drawScope) {
                            float fM17535g = Size.m17535g(drawScope.mo18415b());
                            ProgressIndicatorKt.m9919N(drawScope, j6, fM17535g, i13);
                            ProgressIndicatorKt.m9918M(drawScope, 0.0f, f5, j7, fM17535g, i13);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9955b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    i7 = 0;
                }
                CanvasKt.m3938b(modifierM5476v, (Function1) objMo14909L, composerMo14944y, i7);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            i8 = iM18176a;
            j5 = jM17826l;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j8 = jM9416j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9956b(Composer composer2, int i14) {
                        ProgressIndicatorKt.m9931k(f3, modifier4, j8, j5, i8, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9956b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            jM9416j = j3;
            if ((i5 & 4) == 0) {
                i11 = 128;
            } else {
                i11 = 128;
            }
            i6 |= i11;
        } else {
            jM9416j = j3;
        }
        if ((i4 & 3072) == 0) {
            jM17826l = j4;
            if ((i5 & 8) == 0) {
                i10 = 1024;
            } else {
                i10 = 1024;
            }
            i6 |= i10;
        } else {
            jM17826l = j4;
        }
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                iM18176a = i3;
                if (composerMo14944y.mo14940u(iM18176a)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i9;
            } else {
                iM18176a = i3;
            }
            i9 = Segment.SIZE;
            i6 |= i9;
        } else {
            iM18176a = i3;
        }
        if ((i6 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-531984864, i6, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:110)");
            }
            if (f3 >= 0.0f) {
            }
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            Modifier modifierM5476v2 = androidx.compose.foundation.layout.SizeKt.m5476v(ProgressSemanticsKt.m4199c(m9920O(modifier3), f4, null, 0, 6, null), f13794b, f13793a);
            boolean z4 = true;
            boolean zMo14939t2 = ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM17826l)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14940u(iM18176a)) || (i6 & 24576) == 16384) | composerMo14944y.mo14939t(f4);
            z4 = ((i6 & 896) ^ 384) > 256 ? false : false;
            z2 = zMo14939t2 | z4;
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                i7 = 0;
                final long j9 = jM17826l;
                final int i14 = iM18176a;
                final float f6 = f4;
                final long j10 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9955b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j9, fM17535g, i14);
                        ProgressIndicatorKt.m9918M(drawScope, 0.0f, f6, j10, fM17535g, i14);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9955b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                i7 = 0;
                final long j11 = jM17826l;
                final int i15 = iM18176a;
                final float f7 = f4;
                final long j12 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9955b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j11, fM17535g, i15);
                        ProgressIndicatorKt.m9918M(drawScope, 0.0f, f7, j12, fM17535g, i15);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9955b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5476v2, (Function1) objMo14909L, composerMo14944y, i7);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    iM18176a = StrokeCap.INSTANCE.m18176a();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-531984864, i6, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:110)");
            }
            if (f3 >= 0.0f) {
            }
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            Modifier modifierM5476v3 = androidx.compose.foundation.layout.SizeKt.m5476v(ProgressSemanticsKt.m4199c(m9920O(modifier3), f4, null, 0, 6, null), f13794b, f13793a);
            boolean z5 = true;
            boolean zMo14939t3 = ((((i6 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM17826l)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) <= 16384 && composerMo14944y.mo14940u(iM18176a)) || (i6 & 24576) == 16384) | composerMo14944y.mo14939t(f4);
            if (((i6 & 896) ^ 384) > 256) {
            }
            z2 = zMo14939t3 | z5;
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                i7 = 0;
                final long j13 = jM17826l;
                final int i16 = iM18176a;
                final float f8 = f4;
                final long j14 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9955b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j13, fM17535g, i16);
                        ProgressIndicatorKt.m9918M(drawScope, 0.0f, f8, j14, fM17535g, i16);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9955b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                i7 = 0;
                final long j15 = jM17826l;
                final int i17 = iM18176a;
                final float f9 = f4;
                final long j16 = jM9416j;
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9955b(DrawScope drawScope) {
                        float fM17535g = Size.m17535g(drawScope.mo18415b());
                        ProgressIndicatorKt.m9919N(drawScope, j15, fM17535g, i17);
                        ProgressIndicatorKt.m9918M(drawScope, 0.0f, f9, j16, fM17535g, i17);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9955b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5476v3, (Function1) objMo14909L, composerMo14944y, i7);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        i8 = iM18176a;
        j5 = jM17826l;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j17 = jM9416j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9956b(Composer composer2, int i18) {
                    ProgressIndicatorKt.m9931k(f3, modifier5, j17, j5, i8, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9956b((Composer) obj, ((Number) obj2).intValue());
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
    /* JADX WARN: Code duplicated, block: B:62:0x00a9 A[PHI: r3 r4 r5
      0x00a9: PHI (r3v15 int) = (r3v11 int), (r3v17 int) binds: [B:71:0x00c7, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r4v5 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v8 androidx.compose.ui.Modifier) binds: [B:71:0x00c7, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r5v11 long) = (r5v5 long), (r5v12 long) binds: [B:71:0x00c7, B:61:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x0112  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ void m9932l(final float f3, Modifier modifier, long j3, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long j5;
        long j6;
        Modifier modifier3;
        long jM9416j;
        long jM17826l;
        final long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i6;
        int i7;
        Composer composerMo14944y = composer.mo14944y(-850309746);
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
                j5 = j3;
                if ((i4 & 4) == 0 || !composerMo14944y.mo14941v(j5)) {
                    i7 = 128;
                } else {
                    i7 = 256;
                }
                i5 |= i7;
            } else {
                j5 = j3;
            }
            if ((i3 & 3072) == 0) {
                j6 = j4;
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i6 = 1024;
                } else {
                    i6 = C13781a.f101803n;
                }
                i5 |= i6;
            } else {
                j6 = j4;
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
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -897;
                    } else {
                        jM9416j = j5;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850309746, i5, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:228)");
                    }
                    m9931k(f3, modifier3, jM9416j, jM17826l, StrokeCap.INSTANCE.m18176a(), composerMo14944y, i5 & 8190, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j5 = jM9416j;
                    j7 = jM17826l;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    modifier3 = modifier2;
                    jM9416j = j5;
                }
                jM17826l = j6;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850309746, i5, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:228)");
                }
                m9931k(f3, modifier3, jM9416j, jM17826l, StrokeCap.INSTANCE.m18176a(), composerMo14944y, i5 & 8190, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = jM9416j;
                j7 = jM17826l;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                j7 = j6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j8 = j5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9959b(Composer composer2, int i9) {
                        ProgressIndicatorKt.m9932l(f3, modifier4, j8, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9959b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            j5 = j3;
            if ((i4 & 4) == 0) {
                i7 = 128;
            } else {
                i7 = 128;
            }
            i5 |= i7;
        } else {
            j5 = j3;
        }
        if ((i3 & 3072) == 0) {
            j6 = j4;
            if ((i4 & 8) == 0) {
                i6 = 1024;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        } else {
            j6 = j4;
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
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                } else {
                    jM9416j = j5;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM17826l = j6;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                } else {
                    jM9416j = j5;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM17826l = j6;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-850309746, i5, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:228)");
            }
            m9931k(f3, modifier3, jM9416j, jM17826l, StrokeCap.INSTANCE.m18176a(), composerMo14944y, i5 & 8190, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = jM9416j;
            j7 = jM17826l;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                } else {
                    jM9416j = j5;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM17826l = j6;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -897;
                } else {
                    jM9416j = j5;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM17826l = Color.m17826l(jM9416j, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM17826l = j6;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-850309746, i5, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:228)");
            }
            m9931k(f3, modifier3, jM9416j, jM17826l, StrokeCap.INSTANCE.m18176a(), composerMo14944y, i5 & 8190, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = jM9416j;
            j7 = jM17826l;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j9 = j5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9959b(Composer composer2, int i9) {
                    ProgressIndicatorKt.m9932l(f3, modifier5, j9, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9959b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final float m9933m(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final float m9934n(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final float m9935o(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final float m9936p(State state) {
        return ((Number) state.getValue()).floatValue();
    }
}
