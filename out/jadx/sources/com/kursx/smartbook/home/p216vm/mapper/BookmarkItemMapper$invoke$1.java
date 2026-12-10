package com.kursx.smartbook.home.p216vm.mapper;

import com.json.C13864o6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.mapper.BookmarkItemMapper", m151441f = "BookmarkItemMapper.kt", m151442l = {43, 45, C13864o6.f102389f}, m151443m = "invoke")
final class BookmarkItemMapper$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110382l;

    /* JADX INFO: renamed from: m */
    Object f110383m;

    /* JADX INFO: renamed from: n */
    Object f110384n;

    /* JADX INFO: renamed from: o */
    Object f110385o;

    /* JADX INFO: renamed from: p */
    Object f110386p;

    /* JADX INFO: renamed from: q */
    Object f110387q;

    /* JADX INFO: renamed from: r */
    Object f110388r;

    /* JADX INFO: renamed from: s */
    Object f110389s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f110390t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ BookmarkItemMapper f110391u;

    /* JADX INFO: renamed from: v */
    int f110392v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookmarkItemMapper$invoke$1(BookmarkItemMapper bookmarkItemMapper, Continuation continuation) {
        super(continuation);
        this.f110391u = bookmarkItemMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110390t = obj;
        this.f110392v |= Integer.MIN_VALUE;
        return this.f110391u.m103527b(null, null, false, this);
    }
}
