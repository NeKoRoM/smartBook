package com.kursx.smartbook.p211db.dao;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.BookmarksDaoImpl", m151441f = "BookmarksDaoImpl.kt", m151442l = {293}, m151443m = "getLastBookmark")
final class BookmarksDaoImpl$getLastBookmark$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107807l;

    /* JADX INFO: renamed from: m */
    Object f107808m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f107809n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookmarksDaoImpl f107810o;

    /* JADX INFO: renamed from: p */
    int f107811p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookmarksDaoImpl$getLastBookmark$1(BookmarksDaoImpl bookmarksDaoImpl, Continuation continuation) {
        super(continuation);
        this.f107810o = bookmarksDaoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107809n = obj;
        this.f107811p |= Integer.MIN_VALUE;
        return this.f107810o.mo101411f(null, this);
    }
}
