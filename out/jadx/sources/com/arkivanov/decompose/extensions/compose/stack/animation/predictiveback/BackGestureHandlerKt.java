package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.arkivanov.essenty.backhandler.BackCallback;
import com.arkivanov.essenty.backhandler.BackCallbackKt;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.arkivanov.essenty.backhandler.BackHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lkotlin/Function1;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "", "onBackStarted", "onBackProgressed", "Lkotlin/Function0;", "onBackCancelled", "onBack", "a", "(Lcom/arkivanov/essenty/backhandler/BackHandler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BackGestureHandlerKt {
    /* JADX INFO: renamed from: a */
    public static final void m54783a(final BackHandler backHandler, Function1 function1, Function1 function2, Function0 function0, final Function0 onBack, Composer composer, final int i3, final int i4) {
        Intrinsics.m151744j(backHandler, "backHandler");
        Intrinsics.m151744j(onBack, "onBack");
        Composer composerMo14944y = composer.mo14944y(1795243716);
        Function1 function3 = (i4 & 2) != 0 ? new Function1<BackEvent, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$1
            /* JADX INFO: renamed from: b */
            public final void m54784b(BackEvent it) {
                Intrinsics.m151744j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54784b((BackEvent) obj);
                return Unit.f175455a;
            }
        } : function1;
        Function1 function4 = (i4 & 4) != 0 ? new Function1<BackEvent, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$2
            /* JADX INFO: renamed from: b */
            public final void m54785b(BackEvent it) {
                Intrinsics.m151744j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54785b((BackEvent) obj);
                return Unit.f175455a;
            }
        } : function2;
        Function0 function5 = (i4 & 8) != 0 ? new Function0<Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168331invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168331invoke() {
            }
        } : function0;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1795243716, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandler (BackGestureHandler.kt:15)");
        }
        final Function1 function6 = function3;
        final Function1 function7 = function4;
        final Function0 function8 = function5;
        EffectsKt.m15217b(backHandler, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                final BackCallback backCallbackM55092a = BackCallbackKt.m55092a((31 & 1) != 0, (31 & 2) != 0 ? 0 : 0, (31 & 4) != 0 ? null : function6, (31 & 8) != 0 ? null : function7, (31 & 16) != 0 ? null : function8, onBack);
                backHandler.mo54649b(backCallbackM55092a);
                final BackHandler backHandler2 = backHandler;
                return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$4$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                        backHandler2.mo54651e(backCallbackM55092a);
                    }
                };
            }
        }, composerMo14944y, 8);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Function1 function9 = function3;
            final Function1 function10 = function4;
            final Function0 function11 = function5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt$BackGestureHandler$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54787b(Composer composer2, int i5) {
                    BackGestureHandlerKt.m54783a(backHandler, function9, function10, function11, onBack, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54787b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
