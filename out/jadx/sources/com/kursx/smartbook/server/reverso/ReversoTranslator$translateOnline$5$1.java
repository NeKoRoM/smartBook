package com.kursx.smartbook.server.reverso;

import com.kursx.smartbook.entities.Direction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.reverso.ReversoTranslator$translateOnline$5$1", m151441f = "ReversoTranslator.kt", m151442l = {161, 164, 172}, m151443m = "invokeSuspend")
final class ReversoTranslator$translateOnline$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f114974l;

    /* JADX INFO: renamed from: m */
    Object f114975m;

    /* JADX INFO: renamed from: n */
    int f114976n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f114977o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f114978p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ReversoResponse f114979q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ReversoTranslator f114980r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Direction f114981s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReversoTranslator$translateOnline$5$1(String str, ReversoResponse reversoResponse, ReversoTranslator reversoTranslator, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f114978p = str;
        this.f114979q = reversoResponse;
        this.f114980r = reversoTranslator;
        this.f114981s = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReversoTranslator$translateOnline$5$1 reversoTranslator$translateOnline$5$1 = new ReversoTranslator$translateOnline$5$1(this.f114978p, this.f114979q, this.f114980r, this.f114981s, continuation);
        reversoTranslator$translateOnline$5$1.f114977o = obj;
        return reversoTranslator$translateOnline$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReversoTranslator$translateOnline$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fe -> B:42:0x0100). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.server.reverso.ReversoTranslator$translateOnline$5$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
