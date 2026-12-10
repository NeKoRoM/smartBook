package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.LookaheadScope;
import androidx.compose.p005ui.layout.LookaheadScopeKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000b\u001a\u00020\u00042\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u001a\u0010 \u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u0012\u0004\b\u001e\u0010\u001f\"(\u0010%\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010#0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$\"\u001a\u0010*\u001a\u00020&8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u001f\"\u001b\u0010/\u001a\u00020+8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.\"2\u00105\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\r00008\u0002X\u0083\u0004¢\u0006\f\n\u0004\b-\u00103\u0012\u0004\b4\u0010\u001f¨\u00066"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/SharedTransitionScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/animation/ScaleToBoundsImpl;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/ScaleToBoundsImpl;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "a", "Lkotlin/jvm/functions/Function0;", "DefaultEnabled", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/SpringSpec;", "DefaultSpring", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "getParentClip$annotations", "()V", "ParentClip", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "Lkotlin/jvm/functions/Function2;", "DefaultClipInOverlayDuringTransition", "Landroidx/compose/animation/BoundsTransform;", "e", "Landroidx/compose/animation/BoundsTransform;", "getDefaultBoundsTransform$annotations", "DefaultBoundsTransform", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Lkotlin/Lazy;", "g", "()Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "SharedTransitionObserver", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/Alignment;", "Landroidx/collection/MutableScatterMap;", "getCachedScaleToBoundsImplMap$annotations", "cachedScaleToBoundsImplMap", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedTransitionScopeKt {

    /* JADX INFO: renamed from: a */
    private static final Function0 f4684a = new Function0<Boolean>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$DefaultEnabled$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final SpringSpec f4685b = AnimationSpecKt.m3256l(0.0f, 400.0f, VisibilityThresholdsKt.m3751g(Rect.INSTANCE), 1, null);

    /* JADX INFO: renamed from: c */
    private static final SharedTransitionScope.OverlayClip f4686c = new SharedTransitionScope.OverlayClip() { // from class: androidx.compose.animation.SharedTransitionScopeKt$ParentClip$1
        @Override // androidx.compose.animation.SharedTransitionScope.OverlayClip
        /* JADX INFO: renamed from: a */
        public Path mo3075a(SharedTransitionScope.SharedContentState state, Rect bounds, LayoutDirection layoutDirection, Density density) {
            SharedTransitionScope.SharedContentState sharedContentStateM3081e = state.m3081e();
            if (sharedContentStateM3081e != null) {
                return sharedContentStateM3081e.m3078a();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Function2 f4687d = new Function2() { // from class: androidx.compose.animation.SharedTransitionScopeKt$DefaultClipInOverlayDuringTransition$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke(LayoutDirection layoutDirection, Density density) {
            return null;
        }
    };

    /* JADX INFO: renamed from: e */
    private static final BoundsTransform f4688e = new BoundsTransform() { // from class: androidx.compose.animation.c
        @Override // androidx.compose.animation.BoundsTransform
        /* JADX INFO: renamed from: a */
        public final FiniteAnimationSpec mo2808a(Rect rect, Rect rect2) {
            return SharedTransitionScopeKt.m3110b(rect, rect2);
        }
    };

    /* JADX INFO: renamed from: f */
    private static final Lazy f4689f = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<SnapshotStateObserver>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionObserver$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SnapshotStateObserver invoke() {
            SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionObserver$2.1
                /* JADX INFO: renamed from: b */
                public final void m3120b(Function0 function0) {
                    function0.invoke();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3120b((Function0) obj);
                    return Unit.f175455a;
                }
            });
            snapshotStateObserver.m16835s();
            return snapshotStateObserver;
        }
    });

    /* JADX INFO: renamed from: g */
    private static final MutableScatterMap f4690g = new MutableScatterMap(0, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final FiniteAnimationSpec m3110b(Rect rect, Rect rect2) {
        return f4685b;
    }

    /* JADX INFO: renamed from: c */
    public static final void m3111c(final Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(2043053727);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2043053727, i5, -1, "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:111)");
            }
            m3112d(ComposableLambdaKt.m16516e(-130587847, true, new Function4<SharedTransitionScope, Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m3117b(SharedTransitionScope sharedTransitionScope, Modifier modifier2, Composer composer2, int i7) {
                    int i8;
                    if ((i7 & 6) == 0) {
                        i8 = (composer2.mo14935p(sharedTransitionScope) ? 4 : 2) | i7;
                    } else {
                        i8 = i7;
                    }
                    if ((i7 & 48) == 0) {
                        i8 |= composer2.mo14935p(modifier2) ? 32 : 16;
                    }
                    if ((i8 & 147) == 146 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-130587847, i8, -1, "androidx.compose.animation.SharedTransitionLayout.<anonymous> (SharedTransitionScope.kt:115)");
                    }
                    Modifier modifierMo2732j0 = modifier.mo2732j0(modifier2);
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(sharedTransitionScope, composer2, Integer.valueOf(i8 & 14));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                    m3117b((SharedTransitionScope) obj, (Modifier) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3118b(Composer composer2, int i7) {
                    SharedTransitionScopeKt.m3111c(modifier, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3118b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3112d(final Function4 function4, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-2093217917);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function4) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2093217917, i4, -1, "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:138)");
            }
            LookaheadScopeKt.m19749a(ComposableLambdaKt.m16516e(-863967934, true, new Function3<LookaheadScope, Composer, Integer, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m3121b(LookaheadScope lookaheadScope, Composer composer2, int i5) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-863967934, i5, -1, "androidx.compose.animation.SharedTransitionScope.<anonymous> (SharedTransitionScope.kt:140)");
                    }
                    Object objMo14909L = composer2.mo14909L();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                        composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Object objMo14909L2 = composer2.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new SharedTransitionScopeImpl(lookaheadScope, coroutineScope);
                        composer2.mo14902E(objMo14909L2);
                    }
                    final SharedTransitionScopeImpl sharedTransitionScopeImpl = (SharedTransitionScopeImpl) objMo14909L2;
                    Function4 function5 = function4;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m3122b(final MeasureScope measureScope, Measurable measurable, long j3) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                                int width = placeableMo19637f0.getWidth();
                                int height = placeableMo19637f0.getHeight();
                                final SharedTransitionScopeImpl sharedTransitionScopeImpl2 = sharedTransitionScopeImpl;
                                return AbstractC1627e.m19872b(measureScope, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m3123b(Placeable.PlacementScope placementScope) {
                                        LayoutCoordinates layoutCoordinatesMo19742d = placementScope.mo19742d();
                                        if (layoutCoordinatesMo19742d != null) {
                                            if (measureScope.mo6277V0()) {
                                                sharedTransitionScopeImpl2.m3100o(layoutCoordinatesMo19742d);
                                            } else {
                                                sharedTransitionScopeImpl2.m3101p(layoutCoordinatesMo19742d);
                                            }
                                        }
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m3123b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m3122b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19681a = LayoutModifierKt.m19681a(companion2, (Function3) objMo14909L3);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3124b(ContentDrawScope contentDrawScope) {
                                contentDrawScope.mo18457J0();
                                sharedTransitionScopeImpl.m3092e(contentDrawScope);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3124b((ContentDrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    function5.mo2346z(sharedTransitionScopeImpl, DrawModifierKt.m17140d(modifierM19681a, (Function1) objMo14909L4), composer2, 6);
                    Unit unit = Unit.f175455a;
                    Object objMo14909L5 = composer2.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final SharedTransitionScopeImpl sharedTransitionScopeImpl2 = sharedTransitionScopeImpl;
                                return new DisposableEffectResult() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$3$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        SharedTransitionScopeKt.m3115g().m16832k(sharedTransitionScopeImpl2);
                                    }
                                };
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    EffectsKt.m15217b(unit, (Function1) objMo14909L5, composer2, 54);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m3121b((LookaheadScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3126b(Composer composer2, int i5) {
                    SharedTransitionScopeKt.m3112d(function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3126b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Modifier m3114f(Modifier modifier, ScaleToBoundsImpl scaleToBoundsImpl, final Function0 function0) {
        return modifier.mo2732j0(Intrinsics.m151739e(scaleToBoundsImpl.getContentScale(), ContentScale.INSTANCE.m19619a()) ? GraphicsLayerModifierKt.m17909a(Modifier.INSTANCE, new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeKt$createContentScaleModifier$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3127b(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.mo17937s(((Boolean) function0.invoke()).booleanValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3127b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        }) : Modifier.INSTANCE).mo2732j0(new SkipToLookaheadElement(scaleToBoundsImpl, function0));
    }

    /* JADX INFO: renamed from: g */
    public static final SnapshotStateObserver m3115g() {
        return (SnapshotStateObserver) f4689f.getValue();
    }
}
