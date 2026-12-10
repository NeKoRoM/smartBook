package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import com.arkivanov.decompose.router.stack.ChildStack;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J`\u0010\u0013\u001a\u00020\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\n\u001a\u00020\t22\u0010\u0012\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0002\b\u0011H\u0097\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/EmptyStackAnimation;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;", "<init>", "()V", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "stack", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "child", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class EmptyStackAnimation<C, T> implements StackAnimation<C, T> {
    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation
    /* JADX INFO: renamed from: a */
    public void mo54702a(final ChildStack stack, final Modifier modifier, final Function3 content, Composer composer, final int i3) {
        Intrinsics.m151744j(stack, "stack");
        Intrinsics.m151744j(modifier, "modifier");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(375703701);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(375703701, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimation.invoke (EmptyStackAnimation.kt:24)");
        }
        int i4 = i3 >> 3;
        composerMo14944y.mo14908K(733328855);
        MeasurePolicy measurePolicyM5082j = BoxKt.m5082j(Alignment.INSTANCE.m16923o(), false, composerMo14944y, 0);
        composerMo14944y.mo14908K(-1323940314);
        int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion.m19969a();
        Function3 function3M19674c = LayoutKt.m19674c(modifier);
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
        Updater.m15877e(composerM15873a, measurePolicyM5082j, companion.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
        Function2 function2M19970b = companion.m19970b();
        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        function3M19674c.invoke(SkippableUpdater.m15529a(SkippableUpdater.m15530b(composerMo14944y)), composerMo14944y, 0);
        composerMo14944y.mo14908K(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
        content.invoke(stack.getActive(), composerMo14944y, Integer.valueOf((i4 & InterfaceC13347c3.d.b.f99519j) | 8));
        composerMo14944y.mo14919V();
        composerMo14944y.mo14926g();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14919V();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimation$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54720b(Composer composer2, int i5) {
                    this.f61277g.mo54702a(stack, modifier, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54720b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
