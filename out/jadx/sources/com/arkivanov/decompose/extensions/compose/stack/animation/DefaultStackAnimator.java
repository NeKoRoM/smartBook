package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001JG\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\u000bH\u0097\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011Ro\u0010\u0019\u001a]\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\u000b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0002\b\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/DefaultStackAnimator;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "direction", "", "isInitial", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "factor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function5;", "frame", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultStackAnimator implements StackAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FiniteAnimationSpec animationSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function5 frame;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61259a;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.ENTER_FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.EXIT_FRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.ENTER_BACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Direction.EXIT_BACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f61259a = iArr;
        }
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimator
    /* JADX INFO: renamed from: a */
    public void mo54715a(final Direction direction, final boolean z2, final Function0 onFinished, final Function3 content, Composer composer, final int i3) {
        float fFloatValue;
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(onFinished, "onFinished");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(1633193961);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1633193961, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.DefaultStackAnimator.invoke (DefaultStackAnimator.kt:23)");
        }
        composerMo14944y.mo14908K(-269068199);
        boolean z3 = ((((i3 & 14) ^ 6) > 4 && composerMo14944y.mo14935p(direction)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composerMo14944y.mo14938s(z2)) || (i3 & 48) == 32);
        Object objMo14909L = composerMo14944y.mo14909L();
        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = AnimationStateKt.m3272c(z2 ? 0.0f : 1.0f, 0.0f, 0L, 0L, false, 30, null);
            composerMo14944y.mo14902E(objMo14909L);
        }
        AnimationState animationState = (AnimationState) objMo14909L;
        composerMo14944y.mo14919V();
        EffectsKt.m15220e(animationState, new DefaultStackAnimator$invoke$1(animationState, this, onFinished, null), composerMo14944y, 64);
        int i4 = WhenMappings.f61259a[direction.ordinal()];
        if (i4 == 1) {
            fFloatValue = ((Number) animationState.getValue()).floatValue();
        } else if (i4 == 2) {
            fFloatValue = 1.0f - ((Number) animationState.getValue()).floatValue();
        } else if (i4 == 3) {
            fFloatValue = -((Number) animationState.getValue()).floatValue();
        } else {
            if (i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            fFloatValue = ((Number) animationState.getValue()).floatValue() - 1.0f;
        }
        this.frame.mo15299w(Float.valueOf(fFloatValue), direction, content, composerMo14944y, Integer.valueOf(((i3 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i3 >> 3) & 896)));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.DefaultStackAnimator$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54716b(Composer composer2, int i5) {
                    this.f61264g.mo54715a(direction, z2, onFinished, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54716b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
