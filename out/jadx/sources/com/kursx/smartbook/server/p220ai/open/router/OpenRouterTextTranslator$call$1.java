package com.kursx.smartbook.server.p220ai.open.router;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ai.open.router.OpenRouterTextTranslator", m151441f = "OpenRouterTextTranslator.kt", m151442l = {77}, m151443m = NotificationCompat.CATEGORY_CALL)
final class OpenRouterTextTranslator$call$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114724l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OpenRouterTextTranslator f114725m;

    /* JADX INFO: renamed from: n */
    int f114726n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterTextTranslator$call$1(OpenRouterTextTranslator openRouterTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114725m = openRouterTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114724l = obj;
        this.f114726n |= Integer.MIN_VALUE;
        return this.f114725m.mo106016c(null, null, null, null, null, null, this);
    }
}
