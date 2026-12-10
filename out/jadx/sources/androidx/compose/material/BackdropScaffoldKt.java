package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.SubcomposeLayoutKt;
import androidx.compose.p005ui.layout.SubcomposeMeasureScope;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001aO\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aò\u0001\u0010+\u001a\u00020\u00132\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u0007¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u001d2\b\b\u0002\u0010(\u001a\u00020\"2\b\b\u0002\u0010)\u001a\u00020\"2\b\b\u0002\u0010*\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a0\u00100\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010/\u001a\u00020\bH\u0003ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a=\u00104\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00002\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b4\u00105\u001a]\u0010;\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002070\u00072\u001d\u0010:\u001a\u0019\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001309¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b;\u0010<\u001a#\u0010B\u001a\u00020A2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bB\u0010C\"\u0014\u0010E\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010D\"\u0014\u0010G\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D\"\u0014\u0010H\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K²\u0006\f\u0010I\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/BackdropValue;", "initialValue", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Landroidx/compose/material/SnackbarHostState;", "snackbarHostState", "Landroidx/compose/material/BackdropScaffoldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material/BackdropValue;Landroidx/compose/ui/unit/Density;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/SnackbarHostState;)Landroidx/compose/material/BackdropScaffoldState;", "confirmStateChange", TtmlNode.TAG_P, "(Landroidx/compose/material/BackdropValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BackdropScaffoldState;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "appBar", "backLayerContent", "frontLayerContent", "Landroidx/compose/ui/Modifier;", "modifier", "scaffoldState", "snackbarHost", "gesturesEnabled", "Landroidx/compose/ui/unit/Dp;", "peekHeight", "headerHeight", "persistentAppBar", "stickyFrontLayer", "Landroidx/compose/ui/graphics/Color;", "backLayerBackgroundColor", "backLayerContentColor", "Landroidx/compose/ui/graphics/Shape;", "frontLayerShape", "frontLayerElevation", "frontLayerBackgroundColor", "frontLayerContentColor", "frontLayerScrimColor", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BackdropScaffoldState;Lkotlin/jvm/functions/Function3;ZFFZZJJLandroidx/compose/ui/graphics/Shape;FJJJLandroidx/compose/runtime/Composer;III)V", "color", "onDismiss", "visible", "g", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "target", "content", "a", "(Landroidx/compose/material/BackdropValue;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "backLayer", "Landroidx/compose/ui/unit/Constraints;", "calculateBackLayerConstraints", "Lkotlin/Function2;", "frontLayer", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material/AnchoredDraggableState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "f", "(Landroidx/compose/material/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "F", "AnimationSlideOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "VelocityThreshold", "PositionalThreshold", "alpha", "animationProgress", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BackdropScaffoldKt {

    /* JADX INFO: renamed from: a */
    private static final float f12212a = C1840Dp.m23553h(20);

    /* JADX INFO: renamed from: b */
    private static final float f12213b = C1840Dp.m23553h(125);

    /* JADX INFO: renamed from: c */
    private static final float f12214c = C1840Dp.m23553h(56);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m9159a(final BackdropValue backdropValue, final Function2 function2, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-950970976);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(backdropValue) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-950970976, i5, -1, "androidx.compose.material.BackLayerTransition (BackdropScaffold.kt:549)");
            }
            final State stateM3212d = AnimateAsStateKt.m3212d(backdropValue == BackdropValue.Revealed ? 0.0f : 2.0f, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, composerMo14944y, 48, 28);
            final float fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f12212a);
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            boolean zMo14935p = composerMo14944y.mo14935p(stateM3212d);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$1$1
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final MeasureResult m9175b(MeasureScope measureScope, Measurable measurable, long j3) {
                        final float fM9160b = BackdropScaffoldKt.m9160b(stateM3212d) - 1;
                        if (fM9160b < 0.0f) {
                            fM9160b = 0.0f;
                        }
                        if (fM9160b > 1.0f) {
                            fM9160b = 1.0f;
                        }
                        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9176b(Placeable.PlacementScope placementScope) {
                                placementScope.m19808h(placeableMo19637f0, 0, 0, fM9160b);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9176b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m9175b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM19681a = LayoutModifierKt.m19681a(companion, (Function3) objMo14909L);
            boolean zMo14935p2 = composerMo14944y.mo14935p(stateM3212d) | composerMo14944y.mo14939t(fMo4383D1);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9177b(GraphicsLayerScope graphicsLayerScope) {
                        float f3 = 1;
                        float fM9160b = BackdropScaffoldKt.m9160b(stateM3212d) - f3;
                        if (fM9160b < 0.0f) {
                            fM9160b = 0.0f;
                        }
                        if (fM9160b > 1.0f) {
                            fM9160b = 1.0f;
                        }
                        graphicsLayerScope.mo17924c(fM9160b);
                        graphicsLayerScope.mo17925d((f3 - fM9160b) * fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9177b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(modifierM19681a, (Function1) objMo14909L2);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17909a);
            Function0 function0M19969a2 = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
            Function2 function2M19970b2 = companion3.m19970b();
            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i5 >> 3) & 14));
            composerMo14944y.mo14926g();
            boolean zMo14935p3 = composerMo14944y.mo14935p(stateM3212d);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$4$1
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final MeasureResult m9178b(MeasureScope measureScope, Measurable measurable, long j3) {
                        final float fM9160b = 1 - BackdropScaffoldKt.m9160b(stateM3212d);
                        if (fM9160b < 0.0f) {
                            fM9160b = 0.0f;
                        }
                        if (fM9160b > 1.0f) {
                            fM9160b = 1.0f;
                        }
                        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$4$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9179b(Placeable.PlacementScope placementScope) {
                                placementScope.m19808h(placeableMo19637f0, 0, 0, fM9160b);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9179b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m9178b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM19681a2 = LayoutModifierKt.m19681a(companion, (Function3) objMo14909L3);
            boolean zMo14935p4 = composerMo14944y.mo14935p(stateM3212d) | composerMo14944y.mo14939t(fMo4383D1);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$1$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9180b(GraphicsLayerScope graphicsLayerScope) {
                        float f3 = 1;
                        float fM9160b = f3 - BackdropScaffoldKt.m9160b(stateM3212d);
                        if (fM9160b < 0.0f) {
                            fM9160b = 0.0f;
                        }
                        if (fM9160b > 1.0f) {
                            fM9160b = 1.0f;
                        }
                        graphicsLayerScope.mo17924c(fM9160b);
                        graphicsLayerScope.mo17925d((f3 - fM9160b) * fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9180b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            Modifier modifierM17909a2 = GraphicsLayerModifierKt.m17909a(modifierM19681a2, (Function1) objMo14909L4);
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17909a2);
            Function0 function0M19969a3 = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5080h3, companion3.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion3.m19973e());
            Function2 function2M19970b3 = companion3.m19970b();
            if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e3, companion3.m19972d());
            function3.invoke(composerMo14944y, Integer.valueOf((i5 >> 6) & 14));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackLayerTransition$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9181b(Composer composer2, int i6) {
                    BackdropScaffoldKt.m9159a(backdropValue, function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9181b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final float m9160b(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:108:0x013b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:112:0x0149  */
    /* JADX WARN: Code duplicated, block: B:114:0x014f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0155  */
    /* JADX WARN: Code duplicated, block: B:117:0x0158  */
    /* JADX WARN: Code duplicated, block: B:119:0x015d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:129:0x0179  */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:170:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:173:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:178:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:180:0x0204  */
    /* JADX WARN: Code duplicated, block: B:183:0x020c  */
    /* JADX WARN: Code duplicated, block: B:188:0x021b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0220  */
    /* JADX WARN: Code duplicated, block: B:199:0x025b  */
    /* JADX WARN: Code duplicated, block: B:201:0x026a  */
    /* JADX WARN: Code duplicated, block: B:235:0x02d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x02da  */
    /* JADX WARN: Code duplicated, block: B:237:0x02de  */
    /* JADX WARN: Code duplicated, block: B:240:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:241:0x0306  */
    /* JADX WARN: Code duplicated, block: B:243:0x030f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0318  */
    /* JADX WARN: Code duplicated, block: B:246:0x031a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0320  */
    /* JADX WARN: Code duplicated, block: B:250:0x0329  */
    /* JADX WARN: Code duplicated, block: B:253:0x032f  */
    /* JADX WARN: Code duplicated, block: B:254:0x033d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0341  */
    /* JADX WARN: Code duplicated, block: B:257:0x0343  */
    /* JADX WARN: Code duplicated, block: B:259:0x0347  */
    /* JADX WARN: Code duplicated, block: B:260:0x0349  */
    /* JADX WARN: Code duplicated, block: B:263:0x0350  */
    /* JADX WARN: Code duplicated, block: B:264:0x0361  */
    /* JADX WARN: Code duplicated, block: B:267:0x036b  */
    /* JADX WARN: Code duplicated, block: B:268:0x0376  */
    /* JADX WARN: Code duplicated, block: B:271:0x037c  */
    /* JADX WARN: Code duplicated, block: B:272:0x0388  */
    /* JADX WARN: Code duplicated, block: B:275:0x0391  */
    /* JADX WARN: Code duplicated, block: B:276:0x039a  */
    /* JADX WARN: Code duplicated, block: B:279:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:280:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:283:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:284:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:287:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:289:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:292:0x041f  */
    /* JADX WARN: Code duplicated, block: B:293:0x042a  */
    /* JADX WARN: Code duplicated, block: B:296:0x0440  */
    /* JADX WARN: Code duplicated, block: B:298:0x0446  */
    /* JADX WARN: Code duplicated, block: B:304:0x0458  */
    /* JADX WARN: Code duplicated, block: B:306:0x0460  */
    /* JADX WARN: Code duplicated, block: B:309:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:311:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:314:0x0515  */
    /* JADX WARN: Code duplicated, block: B:318:0x0533  */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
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
    public static final void m9161c(final Function2 function2, final Function2 function3, final Function2 function4, Modifier modifier, BackdropScaffoldState backdropScaffoldState, Function3 function5, boolean z2, float f3, float f4, boolean z3, boolean z4, long j3, long j4, Shape shape, float f5, long j5, long j6, long j7, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        final BackdropScaffoldState backdropScaffoldStateM9174p;
        int i9;
        Function3 function3M9447a;
        int i10;
        int i11;
        int i12;
        float f6;
        float f7;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j8;
        Modifier modifier2;
        boolean z5;
        float fM9158f;
        float fM9157e;
        boolean z6;
        boolean z7;
        long jM9416j;
        int i19;
        boolean z8;
        long jM9434b;
        Shape shapeM9156d;
        float fM9154b;
        Shape shape2;
        long jM9420n;
        long jM9434b2;
        int i20;
        long jM9155c;
        int i21;
        long j9;
        final boolean z9;
        final Density density;
        boolean zMo14935p;
        Object objMo14909L;
        final float fMo4383D1;
        boolean zMo14939t;
        Object objMo14909L2;
        final boolean z10;
        final boolean z11;
        final long j10;
        final Shape shape3;
        final float f8;
        final long j11;
        final long j12;
        final long j13;
        final float f9;
        final float f10;
        final Function3 function6;
        final long j14;
        final boolean z12;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Composer composerMo14944y = composer.mo14944y(113877443);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= composerMo14944y.mo14911N(function4) ? 256 : 128;
        }
        int i28 = i5 & 8;
        if (i28 == 0) {
            if ((i3 & 3072) == 0) {
                i6 |= composerMo14944y.mo14935p(modifier) ? C13781a.f101803n : 1024;
            }
            i7 = i3 & 24576;
            i8 = Segment.SIZE;
            if (i7 == 0) {
                if ((i5 & 16) == 0) {
                    backdropScaffoldStateM9174p = backdropScaffoldState;
                    if (composerMo14944y.mo14935p(backdropScaffoldStateM9174p)) {
                        i27 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i27;
                } else {
                    backdropScaffoldStateM9174p = backdropScaffoldState;
                }
                i27 = Segment.SIZE;
                i6 |= i27;
            } else {
                backdropScaffoldStateM9174p = backdropScaffoldState;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
                function3M9447a = function5;
            } else {
                function3M9447a = function5;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3M9447a)) {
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
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            if ((i3 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    f6 = f3;
                    int i29 = composerMo14944y.mo14939t(f6) ? 8388608 : 4194304;
                    i6 |= i29;
                } else {
                    f6 = f3;
                }
                i6 |= i29;
            } else {
                f6 = f3;
            }
            if ((i3 & 100663296) == 0) {
                if ((i5 & 256) == 0) {
                    f7 = f4;
                    int i30 = composerMo14944y.mo14939t(f7) ? 67108864 : 33554432;
                    i6 |= i30;
                } else {
                    f7 = f4;
                }
                i6 |= i30;
            } else {
                f7 = f4;
            }
            i13 = i5 & 512;
            if (i13 != 0) {
                i14 = i6 | DriveFile.MODE_READ_WRITE;
                i13 = i13;
            } else {
                if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i15 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i15;
                }
                i14 = i6;
            }
            i16 = i5 & 1024;
            if (i16 != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i4 & 48) != 0) {
                if ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j3)) {
                    i26 = 16;
                } else {
                    i26 = 32;
                }
                i17 |= i26;
            }
            if ((i4 & 384) != 0) {
                if ((i5 & 4096) == 0 || !composerMo14944y.mo14941v(j4)) {
                    i25 = 128;
                } else {
                    i25 = 256;
                }
                i17 |= i25;
            }
            if ((i4 & 3072) != 0) {
                i17 |= ((i5 & Segment.SIZE) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
            }
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 && composerMo14944y.mo14939t(f5)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i17 |= i8;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0 || !composerMo14944y.mo14941v(j5)) {
                    i24 = 65536;
                } else {
                    i24 = 131072;
                }
                i17 |= i24;
            }
            if ((i4 & 1572864) != 0) {
                if ((i5 & 65536) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i23 = 524288;
                } else {
                    i23 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                i17 |= i23;
            }
            if ((i4 & 12582912) == 0) {
                j8 = j7;
                if ((i5 & 131072) == 0 || !composerMo14944y.mo14941v(j8)) {
                    i22 = 4194304;
                } else {
                    i22 = 8388608;
                }
                i17 |= i22;
            } else {
                j8 = j7;
            }
            if ((i14 & 306783379) != 306783378 && (i17 & 4793491) == 4793490 && composerMo14944y.mo14921b()) {
                composerMo14944y.mo14930k();
                modifier3 = modifier;
                z11 = z4;
                j10 = j4;
                shape3 = shape;
                f8 = f5;
                j11 = j5;
                j12 = j6;
                j13 = j8;
                function6 = function3M9447a;
                z10 = z3;
                j14 = j3;
                f9 = f7;
                f10 = f6;
                z12 = z2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i28 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i5 & 16) != 0) {
                        i14 &= -57345;
                        backdropScaffoldStateM9174p = m9174p(BackdropValue.Concealed, null, null, null, composerMo14944y, 6, 14);
                    }
                    if (i9 != 0) {
                        function3M9447a = ComposableSingletons$BackdropScaffoldKt.f12794a.m9447a();
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 128) != 0) {
                        fM9158f = BackdropScaffoldDefaults.f12206a.m9158f();
                        i14 &= -29360129;
                    } else {
                        fM9158f = f3;
                    }
                    if ((i5 & 256) != 0) {
                        fM9157e = BackdropScaffoldDefaults.f12206a.m9157e();
                        i14 &= -234881025;
                    } else {
                        fM9157e = f4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i16 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i19 = i17 & (-113);
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    } else {
                        jM9416j = j3;
                        i19 = i17;
                    }
                    z8 = z5;
                    if ((i5 & 4096) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9416j, composerMo14944y, (i19 >> 3) & 14);
                        i19 &= -897;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        shapeM9156d = BackdropScaffoldDefaults.f12206a.m9156d(composerMo14944y, 0);
                        i19 &= -7169;
                    } else {
                        shapeM9156d = shape;
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        fM9154b = BackdropScaffoldDefaults.f12206a.m9154b();
                        i19 &= -57345;
                    } else {
                        fM9154b = f5;
                    }
                    shape2 = shapeM9156d;
                    if ((i5 & 32768) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i19 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i5 & 65536) != 0) {
                        jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i19 >> 15) & 14);
                        i20 = (-3670017) & i19;
                    } else {
                        jM9434b2 = j6;
                        i20 = i19;
                    }
                    if ((i5 & 131072) != 0) {
                        i21 = i20 & (-29360129);
                        j9 = jM9420n;
                        jM9155c = BackdropScaffoldDefaults.f12206a.m9155c(composerMo14944y, 0);
                    } else {
                        jM9155c = j7;
                        i21 = i20;
                        j9 = jM9420n;
                    }
                    z9 = z6;
                    f6 = fM9158f;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i5 & 16) != 0) {
                        i14 &= -57345;
                    }
                    if ((i5 & 128) != 0) {
                        i14 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        i14 &= -234881025;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i17 &= -113;
                    }
                    int i31 = i17;
                    if ((i5 & 4096) != 0) {
                        i31 &= -897;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        i31 &= -7169;
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        i31 &= -57345;
                    }
                    if ((32768 & i5) != 0) {
                        i31 &= -458753;
                    }
                    if ((i5 & 65536) != 0) {
                        i31 &= -3670017;
                    }
                    if ((i5 & 131072) != 0) {
                        i31 &= -29360129;
                    }
                    z8 = z2;
                    z7 = z4;
                    jM9416j = j3;
                    jM9434b = j4;
                    shape2 = shape;
                    fM9154b = f5;
                    j9 = j5;
                    jM9434b2 = j6;
                    jM9155c = j7;
                    i21 = i31;
                    fM9157e = f7;
                    i14 = i14;
                    modifier2 = modifier;
                    z9 = z3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(113877443, i14, i21, "androidx.compose.material.BackdropScaffold (BackdropScaffold.kt:386)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                zMo14935p = ((((57344 & i14) ^ 24576) <= 16384 && composerMo14944y.mo14935p(backdropScaffoldStateM9174p)) || (i14 & 24576) == 16384) | composerMo14944y.mo14935p(density);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168173invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168173invoke() {
                            backdropScaffoldStateM9174p.m9216l(density);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                EffectsKt.m15222g((Function0) objMo14909L, composerMo14944y, 0);
                final float fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f6);
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9157e);
                final ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(461235665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$backLayer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9189b(Composer composer2, int i32) {
                        if ((i32 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(461235665, i32, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:397)");
                        }
                        if (z9) {
                            composer2.mo14936q(1665305383);
                            Function2 function7 = function2;
                            Function2 function8 = function3;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            function7.invoke(composer2, 0);
                            function8.invoke(composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(1665418316);
                            BackdropScaffoldKt.m9159a((BackdropValue) backdropScaffoldStateM9174p.getAnchoredDraggableState().m9094x(), function2, function3, composer2, 0);
                            composer2.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function1<Constraints, Constraints>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final long m9190b(long j15) {
                            return ConstraintsKt.m23545p(Constraints.m23510d(j15, 0, 0, 0, 0, 10, null), 0, -MathKt.m151831d(fMo4383D1), 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return Constraints.m23507a(m9190b(((Constraints) obj).getValue()));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final Function1 function1 = (Function1) objMo14909L2;
                final AnchoredDraggableState anchoredDraggableState = backdropScaffoldStateM9174p.getAnchoredDraggableState();
                final Modifier modifier4 = modifier2;
                final boolean z13 = z7;
                final boolean z14 = z8;
                final BackdropScaffoldState backdropScaffoldState2 = backdropScaffoldStateM9174p;
                final Shape shape4 = shape2;
                final long j15 = j9;
                final long j16 = jM9434b2;
                final float f11 = fM9154b;
                final float f12 = fM9157e;
                final float f13 = f6;
                final long j17 = jM9155c;
                final Function3 function7 = function3M9447a;
                ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1961515015, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9182b(Composer composer2, int i32) {
                        if ((i32 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1961515015, i32, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:420)");
                        }
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                            composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                            objMo14909L3 = compositionScopedCoroutineScopeCanceller;
                        }
                        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L3).getCoroutineScope();
                        Modifier modifierM5460f = SizeKt.m5460f(modifier4, 0.0f, 1, null);
                        Function2 function8 = composableLambdaM16516e;
                        Function1 function9 = function1;
                        final float f14 = fMo4383D1;
                        final boolean z15 = z13;
                        final boolean z16 = z14;
                        final BackdropScaffoldState backdropScaffoldState3 = backdropScaffoldState2;
                        final AnchoredDraggableState anchoredDraggableState2 = anchoredDraggableState;
                        final Shape shape5 = shape4;
                        final long j18 = j15;
                        final long j19 = j16;
                        final float f15 = f11;
                        final float f16 = f12;
                        final float f17 = fMo4383D2;
                        final float f18 = f13;
                        final Function2 function10 = function4;
                        final long j20 = j17;
                        final Function3 function11 = function7;
                        BackdropScaffoldKt.m9163e(modifierM5460f, function8, function9, ComposableLambdaKt.m16516e(516504859, true, new Function4<Constraints, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9183b(long j21, float f19, Composer composer3, int i33) {
                                int i34;
                                if ((i33 & 6) == 0) {
                                    i34 = i33 | (composer3.mo14941v(j21) ? 4 : 2);
                                } else {
                                    i34 = i33;
                                }
                                if ((i33 & 48) == 0) {
                                    i34 |= composer3.mo14939t(f19) ? 32 : 16;
                                }
                                if ((i34 & 147) == 146 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(516504859, i34, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous> (BackdropScaffold.kt:426)");
                                }
                                final Ref.FloatRef floatRef = new Ref.FloatRef();
                                float fM23517k = Constraints.m23517k(j21) - f14;
                                floatRef.f175966b = fM23517k;
                                if (z15) {
                                    floatRef.f175966b = Math.min(fM23517k, f19);
                                }
                                Modifier modifierM19235b = z16 ? NestedScrollModifierKt.m19235b(Modifier.INSTANCE, backdropScaffoldState3.getNestedScrollConnection(), null, 2, null) : Modifier.INSTANCE;
                                AnchoredDraggableState anchoredDraggableState3 = anchoredDraggableState2;
                                Orientation orientation = Orientation.Vertical;
                                final float f20 = f17;
                                final BackdropScaffoldState backdropScaffoldState4 = backdropScaffoldState3;
                                Modifier modifierM9051e = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifierM19235b, anchoredDraggableState3, orientation, new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BackdropValue>, ? extends BackdropValue>>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$WhenMappings */
                                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    public /* synthetic */ class WhenMappings {

                                        /* JADX INFO: renamed from: a */
                                        public static final /* synthetic */ int[] f12268a;

                                        static {
                                            int[] iArr = new int[BackdropValue.values().length];
                                            try {
                                                iArr[BackdropValue.Concealed.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[BackdropValue.Revealed.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            f12268a = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final Pair m9184b(long j22, long j23) {
                                        BackdropValue backdropValue;
                                        final float fM23636f = IntSize.m23636f(j22);
                                        float fM23636f2 = IntSize.m23636f(j22);
                                        final float f21 = f20;
                                        final float f22 = fM23636f2 - f21;
                                        final Ref.FloatRef floatRef2 = floatRef;
                                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BackdropValue>, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$newAnchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9185b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                float f23 = fM23636f;
                                                if (f23 != 0.0f) {
                                                    float f24 = f21;
                                                    if (f23 != f24) {
                                                        draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f24);
                                                        draggableAnchorsConfig.m9545a(BackdropValue.Revealed, floatRef2.f175966b);
                                                        return;
                                                    }
                                                }
                                                draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f22);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9185b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        int i35 = WhenMappings.f12268a[backdropScaffoldState4.m9212g().ordinal()];
                                        if (i35 == 1) {
                                            backdropValue = BackdropValue.Concealed;
                                        } else {
                                            if (i35 != 2) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            backdropValue = BackdropValue.Revealed;
                                            if (!draggableAnchorsM9047a.mo9541c(backdropValue)) {
                                                backdropValue = BackdropValue.Concealed;
                                            }
                                        }
                                        return TuplesKt.m150704a(draggableAnchorsM9047a, backdropValue);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        return m9184b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                                    }
                                }), anchoredDraggableState2, orientation, z16, false, null, false, 56, null);
                                boolean zMo14935p2 = composer3.mo14935p(backdropScaffoldState3) | composer3.mo14911N(coroutineScope);
                                final BackdropScaffoldState backdropScaffoldState5 = backdropScaffoldState3;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (zMo14935p2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            if (backdropScaffoldState5.m9213h()) {
                                                final BackdropScaffoldState backdropScaffoldState6 = backdropScaffoldState5;
                                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                                SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.1

                                                    /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1, reason: invalid class name */
                                                    /* JADX INFO: loaded from: classes11.dex */
                                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                    @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {468}, m151443m = "invokeSuspend")
                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                        /* JADX INFO: renamed from: l */
                                                        int f12277l;

                                                        /* JADX INFO: renamed from: m */
                                                        final /* synthetic */ BackdropScaffoldState f12278m;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                            super(2, continuation);
                                                            this.f12278m = backdropScaffoldState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                            return new AnonymousClass1(this.f12278m, continuation);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object obj) {
                                                            Object objF = IntrinsicsKt.m151432f();
                                                            int i3 = this.f12277l;
                                                            if (i3 == 0) {
                                                                ResultKt.m150695b(obj);
                                                                BackdropScaffoldState backdropScaffoldState = this.f12278m;
                                                                this.f12277l = 1;
                                                                if (backdropScaffoldState.m9215k(this) == objF) {
                                                                    return objF;
                                                                }
                                                            } else {
                                                                if (i3 != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.m150695b(obj);
                                                            }
                                                            return Unit.f175455a;
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Boolean invoke() {
                                                        if (((Boolean) backdropScaffoldState6.getConfirmValueChange().invoke(BackdropValue.Revealed)).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(backdropScaffoldState6, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            } else {
                                                final BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState5;
                                                final CoroutineScope coroutineScope4 = coroutineScope2;
                                                SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.2

                                                    /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1, reason: invalid class name */
                                                    /* JADX INFO: loaded from: classes12.dex */
                                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                    @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1", m151441f = "BackdropScaffold.kt", m151442l = {474}, m151443m = "invokeSuspend")
                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                        /* JADX INFO: renamed from: l */
                                                        int f12281l;

                                                        /* JADX INFO: renamed from: m */
                                                        final /* synthetic */ BackdropScaffoldState f12282m;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                            super(2, continuation);
                                                            this.f12282m = backdropScaffoldState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                            return new AnonymousClass1(this.f12282m, continuation);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object obj) {
                                                            Object objF = IntrinsicsKt.m151432f();
                                                            int i3 = this.f12281l;
                                                            if (i3 == 0) {
                                                                ResultKt.m150695b(obj);
                                                                BackdropScaffoldState backdropScaffoldState = this.f12282m;
                                                                this.f12281l = 1;
                                                                if (backdropScaffoldState.m9207b(this) == objF) {
                                                                    return objF;
                                                                }
                                                            } else {
                                                                if (i3 != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.m150695b(obj);
                                                            }
                                                            return Unit.f175455a;
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Boolean invoke() {
                                                        if (((Boolean) backdropScaffoldState7.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(backdropScaffoldState7, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9186b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM9051e, false, (Function1) objMo14909L4, 1, null);
                                Shape shape6 = shape5;
                                long j22 = j18;
                                long j23 = j19;
                                float f21 = f15;
                                final float f22 = f18;
                                final Function2 function12 = function10;
                                final long j24 = j20;
                                final boolean z17 = z16;
                                final BackdropScaffoldState backdropScaffoldState6 = backdropScaffoldState3;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                SurfaceKt.m10177a(modifierM21748d, shape6, j22, j23, null, f21, ComposableLambdaKt.m16516e(1946125143, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9187b(Composer composer4, int i35) {
                                        if ((i35 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1946125143, i35, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:483)");
                                        }
                                        Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f22, 7, null);
                                        Function2 function13 = function12;
                                        long j25 = j24;
                                        final boolean z18 = z17;
                                        final BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState6;
                                        final CoroutineScope coroutineScope4 = coroutineScope3;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5395m);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion.m19969a();
                                        if (!(composer4.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.mo14943x()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                        Function2 function2M19970b = companion.m19970b();
                                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function13.invoke(composer4, 0);
                                        boolean zMo14938s = composer4.mo14938s(z18) | composer4.mo14935p(backdropScaffoldState7) | composer4.mo14911N(coroutineScope4);
                                        Object objMo14909L5 = composer4.mo14909L();
                                        if (zMo14938s || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1

                                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1 */
                                                /* JADX INFO: loaded from: classes3.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {490}, m151443m = "invokeSuspend")
                                                static final class C10211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12292l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BackdropScaffoldState f12293m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C10211(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12293m = backdropScaffoldState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new C10211(this.f12293m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((C10211) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12292l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BackdropScaffoldState backdropScaffoldState = this.f12293m;
                                                            this.f12292l = 1;
                                                            if (backdropScaffoldState.m9207b(this) == objF) {
                                                                return objF;
                                                            }
                                                        } else {
                                                            if (i3 != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.m150695b(obj);
                                                        }
                                                        return Unit.f175455a;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m168174invoke();
                                                    return Unit.f175455a;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m168174invoke() {
                                                    if (z18 && ((Boolean) backdropScaffoldState7.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new C10211(backdropScaffoldState7, null), 3, null);
                                                    }
                                                }
                                            };
                                            composer4.mo14902E(objMo14909L5);
                                        }
                                        BackdropScaffoldKt.m9165g(j25, (Function0) objMo14909L5, backdropScaffoldState7.m9212g() == BackdropValue.Revealed, composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9187b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 1572864, 16);
                                Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, (backdropScaffoldState3.m9214i() && floatRef.f175966b == ((float) Constraints.m23517k(j21)) - f14) ? f16 : C1840Dp.m23553h(0), 7, null);
                                Alignment alignmentM16910b = Alignment.INSTANCE.m16910b();
                                Function3 function13 = function11;
                                BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState3;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16910b, false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function13.invoke(backdropScaffoldState7.getSnackbarHostState(), composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m9183b(((Constraints) obj).getValue(), ((Number) obj2).floatValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 3120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9182b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i32 = i21 << 3;
                SurfaceKt.m10177a(null, null, jM9416j, jM9434b, null, 0.0f, composableLambdaM16516e2, composerMo14944y, (i32 & 7168) | (i32 & 896) | 1572864, 51);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z10 = z9;
                z11 = z7;
                j10 = jM9434b;
                shape3 = shape2;
                f8 = fM9154b;
                j11 = j9;
                j12 = jM9434b2;
                j13 = jM9155c;
                f9 = fM9157e;
                f10 = f6;
                function6 = function3M9447a;
                j14 = jM9416j;
                z12 = z8;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9188b(Composer composer2, int i33) {
                        BackdropScaffoldKt.m9161c(function2, function3, function4, modifier3, backdropScaffoldStateM9174p, function6, z12, f10, f9, z10, z11, j14, j10, shape3, f8, j11, j12, j13, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9188b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i7 = i3 & 24576;
        i8 = Segment.SIZE;
        if (i7 == 0) {
            if ((i5 & 16) == 0) {
                backdropScaffoldStateM9174p = backdropScaffoldState;
                if (composerMo14944y.mo14935p(backdropScaffoldStateM9174p)) {
                    i27 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i27;
            } else {
                backdropScaffoldStateM9174p = backdropScaffoldState;
            }
            i27 = Segment.SIZE;
            i6 |= i27;
        } else {
            backdropScaffoldStateM9174p = backdropScaffoldState;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
            function3M9447a = function5;
        } else {
            function3M9447a = function5;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3M9447a)) {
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
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z2)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i6 |= i12;
        }
        if ((i3 & 12582912) == 0) {
            if ((i5 & 128) == 0) {
                f6 = f3;
                if (composerMo14944y.mo14939t(f6)) {
                }
                i6 |= i29;
            } else {
                f6 = f3;
            }
            i6 |= i29;
        } else {
            f6 = f3;
        }
        if ((i3 & 100663296) == 0) {
            if ((i5 & 256) == 0) {
                f7 = f4;
                if (composerMo14944y.mo14939t(f7)) {
                }
                i6 |= i30;
            } else {
                f7 = f4;
            }
            i6 |= i30;
        } else {
            f7 = f4;
        }
        i13 = i5 & 512;
        if (i13 != 0) {
            i14 = i6 | DriveFile.MODE_READ_WRITE;
            i13 = i13;
        } else {
            if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i15 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i15;
            }
            i14 = i6;
        }
        i16 = i5 & 1024;
        if (i16 != 0) {
            i17 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i4 | i18;
        } else {
            i17 = i4;
        }
        if ((i4 & 48) != 0) {
            if ((i5 & C13781a.f101803n) == 0) {
                i26 = 16;
            } else {
                i26 = 16;
            }
            i17 |= i26;
        }
        if ((i4 & 384) != 0) {
            if ((i5 & 4096) == 0) {
                i25 = 128;
            } else {
                i25 = 128;
            }
            i17 |= i25;
        }
        if ((i4 & 3072) != 0) {
            i17 |= ((i5 & Segment.SIZE) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
        }
        if ((i4 & 24576) != 0) {
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i17 |= i8;
        }
        if ((i4 & 196608) != 0) {
            if ((i5 & 32768) == 0) {
                i24 = 65536;
            } else {
                i24 = 65536;
            }
            i17 |= i24;
        }
        if ((i4 & 1572864) != 0) {
            if ((i5 & 65536) == 0) {
                i23 = 524288;
            } else {
                i23 = 524288;
            }
            i17 |= i23;
        }
        if ((i4 & 12582912) == 0) {
            j8 = j7;
            if ((i5 & 131072) == 0) {
                i22 = 4194304;
            } else {
                i22 = 4194304;
            }
            i17 |= i22;
        } else {
            j8 = j7;
        }
        if ((i14 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i28 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i5 & 16) != 0) {
                    i14 &= -57345;
                    backdropScaffoldStateM9174p = m9174p(BackdropValue.Concealed, null, null, null, composerMo14944y, 6, 14);
                }
                if (i9 != 0) {
                    function3M9447a = ComposableSingletons$BackdropScaffoldKt.f12794a.m9447a();
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if ((i5 & 128) != 0) {
                    fM9158f = BackdropScaffoldDefaults.f12206a.m9158f();
                    i14 &= -29360129;
                } else {
                    fM9158f = f3;
                }
                if ((i5 & 256) != 0) {
                    fM9157e = BackdropScaffoldDefaults.f12206a.m9157e();
                    i14 &= -234881025;
                } else {
                    fM9157e = f4;
                }
                if (i13 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i16 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i19 = i17 & (-113);
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                } else {
                    jM9416j = j3;
                    i19 = i17;
                }
                z8 = z5;
                if ((i5 & 4096) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9416j, composerMo14944y, (i19 >> 3) & 14);
                    i19 &= -897;
                } else {
                    jM9434b = j4;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    shapeM9156d = BackdropScaffoldDefaults.f12206a.m9156d(composerMo14944y, 0);
                    i19 &= -7169;
                } else {
                    shapeM9156d = shape;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    fM9154b = BackdropScaffoldDefaults.f12206a.m9154b();
                    i19 &= -57345;
                } else {
                    fM9154b = f5;
                }
                shape2 = shapeM9156d;
                if ((i5 & 32768) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i19 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i5 & 65536) != 0) {
                    jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i19 >> 15) & 14);
                    i20 = (-3670017) & i19;
                } else {
                    jM9434b2 = j6;
                    i20 = i19;
                }
                if ((i5 & 131072) != 0) {
                    i21 = i20 & (-29360129);
                    j9 = jM9420n;
                    jM9155c = BackdropScaffoldDefaults.f12206a.m9155c(composerMo14944y, 0);
                } else {
                    jM9155c = j7;
                    i21 = i20;
                    j9 = jM9420n;
                }
                z9 = z6;
                f6 = fM9158f;
            } else {
                if (i28 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i5 & 16) != 0) {
                    i14 &= -57345;
                    backdropScaffoldStateM9174p = m9174p(BackdropValue.Concealed, null, null, null, composerMo14944y, 6, 14);
                }
                if (i9 != 0) {
                    function3M9447a = ComposableSingletons$BackdropScaffoldKt.f12794a.m9447a();
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if ((i5 & 128) != 0) {
                    fM9158f = BackdropScaffoldDefaults.f12206a.m9158f();
                    i14 &= -29360129;
                } else {
                    fM9158f = f3;
                }
                if ((i5 & 256) != 0) {
                    fM9157e = BackdropScaffoldDefaults.f12206a.m9157e();
                    i14 &= -234881025;
                } else {
                    fM9157e = f4;
                }
                if (i13 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i16 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i19 = i17 & (-113);
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                } else {
                    jM9416j = j3;
                    i19 = i17;
                }
                z8 = z5;
                if ((i5 & 4096) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9416j, composerMo14944y, (i19 >> 3) & 14);
                    i19 &= -897;
                } else {
                    jM9434b = j4;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    shapeM9156d = BackdropScaffoldDefaults.f12206a.m9156d(composerMo14944y, 0);
                    i19 &= -7169;
                } else {
                    shapeM9156d = shape;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    fM9154b = BackdropScaffoldDefaults.f12206a.m9154b();
                    i19 &= -57345;
                } else {
                    fM9154b = f5;
                }
                shape2 = shapeM9156d;
                if ((i5 & 32768) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i19 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i5 & 65536) != 0) {
                    jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i19 >> 15) & 14);
                    i20 = (-3670017) & i19;
                } else {
                    jM9434b2 = j6;
                    i20 = i19;
                }
                if ((i5 & 131072) != 0) {
                    i21 = i20 & (-29360129);
                    j9 = jM9420n;
                    jM9155c = BackdropScaffoldDefaults.f12206a.m9155c(composerMo14944y, 0);
                } else {
                    jM9155c = j7;
                    i21 = i20;
                    j9 = jM9420n;
                }
                z9 = z6;
                f6 = fM9158f;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(113877443, i14, i21, "androidx.compose.material.BackdropScaffold (BackdropScaffold.kt:386)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            zMo14935p = ((((57344 & i14) ^ 24576) <= 16384 && composerMo14944y.mo14935p(backdropScaffoldStateM9174p)) || (i14 & 24576) == 16384) | composerMo14944y.mo14935p(density);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168173invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168173invoke() {
                        backdropScaffoldStateM9174p.m9216l(density);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168173invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168173invoke() {
                        backdropScaffoldStateM9174p.m9216l(density);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15222g((Function0) objMo14909L, composerMo14944y, 0);
            final float fMo4383D3 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f6);
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9157e);
            final Function2 composableLambdaM16516e3 = ComposableLambdaKt.m16516e(461235665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$backLayer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9189b(Composer composer2, int i33) {
                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(461235665, i33, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:397)");
                    }
                    if (z9) {
                        composer2.mo14936q(1665305383);
                        Function2 function8 = function2;
                        Function2 function9 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        function8.invoke(composer2, 0);
                        function9.invoke(composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(1665418316);
                        BackdropScaffoldKt.m9159a((BackdropValue) backdropScaffoldStateM9174p.getAnchoredDraggableState().m9094x(), function2, function3, composer2, 0);
                        composer2.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9189b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14939t = composerMo14944y.mo14939t(fMo4383D1);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14939t) {
                objMo14909L2 = new Function1<Constraints, Constraints>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final long m9190b(long j18) {
                        return ConstraintsKt.m23545p(Constraints.m23510d(j18, 0, 0, 0, 0, 10, null), 0, -MathKt.m151831d(fMo4383D1), 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Constraints.m23507a(m9190b(((Constraints) obj).getValue()));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<Constraints, Constraints>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final long m9190b(long j18) {
                        return ConstraintsKt.m23545p(Constraints.m23510d(j18, 0, 0, 0, 0, 10, null), 0, -MathKt.m151831d(fMo4383D1), 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Constraints.m23507a(m9190b(((Constraints) obj).getValue()));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final Function1 function8 = (Function1) objMo14909L2;
            final AnchoredDraggableState anchoredDraggableState2 = backdropScaffoldStateM9174p.getAnchoredDraggableState();
            final Modifier modifier5 = modifier2;
            final boolean z15 = z7;
            final boolean z16 = z8;
            final BackdropScaffoldState backdropScaffoldState3 = backdropScaffoldStateM9174p;
            final Shape shape5 = shape2;
            final long j18 = j9;
            final long j19 = jM9434b2;
            final float f14 = fM9154b;
            final float f15 = fM9157e;
            final float f16 = f6;
            final long j110 = jM9155c;
            final Function3 function9 = function3M9447a;
            ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(1961515015, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9182b(Composer composer2, int i33) {
                    if ((i33 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1961515015, i33, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:420)");
                    }
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                        composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L3 = compositionScopedCoroutineScopeCanceller;
                    }
                    final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L3).getCoroutineScope();
                    Modifier modifierM5460f = SizeKt.m5460f(modifier5, 0.0f, 1, null);
                    Function2 function10 = composableLambdaM16516e3;
                    Function1 function11 = function8;
                    final float f17 = fMo4383D1;
                    final boolean z17 = z15;
                    final boolean z18 = z16;
                    final BackdropScaffoldState backdropScaffoldState4 = backdropScaffoldState3;
                    final AnchoredDraggableState anchoredDraggableState3 = anchoredDraggableState2;
                    final Shape shape6 = shape5;
                    final long j111 = j18;
                    final long j112 = j19;
                    final float f18 = f14;
                    final float f19 = f15;
                    final float f110 = fMo4383D3;
                    final float f111 = f16;
                    final Function2 function12 = function4;
                    final long j20 = j110;
                    final Function3 function13 = function9;
                    BackdropScaffoldKt.m9163e(modifierM5460f, function10, function11, ComposableLambdaKt.m16516e(516504859, true, new Function4<Constraints, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9183b(long j21, float f112, Composer composer3, int i34) {
                            int i35;
                            if ((i34 & 6) == 0) {
                                i35 = i34 | (composer3.mo14941v(j21) ? 4 : 2);
                            } else {
                                i35 = i34;
                            }
                            if ((i34 & 48) == 0) {
                                i35 |= composer3.mo14939t(f112) ? 32 : 16;
                            }
                            if ((i35 & 147) == 146 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(516504859, i35, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous> (BackdropScaffold.kt:426)");
                            }
                            final Ref.FloatRef floatRef = new Ref.FloatRef();
                            float fM23517k = Constraints.m23517k(j21) - f17;
                            floatRef.f175966b = fM23517k;
                            if (z17) {
                                floatRef.f175966b = Math.min(fM23517k, f112);
                            }
                            Modifier modifierM19235b = z18 ? NestedScrollModifierKt.m19235b(Modifier.INSTANCE, backdropScaffoldState4.getNestedScrollConnection(), null, 2, null) : Modifier.INSTANCE;
                            AnchoredDraggableState anchoredDraggableState4 = anchoredDraggableState3;
                            Orientation orientation = Orientation.Vertical;
                            final float f20 = f110;
                            final BackdropScaffoldState backdropScaffoldState5 = backdropScaffoldState4;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifierM19235b, anchoredDraggableState4, orientation, new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BackdropValue>, ? extends BackdropValue>>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.1

                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$WhenMappings */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f12268a;

                                    static {
                                        int[] iArr = new int[BackdropValue.values().length];
                                        try {
                                            iArr[BackdropValue.Concealed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BackdropValue.Revealed.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        f12268a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Pair m9184b(long j22, long j23) {
                                    BackdropValue backdropValue;
                                    final float fM23636f = IntSize.m23636f(j22);
                                    float fM23636f2 = IntSize.m23636f(j22);
                                    final float f21 = f20;
                                    final float f22 = fM23636f2 - f21;
                                    final Ref.FloatRef floatRef2 = floatRef;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BackdropValue>, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9185b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            float f23 = fM23636f;
                                            if (f23 != 0.0f) {
                                                float f24 = f21;
                                                if (f23 != f24) {
                                                    draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f24);
                                                    draggableAnchorsConfig.m9545a(BackdropValue.Revealed, floatRef2.f175966b);
                                                    return;
                                                }
                                            }
                                            draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f22);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9185b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    int i36 = WhenMappings.f12268a[backdropScaffoldState5.m9212g().ordinal()];
                                    if (i36 == 1) {
                                        backdropValue = BackdropValue.Concealed;
                                    } else {
                                        if (i36 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        backdropValue = BackdropValue.Revealed;
                                        if (!draggableAnchorsM9047a.mo9541c(backdropValue)) {
                                            backdropValue = BackdropValue.Concealed;
                                        }
                                    }
                                    return TuplesKt.m150704a(draggableAnchorsM9047a, backdropValue);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m9184b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                                }
                            }), anchoredDraggableState3, orientation, z18, false, null, false, 56, null);
                            boolean zMo14935p2 = composer3.mo14935p(backdropScaffoldState4) | composer3.mo14911N(coroutineScope);
                            final BackdropScaffoldState backdropScaffoldState6 = backdropScaffoldState4;
                            final CoroutineScope coroutineScope2 = coroutineScope;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (zMo14935p2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        if (backdropScaffoldState6.m9213h()) {
                                            final BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState6;
                                            final CoroutineScope coroutineScope3 = coroutineScope2;
                                            SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes11.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {468}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12277l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BackdropScaffoldState f12278m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12278m = backdropScaffoldState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12278m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12277l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BackdropScaffoldState backdropScaffoldState = this.f12278m;
                                                            this.f12277l = 1;
                                                            if (backdropScaffoldState.m9215k(this) == objF) {
                                                                return objF;
                                                            }
                                                        } else {
                                                            if (i3 != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.m150695b(obj);
                                                        }
                                                        return Unit.f175455a;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    if (((Boolean) backdropScaffoldState7.getConfirmValueChange().invoke(BackdropValue.Revealed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(backdropScaffoldState7, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        } else {
                                            final BackdropScaffoldState backdropScaffoldState8 = backdropScaffoldState6;
                                            final CoroutineScope coroutineScope4 = coroutineScope2;
                                            SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.2

                                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes12.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1", m151441f = "BackdropScaffold.kt", m151442l = {474}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12281l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BackdropScaffoldState f12282m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12282m = backdropScaffoldState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12282m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12281l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BackdropScaffoldState backdropScaffoldState = this.f12282m;
                                                            this.f12281l = 1;
                                                            if (backdropScaffoldState.m9207b(this) == objF) {
                                                                return objF;
                                                            }
                                                        } else {
                                                            if (i3 != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.m150695b(obj);
                                                        }
                                                        return Unit.f175455a;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    if (((Boolean) backdropScaffoldState8.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(backdropScaffoldState8, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9186b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM9051e, false, (Function1) objMo14909L4, 1, null);
                            Shape shape7 = shape6;
                            long j22 = j111;
                            long j23 = j112;
                            float f21 = f18;
                            final float f22 = f111;
                            final Function2 function14 = function12;
                            final long j24 = j20;
                            final boolean z19 = z18;
                            final BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState4;
                            final CoroutineScope coroutineScope3 = coroutineScope;
                            SurfaceKt.m10177a(modifierM21748d, shape7, j22, j23, null, f21, ComposableLambdaKt.m16516e(1946125143, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9187b(Composer composer4, int i36) {
                                    if ((i36 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1946125143, i36, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:483)");
                                    }
                                    Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f22, 7, null);
                                    Function2 function15 = function14;
                                    long j25 = j24;
                                    final boolean z110 = z19;
                                    final BackdropScaffoldState backdropScaffoldState8 = backdropScaffoldState7;
                                    final CoroutineScope coroutineScope4 = coroutineScope3;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5395m);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
                                    if (!(composer4.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.mo14943x()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function15.invoke(composer4, 0);
                                    boolean zMo14938s = composer4.mo14938s(z110) | composer4.mo14935p(backdropScaffoldState8) | composer4.mo14911N(coroutineScope4);
                                    Object objMo14909L5 = composer4.mo14909L();
                                    if (zMo14938s || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1

                                            /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1 */
                                            /* JADX INFO: loaded from: classes3.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {490}, m151443m = "invokeSuspend")
                                            static final class C10211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12292l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BackdropScaffoldState f12293m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C10211(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12293m = backdropScaffoldState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new C10211(this.f12293m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((C10211) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12292l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BackdropScaffoldState backdropScaffoldState = this.f12293m;
                                                        this.f12292l = 1;
                                                        if (backdropScaffoldState.m9207b(this) == objF) {
                                                            return objF;
                                                        }
                                                    } else {
                                                        if (i3 != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.m150695b(obj);
                                                    }
                                                    return Unit.f175455a;
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m168174invoke();
                                                return Unit.f175455a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m168174invoke() {
                                                if (z110 && ((Boolean) backdropScaffoldState8.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new C10211(backdropScaffoldState8, null), 3, null);
                                                }
                                            }
                                        };
                                        composer4.mo14902E(objMo14909L5);
                                    }
                                    BackdropScaffoldKt.m9165g(j25, (Function0) objMo14909L5, backdropScaffoldState8.m9212g() == BackdropValue.Revealed, composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9187b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 1572864, 16);
                            Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, (backdropScaffoldState4.m9214i() && floatRef.f175966b == ((float) Constraints.m23517k(j21)) - f17) ? f19 : C1840Dp.m23553h(0), 7, null);
                            Alignment alignmentM16910b = Alignment.INSTANCE.m16910b();
                            Function3 function15 = function13;
                            BackdropScaffoldState backdropScaffoldState8 = backdropScaffoldState4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16910b, false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer3.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.mo14943x()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function15.invoke(backdropScaffoldState8.getSnackbarHostState(), composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m9183b(((Constraints) obj).getValue(), ((Number) obj2).floatValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 3120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9182b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i33 = i21 << 3;
            SurfaceKt.m10177a(null, null, jM9416j, jM9434b, null, 0.0f, composableLambdaM16516e4, composerMo14944y, (i33 & 7168) | (i33 & 896) | 1572864, 51);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z10 = z9;
            z11 = z7;
            j10 = jM9434b;
            shape3 = shape2;
            f8 = fM9154b;
            j11 = j9;
            j12 = jM9434b2;
            j13 = jM9155c;
            f9 = fM9157e;
            f10 = f6;
            function6 = function3M9447a;
            j14 = jM9416j;
            z12 = z8;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i28 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i5 & 16) != 0) {
                    i14 &= -57345;
                    backdropScaffoldStateM9174p = m9174p(BackdropValue.Concealed, null, null, null, composerMo14944y, 6, 14);
                }
                if (i9 != 0) {
                    function3M9447a = ComposableSingletons$BackdropScaffoldKt.f12794a.m9447a();
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if ((i5 & 128) != 0) {
                    fM9158f = BackdropScaffoldDefaults.f12206a.m9158f();
                    i14 &= -29360129;
                } else {
                    fM9158f = f3;
                }
                if ((i5 & 256) != 0) {
                    fM9157e = BackdropScaffoldDefaults.f12206a.m9157e();
                    i14 &= -234881025;
                } else {
                    fM9157e = f4;
                }
                if (i13 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i16 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i19 = i17 & (-113);
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                } else {
                    jM9416j = j3;
                    i19 = i17;
                }
                z8 = z5;
                if ((i5 & 4096) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9416j, composerMo14944y, (i19 >> 3) & 14);
                    i19 &= -897;
                } else {
                    jM9434b = j4;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    shapeM9156d = BackdropScaffoldDefaults.f12206a.m9156d(composerMo14944y, 0);
                    i19 &= -7169;
                } else {
                    shapeM9156d = shape;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    fM9154b = BackdropScaffoldDefaults.f12206a.m9154b();
                    i19 &= -57345;
                } else {
                    fM9154b = f5;
                }
                shape2 = shapeM9156d;
                if ((i5 & 32768) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i19 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i5 & 65536) != 0) {
                    jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i19 >> 15) & 14);
                    i20 = (-3670017) & i19;
                } else {
                    jM9434b2 = j6;
                    i20 = i19;
                }
                if ((i5 & 131072) != 0) {
                    i21 = i20 & (-29360129);
                    j9 = jM9420n;
                    jM9155c = BackdropScaffoldDefaults.f12206a.m9155c(composerMo14944y, 0);
                } else {
                    jM9155c = j7;
                    i21 = i20;
                    j9 = jM9420n;
                }
                z9 = z6;
                f6 = fM9158f;
            } else {
                if (i28 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i5 & 16) != 0) {
                    i14 &= -57345;
                    backdropScaffoldStateM9174p = m9174p(BackdropValue.Concealed, null, null, null, composerMo14944y, 6, 14);
                }
                if (i9 != 0) {
                    function3M9447a = ComposableSingletons$BackdropScaffoldKt.f12794a.m9447a();
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if ((i5 & 128) != 0) {
                    fM9158f = BackdropScaffoldDefaults.f12206a.m9158f();
                    i14 &= -29360129;
                } else {
                    fM9158f = f3;
                }
                if ((i5 & 256) != 0) {
                    fM9157e = BackdropScaffoldDefaults.f12206a.m9157e();
                    i14 &= -234881025;
                } else {
                    fM9157e = f4;
                }
                if (i13 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i16 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i19 = i17 & (-113);
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                } else {
                    jM9416j = j3;
                    i19 = i17;
                }
                z8 = z5;
                if ((i5 & 4096) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9416j, composerMo14944y, (i19 >> 3) & 14);
                    i19 &= -897;
                } else {
                    jM9434b = j4;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    shapeM9156d = BackdropScaffoldDefaults.f12206a.m9156d(composerMo14944y, 0);
                    i19 &= -7169;
                } else {
                    shapeM9156d = shape;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    fM9154b = BackdropScaffoldDefaults.f12206a.m9154b();
                    i19 &= -57345;
                } else {
                    fM9154b = f5;
                }
                shape2 = shapeM9156d;
                if ((i5 & 32768) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i19 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i5 & 65536) != 0) {
                    jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i19 >> 15) & 14);
                    i20 = (-3670017) & i19;
                } else {
                    jM9434b2 = j6;
                    i20 = i19;
                }
                if ((i5 & 131072) != 0) {
                    i21 = i20 & (-29360129);
                    j9 = jM9420n;
                    jM9155c = BackdropScaffoldDefaults.f12206a.m9155c(composerMo14944y, 0);
                } else {
                    jM9155c = j7;
                    i21 = i20;
                    j9 = jM9420n;
                }
                z9 = z6;
                f6 = fM9158f;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(113877443, i14, i21, "androidx.compose.material.BackdropScaffold (BackdropScaffold.kt:386)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            zMo14935p = ((((57344 & i14) ^ 24576) <= 16384 && composerMo14944y.mo14935p(backdropScaffoldStateM9174p)) || (i14 & 24576) == 16384) | composerMo14944y.mo14935p(density);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168173invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168173invoke() {
                        backdropScaffoldStateM9174p.m9216l(density);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168173invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168173invoke() {
                        backdropScaffoldStateM9174p.m9216l(density);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15222g((Function0) objMo14909L, composerMo14944y, 0);
            final float fMo4383D4 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f6);
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM9157e);
            final Function2 composableLambdaM16516e5 = ComposableLambdaKt.m16516e(461235665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$backLayer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9189b(Composer composer2, int i34) {
                    if ((i34 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(461235665, i34, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:397)");
                    }
                    if (z9) {
                        composer2.mo14936q(1665305383);
                        Function2 function10 = function2;
                        Function2 function11 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        function10.invoke(composer2, 0);
                        function11.invoke(composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(1665418316);
                        BackdropScaffoldKt.m9159a((BackdropValue) backdropScaffoldStateM9174p.getAnchoredDraggableState().m9094x(), function2, function3, composer2, 0);
                        composer2.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9189b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14939t = composerMo14944y.mo14939t(fMo4383D1);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14939t) {
                objMo14909L2 = new Function1<Constraints, Constraints>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final long m9190b(long j111) {
                        return ConstraintsKt.m23545p(Constraints.m23510d(j111, 0, 0, 0, 0, 10, null), 0, -MathKt.m151831d(fMo4383D1), 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Constraints.m23507a(m9190b(((Constraints) obj).getValue()));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<Constraints, Constraints>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final long m9190b(long j111) {
                        return ConstraintsKt.m23545p(Constraints.m23510d(j111, 0, 0, 0, 0, 10, null), 0, -MathKt.m151831d(fMo4383D1), 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Constraints.m23507a(m9190b(((Constraints) obj).getValue()));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final Function1 function10 = (Function1) objMo14909L2;
            final AnchoredDraggableState anchoredDraggableState3 = backdropScaffoldStateM9174p.getAnchoredDraggableState();
            final Modifier modifier6 = modifier2;
            final boolean z17 = z7;
            final boolean z18 = z8;
            final BackdropScaffoldState backdropScaffoldState4 = backdropScaffoldStateM9174p;
            final Shape shape6 = shape2;
            final long j111 = j9;
            final long j112 = jM9434b2;
            final float f17 = fM9154b;
            final float f18 = fM9157e;
            final float f19 = f6;
            final long j113 = jM9155c;
            final Function3 function11 = function3M9447a;
            ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(1961515015, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9182b(Composer composer2, int i34) {
                    if ((i34 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1961515015, i34, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:420)");
                    }
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                        composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L3 = compositionScopedCoroutineScopeCanceller;
                    }
                    final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L3).getCoroutineScope();
                    Modifier modifierM5460f = SizeKt.m5460f(modifier6, 0.0f, 1, null);
                    Function2 function12 = composableLambdaM16516e5;
                    Function1 function13 = function10;
                    final float f110 = fMo4383D1;
                    final boolean z19 = z17;
                    final boolean z110 = z18;
                    final BackdropScaffoldState backdropScaffoldState5 = backdropScaffoldState4;
                    final AnchoredDraggableState anchoredDraggableState4 = anchoredDraggableState3;
                    final Shape shape7 = shape6;
                    final long j114 = j111;
                    final long j115 = j112;
                    final float f111 = f17;
                    final float f112 = f18;
                    final float f113 = fMo4383D4;
                    final float f114 = f19;
                    final Function2 function14 = function4;
                    final long j20 = j113;
                    final Function3 function15 = function11;
                    BackdropScaffoldKt.m9163e(modifierM5460f, function12, function13, ComposableLambdaKt.m16516e(516504859, true, new Function4<Constraints, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9183b(long j21, float f115, Composer composer3, int i35) {
                            int i36;
                            if ((i35 & 6) == 0) {
                                i36 = i35 | (composer3.mo14941v(j21) ? 4 : 2);
                            } else {
                                i36 = i35;
                            }
                            if ((i35 & 48) == 0) {
                                i36 |= composer3.mo14939t(f115) ? 32 : 16;
                            }
                            if ((i36 & 147) == 146 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(516504859, i36, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous> (BackdropScaffold.kt:426)");
                            }
                            final Ref.FloatRef floatRef = new Ref.FloatRef();
                            float fM23517k = Constraints.m23517k(j21) - f110;
                            floatRef.f175966b = fM23517k;
                            if (z19) {
                                floatRef.f175966b = Math.min(fM23517k, f115);
                            }
                            Modifier modifierM19235b = z110 ? NestedScrollModifierKt.m19235b(Modifier.INSTANCE, backdropScaffoldState5.getNestedScrollConnection(), null, 2, null) : Modifier.INSTANCE;
                            AnchoredDraggableState anchoredDraggableState5 = anchoredDraggableState4;
                            Orientation orientation = Orientation.Vertical;
                            final float f20 = f113;
                            final BackdropScaffoldState backdropScaffoldState6 = backdropScaffoldState5;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifierM19235b, anchoredDraggableState5, orientation, new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BackdropValue>, ? extends BackdropValue>>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.1

                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$WhenMappings */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f12268a;

                                    static {
                                        int[] iArr = new int[BackdropValue.values().length];
                                        try {
                                            iArr[BackdropValue.Concealed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BackdropValue.Revealed.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        f12268a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Pair m9184b(long j22, long j23) {
                                    BackdropValue backdropValue;
                                    final float fM23636f = IntSize.m23636f(j22);
                                    float fM23636f2 = IntSize.m23636f(j22);
                                    final float f21 = f20;
                                    final float f22 = fM23636f2 - f21;
                                    final Ref.FloatRef floatRef2 = floatRef;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BackdropValue>, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9185b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            float f23 = fM23636f;
                                            if (f23 != 0.0f) {
                                                float f24 = f21;
                                                if (f23 != f24) {
                                                    draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f24);
                                                    draggableAnchorsConfig.m9545a(BackdropValue.Revealed, floatRef2.f175966b);
                                                    return;
                                                }
                                            }
                                            draggableAnchorsConfig.m9545a(BackdropValue.Concealed, f22);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9185b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    int i37 = WhenMappings.f12268a[backdropScaffoldState6.m9212g().ordinal()];
                                    if (i37 == 1) {
                                        backdropValue = BackdropValue.Concealed;
                                    } else {
                                        if (i37 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        backdropValue = BackdropValue.Revealed;
                                        if (!draggableAnchorsM9047a.mo9541c(backdropValue)) {
                                            backdropValue = BackdropValue.Concealed;
                                        }
                                    }
                                    return TuplesKt.m150704a(draggableAnchorsM9047a, backdropValue);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m9184b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                                }
                            }), anchoredDraggableState4, orientation, z110, false, null, false, 56, null);
                            boolean zMo14935p2 = composer3.mo14935p(backdropScaffoldState5) | composer3.mo14911N(coroutineScope);
                            final BackdropScaffoldState backdropScaffoldState7 = backdropScaffoldState5;
                            final CoroutineScope coroutineScope2 = coroutineScope;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (zMo14935p2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        if (backdropScaffoldState7.m9213h()) {
                                            final BackdropScaffoldState backdropScaffoldState8 = backdropScaffoldState7;
                                            final CoroutineScope coroutineScope3 = coroutineScope2;
                                            SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes11.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {468}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12277l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BackdropScaffoldState f12278m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12278m = backdropScaffoldState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12278m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12277l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BackdropScaffoldState backdropScaffoldState = this.f12278m;
                                                            this.f12277l = 1;
                                                            if (backdropScaffoldState.m9215k(this) == objF) {
                                                                return objF;
                                                            }
                                                        } else {
                                                            if (i3 != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.m150695b(obj);
                                                        }
                                                        return Unit.f175455a;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    if (((Boolean) backdropScaffoldState8.getConfirmValueChange().invoke(BackdropValue.Revealed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(backdropScaffoldState8, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        } else {
                                            final BackdropScaffoldState backdropScaffoldState9 = backdropScaffoldState7;
                                            final CoroutineScope coroutineScope4 = coroutineScope2;
                                            SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1.2

                                                /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes12.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1", m151441f = "BackdropScaffold.kt", m151442l = {474}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12281l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BackdropScaffoldState f12282m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12282m = backdropScaffoldState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12282m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12281l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BackdropScaffoldState backdropScaffoldState = this.f12282m;
                                                            this.f12281l = 1;
                                                            if (backdropScaffoldState.m9207b(this) == objF) {
                                                                return objF;
                                                            }
                                                        } else {
                                                            if (i3 != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.m150695b(obj);
                                                        }
                                                        return Unit.f175455a;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    if (((Boolean) backdropScaffoldState9.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(backdropScaffoldState9, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9186b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM9051e, false, (Function1) objMo14909L4, 1, null);
                            Shape shape8 = shape7;
                            long j22 = j114;
                            long j23 = j115;
                            float f21 = f111;
                            final float f22 = f114;
                            final Function2 function16 = function14;
                            final long j24 = j20;
                            final boolean z111 = z110;
                            final BackdropScaffoldState backdropScaffoldState8 = backdropScaffoldState5;
                            final CoroutineScope coroutineScope3 = coroutineScope;
                            SurfaceKt.m10177a(modifierM21748d, shape8, j22, j23, null, f21, ComposableLambdaKt.m16516e(1946125143, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold.2.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9187b(Composer composer4, int i37) {
                                    if ((i37 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1946125143, i37, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:483)");
                                    }
                                    Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f22, 7, null);
                                    Function2 function17 = function16;
                                    long j25 = j24;
                                    final boolean z112 = z111;
                                    final BackdropScaffoldState backdropScaffoldState9 = backdropScaffoldState8;
                                    final CoroutineScope coroutineScope4 = coroutineScope3;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5395m);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
                                    if (!(composer4.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.mo14943x()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function17.invoke(composer4, 0);
                                    boolean zMo14938s = composer4.mo14938s(z112) | composer4.mo14935p(backdropScaffoldState9) | composer4.mo14911N(coroutineScope4);
                                    Object objMo14909L5 = composer4.mo14909L();
                                    if (zMo14938s || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1

                                            /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1 */
                                            /* JADX INFO: loaded from: classes3.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1", m151441f = "BackdropScaffold.kt", m151442l = {490}, m151443m = "invokeSuspend")
                                            static final class C10211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12292l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BackdropScaffoldState f12293m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C10211(BackdropScaffoldState backdropScaffoldState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12293m = backdropScaffoldState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new C10211(this.f12293m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((C10211) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12292l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BackdropScaffoldState backdropScaffoldState = this.f12293m;
                                                        this.f12292l = 1;
                                                        if (backdropScaffoldState.m9207b(this) == objF) {
                                                            return objF;
                                                        }
                                                    } else {
                                                        if (i3 != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.m150695b(obj);
                                                    }
                                                    return Unit.f175455a;
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m168174invoke();
                                                return Unit.f175455a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m168174invoke() {
                                                if (z112 && ((Boolean) backdropScaffoldState9.getConfirmValueChange().invoke(BackdropValue.Concealed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new C10211(backdropScaffoldState9, null), 3, null);
                                                }
                                            }
                                        };
                                        composer4.mo14902E(objMo14909L5);
                                    }
                                    BackdropScaffoldKt.m9165g(j25, (Function0) objMo14909L5, backdropScaffoldState9.m9212g() == BackdropValue.Revealed, composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9187b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 1572864, 16);
                            Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, (backdropScaffoldState5.m9214i() && floatRef.f175966b == ((float) Constraints.m23517k(j21)) - f110) ? f112 : C1840Dp.m23553h(0), 7, null);
                            Alignment alignmentM16910b = Alignment.INSTANCE.m16910b();
                            Function3 function17 = function15;
                            BackdropScaffoldState backdropScaffoldState9 = backdropScaffoldState5;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16910b, false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer3.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.mo14943x()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function17.invoke(backdropScaffoldState9.getSnackbarHostState(), composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m9183b(((Constraints) obj).getValue(), ((Number) obj2).floatValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 3120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9182b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i34 = i21 << 3;
            SurfaceKt.m10177a(null, null, jM9416j, jM9434b, null, 0.0f, composableLambdaM16516e6, composerMo14944y, (i34 & 7168) | (i34 & 896) | 1572864, 51);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z10 = z9;
            z11 = z7;
            j10 = jM9434b;
            shape3 = shape2;
            f8 = fM9154b;
            j11 = j9;
            j12 = jM9434b2;
            j13 = jM9155c;
            f9 = fM9157e;
            f10 = f6;
            function6 = function3M9447a;
            j14 = jM9416j;
            z12 = z8;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9188b(Composer composer2, int i35) {
                    BackdropScaffoldKt.m9161c(function2, function3, function4, modifier3, backdropScaffoldStateM9174p, function6, z12, f10, f9, z10, z11, j14, j10, shape3, f8, j11, j12, j13, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9188b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final BackdropScaffoldState m9162d(BackdropValue backdropValue, Density density, AnimationSpec animationSpec, Function1 function1, SnackbarHostState snackbarHostState) {
        BackdropScaffoldState backdropScaffoldState = new BackdropScaffoldState(backdropValue, animationSpec, function1, snackbarHostState);
        backdropScaffoldState.m9216l(density);
        return backdropScaffoldState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m9163e(final Modifier modifier, final Function2 function2, final Function1 function1, final Function4 function4, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1248995194);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1248995194, i4, -1, "androidx.compose.material.BackdropStack (BackdropScaffold.kt:602)");
            }
            boolean z2 = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropStack$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final MeasureResult m9192b(SubcomposeMeasureScope subcomposeMeasureScope, final long j3) {
                        final Placeable placeableMo19637f0 = ((Measurable) CollectionsKt.m151148u0(subcomposeMeasureScope.mo19733N0(BackdropLayers.Back, function2))).mo19637f0(((Constraints) function1.invoke(Constraints.m23507a(j3))).getValue());
                        final float height = placeableMo19637f0.getHeight();
                        BackdropLayers backdropLayers = BackdropLayers.Front;
                        final Function4 function5 = function4;
                        List listMo19733N0 = subcomposeMeasureScope.mo19733N0(backdropLayers, ComposableLambdaKt.m16514c(-1222642649, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropStack$1$1$placeables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9194b(Composer composer2, int i5) {
                                if ((i5 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1222642649, i5, -1, "androidx.compose.material.BackdropStack.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:612)");
                                }
                                function5.mo2346z(Constraints.m23507a(j3), Float.valueOf(height), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9194b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        final ArrayList arrayList = new ArrayList(listMo19733N0.size());
                        int size = listMo19733N0.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            arrayList.add(((Measurable) listMo19733N0.get(i5)).mo19637f0(j3));
                        }
                        int iMax = Math.max(Constraints.m23520n(j3), placeableMo19637f0.getWidth());
                        int iMax2 = Math.max(Constraints.m23519m(j3), placeableMo19637f0.getHeight());
                        int size2 = arrayList.size();
                        int iMax3 = iMax2;
                        int iMax4 = iMax;
                        for (int i6 = 0; i6 < size2; i6++) {
                            Placeable placeable = (Placeable) arrayList.get(i6);
                            iMax4 = Math.max(iMax4, placeable.getWidth());
                            iMax3 = Math.max(iMax3, placeable.getHeight());
                        }
                        return AbstractC1627e.m19872b(subcomposeMeasureScope, iMax4, iMax3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropStack$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9193b(Placeable.PlacementScope placementScope) {
                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                List list = arrayList;
                                int size3 = list.size();
                                for (int i7 = 0; i7 < size3; i7++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list.get(i7), 0, 0, 0.0f, 4, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9193b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m9192b((SubcomposeMeasureScope) obj, ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            SubcomposeLayoutKt.m19838a(modifier, (Function2) objMo14909L, composerMo14944y, i4 & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$BackdropStack$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9195b(Composer composer2, int i5) {
                    BackdropScaffoldKt.m9163e(modifier, function2, function1, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9195b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static final NestedScrollConnection m9164f(AnchoredDraggableState anchoredDraggableState, Orientation orientation) {
        return new BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1(anchoredDraggableState, orientation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m9165g(final long j3, final Function0 function0, final boolean z2, Composer composer, final int i3) {
        int i4;
        Modifier modifierM19501d;
        Composer composerMo14944y = composer.mo14944y(-92141505);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-92141505, i5, -1, "androidx.compose.material.Scrim (BackdropScaffold.kt:518)");
            }
            if (j3 != 16) {
                composerMo14944y.mo14936q(478604781);
                final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, composerMo14944y, 48, 28);
                if (z2) {
                    composerMo14944y.mo14936q(478778505);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Unit unit = Unit.f175455a;
                    boolean z3 = (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
                    Object objMo14909L = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new BackdropScaffoldKt$Scrim$dismissModifier$1$1(function0, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM19501d = SuspendingPointerInputFilterKt.m19501d(companion, unit, (Function2) objMo14909L);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(478870978);
                    composerMo14944y.mo14933n();
                    modifierM19501d = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j0 = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null).mo2732j0(modifierM19501d);
                boolean zMo14935p = composerMo14944y.mo14935p(stateM3212d) | ((i5 & 14) == 4);
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$Scrim$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9199b(DrawScope drawScope) {
                            DrawScope.CC.m18473o(drawScope, j3, 0L, 0L, BackdropScaffoldKt.m9166h(stateM3212d), null, null, 0, 118, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9199b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierMo2732j0, (Function1) objMo14909L2, composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(479086242);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BackdropScaffoldKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9200b(Composer composer2, int i6) {
                    BackdropScaffoldKt.m9165g(j3, function0, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9200b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final float m9166h(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: p */
    public static final BackdropScaffoldState m9174p(final BackdropValue backdropValue, AnimationSpec animationSpec, Function1 function1, SnackbarHostState snackbarHostState, Composer composer, int i3, int i4) {
        final SnackbarHostState snackbarHostState2;
        boolean z2 = true;
        final AnimationSpec animationSpecM9153a = (i4 & 2) != 0 ? BackdropScaffoldDefaults.f12206a.m9153a() : animationSpec;
        final Function1 function2 = (i4 & 4) != 0 ? new Function1<BackdropValue, Boolean>() { // from class: androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(BackdropValue backdropValue2) {
                return Boolean.TRUE;
            }
        } : function1;
        if ((i4 & 8) != 0) {
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new SnackbarHostState();
                composer.mo14902E(objMo14909L);
            }
            snackbarHostState2 = (SnackbarHostState) objMo14909L;
        } else {
            snackbarHostState2 = snackbarHostState;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-862178912, i3, -1, "androidx.compose.material.rememberBackdropScaffoldState (BackdropScaffold.kt:281)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        Object[] objArr = {animationSpecM9153a, function2, snackbarHostState2};
        Saver saverM9218a = BackdropScaffoldState.INSTANCE.m9218a(animationSpecM9153a, function2, snackbarHostState2, density);
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(backdropValue)) || (i3 & 6) == 4) | composer.mo14935p(density) | composer.mo14911N(animationSpecM9153a) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(function2)) || (i3 & 384) == 256);
        if ((((i3 & 7168) ^ 3072) <= 2048 || !composer.mo14935p(snackbarHostState2)) && (i3 & 3072) != 2048) {
            z2 = false;
        }
        boolean z3 = zMo14935p | z2;
        Object objMo14909L2 = composer.mo14909L();
        if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function0<BackdropScaffoldState>() { // from class: androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final BackdropScaffoldState invoke() {
                    return BackdropScaffoldKt.m9162d(backdropValue, density, animationSpecM9153a, function2, snackbarHostState2);
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        BackdropScaffoldState backdropScaffoldState = (BackdropScaffoldState) RememberSaveableKt.m16555e(objArr, saverM9218a, null, (Function0) objMo14909L2, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return backdropScaffoldState;
    }
}
