package com.arkivanov.mvikotlin.core.utils.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002R$\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"com/arkivanov/mvikotlin/core/utils/internal/AtomicKt$atomic$1", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Ljava/util/concurrent/atomic/AtomicReference;", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AtomicKt$atomic$1 extends AtomicReference<Object> implements AtomicRef<Object> {
    AtomicKt$atomic$1(Object obj) {
        super(obj);
    }

    @Override // com.arkivanov.mvikotlin.core.utils.internal.AtomicRef
    public Object getValue() {
        return get();
    }
}
