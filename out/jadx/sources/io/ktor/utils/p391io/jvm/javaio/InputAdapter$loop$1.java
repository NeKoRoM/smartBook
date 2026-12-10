package io.ktor.utils.p391io.jvm.javaio;

import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005"}, m150671d2 = {"io/ktor/utils/io/jvm/javaio/InputAdapter$loop$1", "Lio/ktor/utils/io/jvm/javaio/BlockingAdapter;", "", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputAdapter$loop$1 extends BlockingAdapter {

    /* JADX INFO: renamed from: h */
    final /* synthetic */ InputAdapter f170267h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputAdapter$loop$1(Job job, InputAdapter inputAdapter) {
        super(job);
        this.f170267h = inputAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:25:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.jvm.javaio.BlockingAdapter
    /* JADX INFO: renamed from: j */
    protected java.lang.Object mo149141j(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.p391io.jvm.javaio.InputAdapter$loop$1$loop$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = (io.ktor.utils.p391io.jvm.javaio.InputAdapter$loop$1$loop$1) r0
            int r1 = r0.f170272p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f170272p = r1
            goto L18
        L13:
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = new io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f170270n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f170272p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r2 = r0.f170268l
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1 r2 = (io.ktor.utils.p391io.jvm.javaio.InputAdapter$loop$1) r2
            kotlin.ResultKt.m150695b(r10)
            goto L89
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L38:
            java.lang.Object r2 = r0.f170269m
            io.ktor.utils.io.jvm.javaio.BlockingAdapter r2 = (io.ktor.utils.p391io.jvm.javaio.BlockingAdapter) r2
            java.lang.Object r2 = r0.f170268l
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1 r2 = (io.ktor.utils.p391io.jvm.javaio.InputAdapter$loop$1) r2
            kotlin.ResultKt.m150695b(r10)
            goto L66
        L44:
            kotlin.ResultKt.m150695b(r10)
            r10 = 0
            r2 = r9
        L49:
            kotlinx.atomicfu.AtomicInt r5 = io.ktor.utils.p391io.jvm.javaio.BlockingAdapter.m149132c(r2)
            r5.m158232h(r10)
            r0.f170268l = r2
            r0.f170269m = r2
            r0.f170272p = r4
            java.lang.Object r10 = io.ktor.utils.p391io.jvm.javaio.BlockingAdapter.m149134e(r2, r0)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            if (r10 != r5) goto L63
            kotlin.coroutines.jvm.internal.DebugProbesKt.m151451c(r0)
        L63:
            if (r10 != r1) goto L66
            return r1
        L66:
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.ByteArray"
            kotlin.jvm.internal.Intrinsics.m151742h(r10, r5)
            byte[] r10 = (byte[]) r10
            io.ktor.utils.io.jvm.javaio.InputAdapter r5 = r2.f170267h
            io.ktor.utils.io.ByteReadChannel r5 = io.ktor.utils.p391io.jvm.javaio.InputAdapter.m149156a(r5)
            int r6 = r2.getOffset()
            int r7 = r2.getLength()
            r0.f170268l = r2
            r8 = 0
            r0.f170269m = r8
            r0.f170272p = r3
            java.lang.Object r10 = r5.mo148417F(r10, r6, r7, r0)
            if (r10 != r1) goto L89
            return r1
        L89:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r5 = -1
            if (r10 != r5) goto L49
            io.ktor.utils.io.jvm.javaio.InputAdapter r0 = r2.f170267h
            kotlinx.coroutines.CompletableJob r0 = io.ktor.utils.p391io.jvm.javaio.InputAdapter.m149157b(r0)
            r0.mo158363b()
            r2.m149137f(r10)
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.jvm.javaio.InputAdapter$loop$1.mo149141j(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
