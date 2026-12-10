package com.google.firebase.sessions.settings;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.SettingsCache", m151441f = "SettingsCache.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "removeConfigs$com_google_firebase_firebase_sessions")
final class SettingsCache$removeConfigs$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f92358l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SettingsCache f92359m;

    /* JADX INFO: renamed from: n */
    int f92360n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsCache$removeConfigs$1(SettingsCache settingsCache, Continuation continuation) {
        super(continuation);
        this.f92359m = settingsCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92358l = obj;
        this.f92360n |= Integer.MIN_VALUE;
        return this.f92359m.m86836e(this);
    }
}
