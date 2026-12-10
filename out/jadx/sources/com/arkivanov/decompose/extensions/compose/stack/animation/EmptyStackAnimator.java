package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\rH\u0097\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/EmptyStackAnimator;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", "<init>", "()V", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "direction", "", "isInitial", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EmptyStackAnimator implements StackAnimator {

    /* JADX INFO: renamed from: a */
    public static final EmptyStackAnimator f61282a = new EmptyStackAnimator();

    private EmptyStackAnimator() {
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimator
    /* JADX INFO: renamed from: a */
    public void mo54715a(final Direction direction, final boolean z2, final Function0 onFinished, final Function3 content, Composer composer, final int i3) {
        int i4;
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(onFinished, "onFinished");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-372827991);
        if ((i3 & 14) == 0) {
            i4 = (composerMo14944y.mo14935p(direction) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i4 |= composerMo14944y.mo14911N(onFinished) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i4 |= composerMo14944y.mo14911N(content) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 5851) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-372827991, i4, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimator.invoke (EmptyStackAnimator.kt:14)");
            }
            content.invoke(Modifier.INSTANCE, composerMo14944y, Integer.valueOf(((i4 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            Boolean boolValueOf = Boolean.valueOf(z2);
            composerMo14944y.mo14908K(-1892909754);
            boolean z3 = (i4 & 896) == 256;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimator$invoke$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                        Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                        onFinished.invoke();
                        return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimator$invoke$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            EffectsKt.m15216a(direction, boolValueOf, (Function1) objMo14909L, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimator$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54723b(Composer composer2, int i5) {
                    this.f61284g.mo54715a(direction, z2, onFinished, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54723b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
