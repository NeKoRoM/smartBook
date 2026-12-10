package io.ktor.utils.p391io.jvm.nio;

import io.ktor.utils.p391io.ByteWriteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectableChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ch", "", "limit", "a", "(Ljava/nio/channels/ReadableByteChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadingKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009d -> B:31:0x00a0). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    public static final Object m149172a(final ReadableByteChannel readableByteChannel, ByteWriteChannel byteWriteChannel, final long j3, Continuation continuation) {
        ReadingKt$copyTo$1 readingKt$copyTo$1;
        final Ref.BooleanRef booleanRef;
        Function1<ByteBuffer, Unit> function1;
        int i3;
        Ref.LongRef longRef;
        long j4;
        if (continuation instanceof ReadingKt$copyTo$1) {
            readingKt$copyTo$1 = (ReadingKt$copyTo$1) continuation;
            int i4 = readingKt$copyTo$1.f170320s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                readingKt$copyTo$1.f170320s = i4 - Integer.MIN_VALUE;
            } else {
                readingKt$copyTo$1 = new ReadingKt$copyTo$1(continuation);
            }
        } else {
            readingKt$copyTo$1 = new ReadingKt$copyTo$1(continuation);
        }
        Object obj = readingKt$copyTo$1.f170319r;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = readingKt$copyTo$1.f170320s;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            if (j3 < 0) {
                throw new IllegalArgumentException(("Limit shouldn't be negative: " + j3).toString());
            }
            if ((readableByteChannel instanceof SelectableChannel) && !((SelectableChannel) readableByteChannel).isBlocking()) {
                throw new IllegalArgumentException("Non-blocking channels are not supported");
            }
            final Ref.LongRef longRef2 = new Ref.LongRef();
            booleanRef = new Ref.BooleanRef();
            function1 = new Function1<ByteBuffer, Unit>() { // from class: io.ktor.utils.io.jvm.nio.ReadingKt$copyTo$copy$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m149173b(ByteBuffer bb) throws IOException {
                    Intrinsics.m151744j(bb, "bb");
                    long j5 = j3 - longRef2.f175968b;
                    if (j5 >= bb.remaining()) {
                        int i6 = readableByteChannel.read(bb);
                        if (i6 == -1) {
                            booleanRef.f175962b = true;
                            return;
                        } else {
                            longRef2.f175968b += (long) i6;
                            return;
                        }
                    }
                    int iLimit = bb.limit();
                    bb.limit(bb.position() + ((int) j5));
                    int i7 = readableByteChannel.read(bb);
                    if (i7 == -1) {
                        booleanRef.f175962b = true;
                    } else {
                        longRef2.f175968b += (long) i7;
                    }
                    bb.limit(iLimit);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws IOException {
                    m149173b((ByteBuffer) obj2);
                    return Unit.f175455a;
                }
            };
            i3 = !byteWriteChannel.getAutoFlush() ? 1 : 0;
            longRef = longRef2;
            j4 = longRef.f175968b;
            if (j4 < j3 || booleanRef.f175962b) {
                return Boxing.m151438f(j4);
            }
            readingKt$copyTo$1.f170313l = byteWriteChannel;
            readingKt$copyTo$1.f170314m = longRef;
            readingKt$copyTo$1.f170315n = booleanRef;
            readingKt$copyTo$1.f170316o = function1;
            readingKt$copyTo$1.f170317p = j3;
            readingKt$copyTo$1.f170318q = i3;
            readingKt$copyTo$1.f170320s = 1;
            if (byteWriteChannel.mo148457j(1, function1, readingKt$copyTo$1) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = readingKt$copyTo$1.f170318q;
            long j5 = readingKt$copyTo$1.f170317p;
            Function1<ByteBuffer, Unit> function2 = (Function1) readingKt$copyTo$1.f170316o;
            booleanRef = (Ref.BooleanRef) readingKt$copyTo$1.f170315n;
            longRef = (Ref.LongRef) readingKt$copyTo$1.f170314m;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) readingKt$copyTo$1.f170313l;
            ResultKt.m150695b(obj);
            function1 = function2;
            j3 = j5;
            byteWriteChannel = byteWriteChannel2;
        }
        if (i3 != 0) {
            byteWriteChannel.flush();
        }
        j4 = longRef.f175968b;
        if (j4 < j3) {
        }
        return Boxing.m151438f(j4);
    }
}
