package com.arkivanov.decompose.extensions.compose.pages;

import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.Ref;
import com.arkivanov.decompose.UtilsKt;
import com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt;
import com.arkivanov.decompose.router.pages.ChildPages;
import com.arkivanov.decompose.value.Value;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001aõ\u0002\u0010\u001e\u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u00032!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0094\u0001\b\u0002\u0010\u001a\u001a\u008d\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0012.\u0012,\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012>\u0012<\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0019¢\u0006\u0002\b\u00162 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001b\u0012\u0004\u0012\u00020\u00000\u00062F\u0010\u0018\u001aB\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aï\u0002\u0010 \u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0094\u0001\b\u0002\u0010\u001a\u001a\u008d\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0012.\u0012,\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012>\u0012<\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0019¢\u0006\u0002\b\u00162 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001b\u0012\u0004\u0012\u00020\u00000\u00062F\u0010\u0018\u001aB\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b \u0010!\u001a\u009b\u0001\u0010\"\u001a\u008d\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0012.\u0012,\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012>\u0012<\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0019¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\"\u0010#*\u009c\u0002\b\u0000\u0010$\"\u0089\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0012.\u0012,\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012>\u0012<\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0002\b\u00162\u0089\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0012.\u0012,\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012>\u0012<\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0002\b\u0016¨\u0006&²\u0006,\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00008\nX\u008a\u0084\u0002"}, m150671d2 = {"", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/value/Value;", "Lcom/arkivanov/decompose/router/pages/ChildPages;", "pages", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "onPageSelected", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;", "scrollAnimation", "Lkotlin/Function4;", "Landroidx/compose/foundation/pager/PagerState;", C14170v8.h.f104159W, "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "pageContent", "Lcom/arkivanov/decompose/extensions/compose/pages/Pager;", "pager", "Lcom/arkivanov/decompose/Child;", "Lkotlin/Function3;", "page", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/value/Value;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "a", "(Lcom/arkivanov/decompose/router/pages/ChildPages;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function6;", "Pager", "state", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagesKt {
    /* JADX INFO: renamed from: a */
    public static final void m54665a(final ChildPages pages, final Function1 onPageSelected, Modifier modifier, PagesScrollAnimation pagesScrollAnimation, Function6 function6, Function1 function1, final Function5 pageContent, Composer composer, final int i3, final int i4) {
        Function6 function6M54668d;
        int i5;
        Intrinsics.m151744j(pages, "pages");
        Intrinsics.m151744j(onPageSelected, "onPageSelected");
        Intrinsics.m151744j(pageContent, "pageContent");
        Composer composerMo14944y = composer.mo14944y(-1611246862);
        Modifier modifier2 = (i4 & 4) != 0 ? Modifier.INSTANCE : modifier;
        PagesScrollAnimation pagesScrollAnimation2 = (i4 & 8) != 0 ? PagesScrollAnimation.Disabled.f61213a : pagesScrollAnimation;
        if ((i4 & 16) != 0) {
            function6M54668d = m54668d();
            i5 = i3 & (-57345);
        } else {
            function6M54668d = function6;
            i5 = i3;
        }
        final Function1 function2 = (i4 & 32) != 0 ? new Function1<Child<Object, Object>, String>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(Child it) {
                Intrinsics.m151744j(it, "it");
                return UtilsKt.m54639a(it.getConfiguration());
            }
        } : function1;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1611246862, i5, -1, "com.arkivanov.decompose.extensions.compose.pages.Pages (Pages.kt:65)");
        }
        int selectedIndex = pages.getSelectedIndex();
        final PagerState pagerStateM6794l = PagerStateKt.m6794l(selectedIndex, 0.0f, new Function0<Integer>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$state$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(pages.getItems().size());
            }
        }, composerMo14944y, 0, 2);
        EffectsKt.m15220e(Integer.valueOf(selectedIndex), new PagesKt$Pages$4(pagerStateM6794l, selectedIndex, pagesScrollAnimation2, null), composerMo14944y, 64);
        Integer numValueOf = Integer.valueOf(pagerStateM6794l.m6772u());
        Integer numValueOf2 = Integer.valueOf(pagerStateM6794l.m6759Q());
        composerMo14944y.mo14908K(1679204599);
        boolean zMo14935p = composerMo14944y.mo14935p(pagerStateM6794l) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composerMo14944y.mo14935p(onPageSelected)) || (i3 & 48) == 32);
        Object objMo14909L = composerMo14944y.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                    Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                    if (pagerStateM6794l.m6772u() == pagerStateM6794l.m6759Q()) {
                        onPageSelected.invoke(Integer.valueOf(pagerStateM6794l.m6772u()));
                    }
                    return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$5$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                        }
                    };
                }
            };
            composerMo14944y.mo14902E(objMo14909L);
        }
        composerMo14944y.mo14919V();
        EffectsKt.m15216a(numValueOf, numValueOf2, (Function1) objMo14909L, composerMo14944y, 0);
        function6M54668d.invoke(modifier2, pagerStateM6794l, new Function1<Integer, Object>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m54673b(int i6) {
                return function2.invoke(pages.getItems().get(i6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m54673b(((Number) obj).intValue());
            }
        }, ComposableLambdaKt.m16513b(composerMo14944y, -1789618142, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m54674b(PagerScope invoke, int i6, Composer composer2, int i7) {
                Intrinsics.m151744j(invoke, "$this$invoke");
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1789618142, i7, -1, "com.arkivanov.decompose.extensions.compose.pages.Pages.<anonymous> (Pages.kt:95)");
                }
                Child child = (Child) pages.getItems().get(i6);
                Object configuration = child.getConfiguration();
                composer2.mo14908K(5447112);
                boolean zMo14935p2 = composer2.mo14935p(configuration);
                Object objMo14909L2 = composer2.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Ref(child.getInstance());
                    composer2.mo14902E(objMo14909L2);
                }
                Ref ref = (Ref) objMo14909L2;
                composer2.mo14919V();
                if (child.getInstance() != null) {
                    ref.m54627b(child.getInstance());
                }
                Object value = ref.getValue();
                if (value != null) {
                    pageContent.mo15299w(invoke, Integer.valueOf(i6), value, composer2, Integer.valueOf((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8));
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m54674b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }), composerMo14944y, Integer.valueOf(((i5 >> 6) & 14) | 3072 | (57344 & i5)));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier3 = modifier2;
            final PagesScrollAnimation pagesScrollAnimation3 = pagesScrollAnimation2;
            final Function6 function7 = function6M54668d;
            final Function1 function3 = function2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54675b(Composer composer2, int i6) {
                    PagesKt.m54665a(pages, onPageSelected, modifier3, pagesScrollAnimation3, function7, function3, pageContent, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54675b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m54666b(final Value pages, final Function1 onPageSelected, Modifier modifier, PagesScrollAnimation pagesScrollAnimation, Function6 function6, Function1 function1, final Function5 pageContent, Composer composer, final int i3, final int i4) {
        Function6 function6M54668d;
        int i5;
        Intrinsics.m151744j(pages, "pages");
        Intrinsics.m151744j(onPageSelected, "onPageSelected");
        Intrinsics.m151744j(pageContent, "pageContent");
        Composer composerMo14944y = composer.mo14944y(245288695);
        Modifier modifier2 = (i4 & 4) != 0 ? Modifier.INSTANCE : modifier;
        PagesScrollAnimation pagesScrollAnimation2 = (i4 & 8) != 0 ? PagesScrollAnimation.Disabled.f61213a : pagesScrollAnimation;
        if ((i4 & 16) != 0) {
            i5 = i3 & (-57345);
            function6M54668d = m54668d();
        } else {
            function6M54668d = function6;
            i5 = i3;
        }
        Function1 function2 = (i4 & 32) != 0 ? new Function1<Child<Object, Object>, String>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(Child it) {
                Intrinsics.m151744j(it, "it");
                return UtilsKt.m54639a(it.getConfiguration());
            }
        } : function1;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(245288695, i5, -1, "com.arkivanov.decompose.extensions.compose.pages.Pages (Pages.kt:37)");
        }
        m54665a(m54667c(SubscribeAsStateKt.m54659a(pages, null, composerMo14944y, 8, 1)), onPageSelected, modifier2, pagesScrollAnimation2, function6M54668d, function2, pageContent, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier3 = modifier2;
            final PagesScrollAnimation pagesScrollAnimation3 = pagesScrollAnimation2;
            final Function6 function7 = function6M54668d;
            final Function1 function3 = function2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54670b(Composer composer2, int i6) {
                    PagesKt.m54666b(pages, onPageSelected, modifier3, pagesScrollAnimation3, function7, function3, pageContent, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54670b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final ChildPages m54667c(State state) {
        return (ChildPages) state.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final Function6 m54668d() {
        return ComposableSingletons$PagesKt.f61175a.m54662a();
    }
}
