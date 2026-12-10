package com.arkivanov.decompose.extensions.compose.stack;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.UtilsKt;
import com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt;
import com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimationKt;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProvider;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProviderKt;
import com.arkivanov.decompose.router.stack.ChildStack;
import com.arkivanov.decompose.value.Value;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008d\u0001\u0010\u0011\u001a\u00020\u000e\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000722\u0010\u0010\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0093\u0001\u0010\u0014\u001a\u00020\u000e\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u00132\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000722\u0010\u0010\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001c\u001a\u00020\u000e*\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/stack/ChildStack;", "stack", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;", "animation", "Lkotlin/Function1;", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "child", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Landroidx/compose/ui/Modifier;Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lcom/arkivanov/decompose/value/Value;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/value/Value;Landroidx/compose/ui/Modifier;Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/decompose/router/stack/ChildStack;)Ljava/util/Set;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "currentKeys", "e", "(Landroidx/compose/runtime/saveable/SaveableStateHolder;Ljava/util/Set;Landroidx/compose/runtime/Composer;I)V", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChildrenKt {
    /* JADX INFO: renamed from: a */
    public static final void m54678a(final ChildStack stack, Modifier modifier, StackAnimation stackAnimation, final Function3 content, Composer composer, final int i3, final int i4) {
        StackAnimation stackAnimation2;
        Intrinsics.m151744j(stack, "stack");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-835894325);
        if ((i4 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i4 & 4) != 0) {
            stackAnimation = null;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-835894325, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.Children (Children.kt:23)");
        }
        final SaveableStateHolder saveableStateHolderM16581a = SaveableStateHolderKt.m16581a(composerMo14944y, 0);
        m54682e(saveableStateHolderM16581a, m54681d(stack), composerMo14944y, 72);
        StackAnimationProvider stackAnimationProvider = (StackAnimationProvider) composerMo14944y.mo14900C(StackAnimationProviderKt.m54746a());
        composerMo14944y.mo14908K(-1474232975);
        if (stackAnimation == null) {
            composerMo14944y.mo14908K(-1474232962);
            boolean zMo14935p = composerMo14944y.mo14935p(stackAnimationProvider);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = stackAnimationProvider.mo54745a();
                composerMo14944y.mo14902E(objMo14909L);
            }
            stackAnimation2 = (StackAnimation) objMo14909L;
            composerMo14944y.mo14919V();
        } else {
            stackAnimation2 = stackAnimation;
        }
        composerMo14944y.mo14919V();
        (stackAnimation2 == null ? EmptyStackAnimationKt.m54721a() : stackAnimation2).mo54702a(stack, modifier, ComposableLambdaKt.m16513b(composerMo14944y, 484021878, true, new Function3<Child.Created<Object, Object>, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$Children$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m54683b(final Child.Created child, Composer composer2, int i5) {
                Intrinsics.m151744j(child, "child");
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(484021878, i5, -1, "com.arkivanov.decompose.extensions.compose.stack.Children.<anonymous> (Children.kt:32)");
                }
                SaveableStateHolder saveableStateHolder = saveableStateHolderM16581a;
                String strM54639a = UtilsKt.m54639a(child.getConfiguration());
                final Function3 function3 = content;
                saveableStateHolder.mo6337e(strM54639a, ComposableLambdaKt.m16513b(composer2, -1631548235, true, new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$Children$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54684b(Composer composer3, int i6) {
                        if ((i6 & 11) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1631548235, i6, -1, "com.arkivanov.decompose.extensions.compose.stack.Children.<anonymous>.<anonymous> (Children.kt:33)");
                        }
                        function3.invoke(child, composer3, 8);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m54684b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }), composer2, 560);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m54683b((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.f175455a;
            }
        }), composerMo14944y, (i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 392);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier2 = modifier;
            final StackAnimation stackAnimation3 = stackAnimation;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$Children$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54685b(Composer composer2, int i5) {
                    ChildrenKt.m54678a(stack, modifier2, stackAnimation3, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54685b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m54679b(final Value stack, Modifier modifier, StackAnimation stackAnimation, final Function3 content, Composer composer, final int i3, final int i4) {
        Intrinsics.m151744j(stack, "stack");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(1228605788);
        if ((i4 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i4 & 4) != 0) {
            stackAnimation = null;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1228605788, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.Children (Children.kt:44)");
        }
        m54678a((ChildStack) SubscribeAsStateKt.m54659a(stack, null, composerMo14944y, 8, 1).getValue(), modifier, stackAnimation, content, composerMo14944y, 8 | (i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3 & 896) | (i3 & 7168), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier2 = modifier;
            final StackAnimation stackAnimation2 = stackAnimation;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$Children$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54686b(Composer composer2, int i5) {
                    ChildrenKt.m54679b(stack, modifier2, stackAnimation2, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54686b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    private static final Set m54681d(ChildStack childStack) {
        List items = childStack.getItems();
        HashSet hashSet = new HashSet();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            hashSet.add(UtilsKt.m54639a(((Child.Created) it.next()).getConfiguration()));
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m54682e(final SaveableStateHolder saveableStateHolder, final Set set, Composer composer, final int i3) {
        Composer composerMo14944y = composer.mo14944y(-290867539);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-290867539, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.retainStates (Children.kt:59)");
        }
        composerMo14944y.mo14908K(2099089454);
        boolean zMo14935p = composerMo14944y.mo14935p(saveableStateHolder);
        Object objMo14909L = composerMo14944y.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Keys(set);
            composerMo14944y.mo14902E(objMo14909L);
        }
        final Keys keys = (Keys) objMo14909L;
        composerMo14944y.mo14919V();
        EffectsKt.m15216a(saveableStateHolder, set, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$retainStates$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                Set set2 = keys.getSet();
                Set set3 = set;
                SaveableStateHolder saveableStateHolder2 = saveableStateHolder;
                for (Object obj : set2) {
                    if (!set3.contains(obj)) {
                        saveableStateHolder2.mo6336d(obj);
                    }
                }
                keys.m54690b(set);
                return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$retainStates$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                    }
                };
            }
        }, composerMo14944y, 72);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.ChildrenKt$retainStates$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54688b(Composer composer2, int i4) {
                    ChildrenKt.m54682e(saveableStateHolder, set, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54688b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
