package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.NotificationsRepository", m151441f = "NotificationsRepository.kt", m151442l = {19}, m151443m = "insert")
final class NotificationsRepository$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108027l;

    /* JADX INFO: renamed from: m */
    Object f108028m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f108029n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ NotificationsRepository f108030o;

    /* JADX INFO: renamed from: p */
    int f108031p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationsRepository$insert$1(NotificationsRepository notificationsRepository, Continuation continuation) {
        super(continuation);
        this.f108030o = notificationsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108029n = obj;
        this.f108031p |= Integer.MIN_VALUE;
        return this.f108030o.m101592d(null, null, this);
    }
}
