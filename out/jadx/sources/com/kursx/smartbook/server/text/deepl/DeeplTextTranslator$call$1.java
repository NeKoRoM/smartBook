package com.kursx.smartbook.server.text.deepl;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.text.deepl.DeeplTextTranslator", m151441f = "DeeplTextTranslator.kt", m151442l = {87}, m151443m = NotificationCompat.CATEGORY_CALL)
final class DeeplTextTranslator$call$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115056l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DeeplTextTranslator f115057m;

    /* JADX INFO: renamed from: n */
    int f115058n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeeplTextTranslator$call$1(DeeplTextTranslator deeplTextTranslator, Continuation continuation) {
        super(continuation);
        this.f115057m = deeplTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115056l = obj;
        this.f115058n |= Integer.MIN_VALUE;
        return this.f115057m.mo106016c(null, null, null, null, null, null, this);
    }
}
