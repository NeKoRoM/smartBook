package io.ktor.client.plugins.cache.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {142, 143, 143, 144, 145, 148, 149, 152, 153, 154, 155, 158, 159, 163, 165}, m151443m = "readCache")
final class FileCacheStorage$readCache$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: A */
    int f167136A;

    /* JADX INFO: renamed from: l */
    Object f167137l;

    /* JADX INFO: renamed from: m */
    Object f167138m;

    /* JADX INFO: renamed from: n */
    Object f167139n;

    /* JADX INFO: renamed from: o */
    Object f167140o;

    /* JADX INFO: renamed from: p */
    Object f167141p;

    /* JADX INFO: renamed from: q */
    Object f167142q;

    /* JADX INFO: renamed from: r */
    Object f167143r;

    /* JADX INFO: renamed from: s */
    Object f167144s;

    /* JADX INFO: renamed from: t */
    Object f167145t;

    /* JADX INFO: renamed from: u */
    Object f167146u;

    /* JADX INFO: renamed from: v */
    Object f167147v;

    /* JADX INFO: renamed from: w */
    int f167148w;

    /* JADX INFO: renamed from: x */
    int f167149x;

    /* JADX INFO: renamed from: y */
    /* synthetic */ Object f167150y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ FileCacheStorage f167151z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$readCache$3(FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167151z = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167150y = obj;
        this.f167136A |= Integer.MIN_VALUE;
        return this.f167151z.m146563l(null, this);
    }
}
