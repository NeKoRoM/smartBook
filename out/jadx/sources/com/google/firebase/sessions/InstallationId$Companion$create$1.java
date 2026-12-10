package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.InstallationId$Companion", m151441f = "InstallationId.kt", m151442l = {32, 40}, m151443m = "create")
final class InstallationId$Companion$create$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f92159l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f92160m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InstallationId.Companion f92161n;

    /* JADX INFO: renamed from: o */
    int f92162o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InstallationId$Companion$create$1(InstallationId.Companion companion, Continuation continuation) {
        super(continuation);
        this.f92161n = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92160m = obj;
        this.f92162o |= Integer.MIN_VALUE;
        return this.f92161n.m86698a(null, this);
    }
}
