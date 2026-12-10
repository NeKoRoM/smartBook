package io.ktor.util.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ReaderScope;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import io.ktor.utils.p391io.jvm.nio.WritingKt;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.cio.FileChannelsKt$writeChannel$1", m151441f = "FileChannels.kt", m151442l = {98}, m151443m = "invokeSuspend")
final class FileChannelsKt$writeChannel$1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f169267l;

    /* JADX INFO: renamed from: m */
    int f169268m;

    /* JADX INFO: renamed from: n */
    int f169269n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f169270o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ File f169271p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileChannelsKt$writeChannel$1(File file, Continuation continuation) {
        super(2, continuation);
        this.f169271p = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileChannelsKt$writeChannel$1 fileChannelsKt$writeChannel$1 = new FileChannelsKt$writeChannel$1(this.f169271p, continuation);
        fileChannelsKt$writeChannel$1.f169270o = obj;
        return fileChannelsKt$writeChannel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((FileChannelsKt$writeChannel$1) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        RandomAccessFile randomAccessFile;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f169269n;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                ReaderScope readerScope = (ReaderScope) this.f169270o;
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f169271p, "rw");
                ByteReadChannel byteReadChannelMo148651y = readerScope.mo148651y();
                FileChannel channel = randomAccessFile2.getChannel();
                Intrinsics.m151743i(channel, "file.channel");
                this.f169270o = randomAccessFile2;
                this.f169267l = randomAccessFile2;
                this.f169268m = 0;
                this.f169269n = 1;
                obj = WritingKt.m149175b(byteReadChannelMo148651y, channel, 0L, this, 2, null);
                if (obj == objF) {
                    return objF;
                }
                randomAccessFile = randomAccessFile2;
                r2 = randomAccessFile2;
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                RandomAccessFile randomAccessFile3 = (RandomAccessFile) this.f169267l;
                Closeable closeable = (Closeable) this.f169270o;
                ResultKt.m150695b(obj);
                randomAccessFile = randomAccessFile3;
                r2 = closeable;
            }
            randomAccessFile.setLength(((Number) obj).longValue());
            Unit unit = Unit.f175455a;
            r2.close();
            return Unit.f175455a;
        } catch (Throwable th) {
            try {
                r2.close();
            } catch (Throwable th2) {
                CloseableJVMKt.m148842a(th, th2);
            }
            throw th;
        }
    }
}
