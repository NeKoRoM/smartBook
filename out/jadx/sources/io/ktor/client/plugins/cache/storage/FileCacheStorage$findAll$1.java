package io.ktor.client.plugins.cache.storage;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "findAll")
final class FileCacheStorage$findAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167121l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FileCacheStorage f167122m;

    /* JADX INFO: renamed from: n */
    int f167123n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$findAll$1(FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167122m = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167121l = obj;
        this.f167123n |= Integer.MIN_VALUE;
        return this.f167122m.mo146539c(null, this);
    }
}
