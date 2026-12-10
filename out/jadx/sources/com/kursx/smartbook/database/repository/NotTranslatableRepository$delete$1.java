package com.kursx.smartbook.database.repository;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.NotTranslatableRepository", m151441f = "NotTranslatableRepository.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL, C13864o6.f102389f}, m151443m = "delete")
final class NotTranslatableRepository$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107562l;

    /* JADX INFO: renamed from: m */
    Object f107563m;

    /* JADX INFO: renamed from: n */
    Object f107564n;

    /* JADX INFO: renamed from: o */
    Object f107565o;

    /* JADX INFO: renamed from: p */
    Object f107566p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f107567q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ NotTranslatableRepository f107568r;

    /* JADX INFO: renamed from: s */
    int f107569s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotTranslatableRepository$delete$1(NotTranslatableRepository notTranslatableRepository, Continuation continuation) {
        super(continuation);
        this.f107568r = notTranslatableRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107567q = obj;
        this.f107569s |= Integer.MIN_VALUE;
        return this.f107568r.m101308b(null, null, this);
    }
}
