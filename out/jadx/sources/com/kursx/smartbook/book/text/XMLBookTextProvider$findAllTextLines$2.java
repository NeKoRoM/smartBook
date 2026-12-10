package com.kursx.smartbook.book.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.book.text.XMLBookTextProvider$findAllTextLines$2", m151441f = "XMLBookTextProvider.kt", m151442l = {69}, m151443m = "invokeSuspend")
final class XMLBookTextProvider$findAllTextLines$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106058l;

    /* JADX INFO: renamed from: m */
    Object f106059m;

    /* JADX INFO: renamed from: n */
    int f106060n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ XMLBookTextProvider f106061o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f106062p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XMLBookTextProvider$findAllTextLines$2(XMLBookTextProvider xMLBookTextProvider, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f106061o = xMLBookTextProvider;
        this.f106062p = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XMLBookTextProvider$findAllTextLines$2(this.f106061o, this.f106062p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((XMLBookTextProvider$findAllTextLines$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[Catch: ChapterNotFound -> 0x0017, TryCatch #0 {ChapterNotFound -> 0x0017, blocks: (B:6:0x0013, B:17:0x0052, B:16:0x0049, B:19:0x0058, B:21:0x0064, B:24:0x006b), top: B:30:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0052 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0049 -> B:17:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:33:0x0064
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r5.f106060n
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r5.f106059m
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r5.f106058l
            java.util.Iterator r3 = (java.util.Iterator) r3
            kotlin.ResultKt.m150695b(r6)     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            goto L52
        L17:
            r6 = move-exception
            goto L7a
        L19:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L21:
            kotlin.ResultKt.m150695b(r6)
            com.kursx.smartbook.book.text.XMLBookTextProvider r6 = r5.f106061o
            java.util.ArrayList r1 = r6.mo100306h()
            java.util.ArrayList r6 = com.kursx.smartbook.book.text.XMLBookTextProvider.m100361g(r6, r1)
            java.util.Iterator r6 = r6.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.m151743i(r6, r1)
            r3 = r6
        L38:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L7e
            java.lang.Object r6 = r3.next()
            java.lang.String r1 = "next(...)"
            kotlin.jvm.internal.Intrinsics.m151743i(r6, r1)
            com.kursx.fb2.Section r6 = (com.kursx.fb2.Section) r6
            java.util.List r6 = r6.m99310e()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            java.util.Iterator r6 = r6.iterator()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            r1 = r6
        L52:
            boolean r6 = r1.hasNext()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            if (r6 == 0) goto L38
            java.lang.Object r6 = r1.next()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            com.kursx.fb2.SectionChild r6 = (com.kursx.fb2.SectionChild) r6     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            java.lang.String r6 = r6.mo99277a()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            if (r6 == 0) goto L52
            int r4 = r6.length()     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            if (r4 != 0) goto L6b
            goto L52
        L6b:
            kotlin.jvm.functions.Function2 r4 = r5.f106062p     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            r5.f106058l = r3     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            r5.f106059m = r1     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            r5.f106060n = r2     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            java.lang.Object r6 = r4.invoke(r6, r5)     // Catch: com.kursx.smartbook.p211db.ChapterNotFound -> L17
            if (r6 != r0) goto L52
            return r0
        L7a:
            r6.printStackTrace()
            goto L38
        L7e:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.book.text.XMLBookTextProvider$findAllTextLines$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
