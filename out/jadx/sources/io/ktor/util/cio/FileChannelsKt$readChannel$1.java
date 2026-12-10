package io.ktor.util.cio;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.cio.FileChannelsKt$readChannel$1", m151441f = "FileChannels.kt", m151442l = {46, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m151443m = "invokeSuspend")
final class FileChannelsKt$readChannel$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169253l;

    /* JADX INFO: renamed from: m */
    int f169254m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f169255n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f169256o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f169257p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f169258q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ File f169259r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileChannelsKt$readChannel$1(long j3, long j4, long j5, File file, Continuation continuation) {
        super(2, continuation);
        this.f169256o = j3;
        this.f169257p = j4;
        this.f169258q = j5;
        this.f169259r = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileChannelsKt$readChannel$1 fileChannelsKt$readChannel$1 = new FileChannelsKt$readChannel$1(this.f169256o, this.f169257p, this.f169258q, this.f169259r, continuation);
        fileChannelsKt$readChannel$1.f169255n = obj;
        return fileChannelsKt$readChannel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((FileChannelsKt$readChannel$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Closeable closeable;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169254m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f169255n;
            long j3 = this.f169256o;
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(("start position shouldn't be negative but it is " + j3).toString());
            }
            long j4 = this.f169257p;
            long j5 = this.f169258q;
            if (!(j4 <= j5 - 1)) {
                throw new IllegalArgumentException(("endInclusive points to the position out of the file: file size = " + j5 + ", endInclusive = " + j4).toString());
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f169259r, "r");
            long j6 = this.f169256o;
            final long j7 = this.f169257p;
            try {
                final FileChannel channel = randomAccessFile.getChannel();
                Intrinsics.m151743i(channel, "file.channel");
                if (j6 > 0) {
                    channel.position(j6);
                }
                if (j7 == -1) {
                    ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
                    FileChannelsKt$readChannel$1$3$1 fileChannelsKt$readChannel$1$3$1 = new FileChannelsKt$readChannel$1$3$1(writerScope, channel, null);
                    this.f169255n = randomAccessFile;
                    this.f169253l = 0;
                    this.f169254m = 1;
                    if (byteWriteChannelMo148651y.mo148419H(fileChannelsKt$readChannel$1$3$1, this) == objF) {
                        return objF;
                    }
                } else {
                    final Ref.LongRef longRef = new Ref.LongRef();
                    longRef.f175968b = j6;
                    ByteWriteChannel byteWriteChannelMo148651y2 = writerScope.mo148651y();
                    Function1<ByteBuffer, Boolean> function1 = new Function1<ByteBuffer, Boolean>() { // from class: io.ktor.util.cio.FileChannelsKt$readChannel$1$3$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(ByteBuffer buffer) throws IOException {
                            int i4;
                            Intrinsics.m151744j(buffer, "buffer");
                            long j8 = (j7 - longRef.f175968b) + 1;
                            if (j8 < buffer.remaining()) {
                                int iLimit = buffer.limit();
                                buffer.limit(buffer.position() + ((int) j8));
                                i4 = channel.read(buffer);
                                buffer.limit(iLimit);
                            } else {
                                i4 = channel.read(buffer);
                            }
                            if (i4 > 0) {
                                longRef.f175968b += (long) i4;
                            }
                            return Boolean.valueOf(i4 != -1 && longRef.f175968b <= j7);
                        }
                    };
                    this.f169255n = randomAccessFile;
                    this.f169253l = 0;
                    this.f169254m = 2;
                    if (byteWriteChannelMo148651y2.mo148459k(function1, this) == objF) {
                        return objF;
                    }
                }
                closeable = randomAccessFile;
            } catch (Throwable th) {
                th = th;
                closeable = randomAccessFile;
                closeable.close();
                throw th;
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.f169255n;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    closeable.close();
                } catch (Throwable th3) {
                    CloseableJVMKt.m148842a(th, th3);
                }
                throw th;
            }
        }
        Unit unit = Unit.f175455a;
        closeable.close();
        return Unit.f175455a;
    }
}
