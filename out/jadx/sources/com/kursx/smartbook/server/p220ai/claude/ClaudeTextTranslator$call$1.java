package com.kursx.smartbook.server.p220ai.claude;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ai.claude.ClaudeTextTranslator", m151441f = "ClaudeTextTranslator.kt", m151442l = {102}, m151443m = NotificationCompat.CATEGORY_CALL)
final class ClaudeTextTranslator$call$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114696l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ClaudeTextTranslator f114697m;

    /* JADX INFO: renamed from: n */
    int f114698n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClaudeTextTranslator$call$1(ClaudeTextTranslator claudeTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114697m = claudeTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114696l = obj;
        this.f114698n |= Integer.MIN_VALUE;
        return this.f114697m.mo106016c(null, null, null, null, null, null, this);
    }
}
