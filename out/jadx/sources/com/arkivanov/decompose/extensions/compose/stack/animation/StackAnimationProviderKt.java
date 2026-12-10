package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimationProvider;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalStackAnimationProvider", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class StackAnimationProviderKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f61338a = CompositionLocalKt.m15172e(null, new Function0<StackAnimationProvider>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProviderKt$LocalStackAnimationProvider$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final StackAnimationProvider invoke() {
            return new StackAnimationProvider() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProviderKt$LocalStackAnimationProvider$1.1
                @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProvider
                /* JADX INFO: renamed from: a */
                public StackAnimation mo54745a() {
                    return null;
                }
            };
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final ProvidableCompositionLocal m54746a() {
        return f61338a;
    }
}
