package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aN\u0010\u001a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\u001d\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a(\u0010$\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00022\u0006\u0010#\u001a\u00020\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a>\u0010-\u001a\u00020\u0003*\u00020&2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010'\u001a\u00020!2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b/\u00100\u001aF\u00104\u001a\u00020\u0003*\u00020&2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020*2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010'\u001a\u00020!2\u0006\u0010)\u001a\u00020(2\u0006\u0010,\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\"\u0014\u00107\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00106\"\u0014\u00108\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00106\"\u001a\u0010<\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u0010;\"\u001a\u0010>\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u00106\u001a\u0004\b=\u0010;\"\u0014\u0010@\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00106\"\u0014\u0010B\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00106\"\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020!0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H²\u0006\f\u0010G\u001a\u00020!8\nX\u008a\u0084\u0002"}, m150671d2 = {"", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "state", "Landroidx/compose/ui/Alignment;", "contentAlignment", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "indicator", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "threshold", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "elevation", TtmlNode.TAG_P, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;ZFLandroidx/compose/ui/graphics/Shape;JF)Landroidx/compose/ui/Modifier;", "enabled", C13832nb.f102296q, "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "r", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "", NotificationCompat.CATEGORY_PROGRESS, "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "alpha", "Landroidx/compose/material3/pulltorefresh/ArrowValues;", "values", "Landroidx/compose/ui/geometry/Rect;", "arcBounds", "strokeWidth", "l", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;Landroidx/compose/ui/geometry/Rect;F)V", "a", "(F)Landroidx/compose/material3/pulltorefresh/ArrowValues;", "Landroidx/compose/ui/graphics/Path;", "arrow", "bounds", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;F)V", "F", "StrokeWidth", "ArcRadius", "c", "m", "()F", "SpinnerSize", "getSpinnerContainerSize", "SpinnerContainerSize", "e", "ArrowWidth", "f", "ArrowHeight", "Landroidx/compose/animation/core/TweenSpec;", "g", "Landroidx/compose/animation/core/TweenSpec;", "AlphaTween", "targetAlpha", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PullToRefreshKt {

    /* JADX INFO: renamed from: a */
    private static final float f22591a = C1840Dp.m23553h((float) 2.5d);

    /* JADX INFO: renamed from: b */
    private static final float f22592b = C1840Dp.m23553h((float) 5.5d);

    /* JADX INFO: renamed from: c */
    private static final float f22593c = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: d */
    private static final float f22594d = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: e */
    private static final float f22595e = C1840Dp.m23553h(10);

    /* JADX INFO: renamed from: f */
    private static final float f22596f = C1840Dp.m23553h(5);

    /* JADX INFO: renamed from: g */
    private static final TweenSpec f22597g = AnimationSpecKt.m3258n(300, 0, EasingKt.m3363e(), 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final ArrowValues m13960a(float f3) {
        float fMax = (Math.max(Math.min(1.0f, f3) - 0.4f, 0.0f) * 5) / 3;
        float fL = RangesKt.m151911l(Math.abs(f3) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fL - (((float) Math.pow(fL, 2)) / 4))) * 0.5f;
        float f4 = 360;
        return new ArrowValues(fPow, fPow * f4, ((0.8f * fMax) + fPow) * f4, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m13961b(final Function0 function0, final long j3, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composer3;
        Composer composerMo14944y = composer.mo14944y(-569718810);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer3 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-569718810, i4, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:561)");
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
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt.m15822e(new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(((Number) function0.invoke()).floatValue() < 1.0f ? 0.3f : 1.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final State stateM3212d = AnimateAsStateKt.m3212d(m13962c((State) objMo14909L2), f22597g, 0.0f, null, null, composerMo14944y, 48, 28);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (z2 || objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13978b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) function0.invoke()).floatValue(), RangesKt.m151901b(0.0f, 1.0f), 0));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m13978b((SemanticsPropertyReceiver) obj2);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM5474t = SizeKt.m5474t(SemanticsModifierKt.m21747c(companion2, true, (Function1) objMo14909L3), f22593c);
            boolean zMo14935p = (i5 == 4) | composerMo14944y.mo14935p(stateM3212d) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(path);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L4 == companion.m14946a()) {
                Composer composer4 = composerMo14944y;
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13979b(DrawScope drawScope) throws Throwable {
                        long j4;
                        ArrowValues arrowValuesM13960a = PullToRefreshKt.m13960a(((Number) function0.invoke()).floatValue());
                        float fFloatValue = ((Number) stateM3212d.getValue()).floatValue();
                        float rotation = arrowValuesM13960a.getRotation();
                        long j5 = j3;
                        Path path2 = path;
                        long jMo18411E0 = drawScope.mo18411E0();
                        DrawContext drawContext = drawScope.getDrawContext();
                        long jMo18439b = drawContext.mo18439b();
                        drawContext.mo18442e().mo17556e();
                        try {
                            drawContext.getTransform().mo18454f(rotation, jMo18411E0);
                            Rect rectM17510b = RectKt.m17510b(androidx.compose.p005ui.geometry.SizeKt.m17545b(drawScope.mo18415b()), drawScope.mo4383D1(PullToRefreshKt.f22592b) + (drawScope.mo4383D1(PullToRefreshKt.f22591a) / 2.0f));
                            try {
                                PullToRefreshKt.m13971l(drawScope, j5, fFloatValue, arrowValuesM13960a, rectM17510b, PullToRefreshKt.f22591a);
                                PullToRefreshKt.m13970k(drawScope, path2, rectM17510b, j5, fFloatValue, arrowValuesM13960a, PullToRefreshKt.f22591a);
                                drawContext.mo18442e().mo17567p();
                                drawContext.mo18443f(jMo18439b);
                            } catch (Throwable th) {
                                th = th;
                                j4 = jMo18439b;
                                drawContext.mo18442e().mo17567p();
                                drawContext.mo18443f(j4);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jMo18439b;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws Throwable {
                        m13979b((DrawScope) obj2);
                        return Unit.f175455a;
                    }
                };
                composer4.mo14902E(function1);
                objMo14909L4 = function1;
                composer2 = composer4;
            } else {
                composer2 = composerMo14944y;
            }
            CanvasKt.m3938b(modifierM5474t, (Function1) objMo14909L4, composer2, 0);
            composer3 = composer2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
                composer3 = composer2;
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13980b(Composer composer5, int i6) {
                    PullToRefreshKt.m13961b(function0, j3, composer5, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m13980b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final float m13962c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0117  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0177  */
    /* JADX WARN: Code duplicated, block: B:112:0x0183  */
    /* JADX WARN: Code duplicated, block: B:113:0x0187  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
    /* JADX INFO: renamed from: d */
    public static final void m13963d(final boolean z2, final Function0 function0, Modifier modifier, PullToRefreshState pullToRefreshState, Alignment alignment, Function3 function3, final Function3 function4, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        final PullToRefreshState pullToRefreshState2;
        int i6;
        Alignment alignmentM16923o;
        int i7;
        int i8;
        Function3 function5;
        int i9;
        int i10;
        Modifier modifier3;
        final PullToRefreshState pullToRefreshStateM13977r;
        int i11;
        PullToRefreshState pullToRefreshState3;
        Alignment alignment2;
        Function3 function3M16516e;
        Modifier modifier4;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final Function3 function6;
        final Alignment alignment3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1902956467);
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
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i12 = i4 & 4;
        if (i12 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    pullToRefreshState2 = pullToRefreshState;
                    int i13 = composerMo14944y.mo14935p(pullToRefreshState2) ? C13781a.f101803n : 1024;
                    i5 |= i13;
                } else {
                    pullToRefreshState2 = pullToRefreshState;
                }
                i5 |= i13;
            } else {
                pullToRefreshState2 = pullToRefreshState;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    alignmentM16923o = alignment;
                    if (composerMo14944y.mo14935p(alignmentM16923o)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        function5 = function3;
                        if (composerMo14944y.mo14911N(function5)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) == 599186 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if ((i4 & 8) != 0) {
                                pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                                i5 &= -7169;
                            } else {
                                pullToRefreshStateM13977r = pullToRefreshState2;
                            }
                            if (i6 != 0) {
                                alignmentM16923o = Alignment.INSTANCE.m16923o();
                            }
                            if (i8 != 0) {
                                i11 = i5;
                                modifier4 = modifier3;
                                pullToRefreshState3 = pullToRefreshStateM13977r;
                                alignment2 = alignmentM16923o;
                                function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13982b(BoxScope boxScope, Composer composer2, int i14) {
                                        int i15;
                                        if ((i14 & 6) == 0) {
                                            i15 = i14 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                        } else {
                                            i15 = i14;
                                        }
                                        if ((i15 & 19) == 18 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1989171225, i15, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                        }
                                        PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i11 = i5;
                                pullToRefreshState3 = pullToRefreshStateM13977r;
                                alignment2 = alignmentM16923o;
                                function3M16516e = function5;
                                modifier4 = modifier3;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshState2;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                        }
                        int i14 = i11;
                        Function3 function7 = function3M16516e;
                        Alignment alignment4 = alignment2;
                        Modifier modifierM13974o = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignment4, false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        function0M19969a = companion.m19969a();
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
                        function4.invoke(boxScopeInstance, composerMo14944y, Integer.valueOf(((i14 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                        function7.invoke(boxScopeInstance, composerMo14944y, Integer.valueOf(((i14 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function6 = function7;
                        alignment3 = alignment4;
                        modifier2 = modifier4;
                        pullToRefreshState2 = pullToRefreshState3;
                    } else {
                        composerMo14944y.mo14930k();
                        alignment3 = alignmentM16923o;
                        function6 = function5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13983b(Composer composer2, int i15) {
                                PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13983b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                function5 = function3;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i15) {
                                    int i16;
                                    if ((i15 & 6) == 0) {
                                        i16 = i15 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i16 = i15;
                                    }
                                    if ((i16 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i16, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i15) {
                                    int i16;
                                    if ((i15 & 6) == 0) {
                                        i16 = i15 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i16 = i15;
                                    }
                                    if ((i16 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i16, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i15 = i11;
                    Function3 function8 = function3M16516e;
                    Alignment alignment5 = alignment2;
                    Modifier modifierM13974o2 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(alignment5, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion2.m19969a();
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
                    function4.invoke(boxScopeInstance2, composerMo14944y, Integer.valueOf(((i15 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function8.invoke(boxScopeInstance2, composerMo14944y, Integer.valueOf(((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function8;
                    alignment3 = alignment5;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i16) {
                                    int i17;
                                    if ((i16 & 6) == 0) {
                                        i17 = i16 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i17 = i16;
                                    }
                                    if ((i17 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i17, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i16) {
                                    int i17;
                                    if ((i16 & 6) == 0) {
                                        i17 = i16 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i17 = i16;
                                    }
                                    if ((i17 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i17, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i16 = i11;
                    Function3 function9 = function3M16516e;
                    Alignment alignment6 = alignment2;
                    Modifier modifierM13974o3 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(alignment6, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion3.m19969a();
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
                    function4.invoke(boxScopeInstance3, composerMo14944y, Integer.valueOf(((i16 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function9.invoke(boxScopeInstance3, composerMo14944y, Integer.valueOf(((i16 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function9;
                    alignment3 = alignment6;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13983b(Composer composer2, int i17) {
                            PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13983b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            alignmentM16923o = alignment;
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i17) {
                                    int i18;
                                    if ((i17 & 6) == 0) {
                                        i18 = i17 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i18 = i17;
                                    }
                                    if ((i18 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i18, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i17) {
                                    int i18;
                                    if ((i17 & 6) == 0) {
                                        i18 = i17 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i18 = i17;
                                    }
                                    if ((i18 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i18, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i17 = i11;
                    Function3 function10 = function3M16516e;
                    Alignment alignment7 = alignment2;
                    Modifier modifierM13974o4 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(alignment7, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o4);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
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
                    function4.invoke(boxScopeInstance4, composerMo14944y, Integer.valueOf(((i17 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function10.invoke(boxScopeInstance4, composerMo14944y, Integer.valueOf(((i17 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function10;
                    alignment3 = alignment7;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i18) {
                                    int i19;
                                    if ((i18 & 6) == 0) {
                                        i19 = i18 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i19 = i18;
                                    }
                                    if ((i19 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i19, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i18) {
                                    int i19;
                                    if ((i18 & 6) == 0) {
                                        i19 = i18 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i19 = i18;
                                    }
                                    if ((i19 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i19, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i18 = i11;
                    Function3 function11 = function3M16516e;
                    Alignment alignment8 = alignment2;
                    Modifier modifierM13974o5 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(alignment8, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o5);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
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
                    function4.invoke(boxScopeInstance5, composerMo14944y, Integer.valueOf(((i18 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function11.invoke(boxScopeInstance5, composerMo14944y, Integer.valueOf(((i18 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function11;
                    alignment3 = alignment8;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13983b(Composer composer2, int i19) {
                            PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13983b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function5 = function3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i19) {
                                int i110;
                                if ((i19 & 6) == 0) {
                                    i110 = i19 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i110 = i19;
                                }
                                if ((i110 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i110, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i19) {
                                int i110;
                                if ((i19 & 6) == 0) {
                                    i110 = i19 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i110 = i19;
                                }
                                if ((i110 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i110, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i19 = i11;
                Function3 function12 = function3M16516e;
                Alignment alignment9 = alignment2;
                Modifier modifierM13974o6 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(alignment9, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o6);
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                function0M19969a = companion6.m19969a();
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
                function4.invoke(boxScopeInstance6, composerMo14944y, Integer.valueOf(((i19 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function12.invoke(boxScopeInstance6, composerMo14944y, Integer.valueOf(((i19 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function12;
                alignment3 = alignment9;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i110) {
                                int i111;
                                if ((i110 & 6) == 0) {
                                    i111 = i110 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i111 = i110;
                                }
                                if ((i111 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i111, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i110) {
                                int i111;
                                if ((i110 & 6) == 0) {
                                    i111 = i110 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i111 = i110;
                                }
                                if ((i111 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i111, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i110 = i11;
                Function3 function13 = function3M16516e;
                Alignment alignment10 = alignment2;
                Modifier modifierM13974o7 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(alignment10, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o7);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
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
                function4.invoke(boxScopeInstance7, composerMo14944y, Integer.valueOf(((i110 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function13.invoke(boxScopeInstance7, composerMo14944y, Integer.valueOf(((i110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function13;
                alignment3 = alignment10;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13983b(Composer composer2, int i111) {
                        PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13983b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                pullToRefreshState2 = pullToRefreshState;
                if (composerMo14944y.mo14935p(pullToRefreshState2)) {
                }
                i5 |= i13;
            } else {
                pullToRefreshState2 = pullToRefreshState;
            }
            i5 |= i13;
        } else {
            pullToRefreshState2 = pullToRefreshState;
        }
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                alignmentM16923o = alignment;
                if (composerMo14944y.mo14935p(alignmentM16923o)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i111) {
                                    int i112;
                                    if ((i111 & 6) == 0) {
                                        i112 = i111 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i112 = i111;
                                    }
                                    if ((i112 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i112, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i111) {
                                    int i112;
                                    if ((i111 & 6) == 0) {
                                        i112 = i111 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i112 = i111;
                                    }
                                    if ((i112 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i112, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i111 = i11;
                    Function3 function14 = function3M16516e;
                    Alignment alignment11 = alignment2;
                    Modifier modifierM13974o8 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(alignment11, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o8);
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion8.m19969a();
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
                    function4.invoke(boxScopeInstance8, composerMo14944y, Integer.valueOf(((i111 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function14.invoke(boxScopeInstance8, composerMo14944y, Integer.valueOf(((i111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function14;
                    alignment3 = alignment11;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i112) {
                                    int i113;
                                    if ((i112 & 6) == 0) {
                                        i113 = i112 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i113 = i112;
                                    }
                                    if ((i113 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i113, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                            i5 &= -7169;
                        } else {
                            pullToRefreshStateM13977r = pullToRefreshState2;
                        }
                        if (i6 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            modifier4 = modifier3;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13982b(BoxScope boxScope, Composer composer2, int i112) {
                                    int i113;
                                    if ((i112 & 6) == 0) {
                                        i113 = i112 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                    } else {
                                        i113 = i112;
                                    }
                                    if ((i113 & 19) == 18 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1989171225, i113, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                    }
                                    PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i11 = i5;
                            pullToRefreshState3 = pullToRefreshStateM13977r;
                            alignment2 = alignmentM16923o;
                            function3M16516e = function5;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                    }
                    int i112 = i11;
                    Function3 function15 = function3M16516e;
                    Alignment alignment12 = alignment2;
                    Modifier modifierM13974o9 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(alignment12, false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o9);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion9.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    function4.invoke(boxScopeInstance9, composerMo14944y, Integer.valueOf(((i112 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    function15.invoke(boxScopeInstance9, composerMo14944y, Integer.valueOf(((i112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function15;
                    alignment3 = alignment12;
                    modifier2 = modifier4;
                    pullToRefreshState2 = pullToRefreshState3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13983b(Composer composer2, int i113) {
                            PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13983b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function5 = function3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i113) {
                                int i114;
                                if ((i113 & 6) == 0) {
                                    i114 = i113 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i114 = i113;
                                }
                                if ((i114 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i114, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i113) {
                                int i114;
                                if ((i113 & 6) == 0) {
                                    i114 = i113 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i114 = i113;
                                }
                                if ((i114 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i114, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i113 = i11;
                Function3 function16 = function3M16516e;
                Alignment alignment13 = alignment2;
                Modifier modifierM13974o10 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(alignment13, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o10);
                ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                function0M19969a = companion10.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion10.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                function2M19970b = companion10.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance10, composerMo14944y, Integer.valueOf(((i113 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function16.invoke(boxScopeInstance10, composerMo14944y, Integer.valueOf(((i113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function16;
                alignment3 = alignment13;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i114) {
                                int i115;
                                if ((i114 & 6) == 0) {
                                    i115 = i114 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i115 = i114;
                                }
                                if ((i115 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i115, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i114) {
                                int i115;
                                if ((i114 & 6) == 0) {
                                    i115 = i114 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i115 = i114;
                                }
                                if ((i115 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i115, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i114 = i11;
                Function3 function17 = function3M16516e;
                Alignment alignment14 = alignment2;
                Modifier modifierM13974o11 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(alignment14, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o11);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance11, composerMo14944y, Integer.valueOf(((i114 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function17.invoke(boxScopeInstance11, composerMo14944y, Integer.valueOf(((i114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function17;
                alignment3 = alignment14;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13983b(Composer composer2, int i115) {
                        PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13983b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        alignmentM16923o = alignment;
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i115) {
                                int i116;
                                if ((i115 & 6) == 0) {
                                    i116 = i115 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i116 = i115;
                                }
                                if ((i116 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i116, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i115) {
                                int i116;
                                if ((i115 & 6) == 0) {
                                    i116 = i115 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i116 = i115;
                                }
                                if ((i116 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i116, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i115 = i11;
                Function3 function18 = function3M16516e;
                Alignment alignment15 = alignment2;
                Modifier modifierM13974o12 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(alignment15, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o12);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance12, composerMo14944y, Integer.valueOf(((i115 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function18.invoke(boxScopeInstance12, composerMo14944y, Integer.valueOf(((i115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function18;
                alignment3 = alignment15;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i116) {
                                int i117;
                                if ((i116 & 6) == 0) {
                                    i117 = i116 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i117 = i116;
                                }
                                if ((i117 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i117, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                        i5 &= -7169;
                    } else {
                        pullToRefreshStateM13977r = pullToRefreshState2;
                    }
                    if (i6 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        modifier4 = modifier3;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13982b(BoxScope boxScope, Composer composer2, int i116) {
                                int i117;
                                if ((i116 & 6) == 0) {
                                    i117 = i116 | (composer2.mo14935p(boxScope) ? 4 : 2);
                                } else {
                                    i117 = i116;
                                }
                                if ((i117 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1989171225, i117, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                                }
                                PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i11 = i5;
                        pullToRefreshState3 = pullToRefreshStateM13977r;
                        alignment2 = alignmentM16923o;
                        function3M16516e = function5;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
                }
                int i116 = i11;
                Function3 function19 = function3M16516e;
                Alignment alignment16 = alignment2;
                Modifier modifierM13974o13 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(alignment16, false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o13);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance13, composerMo14944y, Integer.valueOf(((i116 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                function19.invoke(boxScopeInstance13, composerMo14944y, Integer.valueOf(((i116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function19;
                alignment3 = alignment16;
                modifier2 = modifier4;
                pullToRefreshState2 = pullToRefreshState3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13983b(Composer composer2, int i117) {
                        PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13983b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        function5 = function3;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((599187 & i5) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                    i5 &= -7169;
                } else {
                    pullToRefreshStateM13977r = pullToRefreshState2;
                }
                if (i6 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                }
                if (i8 != 0) {
                    i11 = i5;
                    modifier4 = modifier3;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13982b(BoxScope boxScope, Composer composer2, int i117) {
                            int i118;
                            if ((i117 & 6) == 0) {
                                i118 = i117 | (composer2.mo14935p(boxScope) ? 4 : 2);
                            } else {
                                i118 = i117;
                            }
                            if ((i118 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1989171225, i118, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                            }
                            PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i11 = i5;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = function5;
                    modifier4 = modifier3;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                    i5 &= -7169;
                } else {
                    pullToRefreshStateM13977r = pullToRefreshState2;
                }
                if (i6 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                }
                if (i8 != 0) {
                    i11 = i5;
                    modifier4 = modifier3;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13982b(BoxScope boxScope, Composer composer2, int i117) {
                            int i118;
                            if ((i117 & 6) == 0) {
                                i118 = i117 | (composer2.mo14935p(boxScope) ? 4 : 2);
                            } else {
                                i118 = i117;
                            }
                            if ((i118 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1989171225, i118, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                            }
                            PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i11 = i5;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = function5;
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
            }
            int i117 = i11;
            Function3 function110 = function3M16516e;
            Alignment alignment17 = alignment2;
            Modifier modifierM13974o14 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(alignment17, false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o14);
            ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
            function0M19969a = companion14.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion14.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
            function2M19970b = companion14.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance14, composerMo14944y, Integer.valueOf(((i117 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            function110.invoke(boxScopeInstance14, composerMo14944y, Integer.valueOf(((i117 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function6 = function110;
            alignment3 = alignment17;
            modifier2 = modifier4;
            pullToRefreshState2 = pullToRefreshState3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                    i5 &= -7169;
                } else {
                    pullToRefreshStateM13977r = pullToRefreshState2;
                }
                if (i6 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                }
                if (i8 != 0) {
                    i11 = i5;
                    modifier4 = modifier3;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13982b(BoxScope boxScope, Composer composer2, int i118) {
                            int i119;
                            if ((i118 & 6) == 0) {
                                i119 = i118 | (composer2.mo14935p(boxScope) ? 4 : 2);
                            } else {
                                i119 = i118;
                            }
                            if ((i119 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1989171225, i119, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                            }
                            PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i11 = i5;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = function5;
                    modifier4 = modifier3;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    pullToRefreshStateM13977r = m13977r(composerMo14944y, 0);
                    i5 &= -7169;
                } else {
                    pullToRefreshStateM13977r = pullToRefreshState2;
                }
                if (i6 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                }
                if (i8 != 0) {
                    i11 = i5;
                    modifier4 = modifier3;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = ComposableLambdaKt.m16516e(1989171225, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13982b(BoxScope boxScope, Composer composer2, int i118) {
                            int i119;
                            if ((i118 & 6) == 0) {
                                i119 = i118 | (composer2.mo14935p(boxScope) ? 4 : 2);
                            } else {
                                i119 = i118;
                            }
                            if ((i119 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1989171225, i119, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
                            }
                            PullToRefreshDefaults.f22570a.m13949a(pullToRefreshStateM13977r, z2, boxScope.mo5089a(Modifier.INSTANCE, Alignment.INSTANCE.m16921m()), 0L, 0L, 0.0f, composer2, 1572864, 56);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13982b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i11 = i5;
                    pullToRefreshState3 = pullToRefreshStateM13977r;
                    alignment2 = alignmentM16923o;
                    function3M16516e = function5;
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1902956467, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)");
            }
            int i118 = i11;
            Function3 function111 = function3M16516e;
            Alignment alignment18 = alignment2;
            Modifier modifierM13974o15 = m13974o(modifier4, z2, pullToRefreshState3, false, 0.0f, function0, 12, null);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(alignment18, false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13974o15);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            function0M19969a = companion15.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance15, composerMo14944y, Integer.valueOf(((i118 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            function111.invoke(boxScopeInstance15, composerMo14944y, Integer.valueOf(((i118 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function6 = function111;
            alignment3 = alignment18;
            modifier2 = modifier4;
            pullToRefreshState2 = pullToRefreshState3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13983b(Composer composer2, int i119) {
                    PullToRefreshKt.m13963d(z2, function0, modifier2, pullToRefreshState2, alignment3, function6, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13983b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m13970k(DrawScope drawScope, Path path, Rect rect, long j3, float f3, ArrowValues arrowValues, float f4) {
        path.reset();
        path.mo17656a(0.0f, 0.0f);
        float f5 = f22595e;
        path.mo17657b((drawScope.mo4383D1(f5) * arrowValues.getScale()) / 2, drawScope.mo4383D1(f22596f) * arrowValues.getScale());
        path.mo17657b(drawScope.mo4383D1(f5) * arrowValues.getScale(), 0.0f);
        path.mo17662g(OffsetKt.m17475a(((Math.min(rect.m17503v(), rect.m17495n()) / 2.0f) + Offset.m17462m(rect.m17494m())) - ((drawScope.mo4383D1(f5) * arrowValues.getScale()) / 2.0f), Offset.m17463n(rect.m17494m()) - drawScope.mo4383D1(f4)));
        float endAngle = arrowValues.getEndAngle() - drawScope.mo4383D1(f4);
        long jMo18411E0 = drawScope.mo18411E0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18454f(endAngle, jMo18411E0);
            DrawScope.CC.m18470l(drawScope, path, j3, f3, new Stroke(drawScope.mo4383D1(f4), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        } finally {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m13971l(DrawScope drawScope, long j3, float f3, ArrowValues arrowValues, Rect rect, float f4) {
        DrawScope.CC.m18463e(drawScope, j3, arrowValues.getStartAngle(), arrowValues.getEndAngle() - arrowValues.getStartAngle(), false, rect.m17501t(), rect.m17498q(), f3, new Stroke(drawScope.mo4383D1(f4), 0.0f, StrokeCap.INSTANCE.m18176a(), 0, null, 26, null), null, 0, 768, null);
    }

    /* JADX INFO: renamed from: m */
    public static final float m13972m() {
        return f22593c;
    }

    /* JADX INFO: renamed from: n */
    public static final Modifier m13973n(Modifier modifier, boolean z2, PullToRefreshState pullToRefreshState, boolean z3, float f3, Function0 function0) {
        return modifier.mo2732j0(new PullToRefreshElement(z2, function0, z3, pullToRefreshState, f3, null));
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Modifier m13974o(Modifier modifier, boolean z2, PullToRefreshState pullToRefreshState, boolean z3, float f3, Function0 function0, int i3, Object obj) {
        boolean z4 = (i3 & 4) != 0 ? true : z3;
        if ((i3 & 8) != 0) {
            f3 = PullToRefreshDefaults.f22570a.m13953e();
        }
        return m13973n(modifier, z2, pullToRefreshState, z4, f3, function0);
    }

    /* JADX INFO: renamed from: p */
    public static final Modifier m13975p(Modifier modifier, final PullToRefreshState pullToRefreshState, final boolean z2, final float f3, final Shape shape, long j3, final float f4) {
        return BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(DrawModifierKt.m17140d(SizeKt.m5474t(modifier, f22594d), new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$1
            /* JADX INFO: renamed from: b */
            public final void m13984b(ContentDrawScope contentDrawScope) {
                int iM17814b = ClipOp.INSTANCE.m17814b();
                DrawContext drawContext = contentDrawScope.getDrawContext();
                long jMo18439b = drawContext.mo18439b();
                drawContext.mo18442e().mo17556e();
                try {
                    drawContext.getTransform().mo18449a(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iM17814b);
                    contentDrawScope.mo18457J0();
                } finally {
                    drawContext.mo18442e().mo17567p();
                    drawContext.mo18443f(jMo18439b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13984b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        }), new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13985b(GraphicsLayerScope graphicsLayerScope) {
                boolean z3 = pullToRefreshState.mo14012a() > 0.0f || z2;
                graphicsLayerScope.mo17925d((pullToRefreshState.mo14012a() * graphicsLayerScope.mo4391b1(f3)) - Size.m17535g(graphicsLayerScope.getSize()));
                graphicsLayerScope.mo17938u(z3 ? graphicsLayerScope.mo4383D1(f4) : 0.0f);
                graphicsLayerScope.mo17914B0(shape);
                graphicsLayerScope.mo17937s(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13985b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        }), j3, shape);
    }

    /* JADX INFO: renamed from: r */
    public static final PullToRefreshState m13977r(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(318623070, i3, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:512)");
        }
        PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) RememberSaveableKt.m16555e(new Object[0], PullToRefreshStateImpl.INSTANCE.m14019a(), null, new Function0<PullToRefreshStateImpl>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PullToRefreshStateImpl invoke() {
                return new PullToRefreshStateImpl();
            }
        }, composer, 3072, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return pullToRefreshStateImpl;
    }
}
