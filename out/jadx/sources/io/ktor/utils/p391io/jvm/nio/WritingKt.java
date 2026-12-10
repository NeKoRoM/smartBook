package io.ktor.utils.p391io.jvm.nio;

import io.ktor.utils.p391io.ByteReadChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/channels/WritableByteChannel;", "channel", "", "limit", "a", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/channels/WritableByteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WritingKt {
    /* JADX WARN: Code duplicated, block: B:28:0x0078 A[PHI: r2 r7 r9 r11
      0x0078: PHI (r2v2 kotlin.jvm.functions.Function1<java.nio.ByteBuffer, kotlin.Unit>) = 
      (r2v1 kotlin.jvm.functions.Function1<java.nio.ByteBuffer, kotlin.Unit>)
      (r2v3 kotlin.jvm.functions.Function1<java.nio.ByteBuffer, kotlin.Unit>)
     binds: [B:27:0x006e, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r7v8 io.ktor.utils.io.ByteReadChannel) = (r7v0 io.ktor.utils.io.ByteReadChannel), (r7v9 io.ktor.utils.io.ByteReadChannel) binds: [B:27:0x006e, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r9v1 long) = (r9v0 long), (r9v2 long) binds: [B:27:0x006e, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r11v10 kotlin.jvm.internal.Ref$LongRef) = (r11v5 kotlin.jvm.internal.Ref$LongRef), (r11v11 kotlin.jvm.internal.Ref$LongRef) binds: [B:27:0x006e, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008d -> B:33:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m149174a(io.ktor.utils.p391io.ByteReadChannel r7, final java.nio.channels.WritableByteChannel r8, final long r9, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.utils.p391io.jvm.nio.WritingKt$copyTo$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.jvm.nio.WritingKt$copyTo$1 r0 = (io.ktor.utils.p391io.jvm.nio.WritingKt$copyTo$1) r0
            int r1 = r0.f170330q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f170330q = r1
            goto L18
        L13:
            io.ktor.utils.io.jvm.nio.WritingKt$copyTo$1 r0 = new io.ktor.utils.io.jvm.nio.WritingKt$copyTo$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f170329p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f170330q
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            long r7 = r0.f170328o
            java.lang.Object r9 = r0.f170327n
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r0.f170326m
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            java.lang.Object r2 = r0.f170325l
            io.ktor.utils.io.ByteReadChannel r2 = (io.ktor.utils.p391io.ByteReadChannel) r2
            kotlin.ResultKt.m150695b(r11)
            r11 = r10
            r6 = r2
            r2 = r9
            r9 = r7
            r7 = r6
            goto L90
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            kotlin.ResultKt.m150695b(r11)
            r4 = 0
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 < 0) goto L9d
            boolean r11 = r8 instanceof java.nio.channels.SelectableChannel
            if (r11 == 0) goto L63
            r11 = r8
            java.nio.channels.SelectableChannel r11 = (java.nio.channels.SelectableChannel) r11
            boolean r11 = r11.isBlocking()
            if (r11 == 0) goto L5b
            goto L63
        L5b:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Non-blocking channels are not supported"
            r7.<init>(r8)
            throw r7
        L63:
            boolean r11 = r7.mo148439U()
            if (r11 == 0) goto L6e
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.m151438f(r4)
            return r7
        L6e:
            kotlin.jvm.internal.Ref$LongRef r11 = new kotlin.jvm.internal.Ref$LongRef
            r11.<init>()
            io.ktor.utils.io.jvm.nio.WritingKt$copyTo$copy$1 r2 = new io.ktor.utils.io.jvm.nio.WritingKt$copyTo$copy$1
            r2.<init>()
        L78:
            long r4 = r11.f175968b
            int r8 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r8 >= 0) goto L96
            r0.f170325l = r7
            r0.f170326m = r11
            r0.f170327n = r2
            r0.f170328o = r9
            r0.f170330q = r3
            r8 = 0
            java.lang.Object r8 = r7.mo148428N(r8, r2, r0)
            if (r8 != r1) goto L90
            return r1
        L90:
            boolean r8 = r7.mo148439U()
            if (r8 == 0) goto L78
        L96:
            long r7 = r11.f175968b
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.m151438f(r7)
            return r7
        L9d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Limit shouldn't be negative: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.jvm.nio.WritingKt.m149174a(io.ktor.utils.io.ByteReadChannel, java.nio.channels.WritableByteChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m149175b(ByteReadChannel byteReadChannel, WritableByteChannel writableByteChannel, long j3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return m149174a(byteReadChannel, writableByteChannel, j3, continuation);
    }
}
