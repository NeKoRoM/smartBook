package com.google.firebase.sessions.settings;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.RemoteSettings", m151441f = "RemoteSettings.kt", m151442l = {170, 76, 94}, m151443m = "updateSettings")
final class RemoteSettings$updateSettings$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f92311l;

    /* JADX INFO: renamed from: m */
    Object f92312m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f92313n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RemoteSettings f92314o;

    /* JADX INFO: renamed from: p */
    int f92315p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteSettings$updateSettings$1(RemoteSettings remoteSettings, Continuation continuation) {
        super(continuation);
        this.f92314o = remoteSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92313n = obj;
        this.f92315p |= Integer.MIN_VALUE;
        return this.f92314o.mo86803b(this);
    }
}
