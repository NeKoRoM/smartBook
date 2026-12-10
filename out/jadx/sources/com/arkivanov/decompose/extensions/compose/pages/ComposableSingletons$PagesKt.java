package com.arkivanov.decompose.extensions.compose.pages;

import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ComposableSingletons$PagesKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$PagesKt f61175a = new ComposableSingletons$PagesKt();

    /* JADX INFO: renamed from: b */
    public static Function6 f61176b = ComposableLambdaKt.m16514c(1288179526, false, new Function6<Modifier, PagerState, Function1<? super Integer, ? extends Object>, Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.pages.ComposableSingletons$PagesKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m54663b(Modifier modifier, PagerState state, Function1 key, Function4 pageContent, Composer composer, int i3) {
            int i4;
            Intrinsics.m151744j(modifier, "modifier");
            Intrinsics.m151744j(state, "state");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(pageContent, "pageContent");
            if ((i3 & 14) == 0) {
                i4 = (composer.mo14935p(modifier) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 0) {
                i4 |= composer.mo14935p(state) ? 32 : 16;
            }
            if ((i3 & 896) == 0) {
                i4 |= composer.mo14911N(key) ? 256 : 128;
            }
            if ((i3 & 7168) == 0) {
                i4 |= composer.mo14911N(pageContent) ? C13781a.f101803n : 1024;
            }
            if ((46811 & i4) == 9362 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1288179526, i4, -1, "com.arkivanov.decompose.extensions.compose.pages.ComposableSingletons$PagesKt.lambda-1.<anonymous> (Pages.kt:113)");
            }
            int i5 = i4 >> 3;
            PagerKt.HorizontalPager-xYaah8o(state, modifier, null, null, 0, 0.0f, null, null, false, false, key, null, pageContent, composer, (i5 & 14) | ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), ((i4 >> 6) & 14) | (i5 & 896), 3068);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            m54663b((Modifier) obj, (PagerState) obj2, (Function1) obj3, (Function4) obj4, (Composer) obj5, ((Number) obj6).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function6 f61177c = ComposableLambdaKt.m16514c(-1651530956, false, new Function6<Modifier, PagerState, Function1<? super Integer, ? extends Object>, Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.pages.ComposableSingletons$PagesKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m54664b(Modifier modifier, PagerState state, Function1 key, Function4 pageContent, Composer composer, int i3) {
            int i4;
            Intrinsics.m151744j(modifier, "modifier");
            Intrinsics.m151744j(state, "state");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(pageContent, "pageContent");
            if ((i3 & 14) == 0) {
                i4 = (composer.mo14935p(modifier) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 0) {
                i4 |= composer.mo14935p(state) ? 32 : 16;
            }
            if ((i3 & 896) == 0) {
                i4 |= composer.mo14911N(key) ? 256 : 128;
            }
            if ((i3 & 7168) == 0) {
                i4 |= composer.mo14911N(pageContent) ? C13781a.f101803n : 1024;
            }
            if ((46811 & i4) == 9362 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1651530956, i4, -1, "com.arkivanov.decompose.extensions.compose.pages.ComposableSingletons$PagesKt.lambda-2.<anonymous> (Pages.kt:125)");
            }
            int i5 = i4 >> 3;
            PagerKt.VerticalPager-xYaah8o(state, modifier, null, null, 0, 0.0f, null, null, false, false, key, null, pageContent, composer, (i5 & 14) | ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), ((i4 >> 6) & 14) | (i5 & 896), 3068);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            m54664b((Modifier) obj, (PagerState) obj2, (Function1) obj3, (Function4) obj4, (Composer) obj5, ((Number) obj6).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function6 m54662a() {
        return f61176b;
    }
}
