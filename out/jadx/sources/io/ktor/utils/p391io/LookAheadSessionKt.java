package io.ktor.utils.p391io;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u0007*\u00020\u00002\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m150671d2 = {"Lio/ktor/utils/io/LookAheadSuspendSession;", "Lkotlin/Function2;", "Ljava/nio/ByteBuffer;", "Lkotlin/coroutines/Continuation;", "", "", "visitor", "", "a", "(Lio/ktor/utils/io/LookAheadSuspendSession;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LookAheadSessionKt {
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006c -> B:17:0x004d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0083 -> B:30:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m148690a(io.ktor.utils.p391io.LookAheadSuspendSession r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.p391io.LookAheadSessionKt$consumeEachRemaining$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1 r0 = (io.ktor.utils.p391io.LookAheadSessionKt$consumeEachRemaining$1) r0
            int r1 = r0.f170068p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f170068p = r1
            goto L18
        L13:
            io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1 r0 = new io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f170067o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f170068p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            int r6 = r0.f170066n
            java.lang.Object r7 = r0.f170065m
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r2 = r0.f170064l
            io.ktor.utils.io.LookAheadSuspendSession r2 = (io.ktor.utils.p391io.LookAheadSuspendSession) r2
            kotlin.ResultKt.m150695b(r8)
            goto L86
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            java.lang.Object r6 = r0.f170065m
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = r0.f170064l
            io.ktor.utils.io.LookAheadSuspendSession r7 = (io.ktor.utils.p391io.LookAheadSuspendSession) r7
            kotlin.ResultKt.m150695b(r8)
            goto L64
        L4a:
            kotlin.ResultKt.m150695b(r8)
        L4d:
            r8 = 0
            java.nio.ByteBuffer r8 = r6.mo148443a(r8, r4)
            if (r8 != 0) goto L70
            r0.f170064l = r6
            r0.f170065m = r7
            r0.f170068p = r4
            java.lang.Object r8 = r6.mo148445b(r4, r0)
            if (r8 != r1) goto L61
            return r1
        L61:
            r5 = r7
            r7 = r6
            r6 = r5
        L64:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L93
            r5 = r7
            r7 = r6
            r6 = r5
            goto L4d
        L70:
            int r2 = r8.remaining()
            r0.f170064l = r6
            r0.f170065m = r7
            r0.f170066n = r2
            r0.f170068p = r3
            java.lang.Object r8 = r7.invoke(r8, r0)
            if (r8 != r1) goto L83
            return r1
        L83:
            r5 = r2
            r2 = r6
            r6 = r5
        L86:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r2.mo148449e(r6)
            if (r8 == 0) goto L93
            r6 = r2
            goto L4d
        L93:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.LookAheadSessionKt.m148690a(io.ktor.utils.io.LookAheadSuspendSession, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
