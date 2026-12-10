package com.google.firebase.sessions.settings;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.SettingsCache", m151441f = "SettingsCache.kt", m151442l = {119}, m151443m = "updateConfigValue")
final class SettingsCache$updateConfigValue$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f92364l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SettingsCache f92365m;

    /* JADX INFO: renamed from: n */
    int f92366n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsCache$updateConfigValue$1(SettingsCache settingsCache, Continuation continuation) {
        super(continuation);
        this.f92365m = settingsCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92364l = obj;
        this.f92366n |= Integer.MIN_VALUE;
        return this.f92365m.m86833i(null, null, this);
    }
}
