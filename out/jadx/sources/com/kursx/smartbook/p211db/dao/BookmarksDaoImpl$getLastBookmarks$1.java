package com.kursx.smartbook.p211db.dao;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.BookmarksDaoImpl", m151441f = "BookmarksDaoImpl.kt", m151442l = {259}, m151443m = "getLastBookmarks")
final class BookmarksDaoImpl$getLastBookmarks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107812l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107813m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookmarksDaoImpl f107814n;

    /* JADX INFO: renamed from: o */
    int f107815o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookmarksDaoImpl$getLastBookmarks$1(BookmarksDaoImpl bookmarksDaoImpl, Continuation continuation) {
        super(continuation);
        this.f107814n = bookmarksDaoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107813m = obj;
        this.f107815o |= Integer.MIN_VALUE;
        return this.f107814n.mo101407b(this);
    }
}
