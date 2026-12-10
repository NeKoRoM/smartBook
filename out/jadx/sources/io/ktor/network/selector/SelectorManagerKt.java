package io.ktor.network.selector;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlin/coroutines/CoroutineContext;", "dispatcher", "Lio/ktor/network/selector/SelectorManager;", "a", "(Lkotlin/coroutines/CoroutineContext;)Lio/ktor/network/selector/SelectorManager;", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SelectorManagerKt {
    /* JADX INFO: renamed from: a */
    public static final SelectorManager m147581a(CoroutineContext dispatcher) {
        Intrinsics.m151744j(dispatcher, "dispatcher");
        return new ActorSelectorManager(dispatcher);
    }
}
