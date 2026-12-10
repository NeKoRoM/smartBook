package com.kursx.smartbook.server.p220ai.gpt;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ai.gpt.ChatGptTextTranslator", m151441f = "ChatGptTextTranslator.kt", m151442l = {147}, m151443m = NotificationCompat.CATEGORY_CALL)
final class ChatGptTextTranslator$call$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114710l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChatGptTextTranslator f114711m;

    /* JADX INFO: renamed from: n */
    int f114712n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatGptTextTranslator$call$1(ChatGptTextTranslator chatGptTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114711m = chatGptTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114710l = obj;
        this.f114712n |= Integer.MIN_VALUE;
        return this.f114711m.mo106016c(null, null, null, null, null, null, this);
    }
}
