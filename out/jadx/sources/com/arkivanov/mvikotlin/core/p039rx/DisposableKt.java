package com.arkivanov.mvikotlin.core.p039rx;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u00012\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lkotlin/Function1;", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "", "Lkotlin/ExtensionFunctionType;", "onDispose", "a", "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DisposableKt {
    /* JADX INFO: renamed from: a */
    public static final Disposable m55212a(final Function1 onDispose) {
        Intrinsics.m151744j(onDispose, "onDispose");
        return new Disposable() { // from class: com.arkivanov.mvikotlin.core.rx.DisposableKt$Disposable$2

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private volatile boolean isDisposed;

            /* JADX INFO: renamed from: a */
            public void m55214a(boolean z2) {
                this.isDisposed = z2;
            }

            @Override // com.arkivanov.mvikotlin.core.p039rx.Disposable
            public void dispose() {
                m55214a(true);
                onDispose.invoke(this);
            }
        };
    }
}
