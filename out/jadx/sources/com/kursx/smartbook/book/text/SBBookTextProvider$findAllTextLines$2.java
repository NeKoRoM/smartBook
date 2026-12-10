package com.kursx.smartbook.book.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.book.text.SBBookTextProvider$findAllTextLines$2", m151441f = "SBBookTextProvider.kt", m151442l = {64}, m151443m = "invokeSuspend")
final class SBBookTextProvider$findAllTextLines$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106027l;

    /* JADX INFO: renamed from: m */
    Object f106028m;

    /* JADX INFO: renamed from: n */
    Object f106029n;

    /* JADX INFO: renamed from: o */
    int f106030o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SBBookTextProvider f106031p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f106032q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SBBookTextProvider$findAllTextLines$2(SBBookTextProvider sBBookTextProvider, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f106031p = sBBookTextProvider;
        this.f106032q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SBBookTextProvider$findAllTextLines$2(this.f106031p, this.f106032q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SBBookTextProvider$findAllTextLines$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:1: B:9:0x003e->B:28:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:14:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r6.f106030o
            r2 = 1
            if (r1 == 0) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r6.f106029n
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r6.f106028m
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            java.lang.Object r4 = r6.f106027l
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.m150695b(r7)
            r7 = r4
            goto L6c
        L1c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L24:
            kotlin.ResultKt.m150695b(r7)
            com.kursx.smartbook.book.text.SBBookTextProvider r7 = r6.f106031p
            com.kursx.smartbook.db.table.BookEntity r7 = r7.getBookEntity()
            com.kursx.smartbook.shared.model.BookConfig r7 = r7.m101703f()
            java.util.ArrayList r7 = r7.m108830c()
            java.util.Iterator r7 = r7.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.m151743i(r7, r1)
        L3e:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r7.next()
            java.lang.String r3 = "next(...)"
            kotlin.jvm.internal.Intrinsics.m151743i(r1, r3)
            com.kursx.smartbook.shared.model.ChapterConfig r1 = (com.kursx.smartbook.shared.model.ChapterConfig) r1
            java.lang.String r1 = r1.getChapterPath()
            if (r1 == 0) goto L3e
            com.kursx.smartbook.book.text.SBBookTextProvider r3 = r6.f106031p
            kotlin.jvm.functions.Function2 r4 = r6.f106032q
            com.kursx.smartbook.common.StringUtil r5 = com.kursx.smartbook.common.StringUtil.f107087a
            java.util.ArrayList r1 = r5.m101067j(r1)
            com.kursx.smartbook.book.text.dto.ChapterDto r1 = r3.mo100338g(r1)
            java.util.List r1 = r1.getParagraphs()
            java.util.Iterator r1 = r1.iterator()
            r3 = r4
        L6c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r1.next()
            com.kursx.smartbook.book.text.dto.SbParagraphDto r4 = (com.kursx.smartbook.book.text.dto.SbParagraphDto) r4
            java.lang.String r4 = r4.getFrom()
            r6.f106027l = r7
            r6.f106028m = r3
            r6.f106029n = r1
            r6.f106030o = r2
            java.lang.Object r4 = r3.invoke(r4, r6)
            if (r4 != r0) goto L6c
            return r0
        L8b:
            kotlin.Unit r7 = kotlin.Unit.f175455a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.book.text.SBBookTextProvider$findAllTextLines$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
