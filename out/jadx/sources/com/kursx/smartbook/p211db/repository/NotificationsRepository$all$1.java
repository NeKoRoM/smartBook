package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.NotificationsRepository", m151441f = "NotificationsRepository.kt", m151442l = {37}, m151443m = "all")
final class NotificationsRepository$all$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f108019l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NotificationsRepository f108020m;

    /* JADX INFO: renamed from: n */
    int f108021n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationsRepository$all$1(NotificationsRepository notificationsRepository, Continuation continuation) {
        super(continuation);
        this.f108020m = notificationsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108019l = obj;
        this.f108021n |= Integer.MIN_VALUE;
        return this.f108020m.m101589a(this);
    }
}
