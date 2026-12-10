package io.ktor.client.engine.cio;

import io.ktor.client.utils.CoroutineDispatcherUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/CoroutineDispatcher;", "invoke"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
final class CIOEngine$dispatcher$2 extends Lambda implements Function0<CoroutineDispatcher> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CIOEngine f166502g;

    @Override // kotlin.jvm.functions.Function0
    public final CoroutineDispatcher invoke() {
        return CoroutineDispatcherUtilsKt.m146830a(Dispatchers.f180734a, this.f166502g.getConfig().getThreadsCount(), "ktor-cio-dispatcher");
    }
}
