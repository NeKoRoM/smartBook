package io.ktor.util;

import android.support.v4.media.session.PlaybackStateCompat;
import com.json.C13864o6;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", m151441f = "ByteChannels.kt", m151442l = {58, C13864o6.f102389f, 61}, m151443m = "invokeSuspend")
final class ByteChannelsKt$copyToBoth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f169095l;

    /* JADX INFO: renamed from: m */
    Object f169096m;

    /* JADX INFO: renamed from: n */
    Object f169097n;

    /* JADX INFO: renamed from: o */
    Object f169098o;

    /* JADX INFO: renamed from: p */
    Object f169099p;

    /* JADX INFO: renamed from: q */
    int f169100q;

    /* JADX INFO: renamed from: r */
    int f169101r;

    /* JADX INFO: renamed from: s */
    private /* synthetic */ Object f169102s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ ByteReadChannel f169103t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ByteWriteChannel f169104u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ ByteWriteChannel f169105v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelsKt$copyToBoth$1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation continuation) {
        super(2, continuation);
        this.f169103t = byteReadChannel;
        this.f169104u = byteWriteChannel;
        this.f169105v = byteWriteChannel2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteChannelsKt$copyToBoth$1 byteChannelsKt$copyToBoth$1 = new ByteChannelsKt$copyToBoth$1(this.f169103t, this.f169104u, this.f169105v, continuation);
        byteChannelsKt$copyToBoth$1.f169102s = obj;
        return byteChannelsKt$copyToBoth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ByteChannelsKt$copyToBoth$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080 A[Catch: all -> 0x006e, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x0100, B:25:0x0078, B:27:0x0080, B:29:0x0088, B:31:0x0090, B:35:0x00ab, B:56:0x0110, B:57:0x0111, B:59:0x0115, B:62:0x011e, B:20:0x0069, B:36:0x00b4, B:45:0x00f2, B:50:0x0106, B:54:0x010e, B:53:0x010b), top: B:81:0x0069, inners: #0, #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0115 A[Catch: all -> 0x006e, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x0100, B:25:0x0078, B:27:0x0080, B:29:0x0088, B:31:0x0090, B:35:0x00ab, B:56:0x0110, B:57:0x0111, B:59:0x0115, B:62:0x011e, B:20:0x0069, B:36:0x00b4, B:45:0x00f2, B:50:0x0106, B:54:0x010e, B:53:0x010b), top: B:81:0x0069, inners: #0, #2, #6 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00eb -> B:43:0x00ee). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Throwable th;
        CoroutineScope coroutineScope2;
        Closeable closeable;
        ByteWriteChannel byteWriteChannel;
        ByteWriteChannel byteWriteChannel2;
        ByteReadChannel byteReadChannel;
        ByteReadPacket byteReadPacket;
        int i3;
        ByteReadPacket byteReadPacketM148832X0;
        ByteReadPacket byteReadPacketM148832X1;
        Throwable thMo148463n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f169101r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            coroutineScope = (CoroutineScope) this.f169102s;
            if (this.f169103t.mo148439U()) {
            }
            if (coroutineScope instanceof ByteChannel) {
                throw thMo148463n;
            }
            return Unit.f175455a;
        }
        if (i4 == 1) {
            CoroutineScope coroutineScope3 = (CoroutineScope) this.f169102s;
            try {
                ResultKt.m150695b(obj);
                coroutineScope2 = coroutineScope3;
                closeable = (Closeable) obj;
                byteWriteChannel = this.f169104u;
                byteWriteChannel2 = this.f169105v;
                byteReadChannel = this.f169103t;
                byteReadPacket = (ByteReadPacket) closeable;
                byteReadPacketM148832X1 = byteReadPacket.m148832X0();
                this.f169102s = coroutineScope2;
                this.f169095l = closeable;
                this.f169096m = byteWriteChannel;
                this.f169097n = byteWriteChannel2;
                this.f169098o = byteReadChannel;
                this.f169099p = byteReadPacket;
                i3 = 0;
                this.f169100q = 0;
                this.f169101r = 2;
                if (byteWriteChannel.mo148455i(byteReadPacketM148832X1, this) == objF) {
                    return objF;
                }
                byteReadPacketM148832X0 = byteReadPacket.m148832X0();
                this.f169102s = coroutineScope2;
                this.f169095l = closeable;
                this.f169096m = byteWriteChannel;
                this.f169097n = byteWriteChannel2;
                this.f169098o = byteReadChannel;
                this.f169099p = null;
                this.f169100q = i3;
                this.f169101r = 3;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148832X0, this) == objF) {
                    return objF;
                }
                Unit unit = Unit.f175455a;
                coroutineScope = coroutineScope2;
                closeable.close();
                if (this.f169103t.mo148439U()) {
                }
                if (coroutineScope instanceof ByteChannel) {
                    throw thMo148463n;
                }
            } catch (Throwable th2) {
                try {
                    this.f169104u.mo148451f(th2);
                    this.f169105v.mo148451f(th2);
                } finally {
                    ByteWriteChannelKt.m148623a(this.f169104u);
                    ByteWriteChannelKt.m148623a(this.f169105v);
                }
            }
            return Unit.f175455a;
        }
        if (i4 == 2) {
            int i5 = this.f169100q;
            ByteReadPacket byteReadPacket2 = (ByteReadPacket) this.f169099p;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) this.f169098o;
            ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) this.f169097n;
            ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) this.f169096m;
            Closeable closeable2 = (Closeable) this.f169095l;
            CoroutineScope coroutineScope4 = (CoroutineScope) this.f169102s;
            try {
                ResultKt.m150695b(obj);
                byteReadPacket = byteReadPacket2;
                byteWriteChannel2 = byteWriteChannel3;
                closeable = closeable2;
                i3 = i5;
                byteReadChannel = byteReadChannel2;
                byteWriteChannel = byteWriteChannel4;
                coroutineScope2 = coroutineScope4;
            } catch (Throwable th3) {
                th = th3;
                byteReadChannel = byteReadChannel2;
                byteWriteChannel2 = byteWriteChannel3;
                byteWriteChannel = byteWriteChannel4;
                closeable = closeable2;
                coroutineScope2 = coroutineScope4;
                byteReadChannel.mo148462m(th);
                byteWriteChannel.mo148451f(th);
                Boxing.m151433a(byteWriteChannel2.mo148451f(th));
                coroutineScope = coroutineScope2;
                closeable.close();
                if (this.f169103t.mo148439U()) {
                }
                if (coroutineScope instanceof ByteChannel) {
                    throw thMo148463n;
                }
                return Unit.f175455a;
            }
            byteReadPacketM148832X0 = byteReadPacket.m148832X0();
            this.f169102s = coroutineScope2;
            this.f169095l = closeable;
            this.f169096m = byteWriteChannel;
            this.f169097n = byteWriteChannel2;
            this.f169098o = byteReadChannel;
            this.f169099p = null;
            this.f169100q = i3;
            this.f169101r = 3;
            if (byteWriteChannel2.mo148455i(byteReadPacketM148832X0, this) == objF) {
                return objF;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) this.f169098o;
            byteWriteChannel2 = (ByteWriteChannel) this.f169097n;
            byteWriteChannel = (ByteWriteChannel) this.f169096m;
            closeable = (Closeable) this.f169095l;
            coroutineScope2 = (CoroutineScope) this.f169102s;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th4) {
                th = th4;
                try {
                    byteReadChannel.mo148462m(th);
                    byteWriteChannel.mo148451f(th);
                    Boxing.m151433a(byteWriteChannel2.mo148451f(th));
                    coroutineScope = coroutineScope2;
                    closeable.close();
                    if (this.f169103t.mo148439U()) {
                    }
                    if (coroutineScope instanceof ByteChannel) {
                        throw thMo148463n;
                    }
                    return Unit.f175455a;
                } catch (Throwable th5) {
                    try {
                        closeable.close();
                    } catch (Throwable th6) {
                        CloseableJVMKt.m148842a(th5, th6);
                    }
                    throw th5;
                }
            }
        }
        Unit unit2 = Unit.f175455a;
        coroutineScope = coroutineScope2;
        closeable.close();
        if (this.f169103t.mo148439U() && (!this.f169104u.mo148464o() || !this.f169105v.mo148464o())) {
            ByteReadChannel byteReadChannel3 = this.f169103t;
            this.f169102s = coroutineScope;
            this.f169095l = null;
            this.f169096m = null;
            this.f169097n = null;
            this.f169098o = null;
            this.f169099p = null;
            this.f169101r = 1;
            Object objMo148413B = byteReadChannel3.mo148413B(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, this);
            if (objMo148413B == objF) {
                return objF;
            }
            coroutineScope2 = coroutineScope;
            obj = objMo148413B;
            closeable = (Closeable) obj;
            byteWriteChannel = this.f169104u;
            byteWriteChannel2 = this.f169105v;
            byteReadChannel = this.f169103t;
            byteReadPacket = (ByteReadPacket) closeable;
            byteReadPacketM148832X1 = byteReadPacket.m148832X0();
            this.f169102s = coroutineScope2;
            this.f169095l = closeable;
            this.f169096m = byteWriteChannel;
            this.f169097n = byteWriteChannel2;
            this.f169098o = byteReadChannel;
            this.f169099p = byteReadPacket;
            i3 = 0;
            this.f169100q = 0;
            this.f169101r = 2;
            if (byteWriteChannel.mo148455i(byteReadPacketM148832X1, this) == objF) {
                return objF;
            }
            byteReadPacketM148832X0 = byteReadPacket.m148832X0();
            this.f169102s = coroutineScope2;
            this.f169095l = closeable;
            this.f169096m = byteWriteChannel;
            this.f169097n = byteWriteChannel2;
            this.f169098o = byteReadChannel;
            this.f169099p = null;
            this.f169100q = i3;
            this.f169101r = 3;
            if (byteWriteChannel2.mo148455i(byteReadPacketM148832X0, this) == objF) {
                return objF;
            }
            Unit unit3 = Unit.f175455a;
            coroutineScope = coroutineScope2;
            closeable.close();
            if (this.f169103t.mo148439U()) {
            }
            if (coroutineScope instanceof ByteChannel) {
                throw thMo148463n;
            }
        } else if ((coroutineScope instanceof ByteChannel) && (thMo148463n = ((ByteChannel) coroutineScope).mo148463n()) != null) {
            throw thMo148463n;
        }
        return Unit.f175455a;
    }
}
