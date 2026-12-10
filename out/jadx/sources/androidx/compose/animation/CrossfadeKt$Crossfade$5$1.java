package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "c", "(Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Transition f4464g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ FiniteAnimationSpec f4465h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Object f4466i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function3 f4467j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CrossfadeKt$Crossfade$5$1(Transition transition, FiniteAnimationSpec finiteAnimationSpec, Object obj, Function3 function3) {
        super(2);
        this.f4464g = transition;
        this.f4465h = finiteAnimationSpec;
        this.f4466i = obj;
        this.f4467j = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m2830f(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m2831c(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1426421288, i3, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:127)");
        }
        Transition transition = this.f4464g;
        final FiniteAnimationSpec finiteAnimationSpec = this.f4465h;
        Function3<Transition.Segment<Object>, Composer, Integer, FiniteAnimationSpec<Float>> function3 = new Function3<Transition.Segment<Object>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final FiniteAnimationSpec m2833b(Transition.Segment segment, Composer composer2, int i4) {
                composer2.mo14936q(438406499);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(438406499, i4, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:128)");
                }
                FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer2.mo14933n();
                return finiteAnimationSpec2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m2833b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        };
        Object obj = this.f4466i;
        TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(FloatCompanionObject.f175956a);
        Object objM3604i = transition.m3604i();
        composer.mo14936q(-438678252);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
        }
        float f3 = Intrinsics.m151739e(objM3604i, obj) ? 1.0f : 0.0f;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        Float fValueOf = Float.valueOf(f3);
        Object objM3612q = transition.m3612q();
        composer.mo14936q(-438678252);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
        }
        float f4 = Intrinsics.m151739e(objM3612q, obj) ? 1.0f : 0.0f;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        final State stateM3661d = androidx.compose.animation.core.TransitionKt.m3661d(transition, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) function3.invoke(transition.m3610o(), composer, 0), twoWayConverterM3696i, "FloatAnimation", composer, 0);
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean zMo14935p = composer.mo14935p(stateM3661d);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2832b(GraphicsLayerScope graphicsLayerScope) {
                    graphicsLayerScope.mo17924c(CrossfadeKt$Crossfade$5$1.m2830f(stateM3661d));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m2832b((GraphicsLayerScope) obj2);
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(companion, (Function1) objMo14909L);
        Function3 function4 = this.f4467j;
        Object obj2 = this.f4466i;
        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifierM17909a);
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion2.m19969a();
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.getInserting()) {
            composer.mo14915R(function0M19969a);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
        Function2 function2M19970b = companion2.m19970b();
        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
        function4.invoke(obj2, composer, 0);
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m2831c((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
