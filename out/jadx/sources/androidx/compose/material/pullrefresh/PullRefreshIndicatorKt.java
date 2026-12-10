package androidx.compose.material.pullrefresh;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ElevationOverlay;
import androidx.compose.material.ElevationOverlayKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ShadowKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a>\u0010\u001c\u001a\u00020\n*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f\"\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"\"\u0014\u0010%\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001f\"\u0014\u0010&\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f\"\u0014\u0010(\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001f\"\u0014\u0010*\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001f\"\u0014\u0010,\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001f\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063²\u0006\f\u00101\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u00102\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, m150671d2 = {"", "refreshing", "Landroidx/compose/material/pullrefresh/PullRefreshState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "scale", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLandroidx/compose/material/pullrefresh/PullRefreshState;Landroidx/compose/ui/Modifier;JJZLandroidx/compose/runtime/Composer;II)V", "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material/pullrefresh/PullRefreshState;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", NotificationCompat.CATEGORY_PROGRESS, "Landroidx/compose/material/pullrefresh/ArrowValues;", "a", "(F)Landroidx/compose/material/pullrefresh/ArrowValues;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Path;", "arrow", "Landroidx/compose/ui/geometry/Rect;", "bounds", "alpha", "values", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material/pullrefresh/ArrowValues;)V", "Landroidx/compose/ui/unit/Dp;", "F", "IndicatorSize", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "SpinnerShape", "c", "ArcRadius", "StrokeWidth", "e", "ArrowWidth", "f", "ArrowHeight", "g", "Elevation", "Landroidx/compose/animation/core/TweenSpec;", "h", "Landroidx/compose/animation/core/TweenSpec;", "AlphaTween", "showElevation", "targetAlpha", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PullRefreshIndicatorKt {

    /* JADX INFO: renamed from: a */
    private static final float f15529a = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: b */
    private static final RoundedCornerShape f15530b = RoundedCornerShapeKt.m6881f();

    /* JADX INFO: renamed from: c */
    private static final float f15531c = C1840Dp.m23553h((float) 7.5d);

    /* JADX INFO: renamed from: d */
    private static final float f15532d = C1840Dp.m23553h((float) 2.5d);

    /* JADX INFO: renamed from: e */
    private static final float f15533e = C1840Dp.m23553h(10);

    /* JADX INFO: renamed from: f */
    private static final float f15534f = C1840Dp.m23553h(5);

    /* JADX INFO: renamed from: g */
    private static final float f15535g = C1840Dp.m23553h(6);

    /* JADX INFO: renamed from: h */
    private static final TweenSpec f15536h = AnimationSpecKt.m3258n(300, 0, EasingKt.m3363e(), 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final ArrowValues m10548a(float f3) {
        float fMax = (Math.max(Math.min(1.0f, f3) - 0.4f, 0.0f) * 5) / 3;
        float fAbs = Math.abs(f3) - 1.0f;
        float f4 = fAbs >= 0.0f ? fAbs : 0.0f;
        if (f4 > 2.0f) {
            f4 = 2.0f;
        }
        float fPow = (((0.4f * fMax) - 0.25f) + (f4 - (((float) Math.pow(f4, 2)) / 4))) * 0.5f;
        float f5 = 360;
        return new ArrowValues(fPow, fPow * f5, ((0.8f * fMax) + fPow) * f5, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m10549b(final PullRefreshState pullRefreshState, final long j3, final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composer3;
        Composer composerMo14944y = composer.mo14944y(-486016981);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(pullRefreshState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer3 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-486016981, i4, -1, "androidx.compose.material.pullrefresh.CircularArrowIndicator (PullRefreshIndicator.kt:134)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            Object obj = objMo14909L;
            if (objMo14909L == companion.m14946a()) {
                Path pathM17686a = AndroidPath_androidKt.m17686a();
                pathM17686a.mo17668m(PathFillType.INSTANCE.m18049a());
                composerMo14944y.mo14902E(pathM17686a);
                obj = pathM17686a;
            }
            final Path path = (Path) obj;
            boolean zMo14935p = composerMo14944y.mo14935p(pullRefreshState);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt.m15822e(new Function0<Float>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$targetAlpha$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(pullRefreshState.m10590j() < 1.0f ? 0.3f : 1.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final State stateM3212d = AnimateAsStateKt.m3212d(m10550c((State) objMo14909L2), f15536h, 0.0f, null, null, composerMo14944y, 48, 28);
            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$1
                /* JADX INFO: renamed from: b */
                public final void m10559b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m10559b((SemanticsPropertyReceiver) obj2);
                    return Unit.f175455a;
                }
            }, 1, null);
            boolean zMo14911N = composerMo14944y.mo14911N(pullRefreshState) | composerMo14944y.mo14935p(stateM3212d) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(path);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L3 == companion.m14946a()) {
                Composer composer4 = composerMo14944y;
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10560b(DrawScope drawScope) throws Throwable {
                        long j4;
                        DrawContext drawContext;
                        ArrowValues arrowValuesM10548a = PullRefreshIndicatorKt.m10548a(pullRefreshState.m10590j());
                        float fFloatValue = ((Number) stateM3212d.getValue()).floatValue();
                        float rotation = arrowValuesM10548a.getRotation();
                        long j5 = j3;
                        Path path2 = path;
                        long jMo18411E0 = drawScope.mo18411E0();
                        DrawContext drawContext2 = drawScope.getDrawContext();
                        long jMo18439b = drawContext2.mo18439b();
                        drawContext2.mo18442e().mo17556e();
                        try {
                            drawContext2.getTransform().mo18454f(rotation, jMo18411E0);
                            float fMo4383D1 = drawScope.mo4383D1(PullRefreshIndicatorKt.f15531c) + (drawScope.mo4383D1(PullRefreshIndicatorKt.f15532d) / 2.0f);
                            Rect rect = new Rect(Offset.m17462m(SizeKt.m17545b(drawScope.mo18415b())) - fMo4383D1, Offset.m17463n(SizeKt.m17545b(drawScope.mo18415b())) - fMo4383D1, Offset.m17462m(SizeKt.m17545b(drawScope.mo18415b())) + fMo4383D1, Offset.m17463n(SizeKt.m17545b(drawScope.mo18415b())) + fMo4383D1);
                            try {
                                DrawScope.CC.m18463e(drawScope, j5, arrowValuesM10548a.getStartAngle(), arrowValuesM10548a.getEndAngle() - arrowValuesM10548a.getStartAngle(), false, rect.m17501t(), rect.m17498q(), fFloatValue, new Stroke(drawScope.mo4383D1(PullRefreshIndicatorKt.f15532d), 0.0f, StrokeCap.INSTANCE.m18178c(), 0, null, 26, null), null, 0, 768, null);
                                PullRefreshIndicatorKt.m10558k(drawScope, path2, rect, j5, fFloatValue, arrowValuesM10548a);
                                drawContext2.mo18442e().mo17567p();
                                drawContext2.mo18443f(jMo18439b);
                            } catch (Throwable th) {
                                th = th;
                                drawContext = drawContext2;
                                j4 = jMo18439b;
                                drawContext.mo18442e().mo17567p();
                                drawContext.mo18443f(j4);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jMo18439b;
                            drawContext = drawContext2;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws Throwable {
                        m10560b((DrawScope) obj2);
                        return Unit.f175455a;
                    }
                };
                composer4.mo14902E(function1);
                objMo14909L3 = function1;
                composer2 = composer4;
            } else {
                composer2 = composerMo14944y;
            }
            CanvasKt.m3938b(modifierM21748d, (Function1) objMo14909L3, composer2, 0);
            composer3 = composer2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
                composer3 = composer2;
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10561b(Composer composer5, int i5) {
                    PullRefreshIndicatorKt.m10549b(pullRefreshState, j3, modifier, composer5, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m10561b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final float m10550c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0135  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:113:0x016e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0193  */
    /* JADX WARN: Code duplicated, block: B:116:0x0198  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:128:0x0200  */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:133:0x022d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0278  */
    /* JADX WARN: Code duplicated, block: B:140:0x0285  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed A[PHI: r3 r4 r10 r11
      0x00ed: PHI (r3v12 androidx.compose.ui.Modifier) = (r3v9 androidx.compose.ui.Modifier), (r3v13 androidx.compose.ui.Modifier) binds: [B:96:0x0118, B:83:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x00ed: PHI (r4v12 long) = (r4v5 long), (r4v14 long) binds: [B:96:0x0118, B:83:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x00ed: PHI (r10v36 int) = (r10v18 int), (r10v38 int) binds: [B:96:0x0118, B:83:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x00ed: PHI (r11v30 long) = (r11v3 long), (r11v2 long) binds: [B:96:0x0118, B:83:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    /* JADX INFO: renamed from: d */
    public static final void m10551d(final boolean z2, final PullRefreshState pullRefreshState, Modifier modifier, long j3, long j4, boolean z3, Composer composer, final int i3, final int i4) {
        int i5;
        long jM9420n;
        long jM9434b;
        int i6;
        boolean z4;
        int i7;
        final Modifier modifier2;
        final long j5;
        boolean z5;
        int i8;
        boolean z6;
        boolean zMo14935p;
        Object objMo14909L;
        State state;
        ElevationOverlay elevationOverlay;
        Color colorM17822h;
        long value;
        float fM23553h;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        Composer composerMo14944y = composer.mo14944y(308716636);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(pullRefreshState) ? 32 : 16;
        }
        int i10 = i4 & 4;
        if (i10 == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM9420n = j3;
                    int i11 = composerMo14944y.mo14941v(jM9420n) ? C13781a.f101803n : 1024;
                    i5 |= i11;
                } else {
                    jM9420n = j3;
                }
                i5 |= i11;
            } else {
                jM9420n = j3;
            }
            if ((i3 & 24576) == 0) {
                jM9434b = j4;
                if ((i4 & 16) == 0 || !composerMo14944y.mo14941v(jM9434b)) {
                    i9 = Segment.SIZE;
                } else {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i9;
            } else {
                jM9434b = j4;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
                if ((i5 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 8) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                            i5 = (-57345) & i5;
                        }
                        j5 = jM9420n;
                        if (i6 != 0) {
                            z5 = false;
                        }
                        final long j6 = jM9434b;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                        }
                        i8 = i5 & 14;
                        if (i8 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                                }
                            });
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        state = (State) objMo14909L;
                        elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                        if (elevationOverlay == null) {
                            composerMo14944y.mo14936q(-1347612331);
                            composerMo14944y.mo14933n();
                            colorM17822h = null;
                        } else {
                            composerMo14944y.mo14936q(1619096620);
                            long jMo9489a = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                            composerMo14944y.mo14933n();
                            colorM17822h = Color.m17822h(jMo9489a);
                        }
                        if (colorM17822h != null) {
                            value = colorM17822h.getValue();
                        } else {
                            value = j5;
                        }
                        Modifier modifierM10565a = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                        if (m10552e(state)) {
                            fM23553h = f15535g;
                        } else {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        float f3 = fM23553h;
                        RoundedCornerShape roundedCornerShape = f15530b;
                        Modifier modifierM3851a = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a, f3, roundedCornerShape, true, 0L, 0L, 24, null), value, roundedCornerShape);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        function0M19969a = companion.m19969a();
                        boolean z8 = z5;
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10563b(boolean z9, Composer composer2, int i12) {
                                int i13;
                                if ((i12 & 6) == 0) {
                                    i13 = i12 | (composer2.mo14938s(z9) ? 4 : 2);
                                } else {
                                    i13 = i12;
                                }
                                if ((i13 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion2, 0.0f, 1, null);
                                Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                long j7 = j6;
                                PullRefreshState pullRefreshState2 = pullRefreshState;
                                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(alignmentM16913e, false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                                float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                                if (z9) {
                                    composer2.mo14936q(-1565983018);
                                    ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion2, fM23553h2), j7, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-1565735297);
                                    PullRefreshIndicatorKt.m10549b(pullRefreshState2, j7, androidx.compose.foundation.layout.SizeKt.m5474t(companion2, fM23553h2), composer2, 384);
                                    composer2.mo14933n();
                                }
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM9434b = j6;
                        z7 = z8;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        modifier2 = modifier;
                        j5 = jM9420n;
                    }
                    z5 = z4;
                    final long j7 = jM9434b;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                    }
                    i8 = i5 & 14;
                    if (i8 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    state = (State) objMo14909L;
                    elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                    if (elevationOverlay == null) {
                        composerMo14944y.mo14936q(-1347612331);
                        composerMo14944y.mo14933n();
                        colorM17822h = null;
                    } else {
                        composerMo14944y.mo14936q(1619096620);
                        long jMo9489a2 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                        composerMo14944y.mo14933n();
                        colorM17822h = Color.m17822h(jMo9489a2);
                    }
                    if (colorM17822h != null) {
                        value = colorM17822h.getValue();
                    } else {
                        value = j5;
                    }
                    Modifier modifierM10565a2 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                    if (m10552e(state)) {
                        fM23553h = f15535g;
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    float f4 = fM23553h;
                    RoundedCornerShape roundedCornerShape2 = f15530b;
                    Modifier modifierM3851a2 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a2, f4, roundedCornerShape2, true, 0L, 0L, 24, null), value, roundedCornerShape2);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion2.m19969a();
                    boolean z9 = z5;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                    function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10563b(boolean z10, Composer composer2, int i12) {
                            int i13;
                            if ((i12 & 6) == 0) {
                                i13 = i12 | (composer2.mo14938s(z10) ? 4 : 2);
                            } else {
                                i13 = i12;
                            }
                            if ((i13 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                            }
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion3, 0.0f, 1, null);
                            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                            long j8 = j7;
                            PullRefreshState pullRefreshState2 = pullRefreshState;
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(alignmentM16913e, false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion4.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d3, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e3, companion4.m19972d());
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                            float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                            if (z10) {
                                composer2.mo14936q(-1565983018);
                                ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion3, fM23553h2), j8, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1565735297);
                                PullRefreshIndicatorKt.m10549b(pullRefreshState2, j8, androidx.compose.foundation.layout.SizeKt.m5474t(companion3, fM23553h2), composer2, 384);
                                composer2.mo14933n();
                            }
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM9434b = j7;
                    z7 = z9;
                } else {
                    composerMo14944y.mo14930k();
                    modifier2 = modifier;
                    j5 = jM9420n;
                    z7 = z4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j8 = jM9434b;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10564b(Composer composer2, int i12) {
                            PullRefreshIndicatorKt.m10551d(z2, pullRefreshState, modifier2, j5, j8, z7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10564b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z4 = z3;
            if ((i5 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                final long j9 = jM9434b;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                }
                i8 = i5 & 14;
                if (i8 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                }
                state = (State) objMo14909L;
                elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                if (elevationOverlay == null) {
                    composerMo14944y.mo14936q(-1347612331);
                    composerMo14944y.mo14933n();
                    colorM17822h = null;
                } else {
                    composerMo14944y.mo14936q(1619096620);
                    long jMo9489a3 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                    composerMo14944y.mo14933n();
                    colorM17822h = Color.m17822h(jMo9489a3);
                }
                if (colorM17822h != null) {
                    value = colorM17822h.getValue();
                } else {
                    value = j5;
                }
                Modifier modifierM10565a3 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                if (m10552e(state)) {
                    fM23553h = f15535g;
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                float f5 = fM23553h;
                RoundedCornerShape roundedCornerShape3 = f15530b;
                Modifier modifierM3851a3 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a3, f5, roundedCornerShape3, true, 0L, 0L, 24, null), value, roundedCornerShape3);
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a3);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                function0M19969a = companion3.m19969a();
                boolean z10 = z5;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                function2M19970b = companion3.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10563b(boolean z11, Composer composer2, int i12) {
                        int i13;
                        if ((i12 & 6) == 0) {
                            i13 = i12 | (composer2.mo14938s(z11) ? 4 : 2);
                        } else {
                            i13 = i12;
                        }
                        if ((i13 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                        }
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion4, 0.0f, 1, null);
                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                        long j10 = j9;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(alignmentM16913e, false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion5.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion5.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion5.m19973e());
                        Function2 function2M19970b2 = companion5.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e4, companion5.m19972d());
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                        float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                        if (z11) {
                            composer2.mo14936q(-1565983018);
                            ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion4, fM23553h2), j10, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1565735297);
                            PullRefreshIndicatorKt.m10549b(pullRefreshState2, j10, androidx.compose.foundation.layout.SizeKt.m5474t(companion4, fM23553h2), composer2, 384);
                            composer2.mo14933n();
                        }
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j9;
                z7 = z10;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                final long j10 = jM9434b;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                }
                i8 = i5 & 14;
                if (i8 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                }
                state = (State) objMo14909L;
                elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                if (elevationOverlay == null) {
                    composerMo14944y.mo14936q(-1347612331);
                    composerMo14944y.mo14933n();
                    colorM17822h = null;
                } else {
                    composerMo14944y.mo14936q(1619096620);
                    long jMo9489a4 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                    composerMo14944y.mo14933n();
                    colorM17822h = Color.m17822h(jMo9489a4);
                }
                if (colorM17822h != null) {
                    value = colorM17822h.getValue();
                } else {
                    value = j5;
                }
                Modifier modifierM10565a4 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                if (m10552e(state)) {
                    fM23553h = f15535g;
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                float f6 = fM23553h;
                RoundedCornerShape roundedCornerShape4 = f15530b;
                Modifier modifierM3851a4 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a4, f6, roundedCornerShape4, true, 0L, 0L, 24, null), value, roundedCornerShape4);
                MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a4);
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                function0M19969a = companion4.m19969a();
                boolean z11 = z5;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion4.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                function2M19970b = companion4.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10563b(boolean z12, Composer composer2, int i12) {
                        int i13;
                        if ((i12 & 6) == 0) {
                            i13 = i12 | (composer2.mo14938s(z12) ? 4 : 2);
                        } else {
                            i13 = i12;
                        }
                        if ((i13 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                        }
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion5, 0.0f, 1, null);
                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                        long j11 = j10;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(alignmentM16913e, false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                        ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion6.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion6.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion6.m19973e());
                        Function2 function2M19970b2 = companion6.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e5, companion6.m19972d());
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                        float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                        if (z12) {
                            composer2.mo14936q(-1565983018);
                            ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion5, fM23553h2), j11, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1565735297);
                            PullRefreshIndicatorKt.m10549b(pullRefreshState2, j11, androidx.compose.foundation.layout.SizeKt.m5474t(companion5, fM23553h2), composer2, 384);
                            composer2.mo14933n();
                        }
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j10;
                z7 = z11;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j11 = jM9434b;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10564b(Composer composer2, int i12) {
                        PullRefreshIndicatorKt.m10551d(z2, pullRefreshState, modifier2, j5, j11, z7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10564b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM9420n = j3;
                if (composerMo14944y.mo14941v(jM9420n)) {
                }
                i5 |= i11;
            } else {
                jM9420n = j3;
            }
            i5 |= i11;
        } else {
            jM9420n = j3;
        }
        if ((i3 & 24576) == 0) {
            jM9434b = j4;
            if ((i4 & 16) == 0) {
                i9 = Segment.SIZE;
            } else {
                i9 = Segment.SIZE;
            }
            i5 |= i9;
        } else {
            jM9434b = j4;
        }
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i3) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((i5 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                final long j12 = jM9434b;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                }
                i8 = i5 & 14;
                if (i8 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                }
                state = (State) objMo14909L;
                elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                if (elevationOverlay == null) {
                    composerMo14944y.mo14936q(-1347612331);
                    composerMo14944y.mo14933n();
                    colorM17822h = null;
                } else {
                    composerMo14944y.mo14936q(1619096620);
                    long jMo9489a5 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                    composerMo14944y.mo14933n();
                    colorM17822h = Color.m17822h(jMo9489a5);
                }
                if (colorM17822h != null) {
                    value = colorM17822h.getValue();
                } else {
                    value = j5;
                }
                Modifier modifierM10565a5 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                if (m10552e(state)) {
                    fM23553h = f15535g;
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                float f7 = fM23553h;
                RoundedCornerShape roundedCornerShape5 = f15530b;
                Modifier modifierM3851a5 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a5, f7, roundedCornerShape5, true, 0L, 0L, 24, null), value, roundedCornerShape5);
                MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a5);
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                function0M19969a = companion5.m19969a();
                boolean z12 = z5;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion5.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                function2M19970b = companion5.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10563b(boolean z13, Composer composer2, int i12) {
                        int i13;
                        if ((i12 & 6) == 0) {
                            i13 = i12 | (composer2.mo14938s(z13) ? 4 : 2);
                        } else {
                            i13 = i12;
                        }
                        if ((i13 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                        }
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion6, 0.0f, 1, null);
                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                        long j13 = j12;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(alignmentM16913e, false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                        Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                        ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion7.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion7.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion7.m19973e());
                        Function2 function2M19970b2 = companion7.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e6, companion7.m19972d());
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                        float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                        if (z13) {
                            composer2.mo14936q(-1565983018);
                            ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion6, fM23553h2), j13, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1565735297);
                            PullRefreshIndicatorKt.m10549b(pullRefreshState2, j13, androidx.compose.foundation.layout.SizeKt.m5474t(companion6, fM23553h2), composer2, 384);
                            composer2.mo14933n();
                        }
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j12;
                z7 = z12;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 8) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                        i5 = (-57345) & i5;
                    }
                    j5 = jM9420n;
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                final long j13 = jM9434b;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
                }
                i8 = i5 & 14;
                if (i8 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L);
                }
                state = (State) objMo14909L;
                elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
                if (elevationOverlay == null) {
                    composerMo14944y.mo14936q(-1347612331);
                    composerMo14944y.mo14933n();
                    colorM17822h = null;
                } else {
                    composerMo14944y.mo14936q(1619096620);
                    long jMo9489a6 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                    composerMo14944y.mo14933n();
                    colorM17822h = Color.m17822h(jMo9489a6);
                }
                if (colorM17822h != null) {
                    value = colorM17822h.getValue();
                } else {
                    value = j5;
                }
                Modifier modifierM10565a6 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
                if (m10552e(state)) {
                    fM23553h = f15535g;
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                float f8 = fM23553h;
                RoundedCornerShape roundedCornerShape6 = f15530b;
                Modifier modifierM3851a6 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a6, f8, roundedCornerShape6, true, 0L, 0L, 24, null), value, roundedCornerShape6);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a6);
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                function0M19969a = companion6.m19969a();
                boolean z13 = z5;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion6.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                function2M19970b = companion6.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10563b(boolean z14, Composer composer2, int i12) {
                        int i13;
                        if ((i12 & 6) == 0) {
                            i13 = i12 | (composer2.mo14938s(z14) ? 4 : 2);
                        } else {
                            i13 = i12;
                        }
                        if ((i13 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                        }
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion7, 0.0f, 1, null);
                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                        long j14 = j13;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(alignmentM16913e, false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                        Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion8.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h7, companion8.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d7, companion8.m19973e());
                        Function2 function2M19970b2 = companion8.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e7, companion8.m19972d());
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                        float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                        if (z14) {
                            composer2.mo14936q(-1565983018);
                            ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion7, fM23553h2), j14, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1565735297);
                            PullRefreshIndicatorKt.m10549b(pullRefreshState2, j14, androidx.compose.foundation.layout.SizeKt.m5474t(companion7, fM23553h2), composer2, 384);
                            composer2.mo14933n();
                        }
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j13;
                z7 = z13;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j14 = jM9434b;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10564b(Composer composer2, int i12) {
                        PullRefreshIndicatorKt.m10551d(z2, pullRefreshState, modifier2, j5, j14, z7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10564b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        z4 = z3;
        if ((i5 & 74899) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 8) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                    i5 = (-57345) & i5;
                }
                j5 = jM9420n;
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 8) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                    i5 = (-57345) & i5;
                }
                j5 = jM9420n;
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            }
            final long j15 = jM9434b;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
            }
            i8 = i5 & 14;
            if (i8 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L);
            }
            state = (State) objMo14909L;
            elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
            if (elevationOverlay == null) {
                composerMo14944y.mo14936q(-1347612331);
                composerMo14944y.mo14933n();
                colorM17822h = null;
            } else {
                composerMo14944y.mo14936q(1619096620);
                long jMo9489a7 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                composerMo14944y.mo14933n();
                colorM17822h = Color.m17822h(jMo9489a7);
            }
            if (colorM17822h != null) {
                value = colorM17822h.getValue();
            } else {
                value = j5;
            }
            Modifier modifierM10565a7 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
            if (m10552e(state)) {
                fM23553h = f15535g;
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            float f9 = fM23553h;
            RoundedCornerShape roundedCornerShape7 = f15530b;
            Modifier modifierM3851a7 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a7, f9, roundedCornerShape7, true, 0L, 0L, 24, null), value, roundedCornerShape7);
            MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a7);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            function0M19969a = companion7.m19969a();
            boolean z14 = z5;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion7.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
            function2M19970b = companion7.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
            CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m10563b(boolean z15, Composer composer2, int i12) {
                    int i13;
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (composer2.mo14938s(z15) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                    }
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion8, 0.0f, 1, null);
                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                    long j16 = j15;
                    PullRefreshState pullRefreshState2 = pullRefreshState;
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(alignmentM16913e, false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion9.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h8, companion9.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion9.m19973e());
                    Function2 function2M19970b2 = companion9.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e8, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                    float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                    if (z15) {
                        composer2.mo14936q(-1565983018);
                        ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion8, fM23553h2), j16, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1565735297);
                        PullRefreshIndicatorKt.m10549b(pullRefreshState2, j16, androidx.compose.foundation.layout.SizeKt.m5474t(companion8, fM23553h2), composer2, 384);
                        composer2.mo14933n();
                    }
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j15;
            z7 = z14;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 8) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                    i5 = (-57345) & i5;
                }
                j5 = jM9420n;
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 8) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 9) & 14);
                    i5 = (-57345) & i5;
                }
                j5 = jM9420n;
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            }
            final long j16 = jM9434b;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(308716636, i5, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:82)");
            }
            i8 = i5 & 14;
            if (i8 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zMo14935p = z6 | composerMo14944y.mo14935p(pullRefreshState);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(z2 || pullRefreshState.m10589i() > 0.5f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L);
            }
            state = (State) objMo14909L;
            elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
            if (elevationOverlay == null) {
                composerMo14944y.mo14936q(-1347612331);
                composerMo14944y.mo14933n();
                colorM17822h = null;
            } else {
                composerMo14944y.mo14936q(1619096620);
                long jMo9489a8 = elevationOverlay.mo9489a(j5, f15535g, composerMo14944y, ((i5 >> 9) & 14) | 48);
                composerMo14944y.mo14933n();
                colorM17822h = Color.m17822h(jMo9489a8);
            }
            if (colorM17822h != null) {
                value = colorM17822h.getValue();
            } else {
                value = j5;
            }
            Modifier modifierM10565a8 = PullRefreshIndicatorTransformKt.m10565a(androidx.compose.foundation.layout.SizeKt.m5474t(modifier2, f15529a), pullRefreshState, z5);
            if (m10552e(state)) {
                fM23553h = f15535g;
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            float f10 = fM23553h;
            RoundedCornerShape roundedCornerShape8 = f15530b;
            Modifier modifierM3851a8 = BackgroundKt.m3851a(ShadowKt.m17183b(modifierM10565a8, f10, roundedCornerShape8, true, 0L, 0L, 24, null), value, roundedCornerShape8);
            MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a8);
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            function0M19969a = companion8.m19969a();
            boolean z15 = z5;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion8.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
            function2M19970b = companion8.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
            CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m10563b(boolean z16, Composer composer2, int i12) {
                    int i13;
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (composer2.mo14938s(z16) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1853731063, i13, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
                    }
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    Modifier modifierM5460f = androidx.compose.foundation.layout.SizeKt.m5460f(companion9, 0.0f, 1, null);
                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                    long j17 = j16;
                    PullRefreshState pullRefreshState2 = pullRefreshState;
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(alignmentM16913e, false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM5460f);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion10.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h9, companion10.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d9, companion10.m19973e());
                    Function2 function2M19970b2 = companion10.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e9, companion10.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(PullRefreshIndicatorKt.f15531c + PullRefreshIndicatorKt.f15532d) * 2);
                    if (z16) {
                        composer2.mo14936q(-1565983018);
                        ProgressIndicatorKt.m9922b(androidx.compose.foundation.layout.SizeKt.m5474t(companion9, fM23553h2), j17, PullRefreshIndicatorKt.f15532d, 0L, 0, composer2, 390, 24);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1565735297);
                        PullRefreshIndicatorKt.m10549b(pullRefreshState2, j17, androidx.compose.foundation.layout.SizeKt.m5474t(companion9, fM23553h2), composer2, 384);
                        composer2.mo14933n();
                    }
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m10563b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i8 | 24960, 10);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j16;
            z7 = z15;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j17 = jM9434b;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10564b(Composer composer2, int i12) {
                    PullRefreshIndicatorKt.m10551d(z2, pullRefreshState, modifier2, j5, j17, z7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10564b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m10552e(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m10558k(DrawScope drawScope, Path path, Rect rect, long j3, float f3, ArrowValues arrowValues) {
        path.reset();
        path.mo17656a(0.0f, 0.0f);
        float f4 = f15533e;
        path.mo17657b(drawScope.mo4383D1(f4) * arrowValues.getScale(), 0.0f);
        path.mo17657b((drawScope.mo4383D1(f4) * arrowValues.getScale()) / 2, drawScope.mo4383D1(f15534f) * arrowValues.getScale());
        path.mo17662g(OffsetKt.m17475a(((Math.min(rect.m17503v(), rect.m17495n()) / 2.0f) + Offset.m17462m(rect.m17494m())) - ((drawScope.mo4383D1(f4) * arrowValues.getScale()) / 2.0f), Offset.m17463n(rect.m17494m()) + (drawScope.mo4383D1(f15532d) / 2.0f)));
        path.close();
        float endAngle = arrowValues.getEndAngle();
        long jMo18411E0 = drawScope.mo18411E0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18454f(endAngle, jMo18411E0);
            DrawScope.CC.m18470l(drawScope, path, j3, f3, null, null, 0, 56, null);
        } finally {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        }
    }
}
