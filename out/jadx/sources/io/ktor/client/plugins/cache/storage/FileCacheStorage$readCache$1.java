package io.ktor.client.plugins.cache.storage;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {185, 107, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "readCache")
final class FileCacheStorage$readCache$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167124l;

    /* JADX INFO: renamed from: m */
    Object f167125m;

    /* JADX INFO: renamed from: n */
    Object f167126n;

    /* JADX INFO: renamed from: o */
    Object f167127o;

    /* JADX INFO: renamed from: p */
    Object f167128p;

    /* JADX INFO: renamed from: q */
    Object f167129q;

    /* JADX INFO: renamed from: r */
    int f167130r;

    /* JADX INFO: renamed from: s */
    int f167131s;

    /* JADX INFO: renamed from: t */
    int f167132t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f167133u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ FileCacheStorage f167134v;

    /* JADX INFO: renamed from: w */
    int f167135w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$readCache$1(FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167134v = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167133u = obj;
        this.f167135w |= Integer.MIN_VALUE;
        return this.f167134v.m146564m(null, this);
    }
}
