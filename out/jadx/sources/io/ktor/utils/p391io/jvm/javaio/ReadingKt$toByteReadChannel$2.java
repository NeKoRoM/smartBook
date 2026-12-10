package io.ktor.utils.p391io.jvm.javaio;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.ReadingKt$toByteReadChannel$2", m151441f = "Reading.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
final class ReadingKt$toByteReadChannel$2 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170299l;

    /* JADX INFO: renamed from: m */
    int f170300m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f170301n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ObjectPool f170302o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ InputStream f170303p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingKt$toByteReadChannel$2(ObjectPool objectPool, InputStream inputStream, Continuation continuation) {
        super(2, continuation);
        this.f170302o = objectPool;
        this.f170303p = inputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReadingKt$toByteReadChannel$2 readingKt$toByteReadChannel$2 = new ReadingKt$toByteReadChannel$2(this.f170302o, this.f170303p, continuation);
        readingKt$toByteReadChannel$2.f170301n = obj;
        return readingKt$toByteReadChannel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((ReadingKt$toByteReadChannel$2) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        byte[] bArr;
        WriterScope writerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170300m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope2 = (WriterScope) this.f170301n;
            bArr = (byte[]) this.f170302o.mo147450E1();
            writerScope = writerScope2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) this.f170299l;
            writerScope = (WriterScope) this.f170301n;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th) {
                try {
                    writerScope.mo148651y().mo148451f(th);
                    this.f170302o.mo148996J0(bArr);
                } finally {
                    this.f170302o.mo148996J0(bArr);
                    this.f170303p.close();
                }
            }
        }
        while (true) {
            int i4 = this.f170303p.read(bArr, 0, bArr.length);
            if (i4 < 0) {
                this.f170302o.mo148996J0(bArr);
                return Unit.f175455a;
            }
            if (i4 != 0) {
                ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
                this.f170301n = writerScope;
                this.f170299l = bArr;
                this.f170300m = 1;
                if (byteWriteChannelMo148651y.mo148423K(bArr, 0, i4, this) == objF) {
                    return objF;
                }
            }
        }
    }
}
