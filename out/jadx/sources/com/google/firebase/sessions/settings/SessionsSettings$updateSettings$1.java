package com.google.firebase.sessions.settings;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.SessionsSettings", m151441f = "SessionsSettings.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS, 139}, m151443m = "updateSettings")
final class SessionsSettings$updateSettings$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f92343l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f92344m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SessionsSettings f92345n;

    /* JADX INFO: renamed from: o */
    int f92346o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionsSettings$updateSettings$1(SessionsSettings sessionsSettings, Continuation continuation) {
        super(continuation);
        this.f92345n = sessionsSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92344m = obj;
        this.f92346o |= Integer.MIN_VALUE;
        return this.f92345n.m86825g(this);
    }
}
