package io.ktor.utils.p391io;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.bits.MemoryJvmKt;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.BufferPrimitivesJvmKt;
import io.ktor.utils.p391io.core.BufferUtilsJvmKt;
import io.ktor.utils.p391io.core.ByteBuffersKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import io.ktor.utils.p391io.internal.CancellableReusableContinuation;
import io.ktor.utils.p391io.internal.ClosedElement;
import io.ktor.utils.p391io.internal.FailedLookAhead;
import io.ktor.utils.p391io.internal.JoiningState;
import io.ktor.utils.p391io.internal.ObjectPoolKt;
import io.ktor.utils.p391io.internal.ReadSessionImpl;
import io.ktor.utils.p391io.internal.ReadWriteBufferState;
import io.ktor.utils.p391io.internal.RingBufferCapacity;
import io.ktor.utils.p391io.internal.TerminatedLookAhead;
import io.ktor.utils.p391io.internal.WriteSessionImpl;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0010\u0018\u0000 Ä\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002Ë\u0002B)\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\f*\u00020\u00102\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010+J+\u0010/\u001a\u00020\f2\u0006\u0010)\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\f2\b\b\u0002\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\f2\u0006\u0010)\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00102\u0006\u00106\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b7\u00108J#\u0010;\u001a\u00020\u00142\u0006\u0010)\u001a\u0002092\u0006\u0010:\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b;\u0010<J+\u0010=\u001a\u00020\u00142\u0006\u0010)\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b=\u0010>J+\u0010?\u001a\u00020\f2\u0006\u0010)\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b?\u0010>J\u001b\u0010@\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u00020\f2\u0006\u0010)\u001a\u000209H\u0082@ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ+\u0010I\u001a\u00020H2\u0006\u0010D\u001a\u00020\f2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001b\u0010K\u001a\u00020\u0014*\u00020\u00102\u0006\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010M\u001a\u00020\u0014*\u00020\u0010H\u0002¢\u0006\u0004\bM\u0010\u0012J#\u0010Q\u001a\u00020\u0014*\u00020\u00102\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\fH\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010S\u001a\u00020\u0014*\u00020\u00102\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010RJ!\u0010V\u001a\u0004\u0018\u00010\u00002\u0006\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u001fH\u0002¢\u0006\u0004\bV\u0010WJ\u001b\u0010Y\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\bY\u0010AJ\u001b\u0010Z\u001a\u00020\f2\u0006\u0010X\u001a\u000209H\u0082@ø\u0001\u0000¢\u0006\u0004\bZ\u0010CJ\u001b\u0010[\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b[\u0010AJ\u001b\u0010\\\u001a\u00020\u00142\u0006\u0010X\u001a\u00020,H\u0082@ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J\u0013\u0010^\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b^\u0010_J+\u0010a\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\u00002\u0006\u0010`\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u0010H\u0002¢\u0006\u0004\be\u0010+J\u0017\u0010f\u001a\u00020\f2\u0006\u0010X\u001a\u00020,H\u0002¢\u0006\u0004\bf\u0010gJ'\u0010h\u001a\u00020\f2\u0006\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\bh\u00105J+\u0010i\u001a\u00020\u00142\u0006\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\bi\u0010>J+\u0010j\u001a\u00020\f2\u0006\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\bj\u0010>J/\u0010n\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\f2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140lH\u0082@ø\u0001\u0000¢\u0006\u0004\bn\u0010oJ#\u0010p\u001a\u00020\u00072\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070lH\u0002¢\u0006\u0004\bp\u0010qJ'\u0010r\u001a\u00020\u00142\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070lH\u0082@ø\u0001\u0000¢\u0006\u0004\br\u0010sJ3\u0010t\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00102\u0006\u0010O\u001a\u00020N2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070lH\u0002¢\u0006\u0004\bt\u0010uJ#\u0010x\u001a\u00020v2\u0006\u0010w\u001a\u00020v2\u0006\u0010.\u001a\u00020vH\u0082@ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ/\u0010z\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\f2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140lH\u0082@ø\u0001\u0000¢\u0006\u0004\bz\u0010oJ\u001b\u0010|\u001a\u00020\u00142\u0006\u0010{\u001a\u00020HH\u0082@ø\u0001\u0000¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020\f2\u0006\u0010{\u001a\u00020HH\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001e\u0010\u0080\u0001\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J.\u0010\u0086\u0001\u001a\u00020\u00072\r\u0010\u0084\u0001\u001a\b0\u0082\u0001j\u0003`\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J.\u0010\u0088\u0001\u001a\u00020\u00072\r\u0010\u0084\u0001\u001a\b0\u0082\u0001j\u0003`\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u001b\u0010\u0089\u0001\u001a\u00020H2\u0007\u0010\u0085\u0001\u001a\u00020vH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001f\u0010\u008b\u0001\u001a\u00020H2\u0007\u0010\u0085\u0001\u001a\u00020vH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u008d\u0001\u0010\u001eJ\u0011\u0010\u008e\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u001eJ\u001e\u0010\u0091\u0001\u001a\u00020\u00142\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001e\u0010\u0093\u0001\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0081\u0001J\u001e\u0010\u0094\u0001\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0081\u0001J+\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0006\u0010D\u001a\u00020\f2\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0095\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0081\u0001J\u001e\u0010\u0099\u0001\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u0081\u0001J\u0012\u0010\u009a\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\fH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001e\u0010\u009e\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u0081\u0001J*\u0010¡\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\f2\u000e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u009f\u0001H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0012\u0010£\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001a\u0010¥\u0001\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\nH\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0013\u0010¨\u0001\u001a\u00030§\u0001H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0014\u0010ª\u0001\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001c\u0010®\u0001\u001a\u00020\u00142\b\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001e\u0010°\u0001\u001a\u00020\u00072\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001e\u0010²\u0001\u001a\u00020\u00072\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010±\u0001J\u0011\u0010³\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b³\u0001\u0010\u001eJ\"\u0010µ\u0001\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u00102\u0007\u0010´\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\bµ\u0001\u0010LJ\u0013\u0010¶\u0001\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0005\b¶\u0001\u0010\u001cJ\u0011\u0010·\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b·\u0001\u0010\u001eJ\u0012\u0010¸\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b¸\u0001\u0010\u009b\u0001J-\u0010¹\u0001\u001a\u00020\u00142\u0006\u0010)\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0005\b¹\u0001\u0010>J\u001d\u0010º\u0001\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0005\bº\u0001\u0010AJ-\u0010»\u0001\u001a\u00020\f2\u0006\u0010)\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0005\b»\u0001\u0010>J\u001d\u0010¼\u0001\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0005\b¼\u0001\u0010AJ\u001d\u0010½\u0001\u001a\u00020\f2\u0006\u0010)\u001a\u000209H\u0096@ø\u0001\u0000¢\u0006\u0005\b½\u0001\u0010CJ\u001e\u0010¾\u0001\u001a\u00020H2\u0006\u0010D\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0006\b¾\u0001\u0010\u0081\u0001J\u0015\u0010¿\u0001\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0005\b¿\u0001\u0010_J\u0016\u0010Á\u0001\u001a\u00030À\u0001H\u0086@ø\u0001\u0000¢\u0006\u0005\bÁ\u0001\u0010_J\u0016\u0010Ã\u0001\u001a\u00030Â\u0001H\u0086@ø\u0001\u0000¢\u0006\u0005\bÃ\u0001\u0010_J\u0015\u0010Ä\u0001\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0005\bÄ\u0001\u0010_J\u0015\u0010Å\u0001\u001a\u00020vH\u0086@ø\u0001\u0000¢\u0006\u0005\bÅ\u0001\u0010_J\u0016\u0010Ç\u0001\u001a\u00030Æ\u0001H\u0086@ø\u0001\u0000¢\u0006\u0005\bÇ\u0001\u0010_J\u0016\u0010É\u0001\u001a\u00030È\u0001H\u0086@ø\u0001\u0000¢\u0006\u0005\bÉ\u0001\u0010_J)\u0010Ê\u0001\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u00102\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\fH\u0000¢\u0006\u0005\bÊ\u0001\u0010RJ\u0012\u0010Ë\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\bË\u0001\u0010Ì\u0001J \u0010Î\u0001\u001a\u00020\u00142\b\u0010Í\u0001\u001a\u00030À\u0001H\u0096@ø\u0001\u0000¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J \u0010Ñ\u0001\u001a\u00020\u00142\b\u0010Ð\u0001\u001a\u00030Â\u0001H\u0096@ø\u0001\u0000¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001f\u0010Ô\u0001\u001a\u00020\u00142\u0007\u0010Ó\u0001\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0006\bÔ\u0001\u0010\u0081\u0001J\u001f\u0010Ö\u0001\u001a\u00020\u00142\u0007\u0010Õ\u0001\u001a\u00020vH\u0096@ø\u0001\u0000¢\u0006\u0006\bÖ\u0001\u0010\u008c\u0001J\u001d\u0010×\u0001\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0005\b×\u0001\u0010AJ\u001d\u0010Ø\u0001\u001a\u00020\f2\u0006\u0010X\u001a\u000209H\u0096@ø\u0001\u0000¢\u0006\u0005\bØ\u0001\u0010CJ\u001d\u0010Ù\u0001\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0005\bÙ\u0001\u0010AJ\u001d\u0010Ú\u0001\u001a\u00020\u00142\u0006\u0010X\u001a\u00020,H\u0096@ø\u0001\u0000¢\u0006\u0005\bÚ\u0001\u0010]J8\u0010ß\u0001\u001a\u00020\u00142\b\u0010Ü\u0001\u001a\u00030Û\u00012\u0007\u0010Ý\u0001\u001a\u00020\f2\u0007\u0010Þ\u0001\u001a\u00020\fH\u0096@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\bß\u0001\u0010à\u0001J1\u0010á\u0001\u001a\u00020v2\u0006\u0010X\u001a\u00020\u00002\u0007\u0010\u0085\u0001\u001a\u00020v2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0080@ø\u0001\u0000¢\u0006\u0006\bá\u0001\u0010â\u0001J-\u0010ã\u0001\u001a\u00020\u00142\u0006\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0005\bã\u0001\u0010>J-\u0010ä\u0001\u001a\u00020\f2\u0006\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0005\bä\u0001\u0010>J.\u0010å\u0001\u001a\u00020\f2\u0006\u0010k\u001a\u00020\f2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140lH\u0016¢\u0006\u0006\bå\u0001\u0010æ\u0001J1\u0010ç\u0001\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\f2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140lH\u0096@ø\u0001\u0000¢\u0006\u0005\bç\u0001\u0010oJ)\u0010è\u0001\u001a\u00020\u00142\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070lH\u0096@ø\u0001\u0000¢\u0006\u0005\bè\u0001\u0010sJ\u0013\u0010ê\u0001\u001a\u00030é\u0001H\u0016¢\u0006\u0006\bê\u0001\u0010ë\u0001J\u0011\u0010ì\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bì\u0001\u0010\u001eJ\u0015\u0010î\u0001\u001a\u0005\u0018\u00010í\u0001H\u0016¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u001a\u0010 \u0001\u001a\u00020\u00142\u0007\u0010ð\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b \u0001\u0010\u0016J2\u0010ò\u0001\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\f2\u0013\u0010ñ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140lH\u0096@ø\u0001\u0000¢\u0006\u0005\bò\u0001\u0010oJ\u001e\u0010ó\u0001\u001a\u00020v2\u0006\u0010.\u001a\u00020vH\u0096@ø\u0001\u0000¢\u0006\u0006\bó\u0001\u0010\u008c\u0001J\u001d\u0010Ó\u0001\u001a\u00020\u00142\u0006\u0010{\u001a\u00020HH\u0096@ø\u0001\u0000¢\u0006\u0005\bÓ\u0001\u0010}J5\u0010ø\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010ô\u00012\u001a\u0010÷\u0001\u001a\u0015\u0012\u0005\u0012\u00030õ\u0001\u0012\u0004\u0012\u00028\u00000l¢\u0006\u0003\bö\u0001H\u0017¢\u0006\u0006\bø\u0001\u0010ù\u0001JK\u0010Ð\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010ô\u00012,\u0010÷\u0001\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u0095\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010ú\u0001¢\u0006\u0003\bö\u0001H\u0097@ø\u0001\u0000¢\u0006\u0006\bÐ\u0001\u0010û\u0001JE\u0010ü\u0001\u001a\u00020\u00142-\u0010÷\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030í\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u0095\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010ú\u0001¢\u0006\u0003\bö\u0001H\u0097@ø\u0001\u0000¢\u0006\u0006\bü\u0001\u0010û\u0001J\u0019\u0010ý\u0001\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\fH\u0016¢\u0006\u0005\bý\u0001\u0010\u0016J\u001e\u0010Í\u0001\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0006\bÍ\u0001\u0010\u0081\u0001J&\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u00102\u0007\u0010þ\u0001\u001a\u00020\f2\u0007\u0010ÿ\u0001\u001a\u00020\fH\u0016¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J9\u0010\u0082\u0002\u001a\u00020\u0007\"\u000f\b\u0000\u0010½\u0001*\b0\u0082\u0001j\u0003`\u0083\u00012\u0007\u0010\u0084\u0001\u001a\u00028\u00002\u0007\u0010\u0085\u0001\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0006\b\u0082\u0002\u0010\u0087\u0001J\"\u0010ô\u0001\u001a\u0005\u0018\u00010\u0083\u00022\u0007\u0010\u0085\u0001\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0006\bô\u0001\u0010\u0081\u0001J\u001f\u0010\u0084\u0002\u001a\u00020H2\u0007\u0010\u0085\u0001\u001a\u00020vH\u0096@ø\u0001\u0000¢\u0006\u0006\b\u0084\u0002\u0010\u008c\u0001J\u001e\u0010\u0085\u0002\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\fH\u0080@ø\u0001\u0000¢\u0006\u0006\b\u0085\u0002\u0010\u0081\u0001JG\u0010\u0088\u0002\u001a\u00020v2\b\u0010\u0086\u0002\u001a\u00030Û\u00012\u0007\u0010\u0087\u0002\u001a\u00020v2\u0006\u00102\u001a\u00020v2\u0006\u0010k\u001a\u00020v2\u0006\u0010.\u001a\u00020vH\u0096@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J\u0013\u0010\u008a\u0002\u001a\u00030\u0083\u0002H\u0016¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001e\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÍ\u0001\u0010\u008c\u0002\u001a\u0006\bÕ\u0001\u0010\u009b\u0001R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u008d\u0002R\u001e\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bê\u0001\u0010Ã\u0001\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001f\u0010\u0092\u0002\u001a\n\u0012\u0005\u0012\u00030§\u00010\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010\u0091\u0002R!\u0010\u0094\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0093\u00020\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010\u0091\u0002R\u0019\u0010U\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010\u0095\u0002R'\u0010\u0096\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0095\u00010\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010\u0091\u0002R'\u0010\u0097\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0095\u00010\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010\u0091\u0002R\u0019\u0010\u0098\u0002\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ã\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010Ã\u0001R\u001c\u0010\u009a\u0002\u001a\u0005\u0018\u00010¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R2\u0010\u009d\u0002\u001a\u00020v2\u0007\u0010\u009c\u0002\u001a\u00020v8\u0016@PX\u0096\u000e¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010Ö\u0001\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002\"\u0006\b \u0002\u0010¡\u0002R2\u0010¢\u0002\u001a\u00020v2\u0007\u0010\u009c\u0002\u001a\u00020v8\u0016@PX\u0096\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010Ö\u0001\u001a\u0006\b£\u0002\u0010\u009f\u0002\"\u0006\b¤\u0002\u0010¡\u0002R\u001f\u0010¨\u0002\u001a\u00030¥\u00028\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bè\u0001\u0010¦\u0002\u0012\u0005\b§\u0002\u0010\u001eR\u0018\u0010«\u0002\u001a\u00030©\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010ª\u0002R\u001e\u0010®\u0002\u001a\t\u0012\u0004\u0012\u00020\u00070¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010\u00ad\u0002R\u001d\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140¬\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010\u00ad\u0002R\u0019\u0010°\u0002\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0002\u0010Ã\u0001R+\u0010³\u0002\u001a\u0016\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u0095\u0001\u0012\u0005\u0012\u00030\u0097\u00010l8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010µ\u0002\u001a\u00030§\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0002\u0010©\u0001R0\u0010»\u0002\u001a\u0005\u0018\u00010\u0093\u00022\n\u0010¶\u0002\u001a\u0005\u0018\u00010\u0093\u00028B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b·\u0002\u0010¸\u0002\"\u0006\b¹\u0002\u0010º\u0002R<\u0010À\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0095\u00012\u0010\u0010¶\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0095\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b¼\u0002\u0010½\u0002\"\u0006\b¾\u0002\u0010¿\u0002R<\u0010Ã\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0095\u00012\u0010\u0010¶\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0095\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0002\u0010½\u0002\"\u0006\bÂ\u0002\u0010¿\u0002R\u0017\u0010Å\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010\u008f\u0002R\u0017\u0010Ç\u0002\u001a\u00020\u00078VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010\u009b\u0001R\u0017\u0010È\u0002\u001a\u00020\u00078VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010\u009b\u0001R\u0019\u0010Ê\u0002\u001a\u0005\u0018\u00010\u008f\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b:\u0010É\u0002\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006Ì\u0002"}, m150671d2 = {"Lio/ktor/utils/io/ByteBufferChannel;", "Lio/ktor/utils/io/ByteChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "Lio/ktor/utils/io/HasReadSession;", "Lio/ktor/utils/io/HasWriteSession;", "", "autoFlush", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "pool", "", "reservedSize", "<init>", "(ZLio/ktor/utils/io/pool/ObjectPool;I)V", "Ljava/nio/ByteBuffer;", "content", "(Ljava/nio/ByteBuffer;)V", "minWriteSize", "", "S0", "(I)V", C14170v8.h.f104147L, "available", "d1", "(Ljava/nio/ByteBuffer;II)V", "U1", "()Ljava/nio/ByteBuffer;", "L1", "()V", "Lio/ktor/utils/io/internal/JoiningState;", "joined", "Y1", "(Lio/ktor/utils/io/internal/JoiningState;)Z", "forceTermination", "Z1", "(Z)Z", "idx", "M0", "(Ljava/nio/ByteBuffer;I)I", "dst", "h1", "(Ljava/nio/ByteBuffer;)I", "Lio/ktor/utils/io/core/Buffer;", "consumed", AppLovinMediationProvider.MAX, "g1", "(Lio/ktor/utils/io/core/Buffer;II)I", "", "offset", "length", "i1", "([BII)I", "rc0", "u1", "(Ljava/nio/ByteBuffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", C13832nb.f102296q, "t1", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v1", "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p1", "o1", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n1", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "Lio/ktor/utils/io/core/BytePacketBuilder;", "builder", "buffer", "Lio/ktor/utils/io/core/ByteReadPacket;", "x1", "(ILio/ktor/utils/io/core/BytePacketBuilder;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q1", "(Ljava/nio/ByteBuffer;I)V", "L0", "Lio/ktor/utils/io/internal/RingBufferCapacity;", "capacity", "count", "J0", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/internal/RingBufferCapacity;I)V", "I0", "current", "joining", "K1", "(Lio/ktor/utils/io/ByteBufferChannel;Lio/ktor/utils/io/internal/JoiningState;)Lio/ktor/utils/io/ByteBufferChannel;", "src", "p2", "o2", "w2", "v2", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delegateClose", "Z0", "(Lio/ktor/utils/io/ByteBufferChannel;ZLio/ktor/utils/io/internal/JoiningState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R0", "(Lio/ktor/utils/io/internal/JoiningState;)V", "f2", "e2", "(Lio/ktor/utils/io/core/Buffer;)I", "g2", "x2", "E2", "min", "Lkotlin/Function1;", "block", "H0", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K2", "(Lkotlin/jvm/functions/Function1;)Z", "L2", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J2", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/internal/RingBufferCapacity;Lkotlin/jvm/functions/Function1;)Z", "", "discarded0", "Q0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q1", "packet", "B2", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b2", "(Lio/ktor/utils/io/core/ByteReadPacket;)I", "F0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "limit", "F1", "(Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G1", "I1", "(J)Lio/ktor/utils/io/core/ByteReadPacket;", "z1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O1", "P1", "", "cause", "N1", "(Ljava/lang/Throwable;)V", "A1", "C1", "Lkotlin/coroutines/Continuation;", "continuation", "", "X1", "B1", "W1", "()Z", "G2", "(I)Z", "D2", "Lkotlinx/coroutines/CancellableContinuation;", "c", "F2", "(ILkotlinx/coroutines/CancellableContinuation;)V", "b1", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "H1", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "O0", "()Lio/ktor/utils/io/internal/ReadWriteBufferState;", "U0", "()Lio/ktor/utils/io/internal/JoiningState;", "Lkotlinx/coroutines/Job;", "job", "L", "(Lkotlinx/coroutines/Job;)V", "f", "(Ljava/lang/Throwable;)Z", "m", "flush", "lockedSpace", "e1", "V1", "M1", "a2", "v", "s1", "F", "z", "A", CampaignEx.JSON_KEY_AD_Q, "r1", "", "w", "", "I", "t", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "", "u", "", "C", "K0", "J1", "()Lio/ktor/utils/io/ByteBufferChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "E", "(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "h", "(SLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "S", "l", "J", "j2", "i2", "g", "Q", "Lio/ktor/utils/io/bits/Memory;", "memory", "startIndex", "endIndex", "M", "(Ljava/nio/ByteBuffer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N0", "(Lio/ktor/utils/io/ByteBufferChannel;JLio/ktor/utils/io/internal/JoiningState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "k2", "h2", "(ILkotlin/jvm/functions/Function1;)I", "j", CampaignEx.JSON_KEY_AD_K, "Lio/ktor/utils/io/SuspendableReadSession;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/utils/io/SuspendableReadSession;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/WriterSuspendSession;", "P", "()Lio/ktor/utils/io/WriterSuspendSession;", "written", "consumer", "N", "r", "R", "Lio/ktor/utils/io/LookAheadSession;", "Lkotlin/ExtensionFunctionType;", "visitor", "y", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "e", "skip", "atLeast", "a", "(II)Ljava/nio/ByteBuffer;", "D", "", "B", "c2", "destination", "destinationOffset", "x", "(Ljava/nio/ByteBuffer;JJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "Z", "Lio/ktor/utils/io/pool/ObjectPool;", "getReservedSize$ktor_io", "()I", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/atomicfu/AtomicRef;", "_state", "Lio/ktor/utils/io/internal/ClosedElement;", "_closed", "Lio/ktor/utils/io/internal/JoiningState;", "_readOp", "_writeOp", "readPosition", "writePosition", "attachedJob", "Lkotlinx/coroutines/Job;", "<set-?>", "totalBytesRead", "O", "()J", "S1", "(J)V", "totalBytesWritten", "X0", "T1", "Lio/ktor/utils/io/internal/ReadSessionImpl;", "Lio/ktor/utils/io/internal/ReadSessionImpl;", "getReadSession$annotations", "readSession", "Lio/ktor/utils/io/internal/WriteSessionImpl;", "Lio/ktor/utils/io/internal/WriteSessionImpl;", "writeSession", "Lio/ktor/utils/io/internal/CancellableReusableContinuation;", "Lio/ktor/utils/io/internal/CancellableReusableContinuation;", "readSuspendContinuationCache", "writeSuspendContinuationCache", "writeSuspensionSize", "o", "Lkotlin/jvm/functions/Function1;", "writeSuspension", "W0", "state", "value", "T0", "()Lio/ktor/utils/io/internal/ClosedElement;", "setClosed", "(Lio/ktor/utils/io/internal/ClosedElement;)V", "closed", "V0", "()Lkotlin/coroutines/Continuation;", "R1", "(Lkotlin/coroutines/Continuation;)V", "readOp", "Y0", "setWriteOp", "writeOp", TtmlNode.TAG_P, "availableForRead", "U", "isClosedForRead", "isClosedForWrite", "()Ljava/lang/Throwable;", "closedCause", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ByteBufferChannel implements ByteChannel, ByteReadChannel, ByteWriteChannel, LookAheadSuspendSession, HasReadSession, HasWriteSession {

    @Nullable
    private volatile Job attachedJob;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean autoFlush;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int reservedSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicRef _state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicRef _closed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AtomicRef _readOp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AtomicRef _writeOp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int readPosition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int writePosition;

    @Nullable
    private volatile JoiningState joining;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReadSessionImpl readSession;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final WriteSessionImpl writeSession;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final CancellableReusableContinuation readSuspendContinuationCache;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final CancellableReusableContinuation writeSuspendContinuationCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function1 writeSuspension;
    private volatile long totalBytesRead;
    private volatile long totalBytesWritten;
    private volatile int writeSuspensionSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel(ByteBuffer content) {
        this(false, ObjectPoolKt.m149061b(), 0);
        Intrinsics.m151744j(content, "content");
        AtomicRef atomicRef = this._state;
        ByteBuffer byteBufferSlice = content.slice();
        Intrinsics.m151743i(byteBufferSlice, "content.slice()");
        ReadWriteBufferState.Initial initial = new ReadWriteBufferState.Initial(byteBufferSlice, 0);
        initial.capacity.m149105l();
        atomicRef.m158240d(initial.mo149074e());
        m148427M1();
        ByteWriteChannelKt.m148623a(this);
        m148444a2();
    }

    public ByteBufferChannel(boolean z2, ObjectPool pool, int i3) {
        Intrinsics.m151744j(pool, "pool");
        this.autoFlush = z2;
        this.pool = pool;
        this.reservedSize = i3;
        this._state = AtomicFU.m158223g(ReadWriteBufferState.IdleEmpty.f170202c);
        this._closed = AtomicFU.m158223g(null);
        this._readOp = AtomicFU.m158223g(null);
        this._writeOp = AtomicFU.m158223g(null);
        this.readSession = new ReadSessionImpl(this);
        this.writeSession = new WriteSessionImpl(this);
        this.readSuspendContinuationCache = new CancellableReusableContinuation();
        this.writeSuspendContinuationCache = new CancellableReusableContinuation();
        this.writeSuspension = new Function1<Continuation<? super Unit>, Object>() { // from class: io.ktor.utils.io.ByteBufferChannel$writeSuspension$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation ucont) throws Throwable {
                Throwable thM149052c;
                Intrinsics.m151744j(ucont, "ucont");
                int i4 = this.f169694g.writeSuspensionSize;
                while (true) {
                    ClosedElement closedElementM148328T0 = this.f169694g.m148328T0();
                    if (closedElementM148328T0 != null && (thM149052c = closedElementM148328T0.m149052c()) != null) {
                        ByteBufferChannelKt.m148485b(thM149052c);
                        throw new KotlinNothingValueException();
                    }
                    if (!this.f169694g.m148304G2(i4)) {
                        Result.Companion companion = Result.INSTANCE;
                        ucont.resumeWith(Result.m150685b(Unit.f175455a));
                        break;
                    }
                    ByteBufferChannel byteBufferChannel = this.f169694g;
                    AtomicRef atomicRef = byteBufferChannel._writeOp;
                    Continuation continuationC = IntrinsicsKt.m151429c(ucont);
                    ByteBufferChannel byteBufferChannel2 = this.f169694g;
                    while (true) {
                        if (byteBufferChannel.m148338Y0() != null) {
                            throw new IllegalStateException("Operation is already in progress");
                        }
                        if (!byteBufferChannel2.m148304G2(i4)) {
                            break;
                        }
                        if (atomicRef.m158237a(null, continuationC)) {
                            if (!byteBufferChannel2.m148304G2(i4) && atomicRef.m158237a(continuationC, null)) {
                                break;
                            }
                            break;
                        }
                    }
                }
                this.f169694g.m148327S0(i4);
                if (this.f169694g.m148334W1()) {
                    this.f169694g.m148320O1();
                }
                return IntrinsicsKt.m151432f();
            }
        };
    }

    public /* synthetic */ ByteBufferChannel(boolean z2, ObjectPool objectPool, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i4 & 2) != 0 ? ObjectPoolKt.m149062c() : objectPool, (i4 & 4) != 0 ? 8 : i3);
    }

    /* JADX INFO: renamed from: A1 */
    private final Object m148285A1(int i3, Continuation continuation) throws Throwable {
        if (m148333W0().capacity._availableForRead.getValue() >= i3) {
            return Boxing.m151433a(true);
        }
        ClosedElement closedElementM148328T0 = m148328T0();
        if (closedElementM148328T0 == null) {
            return i3 == 1 ? m148288B1(1, continuation) : m148291C1(i3, continuation);
        }
        Throwable cause = closedElementM148328T0.getCause();
        if (cause != null) {
            ByteBufferChannelKt.m148485b(cause);
            throw new KotlinNothingValueException();
        }
        RingBufferCapacity ringBufferCapacity = m148333W0().capacity;
        boolean z2 = ringBufferCapacity.m149101h() && ringBufferCapacity._availableForRead.getValue() >= i3;
        if (m148331V0() == null) {
            return Boxing.m151433a(z2);
        }
        throw new IllegalStateException("Read operation is already in progress");
    }

    /* JADX INFO: renamed from: A2 */
    static /* synthetic */ Object m148286A2(ByteBufferChannel byteBufferChannel, ByteReadPacket byteReadPacket, Continuation continuation) {
        ByteBufferChannel byteBufferChannelM148313K1;
        ByteBufferChannel byteBufferChannelM148313K2;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState != null && (byteBufferChannelM148313K2 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) != null) {
            Object objMo148455i = byteBufferChannelM148313K2.mo148455i(byteReadPacket, continuation);
            return objMo148455i == IntrinsicsKt.m151432f() ? objMo148455i : Unit.f175455a;
        }
        while (!byteReadPacket.m148892w() && byteBufferChannel.m148347b2(byteReadPacket) != 0) {
            try {
            } catch (Throwable th) {
                byteReadPacket.release();
                throw th;
            }
        }
        if (byteReadPacket.m148879Y() <= 0) {
            return Unit.f175455a;
        }
        JoiningState joiningState2 = byteBufferChannel.joining;
        if (joiningState2 == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState2)) == null) {
            Object objM148289B2 = byteBufferChannel.m148289B2(byteReadPacket, continuation);
            return objM148289B2 == IntrinsicsKt.m151432f() ? objM148289B2 : Unit.f175455a;
        }
        Object objMo148455i2 = byteBufferChannelM148313K1.mo148455i(byteReadPacket, continuation);
        return objMo148455i2 == IntrinsicsKt.m151432f() ? objMo148455i2 : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B1 */
    public final Object m148288B1(int i3, Continuation continuation) throws Throwable {
        ByteBufferChannel$readSuspendImpl$1 byteBufferChannel$readSuspendImpl$1;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$readSuspendImpl$1) {
            byteBufferChannel$readSuspendImpl$1 = (ByteBufferChannel$readSuspendImpl$1) continuation;
            int i4 = byteBufferChannel$readSuspendImpl$1.f169576p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readSuspendImpl$1.f169576p = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readSuspendImpl$1 = new ByteBufferChannel$readSuspendImpl$1(this, continuation);
            }
        } else {
            byteBufferChannel$readSuspendImpl$1 = new ByteBufferChannel$readSuspendImpl$1(this, continuation);
        }
        Object objM149046e = byteBufferChannel$readSuspendImpl$1.f169574n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$readSuspendImpl$1.f169576p;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteBufferChannel = (ByteBufferChannel) byteBufferChannel$readSuspendImpl$1.f169572l;
            try {
                ResultKt.m150695b(objM149046e);
            } catch (Throwable th) {
                th = th;
                byteBufferChannel.m148326R1(null);
                throw th;
            }
        }
        ResultKt.m150695b(objM149046e);
        ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
        if (readWriteBufferStateM148333W0.capacity._availableForRead.getValue() >= i3 || !(this.joining == null || m148338Y0() == null || (readWriteBufferStateM148333W0 != ReadWriteBufferState.IdleEmpty.f170202c && !(readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.IdleNonEmpty)))) {
            return Boxing.m151433a(true);
        }
        try {
            byteBufferChannel$readSuspendImpl$1.f169572l = this;
            byteBufferChannel$readSuspendImpl$1.f169573m = i3;
            byteBufferChannel$readSuspendImpl$1.f169576p = 1;
            CancellableReusableContinuation cancellableReusableContinuation = this.readSuspendContinuationCache;
            m148336X1(i3, cancellableReusableContinuation);
            objM149046e = cancellableReusableContinuation.m149046e(IntrinsicsKt.m151429c(byteBufferChannel$readSuspendImpl$1));
            if (objM149046e == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(byteBufferChannel$readSuspendImpl$1);
            }
            return objM149046e == objF ? objF : objM149046e;
        } catch (Throwable th2) {
            th = th2;
            byteBufferChannel = this;
            byteBufferChannel.m148326R1(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:35:0x0075, B:20:0x0042, B:28:0x005d, B:30:0x0061, B:32:0x0067, B:38:0x007b, B:23:0x004a, B:25:0x0050), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:35:0x0075, B:20:0x0042, B:28:0x005d, B:30:0x0061, B:32:0x0067, B:38:0x007b, B:23:0x004a, B:25:0x0050), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005a -> B:28:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: B2 */
    public final java.lang.Object m148289B2(io.ktor.utils.p391io.core.ByteReadPacket r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.p391io.ByteBufferChannel$writePacketSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$writePacketSuspend$1) r0
            int r1 = r0.f169669p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169669p = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f169667n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169669p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.f169665l
            io.ktor.utils.io.core.ByteReadPacket r6 = (io.ktor.utils.p391io.core.ByteReadPacket) r6
            kotlin.ResultKt.m150695b(r7)     // Catch: java.lang.Throwable -> L30
            goto L75
        L30:
            r7 = move-exception
            goto L85
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.f169666m
            io.ktor.utils.io.core.ByteReadPacket r6 = (io.ktor.utils.p391io.core.ByteReadPacket) r6
            java.lang.Object r2 = r0.f169665l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r7)     // Catch: java.lang.Throwable -> L30
            goto L5d
        L46:
            kotlin.ResultKt.m150695b(r7)
            r2 = r5
        L4a:
            boolean r7 = r6.m148892w()     // Catch: java.lang.Throwable -> L30
            if (r7 != 0) goto L7f
            r0.f169665l = r2     // Catch: java.lang.Throwable -> L30
            r0.f169666m = r6     // Catch: java.lang.Throwable -> L30
            r0.f169669p = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r2.m148295D2(r4, r0)     // Catch: java.lang.Throwable -> L30
            if (r7 != r1) goto L5d
            return r1
        L5d:
            io.ktor.utils.io.internal.JoiningState r7 = r2.joining     // Catch: java.lang.Throwable -> L30
            if (r7 == 0) goto L7b
            io.ktor.utils.io.ByteBufferChannel r7 = r2.m148313K1(r2, r7)     // Catch: java.lang.Throwable -> L30
            if (r7 == 0) goto L7b
            r0.f169665l = r6     // Catch: java.lang.Throwable -> L30
            r2 = 0
            r0.f169666m = r2     // Catch: java.lang.Throwable -> L30
            r0.f169669p = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r7.mo148455i(r6, r0)     // Catch: java.lang.Throwable -> L30
            if (r7 != r1) goto L75
            return r1
        L75:
            kotlin.Unit r7 = kotlin.Unit.f175455a     // Catch: java.lang.Throwable -> L30
            r6.release()
            return r7
        L7b:
            r2.m148347b2(r6)     // Catch: java.lang.Throwable -> L30
            goto L4a
        L7f:
            r6.release()
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        L85:
            r6.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148289B2(io.ktor.utils.io.core.ByteReadPacket, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x009e -> B:39:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: C1 */
    public final java.lang.Object m148291C1(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.p391io.ByteBufferChannel$readSuspendLoop$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$readSuspendLoop$1) r0
            int r1 = r0.f169581p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169581p = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f169579n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169581p
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            int r6 = r0.f169578m
            java.lang.Object r2 = r0.f169577l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r7)
            goto La1
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.m150695b(r7)
            r2 = r5
        L3c:
            io.ktor.utils.io.internal.ReadWriteBufferState r7 = r2.m148333W0()
            io.ktor.utils.io.internal.RingBufferCapacity r7 = r7.capacity
            kotlinx.atomicfu.AtomicInt r7 = io.ktor.utils.p391io.internal.RingBufferCapacity.m149094a(r7)
            int r7 = r7.getValue()
            if (r7 < r6) goto L51
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m151433a(r4)
            return r6
        L51:
            io.ktor.utils.io.internal.ClosedElement r7 = r2.m148328T0()
            if (r7 == 0) goto L94
            java.lang.Throwable r0 = r7.getCause()
            if (r0 != 0) goto L87
            io.ktor.utils.io.internal.ReadWriteBufferState r7 = r2.m148333W0()
            io.ktor.utils.io.internal.RingBufferCapacity r7 = r7.capacity
            boolean r0 = r7.m149101h()
            if (r0 == 0) goto L74
            kotlinx.atomicfu.AtomicInt r7 = io.ktor.utils.p391io.internal.RingBufferCapacity.m149094a(r7)
            int r7 = r7.getValue()
            if (r7 < r6) goto L74
            r3 = 1
        L74:
            kotlin.coroutines.Continuation r6 = r2.m148331V0()
            if (r6 != 0) goto L7f
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m151433a(r3)
            return r6
        L7f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Read operation is already in progress"
            r6.<init>(r7)
            throw r6
        L87:
            java.lang.Throwable r6 = r7.getCause()
            io.ktor.utils.p391io.ByteBufferChannelKt.m148484a(r6)
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        L94:
            r0.f169577l = r2
            r0.f169578m = r6
            r0.f169581p = r4
            java.lang.Object r7 = r2.m148288B1(r6, r0)
            if (r7 != r1) goto La1
            return r1
        La1:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L3c
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m151433a(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148291C1(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:96:0x00df A[EXC_TOP_SPLITTER, PHI: r2 r6 r8 r9 r10
      0x00df: PHI (r2v6 int) = (r2v1 int), (r2v7 int) binds: [B:45:0x00de, B:66:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r6v3 io.ktor.utils.io.internal.RingBufferCapacity) = (r6v1 io.ktor.utils.io.internal.RingBufferCapacity), (r6v4 io.ktor.utils.io.internal.RingBufferCapacity) binds: [B:45:0x00de, B:66:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r8v11 io.ktor.utils.io.ByteBufferChannel) = (r8v0 io.ktor.utils.io.ByteBufferChannel), (r8v13 io.ktor.utils.io.ByteBufferChannel) binds: [B:45:0x00de, B:66:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r9v11 short) = (r9v0 short), (r9v13 short) binds: [B:45:0x00de, B:66:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r10v10 java.nio.ByteBuffer) = (r10v3 java.nio.ByteBuffer), (r10v11 java.nio.ByteBuffer) binds: [B:45:0x00de, B:66:0x0154] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f0 -> B:49:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: C2 */
    static /* synthetic */ java.lang.Object m148292C2(io.ktor.utils.p391io.ByteBufferChannel r8, short r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148292C2(io.ktor.utils.io.ByteBufferChannel, short, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D1 */
    static /* synthetic */ Object m148294D1(ByteBufferChannel byteBufferChannel, int i3, Continuation continuation) {
        ByteBufferChannel$readUTF8Line$1 byteBufferChannel$readUTF8Line$1;
        StringBuilder sb;
        if (continuation instanceof ByteBufferChannel$readUTF8Line$1) {
            byteBufferChannel$readUTF8Line$1 = (ByteBufferChannel$readUTF8Line$1) continuation;
            int i4 = byteBufferChannel$readUTF8Line$1.f169588o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readUTF8Line$1.f169588o = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readUTF8Line$1 = new ByteBufferChannel$readUTF8Line$1(byteBufferChannel, continuation);
            }
        } else {
            byteBufferChannel$readUTF8Line$1 = new ByteBufferChannel$readUTF8Line$1(byteBufferChannel, continuation);
        }
        Object obj = byteBufferChannel$readUTF8Line$1.f169586m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$readUTF8Line$1.f169588o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            StringBuilder sb2 = new StringBuilder();
            byteBufferChannel$readUTF8Line$1.f169585l = sb2;
            byteBufferChannel$readUTF8Line$1.f169588o = 1;
            Object objMo148415D = byteBufferChannel.mo148415D(sb2, i3, byteBufferChannel$readUTF8Line$1);
            if (objMo148415D == objF) {
                return objF;
            }
            obj = objMo148415D;
            sb = sb2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb = (StringBuilder) byteBufferChannel$readUTF8Line$1.f169585l;
            ResultKt.m150695b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D2 */
    public final Object m148295D2(int i3, Continuation continuation) throws Throwable {
        ByteBufferChannel$writeSuspend$3 byteBufferChannel$writeSuspend$3;
        ByteBufferChannel byteBufferChannel;
        Throwable thM149052c;
        if (continuation instanceof ByteBufferChannel$writeSuspend$3) {
            byteBufferChannel$writeSuspend$3 = (ByteBufferChannel$writeSuspend$3) continuation;
            int i4 = byteBufferChannel$writeSuspend$3.f169689p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$writeSuspend$3.f169689p = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$writeSuspend$3 = new ByteBufferChannel$writeSuspend$3(this, continuation);
            }
        } else {
            byteBufferChannel$writeSuspend$3 = new ByteBufferChannel$writeSuspend$3(this, continuation);
        }
        Object obj = byteBufferChannel$writeSuspend$3.f169687n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$writeSuspend$3.f169689p;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            byteBufferChannel = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteBufferChannel$writeSuspend$3.f169686m;
            byteBufferChannel = (ByteBufferChannel) byteBufferChannel$writeSuspend$3.f169685l;
            ResultKt.m150695b(obj);
        }
        while (byteBufferChannel.m148304G2(i3)) {
            byteBufferChannel$writeSuspend$3.f169685l = byteBufferChannel;
            byteBufferChannel$writeSuspend$3.f169686m = i3;
            byteBufferChannel$writeSuspend$3.f169689p = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(byteBufferChannel$writeSuspend$3), 1);
            cancellableContinuationImpl.m158328C();
            byteBufferChannel.m148301F2(i3, cancellableContinuationImpl);
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(byteBufferChannel$writeSuspend$3);
            }
            if (objM158345v == objF) {
                return objF;
            }
        }
        ClosedElement closedElementM148328T0 = byteBufferChannel.m148328T0();
        if (closedElementM148328T0 == null || (thM149052c = closedElementM148328T0.m149052c()) == null) {
            return Unit.f175455a;
        }
        ByteBufferChannelKt.m148485b(thM149052c);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0059 -> B:20:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x0075
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: E2 */
    public final java.lang.Object m148298E2(byte[] r7, int r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof io.ktor.utils.p391io.ByteBufferChannel$writeSuspend$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$writeSuspend$1) r0
            int r1 = r0.f169684r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169684r = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeSuspend$1
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f169682p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169684r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m150695b(r10)
            goto L74
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            int r7 = r0.f169681o
            int r8 = r0.f169680n
            java.lang.Object r9 = r0.f169679m
            byte[] r9 = (byte[]) r9
            java.lang.Object r2 = r0.f169678l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r10)
            r5 = r9
            r9 = r7
            r7 = r5
            goto L5c
        L47:
            kotlin.ResultKt.m150695b(r10)
            r2 = r6
        L4b:
            r0.f169678l = r2
            r0.f169679m = r7
            r0.f169680n = r8
            r0.f169681o = r9
            r0.f169684r = r4
            java.lang.Object r10 = r2.m148447c2(r4, r0)
            if (r10 != r1) goto L5c
            return r1
        L5c:
            io.ktor.utils.io.internal.JoiningState r10 = r2.joining
            if (r10 == 0) goto L75
            io.ktor.utils.io.ByteBufferChannel r10 = r2.m148313K1(r2, r10)
            if (r10 == 0) goto L75
            r2 = 0
            r0.f169678l = r2
            r0.f169679m = r2
            r0.f169684r = r3
            java.lang.Object r10 = r10.m148298E2(r7, r8, r9, r0)
            if (r10 != r1) goto L74
            return r1
        L74:
            return r10
        L75:
            int r10 = r2.m148360g2(r7, r8, r9)
            if (r10 <= 0) goto L4b
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.m151437e(r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148298E2(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F0 */
    public final Object m148299F0(int i3, Continuation continuation) throws Throwable {
        ByteBufferChannel$awaitAtLeastSuspend$1 byteBufferChannel$awaitAtLeastSuspend$1;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$awaitAtLeastSuspend$1) {
            byteBufferChannel$awaitAtLeastSuspend$1 = (ByteBufferChannel$awaitAtLeastSuspend$1) continuation;
            int i4 = byteBufferChannel$awaitAtLeastSuspend$1.f169426o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$awaitAtLeastSuspend$1.f169426o = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$awaitAtLeastSuspend$1 = new ByteBufferChannel$awaitAtLeastSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$awaitAtLeastSuspend$1 = new ByteBufferChannel$awaitAtLeastSuspend$1(this, continuation);
        }
        Object objM148285A1 = byteBufferChannel$awaitAtLeastSuspend$1.f169424m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$awaitAtLeastSuspend$1.f169426o;
        if (i5 == 0) {
            ResultKt.m150695b(objM148285A1);
            byteBufferChannel$awaitAtLeastSuspend$1.f169423l = this;
            byteBufferChannel$awaitAtLeastSuspend$1.f169426o = 1;
            objM148285A1 = m148285A1(i3, byteBufferChannel$awaitAtLeastSuspend$1);
            if (objM148285A1 == objF) {
                return objF;
            }
            byteBufferChannel = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteBufferChannel = (ByteBufferChannel) byteBufferChannel$awaitAtLeastSuspend$1.f169423l;
            ResultKt.m150695b(objM148285A1);
        }
        boolean zBooleanValue = ((Boolean) objM148285A1).booleanValue();
        if (zBooleanValue && byteBufferChannel.m148333W0().mo149070a()) {
            byteBufferChannel.m148329U1();
        }
        return Boxing.m151433a(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1 */
    public final Object m148300F1(Appendable appendable, int i3, Continuation continuation) throws Throwable {
        if (m148333W0() != ReadWriteBufferState.Terminated.f170212c) {
            return m148303G1(appendable, i3, continuation);
        }
        Throwable thMo148463n = mo148463n();
        if (thMo148463n == null) {
            return Boxing.m151433a(false);
        }
        throw thMo148463n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F2 */
    public final void m148301F2(int size, CancellableContinuation c3) throws Throwable {
        Throwable thM149052c;
        while (true) {
            ClosedElement closedElementM148328T0 = m148328T0();
            if (closedElementM148328T0 != null && (thM149052c = closedElementM148328T0.m149052c()) != null) {
                ByteBufferChannelKt.m148485b(thM149052c);
                throw new KotlinNothingValueException();
            }
            if (!m148304G2(size)) {
                Result.Companion companion = Result.INSTANCE;
                c3.resumeWith(Result.m150685b(Unit.f175455a));
                break;
            }
            AtomicRef atomicRef = this._writeOp;
            while (true) {
                if (m148338Y0() != null) {
                    throw new IllegalStateException("Operation is already in progress");
                }
                if (!m148304G2(size)) {
                    break;
                }
                if (atomicRef.m158237a(null, c3)) {
                    if (!m148304G2(size) && atomicRef.m158237a(c3, null)) {
                        break;
                    } else {
                        break;
                    }
                }
            }
        }
        m148327S0(size);
        if (m148334W1()) {
            m148320O1();
        }
    }

    /* JADX INFO: renamed from: G0 */
    private final Object m148302G0(Continuation continuation) {
        if (m148328T0() != null) {
            return Unit.f175455a;
        }
        JoiningState joiningState = this.joining;
        if (joiningState != null) {
            Object objM149056a = joiningState.m149056a(continuation);
            return objM149056a == IntrinsicsKt.m151432f() ? objM149056a : Unit.f175455a;
        }
        if (m148328T0() != null) {
            return Unit.f175455a;
        }
        throw new IllegalStateException("Only works for joined.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00fb -> B:21:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:47:0x010c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: G1 */
    public final java.lang.Object m148303G1(java.lang.Appendable r20, int r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148303G1(java.lang.Appendable, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G2 */
    public final boolean m148304G2(int size) {
        JoiningState joiningState = this.joining;
        ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
        if (m148328T0() != null) {
            return false;
        }
        if (joiningState == null) {
            if (readWriteBufferStateM148333W0.capacity._availableForWrite.getValue() >= size || readWriteBufferStateM148333W0 == ReadWriteBufferState.IdleEmpty.f170202c) {
                return false;
            }
        } else if (readWriteBufferStateM148333W0 == ReadWriteBufferState.Terminated.f170212c || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Writing) || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H0 */
    public final Object m148305H0(int i3, Function1 function1, Continuation continuation) {
        ByteBufferChannel$awaitFreeSpaceOrDelegate$1 byteBufferChannel$awaitFreeSpaceOrDelegate$1;
        ByteBufferChannel byteBufferChannel;
        ByteBufferChannel byteBufferChannelM148313K1;
        if (continuation instanceof ByteBufferChannel$awaitFreeSpaceOrDelegate$1) {
            byteBufferChannel$awaitFreeSpaceOrDelegate$1 = (ByteBufferChannel$awaitFreeSpaceOrDelegate$1) continuation;
            int i4 = byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169432q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169432q = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$awaitFreeSpaceOrDelegate$1 = new ByteBufferChannel$awaitFreeSpaceOrDelegate$1(this, continuation);
            }
        } else {
            byteBufferChannel$awaitFreeSpaceOrDelegate$1 = new ByteBufferChannel$awaitFreeSpaceOrDelegate$1(this, continuation);
        }
        Object obj = byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169430o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169432q;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169429n;
                function1 = (Function1) byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169428m;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169427l;
                ResultKt.m150695b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169427l = this;
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169428m = function1;
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169429n = i3;
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169432q = 1;
        if (m148295D2(i3, byteBufferChannel$awaitFreeSpaceOrDelegate$1) == objF) {
            return objF;
        }
        byteBufferChannel = this;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) == null) {
            return Unit.f175455a;
        }
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169427l = null;
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169428m = null;
        byteBufferChannel$awaitFreeSpaceOrDelegate$1.f169432q = 2;
        if (byteBufferChannelM148313K1.mo148457j(i3, function1, byteBufferChannel$awaitFreeSpaceOrDelegate$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: H1 */
    private final void m148306H1(ReadWriteBufferState.Initial buffer) {
        this.pool.mo148996J0(buffer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
    /* JADX INFO: renamed from: H2 */
    static /* synthetic */ Object m148307H2(ByteBufferChannel byteBufferChannel, Function2 function2, Continuation continuation) {
        ByteBufferChannel$writeSuspendSession$1 byteBufferChannel$writeSuspendSession$1;
        WriteSessionImpl writeSessionImpl;
        if (continuation instanceof ByteBufferChannel$writeSuspendSession$1) {
            byteBufferChannel$writeSuspendSession$1 = (ByteBufferChannel$writeSuspendSession$1) continuation;
            int i3 = byteBufferChannel$writeSuspendSession$1.f169693o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$writeSuspendSession$1.f169693o = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$writeSuspendSession$1 = new ByteBufferChannel$writeSuspendSession$1(byteBufferChannel, continuation);
            }
        } else {
            byteBufferChannel$writeSuspendSession$1 = new ByteBufferChannel$writeSuspendSession$1(byteBufferChannel, continuation);
        }
        Object obj = byteBufferChannel$writeSuspendSession$1.f169691m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$writeSuspendSession$1.f169693o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                writeSessionImpl = byteBufferChannel.writeSession;
                writeSessionImpl.m149126e();
                byteBufferChannel$writeSuspendSession$1.f169690l = writeSessionImpl;
                byteBufferChannel$writeSuspendSession$1.f169693o = 1;
                if (function2.invoke(writeSessionImpl, byteBufferChannel$writeSuspendSession$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                writeSessionImpl = (WriteSessionImpl) byteBufferChannel$writeSuspendSession$1.f169690l;
                ResultKt.m150695b(obj);
            }
            writeSessionImpl.m149127f();
            byteBufferChannel = Unit.f175455a;
            return byteBufferChannel;
        } catch (Throwable th) {
            byteBufferChannel.m149127f();
            throw th;
        }
    }

    /* JADX INFO: renamed from: I0 */
    private final void m148308I0(ByteBuffer byteBuffer, RingBufferCapacity ringBufferCapacity, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.readPosition = m148318M0(byteBuffer, this.readPosition + i3);
        ringBufferCapacity.m149099d(i3);
        m148436S1(getTotalBytesRead() + ((long) i3));
        m148322P1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I1 */
    private final ByteReadPacket m148309I1(long limit) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, 0 == true ? 1 : 0);
        try {
            ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(bytePacketBuilder, 1, null);
            while (true) {
                try {
                    if (chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition() > limit) {
                        chunkBufferM149032d.m148775u((int) limit);
                    }
                    limit -= (long) m148366j1(this, chunkBufferM149032d, 0, 0, 6, null);
                    if (limit <= 0 || mo148439U()) {
                        break;
                    }
                    chunkBufferM149032d = UnsafeKt.m149032d(bytePacketBuilder, 1, chunkBufferM149032d);
                } catch (Throwable th) {
                    bytePacketBuilder.m148927b();
                    throw th;
                }
            }
            bytePacketBuilder.m148927b();
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th2) {
            bytePacketBuilder.release();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I2 */
    static /* synthetic */ Object m148310I2(ByteBufferChannel byteBufferChannel, Function1 function1, Continuation continuation) throws Throwable {
        if (!byteBufferChannel.m148314K2(function1)) {
            return Unit.f175455a;
        }
        ClosedElement closedElementM148328T0 = byteBufferChannel.m148328T0();
        if (closedElementM148328T0 == null) {
            Object objM148317L2 = byteBufferChannel.m148317L2(function1, continuation);
            return objM148317L2 == IntrinsicsKt.m151432f() ? objM148317L2 : Unit.f175455a;
        }
        ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: J0 */
    private final void m148311J0(ByteBuffer byteBuffer, RingBufferCapacity ringBufferCapacity, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.writePosition = m148318M0(byteBuffer, this.writePosition + i3);
        ringBufferCapacity.m149100f(i3);
        m148438T1(getTotalBytesWritten() + ((long) i3));
    }

    /* JADX INFO: renamed from: J2 */
    private final boolean m148312J2(ByteBuffer dst, RingBufferCapacity capacity, Function1 block) {
        int iCapacity = dst.capacity() - this.reservedSize;
        boolean z2 = true;
        while (z2) {
            int iM149110q = capacity.m149110q(1);
            if (iM149110q == 0) {
                break;
            }
            int i3 = this.writePosition;
            int iH = RangesKt.m151907h(i3 + iM149110q, iCapacity);
            dst.limit(iH);
            dst.position(i3);
            try {
                boolean zBooleanValue = ((Boolean) block.invoke(dst)).booleanValue();
                if (dst.limit() != iH) {
                    throw new IllegalStateException("Buffer limit modified.");
                }
                int iPosition = dst.position() - i3;
                if (iPosition < 0) {
                    throw new IllegalStateException("Position has been moved backward: pushback is not supported.");
                }
                m148311J0(dst, capacity, iPosition);
                if (iPosition < iM149110q) {
                    capacity.m149099d(iM149110q - iPosition);
                }
                z2 = zBooleanValue;
            } catch (Throwable th) {
                capacity.m149099d(iM149110q);
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: K1 */
    private final ByteBufferChannel m148313K1(ByteBufferChannel current, JoiningState joining) {
        while (current.m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
            current = joining.getDelegatedTo();
            joining = current.joining;
            if (joining == null) {
                return current;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K2 */
    private final boolean m148314K2(Function1 block) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        if (byteBufferM148441V1 == null) {
            return true;
        }
        RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
        long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
        try {
            ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
            if (closedElementM148328T0 != null) {
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            boolean zM148312J2 = byteBufferChannelM148313K1.m148312J2(byteBufferM148441V1, ringBufferCapacity, block);
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            return zM148312J2;
        } catch (Throwable th) {
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            throw th;
        }
    }

    /* JADX INFO: renamed from: L0 */
    private final void m148315L0(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - this.reservedSize;
        int iPosition = byteBuffer.position();
        for (int i3 = iCapacity; i3 < iPosition; i3++) {
            byteBuffer.put(i3 - iCapacity, byteBuffer.get(i3));
        }
    }

    /* JADX INFO: renamed from: L1 */
    private final void m148316L1() {
        Object value;
        ReadWriteBufferState readWriteBufferStateMo149075f;
        AtomicRef atomicRef = this._state;
        ReadWriteBufferState readWriteBufferState = null;
        do {
            value = atomicRef.getValue();
            ReadWriteBufferState readWriteBufferState2 = (ReadWriteBufferState) value;
            ReadWriteBufferState.IdleNonEmpty idleNonEmpty = (ReadWriteBufferState.IdleNonEmpty) readWriteBufferState;
            if (idleNonEmpty != null) {
                idleNonEmpty.capacity.m149106m();
                m148322P1();
                readWriteBufferState = null;
            }
            readWriteBufferStateMo149075f = readWriteBufferState2.mo149075f();
            if ((readWriteBufferStateMo149075f instanceof ReadWriteBufferState.IdleNonEmpty) && m148333W0() == readWriteBufferState2 && readWriteBufferStateMo149075f.capacity.m149107n()) {
                readWriteBufferStateMo149075f = ReadWriteBufferState.IdleEmpty.f170202c;
                readWriteBufferState = readWriteBufferStateMo149075f;
            }
        } while (!atomicRef.m158237a(value, readWriteBufferStateMo149075f));
        ReadWriteBufferState.IdleEmpty idleEmpty = ReadWriteBufferState.IdleEmpty.f170202c;
        if (readWriteBufferStateMo149075f == idleEmpty) {
            ReadWriteBufferState.IdleNonEmpty idleNonEmpty2 = (ReadWriteBufferState.IdleNonEmpty) readWriteBufferState;
            if (idleNonEmpty2 != null) {
                m148306H1(idleNonEmpty2.getInitial());
            }
            m148322P1();
            return;
        }
        if ((readWriteBufferStateMo149075f instanceof ReadWriteBufferState.IdleNonEmpty) && readWriteBufferStateMo149075f.capacity.m149103j() && readWriteBufferStateMo149075f.capacity.m149107n() && this._state.m158237a(readWriteBufferStateMo149075f, idleEmpty)) {
            readWriteBufferStateMo149075f.capacity.m149106m();
            m148306H1(((ReadWriteBufferState.IdleNonEmpty) readWriteBufferStateMo149075f).getInitial());
            m148322P1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5 A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:16:0x005f, B:37:0x00c1, B:39:0x00c5, B:41:0x00cb, B:42:0x00cf, B:34:0x00a4), top: B:82:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:16:0x005f, B:37:0x00c1, B:39:0x00c5, B:41:0x00cb, B:42:0x00cf, B:34:0x00a4), top: B:82:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:16:0x005f, B:37:0x00c1, B:39:0x00c5, B:41:0x00cb, B:42:0x00cf, B:34:0x00a4), top: B:82:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155  */
    /* JADX WARN: Code duplicated, block: B:79:0x015a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        if (r4.m148328T0() != null) goto L44;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00be -> B:37:0x00c1). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: L2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m148317L2(Function1 function1, Continuation continuation) throws Throwable {
        ByteBufferChannel$writeWhileSuspend$1 byteBufferChannel$writeWhileSuspend$1;
        ByteBufferChannel byteBufferChannel;
        RingBufferCapacity ringBufferCapacity;
        long totalBytesWritten;
        ByteBufferChannel byteBufferChannel2;
        Ref.BooleanRef booleanRef;
        ByteBufferChannel byteBufferChannel3;
        ByteBuffer byteBuffer;
        RingBufferCapacity ringBufferCapacity2;
        ByteBufferChannel byteBufferChannel4;
        Function1 function2;
        ByteBufferChannel byteBufferChannelM148313K1;
        ClosedElement closedElementM148328T0;
        if (continuation instanceof ByteBufferChannel$writeWhileSuspend$1) {
            byteBufferChannel$writeWhileSuspend$1 = (ByteBufferChannel$writeWhileSuspend$1) continuation;
            int i3 = byteBufferChannel$writeWhileSuspend$1.f169707x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$writeWhileSuspend$1.f169707x = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$writeWhileSuspend$1 = new ByteBufferChannel$writeWhileSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$writeWhileSuspend$1 = new ByteBufferChannel$writeWhileSuspend$1(this, continuation);
        }
        Object obj = byteBufferChannel$writeWhileSuspend$1.f169705v;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$writeWhileSuspend$1.f169707x;
        if (i4 != 0) {
            if (i4 == 1) {
                totalBytesWritten = byteBufferChannel$writeWhileSuspend$1.f169704u;
                byteBufferChannel4 = (ByteBufferChannel) byteBufferChannel$writeWhileSuspend$1.f169703t;
                byteBuffer = (ByteBuffer) byteBufferChannel$writeWhileSuspend$1.f169702s;
                ringBufferCapacity2 = (RingBufferCapacity) byteBufferChannel$writeWhileSuspend$1.f169701r;
                ringBufferCapacity = (RingBufferCapacity) byteBufferChannel$writeWhileSuspend$1.f169700q;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$writeWhileSuspend$1.f169699p;
                byteBufferChannel2 = (ByteBufferChannel) byteBufferChannel$writeWhileSuspend$1.f169698o;
                booleanRef = (Ref.BooleanRef) byteBufferChannel$writeWhileSuspend$1.f169697n;
                Function1 function3 = (Function1) byteBufferChannel$writeWhileSuspend$1.f169696m;
                byteBufferChannel3 = (ByteBufferChannel) byteBufferChannel$writeWhileSuspend$1.f169695l;
                try {
                    ResultKt.m150695b(obj);
                    function2 = function3;
                    if (byteBufferChannel4.joining == null) {
                        if (byteBufferChannel4.m148312J2(byteBuffer, ringBufferCapacity2, function2)) {
                            booleanRef.f175962b = false;
                        }
                    }
                    if (ringBufferCapacity.m149104k() || byteBufferChannel.getAutoFlush()) {
                        byteBufferChannel.flush();
                    }
                    if (byteBufferChannel != byteBufferChannel2) {
                        byteBufferChannel2.m148438T1(byteBufferChannel2.getTotalBytesWritten() + (byteBufferChannel.getTotalBytesWritten() - totalBytesWritten));
                    }
                    byteBufferChannel.m148427M1();
                    byteBufferChannel.m148444a2();
                    if (!booleanRef.f175962b) {
                        return Unit.f175455a;
                    }
                    closedElementM148328T0 = byteBufferChannel3.m148328T0();
                    if (closedElementM148328T0 == null) {
                        ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                        throw new KotlinNothingValueException();
                    }
                    if (byteBufferChannel3.joining != null) {
                        return Unit.f175455a;
                    }
                    byteBufferChannel$writeWhileSuspend$1.f169695l = null;
                    byteBufferChannel$writeWhileSuspend$1.f169696m = null;
                    byteBufferChannel$writeWhileSuspend$1.f169697n = null;
                    byteBufferChannel$writeWhileSuspend$1.f169698o = null;
                    byteBufferChannel$writeWhileSuspend$1.f169699p = null;
                    byteBufferChannel$writeWhileSuspend$1.f169700q = null;
                    byteBufferChannel$writeWhileSuspend$1.f169701r = null;
                    byteBufferChannel$writeWhileSuspend$1.f169702s = null;
                    byteBufferChannel$writeWhileSuspend$1.f169703t = null;
                    byteBufferChannel$writeWhileSuspend$1.f169707x = 2;
                    if (byteBufferChannel3.mo148459k(function2, byteBufferChannel$writeWhileSuspend$1) == objF) {
                        return objF;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (ringBufferCapacity.m149104k() || byteBufferChannel.getAutoFlush()) {
                        byteBufferChannel.flush();
                    }
                    if (byteBufferChannel != byteBufferChannel2) {
                        byteBufferChannel2.m148438T1(byteBufferChannel2.getTotalBytesWritten() + (byteBufferChannel.getTotalBytesWritten() - totalBytesWritten));
                    }
                    byteBufferChannel.m148427M1();
                    byteBufferChannel.m148444a2();
                    throw th;
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.f175962b = true;
        JoiningState joiningState = this.joining;
        byteBufferChannel = (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) ? this : byteBufferChannelM148313K1;
        ByteBuffer byteBufferM148441V1 = byteBufferChannel.m148441V1();
        if (byteBufferM148441V1 == null) {
            booleanRef = booleanRef2;
            byteBufferChannel3 = this;
            function2 = function1;
        } else {
            ringBufferCapacity = byteBufferChannel.m148333W0().capacity;
            totalBytesWritten = byteBufferChannel.getTotalBytesWritten();
            try {
                ClosedElement closedElementM148328T1 = byteBufferChannel.m148328T0();
                if (closedElementM148328T1 != null) {
                    ByteBufferChannelKt.m148485b(closedElementM148328T1.m149052c());
                    throw new KotlinNothingValueException();
                }
                booleanRef = booleanRef2;
                byteBufferChannel3 = this;
                byteBufferChannel2 = byteBufferChannel3;
                byteBuffer = byteBufferM148441V1;
                ringBufferCapacity2 = ringBufferCapacity;
                byteBufferChannel4 = byteBufferChannel;
                function2 = function1;
                byteBufferChannel$writeWhileSuspend$1.f169695l = byteBufferChannel3;
                byteBufferChannel$writeWhileSuspend$1.f169696m = function2;
                byteBufferChannel$writeWhileSuspend$1.f169697n = booleanRef;
                byteBufferChannel$writeWhileSuspend$1.f169698o = byteBufferChannel2;
                byteBufferChannel$writeWhileSuspend$1.f169699p = byteBufferChannel;
                byteBufferChannel$writeWhileSuspend$1.f169700q = ringBufferCapacity;
                byteBufferChannel$writeWhileSuspend$1.f169701r = ringBufferCapacity2;
                byteBufferChannel$writeWhileSuspend$1.f169702s = byteBuffer;
                byteBufferChannel$writeWhileSuspend$1.f169703t = byteBufferChannel4;
                byteBufferChannel$writeWhileSuspend$1.f169704u = totalBytesWritten;
                byteBufferChannel$writeWhileSuspend$1.f169707x = 1;
                if (byteBufferChannel4.m148295D2(1, byteBufferChannel$writeWhileSuspend$1) == objF) {
                    return objF;
                }
                if (byteBufferChannel4.joining == null) {
                    if (byteBufferChannel4.m148312J2(byteBuffer, ringBufferCapacity2, function2)) {
                        booleanRef.f175962b = false;
                    }
                }
                if (ringBufferCapacity.m149104k()) {
                    byteBufferChannel.flush();
                } else {
                    byteBufferChannel.flush();
                }
                if (byteBufferChannel != byteBufferChannel2) {
                    byteBufferChannel2.m148438T1(byteBufferChannel2.getTotalBytesWritten() + (byteBufferChannel.getTotalBytesWritten() - totalBytesWritten));
                }
                byteBufferChannel.m148427M1();
                byteBufferChannel.m148444a2();
            } catch (Throwable th2) {
                th = th2;
                byteBufferChannel2 = this;
                if (ringBufferCapacity.m149104k()) {
                    byteBufferChannel.flush();
                } else {
                    byteBufferChannel.flush();
                }
                if (byteBufferChannel != byteBufferChannel2) {
                    byteBufferChannel2.m148438T1(byteBufferChannel2.getTotalBytesWritten() + (byteBufferChannel.getTotalBytesWritten() - totalBytesWritten));
                }
                byteBufferChannel.m148427M1();
                byteBufferChannel.m148444a2();
                throw th;
            }
        }
        if (!booleanRef.f175962b) {
            return Unit.f175455a;
        }
        closedElementM148328T0 = byteBufferChannel3.m148328T0();
        if (closedElementM148328T0 == null) {
            ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
            throw new KotlinNothingValueException();
        }
        if (byteBufferChannel3.joining != null) {
            return Unit.f175455a;
        }
        byteBufferChannel$writeWhileSuspend$1.f169695l = null;
        byteBufferChannel$writeWhileSuspend$1.f169696m = null;
        byteBufferChannel$writeWhileSuspend$1.f169697n = null;
        byteBufferChannel$writeWhileSuspend$1.f169698o = null;
        byteBufferChannel$writeWhileSuspend$1.f169699p = null;
        byteBufferChannel$writeWhileSuspend$1.f169700q = null;
        byteBufferChannel$writeWhileSuspend$1.f169701r = null;
        byteBufferChannel$writeWhileSuspend$1.f169702s = null;
        byteBufferChannel$writeWhileSuspend$1.f169703t = null;
        byteBufferChannel$writeWhileSuspend$1.f169707x = 2;
        if (byteBufferChannel3.mo148459k(function2, byteBufferChannel$writeWhileSuspend$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: M0 */
    private final int m148318M0(ByteBuffer byteBuffer, int i3) {
        return i3 >= byteBuffer.capacity() - this.reservedSize ? i3 - (byteBuffer.capacity() - this.reservedSize) : i3;
    }

    /* JADX INFO: renamed from: N1 */
    private final void m148319N1(Throwable cause) {
        Continuation continuation = (Continuation) this._readOp.m158238b(null);
        if (continuation != null) {
            if (cause != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
            } else {
                continuation.resumeWith(Result.m150685b(Boolean.valueOf(m148333W0().capacity._availableForRead.getValue() > 0)));
            }
        }
        Continuation continuation2 = (Continuation) this._writeOp.m158238b(null);
        if (continuation2 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            if (cause == null) {
                cause = new ClosedWriteChannelException("Byte channel was closed");
            }
            continuation2.resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1 */
    public final void m148320O1() {
        Continuation continuation = (Continuation) this._readOp.m158238b(null);
        if (continuation != null) {
            ClosedElement closedElementM148328T0 = m148328T0();
            Throwable cause = closedElementM148328T0 != null ? closedElementM148328T0.getCause() : null;
            if (cause != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(Boolean.TRUE));
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    static /* synthetic */ Object m148321P0(ByteBufferChannel byteBufferChannel, long j3, Continuation continuation) throws Throwable {
        long j4 = 0;
        if (j3 < 0) {
            throw new IllegalArgumentException(("max shouldn't be negative: " + j3).toString());
        }
        ByteBuffer byteBufferM148329U1 = byteBufferChannel.m148329U1();
        if (byteBufferM148329U1 != null) {
            RingBufferCapacity ringBufferCapacity = byteBufferChannel.m148333W0().capacity;
            try {
                if (ringBufferCapacity._availableForRead.getValue() != 0) {
                    int iM149108o = ringBufferCapacity.m149108o((int) Math.min(2147483647L, j3));
                    byteBufferChannel.m148308I0(byteBufferM148329U1, ringBufferCapacity, iM149108o);
                    j4 = iM149108o;
                }
            } finally {
                byteBufferChannel.m148316L1();
                byteBufferChannel.m148444a2();
            }
        }
        long j5 = j4;
        return (j5 == j3 || byteBufferChannel.mo148439U()) ? Boxing.m151438f(j5) : byteBufferChannel.m148323Q0(j5, j3, continuation);
    }

    /* JADX INFO: renamed from: P1 */
    private final void m148322P1() {
        Continuation continuationM148338Y0;
        ClosedElement closedElementM148328T0;
        Object objM150694a;
        do {
            continuationM148338Y0 = m148338Y0();
            if (continuationM148338Y0 == null) {
                return;
            }
            closedElementM148328T0 = m148328T0();
            if (closedElementM148328T0 == null && this.joining != null) {
                ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
                if (!(readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Writing) && !(readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting) && readWriteBufferStateM148333W0 != ReadWriteBufferState.Terminated.f170212c) {
                    return;
                }
            }
        } while (!this._writeOp.m158237a(continuationM148338Y0, null));
        if (closedElementM148328T0 == null) {
            Result.Companion companion = Result.INSTANCE;
            objM150694a = Unit.f175455a;
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objM150694a = ResultKt.m150694a(closedElementM148328T0.m149052c());
        }
        continuationM148338Y0.resumeWith(Result.m150685b(objM150694a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[Catch: all -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a9, blocks: (B:21:0x005b, B:32:0x0089), top: B:39:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x006b A[EDGE_INSN: B:42:0x006b->B:24:0x006b BREAK  A[LOOP:0: B:15:0x0048->B:33:0x00a2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:29:0x0080). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: Q0 */
    public final java.lang.Object m148323Q0(long r10, long r12, kotlin.coroutines.Continuation r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof io.ktor.utils.p391io.ByteBufferChannel$discardSuspend$1
            if (r0 == 0) goto L13
            r0 = r14
            io.ktor.utils.io.ByteBufferChannel$discardSuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$discardSuspend$1) r0
            int r1 = r0.f169454q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169454q = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$discardSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$discardSuspend$1
            r0.<init>(r9, r14)
        L18:
            java.lang.Object r14 = r0.f169452o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169454q
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            long r10 = r0.f169451n
            java.lang.Object r12 = r0.f169450m
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref.LongRef) r12
            java.lang.Object r13 = r0.f169449l
            io.ktor.utils.io.ByteBufferChannel r13 = (io.ktor.utils.p391io.ByteBufferChannel) r13
            kotlin.ResultKt.m150695b(r14)
            goto L80
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            kotlin.ResultKt.m150695b(r14)
            kotlin.jvm.internal.Ref$LongRef r14 = new kotlin.jvm.internal.Ref$LongRef
            r14.<init>()
            r14.f175968b = r10
            r10 = r12
            r12 = r14
            r13 = r9
        L48:
            long r4 = r12.f175968b
            int r14 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r14 >= 0) goto Lb1
            java.nio.ByteBuffer r14 = r13.m148329U1()
            if (r14 != 0) goto L55
            goto L6b
        L55:
            io.ktor.utils.io.internal.ReadWriteBufferState r2 = r13.m148333W0()
            io.ktor.utils.io.internal.RingBufferCapacity r2 = r2.capacity
            kotlinx.atomicfu.AtomicInt r4 = io.ktor.utils.p391io.internal.RingBufferCapacity.m149094a(r2)     // Catch: java.lang.Throwable -> La9
            int r4 = r4.getValue()     // Catch: java.lang.Throwable -> La9
            if (r4 != 0) goto L89
            r13.m148316L1()
            r13.m148444a2()
        L6b:
            boolean r14 = r13.mo148439U()
            if (r14 != 0) goto Lb1
            r0.f169449l = r13
            r0.f169450m = r12
            r0.f169451n = r10
            r0.f169454q = r3
            java.lang.Object r14 = r13.m148285A1(r3, r0)
            if (r14 != r1) goto L80
            return r1
        L80:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto L48
            goto Lb1
        L89:
            long r4 = r12.f175968b     // Catch: java.lang.Throwable -> La9
            long r4 = r10 - r4
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = java.lang.Math.min(r6, r4)     // Catch: java.lang.Throwable -> La9
            int r5 = (int) r4     // Catch: java.lang.Throwable -> La9
            int r4 = r2.m149108o(r5)     // Catch: java.lang.Throwable -> La9
            r13.m148308I0(r14, r2, r4)     // Catch: java.lang.Throwable -> La9
            long r5 = r12.f175968b     // Catch: java.lang.Throwable -> La9
            long r7 = (long) r4     // Catch: java.lang.Throwable -> La9
            long r5 = r5 + r7
            r12.f175968b = r5     // Catch: java.lang.Throwable -> La9
            r13.m148316L1()
            r13.m148444a2()
            goto L48
        La9:
            r10 = move-exception
            r13.m148316L1()
            r13.m148444a2()
            throw r10
        Lb1:
            long r10 = r12.f175968b
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.m151438f(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148323Q0(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: Q1 */
    private final void m148324Q1(ByteBuffer byteBuffer, int i3) {
        int iRemaining = byteBuffer.remaining();
        byteBuffer.limit(byteBuffer.position() + i3);
        int i4 = i3 - iRemaining;
        for (int i5 = 0; i5 < i4; i5++) {
            byteBuffer.put((byteBuffer.capacity() - 8) + i5, byteBuffer.get(i5));
        }
    }

    /* JADX INFO: renamed from: R0 */
    private final void m148325R0(JoiningState joined) {
        ClosedElement closedElementM148328T0 = m148328T0();
        if (closedElementM148328T0 == null) {
            return;
        }
        this.joining = null;
        if (!joined.getDelegateClose()) {
            joined.getDelegatedTo().flush();
            joined.m149057b();
            return;
        }
        ReadWriteBufferState readWriteBufferStateM148333W0 = joined.getDelegatedTo().m148333W0();
        boolean z2 = (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Writing) || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting);
        if (closedElementM148328T0.getCause() == null && z2) {
            joined.getDelegatedTo().flush();
        } else {
            joined.getDelegatedTo().mo148451f(closedElementM148328T0.getCause());
        }
        joined.m149057b();
    }

    /* JADX INFO: renamed from: R1 */
    private final void m148326R1(Continuation continuation) {
        this._readOp.m158240d(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public final void m148327S0(int minWriteSize) {
        ReadWriteBufferState readWriteBufferStateM148333W0;
        ReadWriteBufferState.Terminated terminated;
        ByteBufferChannel byteBufferChannelM149059e;
        JoiningState joiningState = this.joining;
        if (joiningState != null && (byteBufferChannelM149059e = joiningState.getDelegatedTo()) != null) {
            byteBufferChannelM149059e.flush();
        }
        do {
            readWriteBufferStateM148333W0 = m148333W0();
            terminated = ReadWriteBufferState.Terminated.f170212c;
            if (readWriteBufferStateM148333W0 == terminated) {
                return;
            } else {
                readWriteBufferStateM148333W0.capacity.m149101h();
            }
        } while (readWriteBufferStateM148333W0 != m148333W0());
        int value = readWriteBufferStateM148333W0.capacity._availableForWrite.getValue();
        if (readWriteBufferStateM148333W0.capacity._availableForRead.getValue() >= 1) {
            m148320O1();
        }
        JoiningState joiningState2 = this.joining;
        if (value >= minWriteSize) {
            if (joiningState2 == null || m148333W0() == terminated) {
                m148322P1();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public final ClosedElement m148328T0() {
        return (ClosedElement) this._closed.getValue();
    }

    /* JADX INFO: renamed from: U1 */
    private final ByteBuffer m148329U1() throws Throwable {
        Object value;
        Throwable cause;
        ReadWriteBufferState readWriteBufferStateMo149073d;
        Throwable cause2;
        AtomicRef atomicRef = this._state;
        do {
            value = atomicRef.getValue();
            ReadWriteBufferState readWriteBufferState = (ReadWriteBufferState) value;
            if (Intrinsics.m151739e(readWriteBufferState, ReadWriteBufferState.Terminated.f170212c) ? true : Intrinsics.m151739e(readWriteBufferState, ReadWriteBufferState.IdleEmpty.f170202c)) {
                ClosedElement closedElementM148328T0 = m148328T0();
                if (closedElementM148328T0 == null || (cause = closedElementM148328T0.getCause()) == null) {
                    return null;
                }
                ByteBufferChannelKt.m148485b(cause);
                throw new KotlinNothingValueException();
            }
            ClosedElement closedElementM148328T1 = m148328T0();
            if (closedElementM148328T1 != null && (cause2 = closedElementM148328T1.getCause()) != null) {
                ByteBufferChannelKt.m148485b(cause2);
                throw new KotlinNothingValueException();
            }
            if (readWriteBufferState.capacity._availableForRead.getValue() == 0) {
                return null;
            }
            readWriteBufferStateMo149073d = readWriteBufferState.mo149073d();
        } while (!atomicRef.m158237a(value, readWriteBufferStateMo149073d));
        ByteBuffer readBuffer = readWriteBufferStateMo149073d.getReadBuffer();
        m148351d1(readBuffer, this.readPosition, readWriteBufferStateMo149073d.capacity._availableForRead.getValue());
        return readBuffer;
    }

    /* JADX INFO: renamed from: V0 */
    private final Continuation m148331V0() {
        return (Continuation) this._readOp.getValue();
    }

    /* JADX INFO: renamed from: W0 */
    private final ReadWriteBufferState m148333W0() {
        return (ReadWriteBufferState) this._state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W1 */
    public final boolean m148334W1() {
        return this.joining != null && (m148333W0() == ReadWriteBufferState.IdleEmpty.f170202c || (m148333W0() instanceof ReadWriteBufferState.IdleNonEmpty));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0000 A[EDGE_INSN: B:81:0x0000->B:76:0x0000 BREAK  A[LOOP:1: B:29:0x007c->B:82:?], SYNTHETIC] */
    /* JADX INFO: renamed from: X1 */
    private final Object m148336X1(int size, Continuation continuation) {
        while (true) {
            ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
            if (readWriteBufferStateM148333W0.capacity._availableForRead.getValue() >= size || !(this.joining == null || m148338Y0() == null || (readWriteBufferStateM148333W0 != ReadWriteBufferState.IdleEmpty.f170202c && !(readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.IdleNonEmpty)))) {
                break;
            }
            ClosedElement closedElementM148328T0 = m148328T0();
            if (closedElementM148328T0 != null) {
                if (closedElementM148328T0.getCause() != null) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m150685b(ResultKt.m150694a(closedElementM148328T0.getCause())));
                    return IntrinsicsKt.m151432f();
                }
                boolean zM149101h = m148333W0().capacity.m149101h();
                boolean z2 = false;
                boolean z3 = m148333W0().capacity._availableForRead.getValue() >= size;
                Result.Companion companion2 = Result.INSTANCE;
                if (zM149101h && z3) {
                    z2 = true;
                }
                continuation.resumeWith(Result.m150685b(Boolean.valueOf(z2)));
                return IntrinsicsKt.m151432f();
            }
            AtomicRef atomicRef = this._readOp;
            while (true) {
                if (m148331V0() != null) {
                    throw new IllegalStateException("Operation is already in progress");
                }
                if (m148328T0() != null) {
                    break;
                }
                ReadWriteBufferState readWriteBufferStateM148333W1 = m148333W0();
                if (readWriteBufferStateM148333W1.capacity._availableForRead.getValue() >= size || !(this.joining == null || m148338Y0() == null || (readWriteBufferStateM148333W1 != ReadWriteBufferState.IdleEmpty.f170202c && !(readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.IdleNonEmpty)))) {
                    break;
                }
                if (atomicRef.m158237a(null, continuation)) {
                    if (m148328T0() != null) {
                        if (!atomicRef.m158237a(continuation, null)) {
                            break;
                            break;
                        }
                    } else {
                        ReadWriteBufferState readWriteBufferStateM148333W2 = m148333W0();
                        if (readWriteBufferStateM148333W2.capacity._availableForRead.getValue() >= size || (this.joining != null && m148338Y0() != null && (readWriteBufferStateM148333W2 == ReadWriteBufferState.IdleEmpty.f170202c || (readWriteBufferStateM148333W2 instanceof ReadWriteBufferState.IdleNonEmpty)))) {
                            if (!atomicRef.m158237a(continuation, null)) {
                                break;
                            }
                        }
                    }
                }
            }
            return IntrinsicsKt.m151432f();
        }
        Result.Companion companion3 = Result.INSTANCE;
        continuation.resumeWith(Result.m150685b(Boolean.TRUE));
        return IntrinsicsKt.m151432f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public final Continuation m148338Y0() {
        return (Continuation) this._writeOp.getValue();
    }

    /* JADX INFO: renamed from: Y1 */
    private final boolean m148339Y1(JoiningState joined) {
        if (!m148342Z1(true)) {
            return false;
        }
        m148325R0(joined);
        Continuation continuation = (Continuation) this._readOp.m158238b(null);
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(ResultKt.m150694a(new IllegalStateException("Joining is in progress"))));
        }
        m148322P1();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Z0 */
    public final Object m148341Z0(ByteBufferChannel byteBufferChannel, boolean z2, JoiningState joiningState, Continuation continuation) {
        ByteBufferChannel$joinFromSuspend$1 byteBufferChannel$joinFromSuspend$1;
        ByteBufferChannel byteBufferChannel2;
        if (continuation instanceof ByteBufferChannel$joinFromSuspend$1) {
            byteBufferChannel$joinFromSuspend$1 = (ByteBufferChannel$joinFromSuspend$1) continuation;
            int i3 = byteBufferChannel$joinFromSuspend$1.f169460q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$joinFromSuspend$1.f169460q = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$joinFromSuspend$1 = new ByteBufferChannel$joinFromSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$joinFromSuspend$1 = new ByteBufferChannel$joinFromSuspend$1(this, continuation);
        }
        Object obj = byteBufferChannel$joinFromSuspend$1.f169458o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$joinFromSuspend$1.f169460q;
        if (i4 != 0) {
            if (i4 == 1) {
                z2 = byteBufferChannel$joinFromSuspend$1.f169457n;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$joinFromSuspend$1.f169456m;
                byteBufferChannel2 = (ByteBufferChannel) byteBufferChannel$joinFromSuspend$1.f169455l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        byteBufferChannel$joinFromSuspend$1.f169455l = this;
        byteBufferChannel$joinFromSuspend$1.f169456m = byteBufferChannel;
        byteBufferChannel$joinFromSuspend$1.f169457n = z2;
        byteBufferChannel$joinFromSuspend$1.f169460q = 1;
        if (m148429N0(byteBufferChannel, Long.MAX_VALUE, joiningState, byteBufferChannel$joinFromSuspend$1) == objF) {
            return objF;
        }
        byteBufferChannel2 = this;
        if (z2 && byteBufferChannel.mo148439U()) {
            ByteWriteChannelKt.m148623a(byteBufferChannel2);
            return Unit.f175455a;
        }
        byteBufferChannel2.flush();
        byteBufferChannel$joinFromSuspend$1.f169455l = null;
        byteBufferChannel$joinFromSuspend$1.f169456m = null;
        byteBufferChannel$joinFromSuspend$1.f169460q = 2;
        if (byteBufferChannel.m148302G0(byteBufferChannel$joinFromSuspend$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Z1 */
    private final boolean m148342Z1(boolean forceTermination) {
        Object value;
        ReadWriteBufferState.Terminated terminated;
        AtomicRef atomicRef = this._state;
        ReadWriteBufferState.Initial initial = null;
        do {
            value = atomicRef.getValue();
            ReadWriteBufferState readWriteBufferState = (ReadWriteBufferState) value;
            ClosedElement closedElementM148328T0 = m148328T0();
            if (initial != null) {
                if ((closedElementM148328T0 != null ? closedElementM148328T0.getCause() : null) == null) {
                    initial.capacity.m149106m();
                }
                m148322P1();
                initial = null;
            }
            terminated = ReadWriteBufferState.Terminated.f170212c;
            if (readWriteBufferState == terminated) {
                return true;
            }
            if (readWriteBufferState != ReadWriteBufferState.IdleEmpty.f170202c) {
                if (closedElementM148328T0 != null && (readWriteBufferState instanceof ReadWriteBufferState.IdleNonEmpty) && (readWriteBufferState.capacity.m149107n() || closedElementM148328T0.getCause() != null)) {
                    if (closedElementM148328T0.getCause() != null) {
                        readWriteBufferState.capacity.m149102i();
                    }
                    initial = ((ReadWriteBufferState.IdleNonEmpty) readWriteBufferState).getInitial();
                } else {
                    if (!forceTermination || !(readWriteBufferState instanceof ReadWriteBufferState.IdleNonEmpty) || !readWriteBufferState.capacity.m149107n()) {
                        return false;
                    }
                    initial = ((ReadWriteBufferState.IdleNonEmpty) readWriteBufferState).getInitial();
                }
            }
        } while (!atomicRef.m158237a(value, terminated));
        if (initial != null && m148333W0() == terminated) {
            m148306H1(initial);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0107 A[PHI: r9
      0x0107: PHI (r9v19 java.lang.Object) = (r9v16 java.lang.Object), (r9v1 java.lang.Object) binds: [B:55:0x0104, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0126 A[PHI: r9
      0x0126: PHI (r9v20 java.lang.Object) = (r9v14 java.lang.Object), (r9v1 java.lang.Object) binds: [B:61:0x0123, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:71:0x014b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0157  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:90:0x0178  */
    /* JADX INFO: renamed from: a1 */
    static /* synthetic */ Object m148344a1(ByteBufferChannel byteBufferChannel, Function2 function2, Continuation continuation) throws Throwable {
        ByteBufferChannel$lookAheadSuspend$1 byteBufferChannel$lookAheadSuspend$1;
        Ref.ObjectRef objectRef;
        ByteBufferChannel byteBufferChannel2;
        Throwable th;
        ByteBufferChannel byteBufferChannel3;
        Function2 function3;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Throwable thMo148463n;
        ByteBufferChannel byteBufferChannel4;
        Throwable th2;
        Object objInvoke;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        ReadWriteBufferState readWriteBufferStateM148333W0;
        ReadWriteBufferState readWriteBufferStateM148333W1;
        if (continuation instanceof ByteBufferChannel$lookAheadSuspend$1) {
            byteBufferChannel$lookAheadSuspend$1 = (ByteBufferChannel$lookAheadSuspend$1) continuation;
            int i3 = byteBufferChannel$lookAheadSuspend$1.f169468s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$lookAheadSuspend$1.f169468s = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$lookAheadSuspend$1 = new ByteBufferChannel$lookAheadSuspend$1(byteBufferChannel, continuation);
            }
        } else {
            byteBufferChannel$lookAheadSuspend$1 = new ByteBufferChannel$lookAheadSuspend$1(byteBufferChannel, continuation);
        }
        Object objInvoke2 = byteBufferChannel$lookAheadSuspend$1.f169466q;
        Object objF = IntrinsicsKt.m151432f();
        boolean z2 = true;
        switch (byteBufferChannel$lookAheadSuspend$1.f169468s) {
            case 0:
                ResultKt.m150695b(objInvoke2);
                Throwable thMo148463n2 = byteBufferChannel.mo148463n();
                if (thMo148463n2 != null) {
                    FailedLookAhead failedLookAhead = new FailedLookAhead(thMo148463n2);
                    byteBufferChannel$lookAheadSuspend$1.f169468s = 1;
                    objInvoke2 = function2.invoke(failedLookAhead, byteBufferChannel$lookAheadSuspend$1);
                    return objInvoke2 == objF ? objF : objInvoke2;
                }
                if (byteBufferChannel.m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
                    TerminatedLookAhead terminatedLookAhead = TerminatedLookAhead.f170236b;
                    byteBufferChannel$lookAheadSuspend$1.f169468s = 2;
                    objInvoke2 = function2.invoke(terminatedLookAhead, byteBufferChannel$lookAheadSuspend$1);
                    return objInvoke2 == objF ? objF : objInvoke2;
                }
                objectRef = new Ref.ObjectRef();
                if (byteBufferChannel.m148329U1() != null) {
                    try {
                        if (byteBufferChannel.m148333W0().capacity._availableForRead.getValue() != 0) {
                            byteBufferChannel$lookAheadSuspend$1.f169461l = byteBufferChannel;
                            byteBufferChannel$lookAheadSuspend$1.f169462m = function2;
                            byteBufferChannel$lookAheadSuspend$1.f169463n = objectRef;
                            byteBufferChannel$lookAheadSuspend$1.f169464o = byteBufferChannel;
                            byteBufferChannel$lookAheadSuspend$1.f169465p = objectRef;
                            byteBufferChannel$lookAheadSuspend$1.f169468s = 3;
                            Object objInvoke3 = function2.invoke(byteBufferChannel, byteBufferChannel$lookAheadSuspend$1);
                            if (objInvoke3 == objF) {
                                return objF;
                            }
                            byteBufferChannel3 = byteBufferChannel;
                            function3 = function2;
                            byteBufferChannel2 = byteBufferChannel3;
                            objectRef2 = objectRef;
                            objInvoke2 = objInvoke3;
                            objectRef3 = objectRef2;
                            objectRef2.f175969b = objInvoke2;
                            byteBufferChannel2.m148316L1();
                            byteBufferChannel2.m148444a2();
                            objectRef = objectRef3;
                            function2 = function3;
                            byteBufferChannel = byteBufferChannel3;
                            if (!z2) {
                                thMo148463n = byteBufferChannel.mo148463n();
                                if (thMo148463n != null) {
                                    FailedLookAhead failedLookAhead2 = new FailedLookAhead(thMo148463n);
                                    byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169468s = 4;
                                    objInvoke2 = function2.invoke(failedLookAhead2, byteBufferChannel$lookAheadSuspend$1);
                                    if (objInvoke2 == objF) {
                                        return objF;
                                    }
                                    return objInvoke2;
                                }
                                if (byteBufferChannel.m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
                                    TerminatedLookAhead terminatedLookAhead2 = TerminatedLookAhead.f170236b;
                                    byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169468s = 5;
                                    objInvoke2 = function2.invoke(terminatedLookAhead2, byteBufferChannel$lookAheadSuspend$1);
                                    if (objInvoke2 == objF) {
                                        return objF;
                                    }
                                    return objInvoke2;
                                }
                                try {
                                    byteBufferChannel$lookAheadSuspend$1.f169461l = byteBufferChannel;
                                    byteBufferChannel$lookAheadSuspend$1.f169462m = objectRef;
                                    byteBufferChannel$lookAheadSuspend$1.f169463n = objectRef;
                                    byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                                    byteBufferChannel$lookAheadSuspend$1.f169468s = 6;
                                    objInvoke = function2.invoke(byteBufferChannel, byteBufferChannel$lookAheadSuspend$1);
                                    if (objInvoke == objF) {
                                        return objF;
                                    }
                                    byteBufferChannel4 = byteBufferChannel;
                                    objectRef4 = objectRef;
                                    objInvoke2 = objInvoke;
                                    objectRef5 = objectRef4;
                                    objectRef4.f175969b = objInvoke2;
                                    readWriteBufferStateM148333W1 = byteBufferChannel4.m148333W0();
                                    if (!readWriteBufferStateM148333W1.mo149070a() && readWriteBufferStateM148333W1 != ReadWriteBufferState.Terminated.f170212c) {
                                        if ((readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.Reading) || (readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.ReadingWriting)) {
                                            byteBufferChannel4.m148316L1();
                                        }
                                        byteBufferChannel4.m148444a2();
                                    }
                                    objectRef = objectRef5;
                                } catch (Throwable th3) {
                                    byteBufferChannel4 = byteBufferChannel;
                                    th2 = th3;
                                    readWriteBufferStateM148333W0 = byteBufferChannel4.m148333W0();
                                    if (!readWriteBufferStateM148333W0.mo149070a()) {
                                        if (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Reading) {
                                            byteBufferChannel4.m148316L1();
                                        } else {
                                            byteBufferChannel4.m148316L1();
                                        }
                                        byteBufferChannel4.m148444a2();
                                    }
                                    throw th2;
                                }
                            }
                            return objectRef.f175969b;
                        }
                        byteBufferChannel.m148316L1();
                        byteBufferChannel.m148444a2();
                    } catch (Throwable th4) {
                        byteBufferChannel2 = byteBufferChannel;
                        th = th4;
                        byteBufferChannel2.m148316L1();
                        byteBufferChannel2.m148444a2();
                        throw th;
                    }
                }
                z2 = false;
                if (!z2) {
                    thMo148463n = byteBufferChannel.mo148463n();
                    if (thMo148463n != null) {
                        FailedLookAhead failedLookAhead3 = new FailedLookAhead(thMo148463n);
                        byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                        byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                        byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                        byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                        byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                        byteBufferChannel$lookAheadSuspend$1.f169468s = 4;
                        objInvoke2 = function2.invoke(failedLookAhead3, byteBufferChannel$lookAheadSuspend$1);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        return objInvoke2;
                    }
                    if (byteBufferChannel.m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
                        TerminatedLookAhead terminatedLookAhead3 = TerminatedLookAhead.f170236b;
                        byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                        byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                        byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                        byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                        byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                        byteBufferChannel$lookAheadSuspend$1.f169468s = 5;
                        objInvoke2 = function2.invoke(terminatedLookAhead3, byteBufferChannel$lookAheadSuspend$1);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        return objInvoke2;
                    }
                    byteBufferChannel$lookAheadSuspend$1.f169461l = byteBufferChannel;
                    byteBufferChannel$lookAheadSuspend$1.f169462m = objectRef;
                    byteBufferChannel$lookAheadSuspend$1.f169463n = objectRef;
                    byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                    byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                    byteBufferChannel$lookAheadSuspend$1.f169468s = 6;
                    objInvoke = function2.invoke(byteBufferChannel, byteBufferChannel$lookAheadSuspend$1);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    byteBufferChannel4 = byteBufferChannel;
                    objectRef4 = objectRef;
                    objInvoke2 = objInvoke;
                    objectRef5 = objectRef4;
                    objectRef4.f175969b = objInvoke2;
                    readWriteBufferStateM148333W1 = byteBufferChannel4.m148333W0();
                    if (!readWriteBufferStateM148333W1.mo149070a()) {
                        if (readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.Reading) {
                            byteBufferChannel4.m148316L1();
                        } else {
                            byteBufferChannel4.m148316L1();
                        }
                        byteBufferChannel4.m148444a2();
                    }
                    objectRef = objectRef5;
                }
                return objectRef.f175969b;
            case 1:
                ResultKt.m150695b(objInvoke2);
            case 2:
                ResultKt.m150695b(objInvoke2);
            case 3:
                objectRef2 = (Ref.ObjectRef) byteBufferChannel$lookAheadSuspend$1.f169465p;
                byteBufferChannel2 = (ByteBufferChannel) byteBufferChannel$lookAheadSuspend$1.f169464o;
                objectRef3 = (Ref.ObjectRef) byteBufferChannel$lookAheadSuspend$1.f169463n;
                function3 = (Function2) byteBufferChannel$lookAheadSuspend$1.f169462m;
                byteBufferChannel3 = (ByteBufferChannel) byteBufferChannel$lookAheadSuspend$1.f169461l;
                try {
                    ResultKt.m150695b(objInvoke2);
                    objectRef2.f175969b = objInvoke2;
                    byteBufferChannel2.m148316L1();
                    byteBufferChannel2.m148444a2();
                    objectRef = objectRef3;
                    function2 = function3;
                    byteBufferChannel = byteBufferChannel3;
                    if (!z2) {
                        thMo148463n = byteBufferChannel.mo148463n();
                        if (thMo148463n != null) {
                            FailedLookAhead failedLookAhead4 = new FailedLookAhead(thMo148463n);
                            byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                            byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                            byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                            byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                            byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                            byteBufferChannel$lookAheadSuspend$1.f169468s = 4;
                            objInvoke2 = function2.invoke(failedLookAhead4, byteBufferChannel$lookAheadSuspend$1);
                            if (objInvoke2 == objF) {
                                return objF;
                            }
                            return objInvoke2;
                        }
                        if (byteBufferChannel.m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
                            TerminatedLookAhead terminatedLookAhead4 = TerminatedLookAhead.f170236b;
                            byteBufferChannel$lookAheadSuspend$1.f169461l = null;
                            byteBufferChannel$lookAheadSuspend$1.f169462m = null;
                            byteBufferChannel$lookAheadSuspend$1.f169463n = null;
                            byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                            byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                            byteBufferChannel$lookAheadSuspend$1.f169468s = 5;
                            objInvoke2 = function2.invoke(terminatedLookAhead4, byteBufferChannel$lookAheadSuspend$1);
                            if (objInvoke2 == objF) {
                                return objF;
                            }
                            return objInvoke2;
                        }
                        byteBufferChannel$lookAheadSuspend$1.f169461l = byteBufferChannel;
                        byteBufferChannel$lookAheadSuspend$1.f169462m = objectRef;
                        byteBufferChannel$lookAheadSuspend$1.f169463n = objectRef;
                        byteBufferChannel$lookAheadSuspend$1.f169464o = null;
                        byteBufferChannel$lookAheadSuspend$1.f169465p = null;
                        byteBufferChannel$lookAheadSuspend$1.f169468s = 6;
                        objInvoke = function2.invoke(byteBufferChannel, byteBufferChannel$lookAheadSuspend$1);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        byteBufferChannel4 = byteBufferChannel;
                        objectRef4 = objectRef;
                        objInvoke2 = objInvoke;
                        objectRef5 = objectRef4;
                        objectRef4.f175969b = objInvoke2;
                        readWriteBufferStateM148333W1 = byteBufferChannel4.m148333W0();
                        if (!readWriteBufferStateM148333W1.mo149070a()) {
                            if (readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.Reading) {
                                byteBufferChannel4.m148316L1();
                            } else {
                                byteBufferChannel4.m148316L1();
                            }
                            byteBufferChannel4.m148444a2();
                        }
                        objectRef = objectRef5;
                    }
                    return objectRef.f175969b;
                } catch (Throwable th5) {
                    th = th5;
                    byteBufferChannel2.m148316L1();
                    byteBufferChannel2.m148444a2();
                    throw th;
                }
            case 4:
                ResultKt.m150695b(objInvoke2);
                return objInvoke2;
            case 5:
                ResultKt.m150695b(objInvoke2);
                return objInvoke2;
            case 6:
                objectRef4 = (Ref.ObjectRef) byteBufferChannel$lookAheadSuspend$1.f169463n;
                objectRef5 = (Ref.ObjectRef) byteBufferChannel$lookAheadSuspend$1.f169462m;
                byteBufferChannel4 = (ByteBufferChannel) byteBufferChannel$lookAheadSuspend$1.f169461l;
                try {
                    ResultKt.m150695b(objInvoke2);
                    objectRef4.f175969b = objInvoke2;
                    readWriteBufferStateM148333W1 = byteBufferChannel4.m148333W0();
                    if (!readWriteBufferStateM148333W1.mo149070a()) {
                        if (readWriteBufferStateM148333W1 instanceof ReadWriteBufferState.Reading) {
                            byteBufferChannel4.m148316L1();
                        } else {
                            byteBufferChannel4.m148316L1();
                        }
                        byteBufferChannel4.m148444a2();
                    }
                    objectRef = objectRef5;
                    return objectRef.f175969b;
                } catch (Throwable th6) {
                    th2 = th6;
                    readWriteBufferStateM148333W0 = byteBufferChannel4.m148333W0();
                    if (!readWriteBufferStateM148333W0.mo149070a() && readWriteBufferStateM148333W0 != ReadWriteBufferState.Terminated.f170212c) {
                        if ((readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Reading) || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting)) {
                            byteBufferChannel4.m148316L1();
                        }
                        byteBufferChannel4.m148444a2();
                    }
                    throw th2;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: b1 */
    private final ReadWriteBufferState.Initial m148346b1() {
        ReadWriteBufferState.Initial initial = (ReadWriteBufferState.Initial) this.pool.mo147450E1();
        initial.capacity.m149106m();
        return initial;
    }

    /* JADX INFO: renamed from: b2 */
    private final int m148347b2(ByteReadPacket packet) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        if (byteBufferM148441V1 == null) {
            return 0;
        }
        RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
        long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
        try {
            ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
            if (closedElementM148328T0 != null) {
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            int iM149111r = ringBufferCapacity.m149111r((int) Math.min(packet.m148879Y(), byteBufferM148441V1.remaining()));
            if (iM149111r > 0) {
                byteBufferM148441V1.limit(byteBufferM148441V1.position() + iM149111r);
                ByteBuffersKt.m148815c(packet, byteBufferM148441V1);
                byteBufferChannelM148313K1.m148311J0(byteBufferM148441V1, ringBufferCapacity, iM149111r);
            }
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            return iM149111r;
        } catch (Throwable th) {
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: c1 */
    static /* synthetic */ Object m148349c1(ByteBufferChannel byteBufferChannel, final ByteBuffer byteBuffer, final long j3, final long j4, long j5, final long j6, Continuation continuation) {
        ByteBufferChannel$peekTo$1 byteBufferChannel$peekTo$1;
        Ref.IntRef intRef;
        if (continuation instanceof ByteBufferChannel$peekTo$1) {
            byteBufferChannel$peekTo$1 = (ByteBufferChannel$peekTo$1) continuation;
            int i3 = byteBufferChannel$peekTo$1.f169472o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$peekTo$1.f169472o = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$peekTo$1 = new ByteBufferChannel$peekTo$1(byteBufferChannel, continuation);
            }
        } else {
            byteBufferChannel$peekTo$1 = new ByteBufferChannel$peekTo$1(byteBufferChannel, continuation);
        }
        Object obj = byteBufferChannel$peekTo$1.f169470m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$peekTo$1.f169472o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.IntRef intRef2 = new Ref.IntRef();
            int i5 = (int) RangesKt.m151908i(j5 + j4, 4088L);
            try {
                Function1 function1 = new Function1<ByteBuffer, Unit>() { // from class: io.ktor.utils.io.ByteBufferChannel$peekTo$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m148478b(ByteBuffer nioBuffer) {
                        Intrinsics.m151744j(nioBuffer, "nioBuffer");
                        if (nioBuffer.remaining() > j4) {
                            ByteBuffer byteBufferDuplicate = nioBuffer.duplicate();
                            Intrinsics.m151741g(byteBufferDuplicate);
                            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) j4));
                            int iLimit = byteBufferDuplicate.limit();
                            byteBufferDuplicate.limit((int) Math.min(byteBufferDuplicate.limit(), Math.min(j6, ((long) byteBuffer.limit()) - j3) + j4));
                            intRef2.f175967b = byteBufferDuplicate.remaining();
                            MemoryJvmKt.m148723c(byteBufferDuplicate, byteBuffer, (int) j3);
                            byteBufferDuplicate.limit(iLimit);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m148478b((ByteBuffer) obj2);
                        return Unit.f175455a;
                    }
                };
                byteBufferChannel$peekTo$1.f169469l = intRef2;
                byteBufferChannel$peekTo$1.f169472o = 1;
                if (byteBufferChannel.mo148428N(i5, function1, byteBufferChannel$peekTo$1) == objF) {
                    return objF;
                }
            } catch (EOFException unused) {
            }
            intRef = intRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) byteBufferChannel$peekTo$1.f169469l;
            try {
                ResultKt.m150695b(obj);
            } catch (EOFException unused2) {
            }
        }
        return Boxing.m151438f(intRef.f175967b);
    }

    /* JADX INFO: renamed from: d1 */
    private final void m148351d1(ByteBuffer byteBuffer, int i3, int i4) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byteBuffer.limit(RangesKt.m151907h(i4 + i3, byteBuffer.capacity() - this.reservedSize));
        byteBuffer.position(i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d2 */
    static /* synthetic */ Object m148352d2(ByteBufferChannel byteBufferChannel, int i3, Function1 function1, Continuation continuation) {
        ByteBufferChannel$write$1 byteBufferChannel$write$1;
        if (continuation instanceof ByteBufferChannel$write$1) {
            byteBufferChannel$write$1 = (ByteBufferChannel$write$1) continuation;
            int i4 = byteBufferChannel$write$1.f169613q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$write$1.f169613q = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$write$1 = new ByteBufferChannel$write$1(byteBufferChannel, continuation);
            }
        } else {
            byteBufferChannel$write$1 = new ByteBufferChannel$write$1(byteBufferChannel, continuation);
        }
        Object obj = byteBufferChannel$write$1.f169611o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$write$1.f169613q;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            if (i3 <= 0) {
                throw new IllegalArgumentException("min should be positive");
            }
            if (i3 > 4088) {
                throw new IllegalArgumentException(("Min(" + i3 + ") should'nt be greater than (4088)").toString());
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = byteBufferChannel$write$1.f169610n;
            Function1 function2 = (Function1) byteBufferChannel$write$1.f169609m;
            ByteBufferChannel byteBufferChannel2 = (ByteBufferChannel) byteBufferChannel$write$1.f169608l;
            ResultKt.m150695b(obj);
            i3 = i6;
            byteBufferChannel = byteBufferChannel2;
            function1 = function2;
        }
        while (byteBufferChannel.m148454h2(i3, function1) < 0) {
            byteBufferChannel$write$1.f169608l = byteBufferChannel;
            byteBufferChannel$write$1.f169609m = function1;
            byteBufferChannel$write$1.f169610n = i3;
            byteBufferChannel$write$1.f169613q = 1;
            if (byteBufferChannel.m148305H0(i3, function1, byteBufferChannel$write$1) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e2 */
    private final int m148354e2(Buffer src) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        int i3 = 0;
        if (byteBufferM148441V1 == null) {
            return 0;
        }
        RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
        long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
        try {
            ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
            if (closedElementM148328T0 != null) {
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            while (true) {
                int iM149111r = ringBufferCapacity.m149111r(Math.min(src.getWritePosition() - src.getReadPosition(), byteBufferM148441V1.remaining()));
                if (iM149111r == 0) {
                    break;
                }
                BufferUtilsJvmKt.m148805c(src, byteBufferM148441V1, iM149111r);
                i3 += iM149111r;
                byteBufferChannelM148313K1.m148351d1(byteBufferM148441V1, byteBufferChannelM148313K1.m148318M0(byteBufferM148441V1, byteBufferChannelM148313K1.writePosition + i3), ringBufferCapacity._availableForWrite.getValue());
            }
            byteBufferChannelM148313K1.m148311J0(byteBufferM148441V1, ringBufferCapacity, i3);
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            return i3;
        } catch (Throwable th) {
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f1 */
    static /* synthetic */ Object m148356f1(ByteBufferChannel byteBufferChannel, int i3, Function1 function1, Continuation continuation) throws Throwable {
        int value;
        if (i3 < 0) {
            throw new IllegalArgumentException("min should be positive or zero");
        }
        ByteBuffer byteBufferM148329U1 = byteBufferChannel.m148329U1();
        boolean z2 = false;
        if (byteBufferM148329U1 != null) {
            RingBufferCapacity ringBufferCapacity = byteBufferChannel.m148333W0().capacity;
            try {
                if (ringBufferCapacity._availableForRead.getValue() != 0 && (value = ringBufferCapacity._availableForRead.getValue()) > 0 && value >= i3) {
                    int iPosition = byteBufferM148329U1.position();
                    int iLimit = byteBufferM148329U1.limit();
                    function1.invoke(byteBufferM148329U1);
                    if (iLimit != byteBufferM148329U1.limit()) {
                        throw new IllegalStateException("Buffer limit modified.");
                    }
                    int iPosition2 = byteBufferM148329U1.position() - iPosition;
                    if (iPosition2 < 0) {
                        throw new IllegalStateException("Position has been moved backward: pushback is not supported.");
                    }
                    if (!ringBufferCapacity.m149109p(iPosition2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    byteBufferChannel.m148308I0(byteBufferM148329U1, ringBufferCapacity, iPosition2);
                    z2 = true;
                }
                byteBufferChannel.m148316L1();
                byteBufferChannel.m148444a2();
            } catch (Throwable th) {
                byteBufferChannel.m148316L1();
                byteBufferChannel.m148444a2();
                throw th;
            }
        }
        if (z2) {
            return Unit.f175455a;
        }
        if (!byteBufferChannel.mo148439U()) {
            Object objM148385q1 = byteBufferChannel.m148385q1(i3, function1, continuation);
            return objM148385q1 == IntrinsicsKt.m151432f() ? objM148385q1 : Unit.f175455a;
        }
        throw new EOFException("Got EOF but at least " + i3 + " bytes were expected");
    }

    /* JADX INFO: renamed from: f2 */
    private final int m148357f2(ByteBuffer src) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        int iM149111r;
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        int i3 = 0;
        if (byteBufferM148441V1 == null) {
            return 0;
        }
        RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
        long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
        try {
            ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
            if (closedElementM148328T0 != null) {
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            int iLimit = src.limit();
            while (true) {
                int iPosition = iLimit - src.position();
                if (iPosition == 0 || (iM149111r = ringBufferCapacity.m149111r(Math.min(iPosition, byteBufferM148441V1.remaining()))) == 0) {
                    break;
                }
                if (iM149111r <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                src.limit(src.position() + iM149111r);
                byteBufferM148441V1.put(src);
                i3 += iM149111r;
                byteBufferChannelM148313K1.m148351d1(byteBufferM148441V1, byteBufferChannelM148313K1.m148318M0(byteBufferM148441V1, byteBufferChannelM148313K1.writePosition + i3), ringBufferCapacity._availableForWrite.getValue());
            }
            src.limit(iLimit);
            byteBufferChannelM148313K1.m148311J0(byteBufferM148441V1, ringBufferCapacity, i3);
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            return i3;
        } catch (Throwable th) {
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g1 */
    private final int m148359g1(Buffer dst, int consumed, int max) throws Throwable {
        int iM149108o;
        do {
            ByteBuffer byteBufferM148329U1 = m148329U1();
            boolean z2 = false;
            if (byteBufferM148329U1 == null) {
                iM149108o = 0;
            } else {
                RingBufferCapacity ringBufferCapacity = m148333W0().capacity;
                try {
                    if (ringBufferCapacity._availableForRead.getValue() == 0) {
                        m148316L1();
                        m148444a2();
                        iM149108o = 0;
                    } else {
                        int limit = dst.getLimit() - dst.getWritePosition();
                        iM149108o = ringBufferCapacity.m149108o(Math.min(byteBufferM148329U1.remaining(), Math.min(limit, max)));
                        if (iM149108o > 0) {
                            if (limit < byteBufferM148329U1.remaining()) {
                                byteBufferM148329U1.limit(byteBufferM148329U1.position() + limit);
                            }
                            BufferPrimitivesJvmKt.m148790a(dst, byteBufferM148329U1);
                            m148308I0(byteBufferM148329U1, ringBufferCapacity, iM149108o);
                            z2 = true;
                        }
                        m148316L1();
                        m148444a2();
                    }
                } catch (Throwable th) {
                    m148316L1();
                    m148444a2();
                    throw th;
                }
            }
            consumed += iM149108o;
            max -= iM149108o;
            if (!z2 || dst.getLimit() <= dst.getWritePosition()) {
                break;
            }
        } while (m148333W0().capacity._availableForRead.getValue() > 0);
        return consumed;
    }

    /* JADX INFO: renamed from: g2 */
    private final int m148360g2(byte[] src, int offset, int length) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        int i3 = 0;
        if (byteBufferM148441V1 == null) {
            return 0;
        }
        RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
        long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
        try {
            ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
            if (closedElementM148328T0 != null) {
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            while (true) {
                int iM149111r = ringBufferCapacity.m149111r(Math.min(length - i3, byteBufferM148441V1.remaining()));
                if (iM149111r == 0) {
                    byteBufferChannelM148313K1.m148311J0(byteBufferM148441V1, ringBufferCapacity, i3);
                    if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                        byteBufferChannelM148313K1.flush();
                    }
                    if (byteBufferChannelM148313K1 != this) {
                        m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
                    }
                    byteBufferChannelM148313K1.m148427M1();
                    byteBufferChannelM148313K1.m148444a2();
                    return i3;
                }
                if (iM149111r <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byteBufferM148441V1.put(src, offset + i3, iM149111r);
                i3 += iM149111r;
                byteBufferChannelM148313K1.m148351d1(byteBufferM148441V1, byteBufferChannelM148313K1.m148318M0(byteBufferM148441V1, byteBufferChannelM148313K1.writePosition + i3), ringBufferCapacity._availableForWrite.getValue());
            }
        } catch (Throwable th) {
            if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                byteBufferChannelM148313K1.flush();
            }
            if (byteBufferChannelM148313K1 != this) {
                m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
            }
            byteBufferChannelM148313K1.m148427M1();
            byteBufferChannelM148313K1.m148444a2();
            throw th;
        }
    }

    /* JADX INFO: renamed from: h1 */
    private final int m148362h1(ByteBuffer dst) throws Throwable {
        ByteBuffer byteBufferM148329U1 = m148329U1();
        int i3 = 0;
        if (byteBufferM148329U1 != null) {
            RingBufferCapacity ringBufferCapacity = m148333W0().capacity;
            try {
                if (ringBufferCapacity._availableForRead.getValue() != 0) {
                    int iCapacity = byteBufferM148329U1.capacity() - this.reservedSize;
                    while (true) {
                        int iRemaining = dst.remaining();
                        if (iRemaining == 0) {
                            break;
                        }
                        int i4 = this.readPosition;
                        int iM149108o = ringBufferCapacity.m149108o(Math.min(iCapacity - i4, iRemaining));
                        if (iM149108o == 0) {
                            break;
                        }
                        byteBufferM148329U1.limit(i4 + iM149108o);
                        byteBufferM148329U1.position(i4);
                        dst.put(byteBufferM148329U1);
                        m148308I0(byteBufferM148329U1, ringBufferCapacity, iM149108o);
                        i3 += iM149108o;
                    }
                }
                m148316L1();
                m148444a2();
            } catch (Throwable th) {
                m148316L1();
                m148444a2();
                throw th;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: i1 */
    private final int m148364i1(byte[] dst, int offset, int length) throws Throwable {
        ByteBuffer byteBufferM148329U1 = m148329U1();
        int i3 = 0;
        if (byteBufferM148329U1 != null) {
            RingBufferCapacity ringBufferCapacity = m148333W0().capacity;
            try {
                if (ringBufferCapacity._availableForRead.getValue() != 0) {
                    int iCapacity = byteBufferM148329U1.capacity() - this.reservedSize;
                    while (true) {
                        int i4 = length - i3;
                        if (i4 == 0) {
                            break;
                        }
                        int i5 = this.readPosition;
                        int iM149108o = ringBufferCapacity.m149108o(Math.min(iCapacity - i5, i4));
                        if (iM149108o == 0) {
                            break;
                        }
                        byteBufferM148329U1.limit(i5 + iM149108o);
                        byteBufferM148329U1.position(i5);
                        byteBufferM148329U1.get(dst, offset + i3, iM149108o);
                        m148308I0(byteBufferM148329U1, ringBufferCapacity, iM149108o);
                        i3 += iM149108o;
                    }
                }
                m148316L1();
                m148444a2();
            } catch (Throwable th) {
                m148316L1();
                m148444a2();
                throw th;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: j1 */
    static /* synthetic */ int m148366j1(ByteBufferChannel byteBufferChannel, Buffer buffer, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAsMuchAsPossible");
        }
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = buffer.getLimit() - buffer.getWritePosition();
        }
        return byteBufferChannel.m148359g1(buffer, i3, i4);
    }

    /* JADX INFO: renamed from: k1 */
    static /* synthetic */ Object m148368k1(ByteBufferChannel byteBufferChannel, ChunkBuffer chunkBuffer, Continuation continuation) {
        int iM148366j1 = m148366j1(byteBufferChannel, chunkBuffer, 0, 0, 6, null);
        if (iM148366j1 == 0 && byteBufferChannel.m148328T0() != null) {
            iM148366j1 = byteBufferChannel.m148333W0().capacity.m149101h() ? m148366j1(byteBufferChannel, chunkBuffer, 0, 0, 6, null) : -1;
        } else if (iM148366j1 <= 0 && chunkBuffer.getLimit() > chunkBuffer.getWritePosition()) {
            return byteBufferChannel.m148376n1(chunkBuffer, continuation);
        }
        return Boxing.m151437e(iM148366j1);
    }

    /* JADX INFO: renamed from: l1 */
    static /* synthetic */ Object m148370l1(ByteBufferChannel byteBufferChannel, ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        int iM148362h1 = byteBufferChannel.m148362h1(byteBuffer);
        if (iM148362h1 == 0 && byteBufferChannel.m148328T0() != null) {
            iM148362h1 = byteBufferChannel.m148333W0().capacity.m149101h() ? byteBufferChannel.m148362h1(byteBuffer) : -1;
        } else if (iM148362h1 <= 0 && byteBuffer.hasRemaining()) {
            return byteBufferChannel.m148379o1(byteBuffer, continuation);
        }
        return Boxing.m151437e(iM148362h1);
    }

    /* JADX INFO: renamed from: l2 */
    static /* synthetic */ Object m148371l2(ByteBufferChannel byteBufferChannel, ChunkBuffer chunkBuffer, Continuation continuation) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        ByteBufferChannel byteBufferChannelM148313K2;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState != null && (byteBufferChannelM148313K2 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) != null) {
            return byteBufferChannelM148313K2.m148456i2(chunkBuffer, continuation);
        }
        int iM148354e2 = byteBufferChannel.m148354e2(chunkBuffer);
        if (iM148354e2 > 0) {
            return Boxing.m151437e(iM148354e2);
        }
        JoiningState joiningState2 = byteBufferChannel.joining;
        return (joiningState2 == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState2)) == null) ? byteBufferChannel.m148380o2(chunkBuffer, continuation) : byteBufferChannelM148313K1.m148380o2(chunkBuffer, continuation);
    }

    /* JADX INFO: renamed from: m1 */
    static /* synthetic */ Object m148373m1(ByteBufferChannel byteBufferChannel, byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        int iM148364i1 = byteBufferChannel.m148364i1(bArr, i3, i4);
        if (iM148364i1 == 0 && byteBufferChannel.m148328T0() != null) {
            iM148364i1 = byteBufferChannel.m148333W0().capacity.m149101h() ? byteBufferChannel.m148364i1(bArr, i3, i4) : -1;
        } else if (iM148364i1 <= 0 && i4 != 0) {
            return byteBufferChannel.m148382p1(bArr, i3, i4, continuation);
        }
        return Boxing.m151437e(iM148364i1);
    }

    /* JADX INFO: renamed from: m2 */
    static /* synthetic */ Object m148374m2(ByteBufferChannel byteBufferChannel, ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        ByteBufferChannel byteBufferChannelM148313K2;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState != null && (byteBufferChannelM148313K2 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) != null) {
            return byteBufferChannelM148313K2.m148458j2(byteBuffer, continuation);
        }
        int iM148357f2 = byteBufferChannel.m148357f2(byteBuffer);
        if (iM148357f2 > 0) {
            return Boxing.m151437e(iM148357f2);
        }
        JoiningState joiningState2 = byteBufferChannel.joining;
        return (joiningState2 == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState2)) == null) ? byteBufferChannel.m148383p2(byteBuffer, continuation) : byteBufferChannelM148313K1.m148383p2(byteBuffer, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n1 */
    public final Object m148376n1(ChunkBuffer chunkBuffer, Continuation continuation) throws Throwable {
        ByteBufferChannel$readAvailableSuspend$3 byteBufferChannel$readAvailableSuspend$3;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$readAvailableSuspend$3) {
            byteBufferChannel$readAvailableSuspend$3 = (ByteBufferChannel$readAvailableSuspend$3) continuation;
            int i3 = byteBufferChannel$readAvailableSuspend$3.f169494p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readAvailableSuspend$3.f169494p = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readAvailableSuspend$3 = new ByteBufferChannel$readAvailableSuspend$3(this, continuation);
            }
        } else {
            byteBufferChannel$readAvailableSuspend$3 = new ByteBufferChannel$readAvailableSuspend$3(this, continuation);
        }
        Object objM148285A1 = byteBufferChannel$readAvailableSuspend$3.f169492n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$readAvailableSuspend$3.f169494p;
        if (i4 != 0) {
            if (i4 == 1) {
                chunkBuffer = (ChunkBuffer) byteBufferChannel$readAvailableSuspend$3.f169491m;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$readAvailableSuspend$3.f169490l;
                ResultKt.m150695b(objM148285A1);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148285A1);
            }
        }
        ResultKt.m150695b(objM148285A1);
        byteBufferChannel$readAvailableSuspend$3.f169490l = this;
        byteBufferChannel$readAvailableSuspend$3.f169491m = chunkBuffer;
        byteBufferChannel$readAvailableSuspend$3.f169494p = 1;
        objM148285A1 = m148285A1(1, byteBufferChannel$readAvailableSuspend$3);
        if (objM148285A1 == objF) {
            return objF;
        }
        byteBufferChannel = this;
        if (!((Boolean) objM148285A1).booleanValue()) {
            return Boxing.m151437e(-1);
        }
        byteBufferChannel$readAvailableSuspend$3.f169490l = null;
        byteBufferChannel$readAvailableSuspend$3.f169491m = null;
        byteBufferChannel$readAvailableSuspend$3.f169494p = 2;
        objM148285A1 = byteBufferChannel.mo148412A(chunkBuffer, byteBufferChannel$readAvailableSuspend$3);
        return objM148285A1 == objF ? objF : objM148285A1;
    }

    /* JADX INFO: renamed from: n2 */
    static /* synthetic */ Object m148377n2(ByteBufferChannel byteBufferChannel, byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState != null && (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) != null) {
            return byteBufferChannelM148313K1.m148460k2(bArr, i3, i4, continuation);
        }
        int iM148360g2 = byteBufferChannel.m148360g2(bArr, i3, i4);
        return iM148360g2 > 0 ? Boxing.m151437e(iM148360g2) : byteBufferChannel.m148298E2(bArr, i3, i4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o1 */
    public final Object m148379o1(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        ByteBufferChannel$readAvailableSuspend$2 byteBufferChannel$readAvailableSuspend$2;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$readAvailableSuspend$2) {
            byteBufferChannel$readAvailableSuspend$2 = (ByteBufferChannel$readAvailableSuspend$2) continuation;
            int i3 = byteBufferChannel$readAvailableSuspend$2.f169489p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readAvailableSuspend$2.f169489p = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readAvailableSuspend$2 = new ByteBufferChannel$readAvailableSuspend$2(this, continuation);
            }
        } else {
            byteBufferChannel$readAvailableSuspend$2 = new ByteBufferChannel$readAvailableSuspend$2(this, continuation);
        }
        Object objM148285A1 = byteBufferChannel$readAvailableSuspend$2.f169487n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$readAvailableSuspend$2.f169489p;
        if (i4 != 0) {
            if (i4 == 1) {
                byteBuffer = (ByteBuffer) byteBufferChannel$readAvailableSuspend$2.f169486m;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$readAvailableSuspend$2.f169485l;
                ResultKt.m150695b(objM148285A1);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148285A1);
            }
        }
        ResultKt.m150695b(objM148285A1);
        byteBufferChannel$readAvailableSuspend$2.f169485l = this;
        byteBufferChannel$readAvailableSuspend$2.f169486m = byteBuffer;
        byteBufferChannel$readAvailableSuspend$2.f169489p = 1;
        objM148285A1 = m148285A1(1, byteBufferChannel$readAvailableSuspend$2);
        if (objM148285A1 == objF) {
            return objF;
        }
        byteBufferChannel = this;
        if (!((Boolean) objM148285A1).booleanValue()) {
            return Boxing.m151437e(-1);
        }
        byteBufferChannel$readAvailableSuspend$2.f169485l = null;
        byteBufferChannel$readAvailableSuspend$2.f169486m = null;
        byteBufferChannel$readAvailableSuspend$2.f169489p = 2;
        objM148285A1 = byteBufferChannel.mo148477z(byteBuffer, byteBufferChannel$readAvailableSuspend$2);
        return objM148285A1 == objF ? objF : objM148285A1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o2 */
    public final Object m148380o2(ChunkBuffer chunkBuffer, Continuation continuation) {
        ByteBufferChannel$writeAvailableSuspend$3 byteBufferChannel$writeAvailableSuspend$3;
        ByteBufferChannel byteBufferChannel;
        ByteBufferChannel byteBufferChannelM148313K1;
        if (continuation instanceof ByteBufferChannel$writeAvailableSuspend$3) {
            byteBufferChannel$writeAvailableSuspend$3 = (ByteBufferChannel$writeAvailableSuspend$3) continuation;
            int i3 = byteBufferChannel$writeAvailableSuspend$3.f169623p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$writeAvailableSuspend$3.f169623p = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$writeAvailableSuspend$3 = new ByteBufferChannel$writeAvailableSuspend$3(this, continuation);
            }
        } else {
            byteBufferChannel$writeAvailableSuspend$3 = new ByteBufferChannel$writeAvailableSuspend$3(this, continuation);
        }
        Object objM148456i2 = byteBufferChannel$writeAvailableSuspend$3.f169621n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$writeAvailableSuspend$3.f169623p;
        if (i4 == 0) {
            ResultKt.m150695b(objM148456i2);
            byteBufferChannel$writeAvailableSuspend$3.f169619l = this;
            byteBufferChannel$writeAvailableSuspend$3.f169620m = chunkBuffer;
            byteBufferChannel$writeAvailableSuspend$3.f169623p = 1;
            if (m148295D2(1, byteBufferChannel$writeAvailableSuspend$3) == objF) {
                return objF;
            }
            byteBufferChannel = this;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    ResultKt.m150695b(objM148456i2);
                }
                if (i4 == 3) {
                    ResultKt.m150695b(objM148456i2);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chunkBuffer = (ChunkBuffer) byteBufferChannel$writeAvailableSuspend$3.f169620m;
            byteBufferChannel = (ByteBufferChannel) byteBufferChannel$writeAvailableSuspend$3.f169619l;
            ResultKt.m150695b(objM148456i2);
        }
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) == null) {
            byteBufferChannel$writeAvailableSuspend$3.f169619l = null;
            byteBufferChannel$writeAvailableSuspend$3.f169620m = null;
            byteBufferChannel$writeAvailableSuspend$3.f169623p = 3;
            objM148456i2 = byteBufferChannel.m148456i2(chunkBuffer, byteBufferChannel$writeAvailableSuspend$3);
            return objM148456i2 == objF ? objF : objM148456i2;
        }
        byteBufferChannel$writeAvailableSuspend$3.f169619l = null;
        byteBufferChannel$writeAvailableSuspend$3.f169620m = null;
        byteBufferChannel$writeAvailableSuspend$3.f169623p = 2;
        objM148456i2 = byteBufferChannelM148313K1.m148380o2(chunkBuffer, byteBufferChannel$writeAvailableSuspend$3);
        return objM148456i2 == objF ? objF : objM148456i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p1 */
    public final Object m148382p1(byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        ByteBufferChannel$readAvailableSuspend$1 byteBufferChannel$readAvailableSuspend$1;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$readAvailableSuspend$1) {
            byteBufferChannel$readAvailableSuspend$1 = (ByteBufferChannel$readAvailableSuspend$1) continuation;
            int i5 = byteBufferChannel$readAvailableSuspend$1.f169484r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readAvailableSuspend$1.f169484r = i5 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readAvailableSuspend$1 = new ByteBufferChannel$readAvailableSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$readAvailableSuspend$1 = new ByteBufferChannel$readAvailableSuspend$1(this, continuation);
        }
        Object objM148285A1 = byteBufferChannel$readAvailableSuspend$1.f169482p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = byteBufferChannel$readAvailableSuspend$1.f169484r;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = byteBufferChannel$readAvailableSuspend$1.f169481o;
                i3 = byteBufferChannel$readAvailableSuspend$1.f169480n;
                bArr = (byte[]) byteBufferChannel$readAvailableSuspend$1.f169479m;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$readAvailableSuspend$1.f169478l;
                ResultKt.m150695b(objM148285A1);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148285A1);
            }
        }
        ResultKt.m150695b(objM148285A1);
        byteBufferChannel$readAvailableSuspend$1.f169478l = this;
        byteBufferChannel$readAvailableSuspend$1.f169479m = bArr;
        byteBufferChannel$readAvailableSuspend$1.f169480n = i3;
        byteBufferChannel$readAvailableSuspend$1.f169481o = i4;
        byteBufferChannel$readAvailableSuspend$1.f169484r = 1;
        objM148285A1 = m148285A1(1, byteBufferChannel$readAvailableSuspend$1);
        if (objM148285A1 == objF) {
            return objF;
        }
        byteBufferChannel = this;
        if (!((Boolean) objM148285A1).booleanValue()) {
            return Boxing.m151437e(-1);
        }
        byteBufferChannel$readAvailableSuspend$1.f169478l = null;
        byteBufferChannel$readAvailableSuspend$1.f169479m = null;
        byteBufferChannel$readAvailableSuspend$1.f169484r = 2;
        objM148285A1 = byteBufferChannel.mo148417F(bArr, i3, i4, byteBufferChannel$readAvailableSuspend$1);
        return objM148285A1 == objF ? objF : objM148285A1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p2 */
    public final Object m148383p2(ByteBuffer byteBuffer, Continuation continuation) {
        ByteBufferChannel$writeAvailableSuspend$1 byteBufferChannel$writeAvailableSuspend$1;
        ByteBufferChannel byteBufferChannel;
        ByteBufferChannel byteBufferChannelM148313K1;
        if (continuation instanceof ByteBufferChannel$writeAvailableSuspend$1) {
            byteBufferChannel$writeAvailableSuspend$1 = (ByteBufferChannel$writeAvailableSuspend$1) continuation;
            int i3 = byteBufferChannel$writeAvailableSuspend$1.f169618p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$writeAvailableSuspend$1.f169618p = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$writeAvailableSuspend$1 = new ByteBufferChannel$writeAvailableSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$writeAvailableSuspend$1 = new ByteBufferChannel$writeAvailableSuspend$1(this, continuation);
        }
        Object objM148458j2 = byteBufferChannel$writeAvailableSuspend$1.f169616n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$writeAvailableSuspend$1.f169618p;
        if (i4 == 0) {
            ResultKt.m150695b(objM148458j2);
            byteBufferChannel$writeAvailableSuspend$1.f169614l = this;
            byteBufferChannel$writeAvailableSuspend$1.f169615m = byteBuffer;
            byteBufferChannel$writeAvailableSuspend$1.f169618p = 1;
            if (m148295D2(1, byteBufferChannel$writeAvailableSuspend$1) == objF) {
                return objF;
            }
            byteBufferChannel = this;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    ResultKt.m150695b(objM148458j2);
                }
                if (i4 == 3) {
                    ResultKt.m150695b(objM148458j2);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteBuffer = (ByteBuffer) byteBufferChannel$writeAvailableSuspend$1.f169615m;
            byteBufferChannel = (ByteBufferChannel) byteBufferChannel$writeAvailableSuspend$1.f169614l;
            ResultKt.m150695b(objM148458j2);
        }
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) == null) {
            byteBufferChannel$writeAvailableSuspend$1.f169614l = null;
            byteBufferChannel$writeAvailableSuspend$1.f169615m = null;
            byteBufferChannel$writeAvailableSuspend$1.f169618p = 3;
            objM148458j2 = byteBufferChannel.m148458j2(byteBuffer, byteBufferChannel$writeAvailableSuspend$1);
            return objM148458j2 == objF ? objF : objM148458j2;
        }
        byteBufferChannel$writeAvailableSuspend$1.f169614l = null;
        byteBufferChannel$writeAvailableSuspend$1.f169615m = null;
        byteBufferChannel$writeAvailableSuspend$1.f169618p = 2;
        objM148458j2 = byteBufferChannelM148313K1.m148383p2(byteBuffer, byteBufferChannel$writeAvailableSuspend$1);
        return objM148458j2 == objF ? objF : objM148458j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q1 */
    public final Object m148385q1(int i3, Function1 function1, Continuation continuation) throws Throwable {
        ByteBufferChannel$readBlockSuspend$1 byteBufferChannel$readBlockSuspend$1;
        ByteBufferChannel byteBufferChannel;
        if (continuation instanceof ByteBufferChannel$readBlockSuspend$1) {
            byteBufferChannel$readBlockSuspend$1 = (ByteBufferChannel$readBlockSuspend$1) continuation;
            int i4 = byteBufferChannel$readBlockSuspend$1.f169500q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readBlockSuspend$1.f169500q = i4 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readBlockSuspend$1 = new ByteBufferChannel$readBlockSuspend$1(this, continuation);
            }
        } else {
            byteBufferChannel$readBlockSuspend$1 = new ByteBufferChannel$readBlockSuspend$1(this, continuation);
        }
        Object objM148285A1 = byteBufferChannel$readBlockSuspend$1.f169498o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteBufferChannel$readBlockSuspend$1.f169500q;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = byteBufferChannel$readBlockSuspend$1.f169497n;
                function1 = (Function1) byteBufferChannel$readBlockSuspend$1.f169496m;
                byteBufferChannel = (ByteBufferChannel) byteBufferChannel$readBlockSuspend$1.f169495l;
                ResultKt.m150695b(objM148285A1);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148285A1);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM148285A1);
        int iD = RangesKt.m151903d(i3, 1);
        byteBufferChannel$readBlockSuspend$1.f169495l = this;
        byteBufferChannel$readBlockSuspend$1.f169496m = function1;
        byteBufferChannel$readBlockSuspend$1.f169497n = i3;
        byteBufferChannel$readBlockSuspend$1.f169500q = 1;
        objM148285A1 = m148285A1(iD, byteBufferChannel$readBlockSuspend$1);
        if (objM148285A1 == objF) {
            return objF;
        }
        byteBufferChannel = this;
        if (((Boolean) objM148285A1).booleanValue()) {
            byteBufferChannel$readBlockSuspend$1.f169495l = null;
            byteBufferChannel$readBlockSuspend$1.f169496m = null;
            byteBufferChannel$readBlockSuspend$1.f169500q = 2;
            if (byteBufferChannel.mo148428N(i3, function1, byteBufferChannel$readBlockSuspend$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        if (i3 <= 0) {
            return Unit.f175455a;
        }
        throw new EOFException("Got EOF but at least " + i3 + " bytes were expected");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0152  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:96:0x00e2 A[EXC_TOP_SPLITTER, PHI: r2 r6 r8 r9 r10
      0x00e2: PHI (r2v9 java.nio.ByteBuffer) = (r2v3 java.nio.ByteBuffer), (r2v10 java.nio.ByteBuffer) binds: [B:45:0x00de, B:66:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r6v1 io.ktor.utils.io.internal.RingBufferCapacity) = (r6v0 io.ktor.utils.io.internal.RingBufferCapacity), (r6v2 io.ktor.utils.io.internal.RingBufferCapacity) binds: [B:45:0x00de, B:66:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r8v11 io.ktor.utils.io.ByteBufferChannel) = (r8v0 io.ktor.utils.io.ByteBufferChannel), (r8v13 io.ktor.utils.io.ByteBufferChannel) binds: [B:45:0x00de, B:66:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r9v12 int) = (r9v5 int), (r9v14 int) binds: [B:45:0x00de, B:66:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r10v12 byte) = (r10v4 byte), (r10v13 byte) binds: [B:45:0x00de, B:66:0x0156] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f3 -> B:49:0x00f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q2 */
    static /* synthetic */ java.lang.Object m148386q2(io.ktor.utils.p391io.ByteBufferChannel r8, byte r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148386q2(io.ktor.utils.io.ByteBufferChannel, byte, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: r2 */
    static /* synthetic */ Object m148388r2(ByteBufferChannel byteBufferChannel, Buffer buffer, Continuation continuation) throws Throwable {
        Object objM148399v2;
        byteBufferChannel.m148354e2(buffer);
        return (buffer.getWritePosition() <= buffer.getReadPosition() || (objM148399v2 = byteBufferChannel.m148399v2(buffer, continuation)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM148399v2;
    }

    /* JADX INFO: renamed from: s2 */
    static /* synthetic */ Object m148390s2(ByteBufferChannel byteBufferChannel, ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        Object objM148402w2;
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) == null) {
            byteBufferChannel.m148357f2(byteBuffer);
            return (byteBuffer.hasRemaining() && (objM148402w2 = byteBufferChannel.m148402w2(byteBuffer, continuation)) == IntrinsicsKt.m151432f()) ? objM148402w2 : Unit.f175455a;
        }
        Object objMo148452g = byteBufferChannelM148313K1.mo148452g(byteBuffer, continuation);
        return objMo148452g == IntrinsicsKt.m151432f() ? objMo148452g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0060 -> B:22:0x0065). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: t1 */
    public final Object m148392t1(ChunkBuffer chunkBuffer, int i3, Continuation continuation) throws Throwable {
        ByteBufferChannel$readFullySuspend$2 byteBufferChannel$readFullySuspend$2;
        int iM148366j1;
        ByteBufferChannel byteBufferChannel;
        ByteBufferChannel byteBufferChannel2;
        ChunkBuffer chunkBuffer2;
        int i4;
        if (continuation instanceof ByteBufferChannel$readFullySuspend$2) {
            byteBufferChannel$readFullySuspend$2 = (ByteBufferChannel$readFullySuspend$2) continuation;
            int i5 = byteBufferChannel$readFullySuspend$2.f169531r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readFullySuspend$2.f169531r = i5 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readFullySuspend$2 = new ByteBufferChannel$readFullySuspend$2(this, continuation);
            }
        } else {
            byteBufferChannel$readFullySuspend$2 = new ByteBufferChannel$readFullySuspend$2(this, continuation);
        }
        Object obj = byteBufferChannel$readFullySuspend$2.f169529p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = byteBufferChannel$readFullySuspend$2.f169531r;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            iM148366j1 = 0;
            byteBufferChannel = this;
            if (chunkBuffer.getLimit() > chunkBuffer.getWritePosition() || iM148366j1 >= i3) {
                return Unit.f175455a;
            }
            byteBufferChannel$readFullySuspend$2.f169525l = byteBufferChannel;
            byteBufferChannel$readFullySuspend$2.f169526m = chunkBuffer;
            byteBufferChannel$readFullySuspend$2.f169527n = i3;
            byteBufferChannel$readFullySuspend$2.f169528o = iM148366j1;
            byteBufferChannel$readFullySuspend$2.f169531r = 1;
            Object objM148285A1 = byteBufferChannel.m148285A1(1, byteBufferChannel$readFullySuspend$2);
            if (objM148285A1 == objF) {
                return objF;
            }
            byteBufferChannel2 = byteBufferChannel;
            chunkBuffer2 = chunkBuffer;
            i4 = iM148366j1;
            obj = objM148285A1;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = byteBufferChannel$readFullySuspend$2.f169528o;
            i3 = byteBufferChannel$readFullySuspend$2.f169527n;
            chunkBuffer2 = (ChunkBuffer) byteBufferChannel$readFullySuspend$2.f169526m;
            ByteBufferChannel byteBufferChannel3 = (ByteBufferChannel) byteBufferChannel$readFullySuspend$2.f169525l;
            ResultKt.m150695b(obj);
            byteBufferChannel2 = byteBufferChannel3;
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new ClosedReceiveChannelException("Unexpected EOF: expected " + (i3 - i4) + " more bytes");
        }
        byteBufferChannel = byteBufferChannel2;
        iM148366j1 = m148366j1(byteBufferChannel, chunkBuffer2, 0, i3 - i4, 2, null) + i4;
        chunkBuffer = chunkBuffer2;
        if (chunkBuffer.getLimit() > chunkBuffer.getWritePosition()) {
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: t2 */
    static /* synthetic */ Object m148393t2(ByteBufferChannel byteBufferChannel, byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        Object objM148405x2;
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = byteBufferChannel.joining;
        if (joiningState != null && (byteBufferChannelM148313K1 = byteBufferChannel.m148313K1(byteBufferChannel, joiningState)) != null) {
            Object objMo148423K = byteBufferChannelM148313K1.mo148423K(bArr, i3, i4, continuation);
            return objMo148423K == IntrinsicsKt.m151432f() ? objMo148423K : Unit.f175455a;
        }
        while (i4 > 0) {
            int iM148360g2 = byteBufferChannel.m148360g2(bArr, i3, i4);
            if (iM148360g2 == 0) {
                break;
            }
            i3 += iM148360g2;
            i4 -= iM148360g2;
        }
        return (i4 != 0 && (objM148405x2 = byteBufferChannel.m148405x2(bArr, i3, i4, continuation)) == IntrinsicsKt.m151432f()) ? objM148405x2 : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0054 -> B:21:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: u1 */
    public final java.lang.Object m148395u1(java.nio.ByteBuffer r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p391io.ByteBufferChannel$readFullySuspend$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$readFullySuspend$1) r0
            int r1 = r0.f169524q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169524q = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f169522o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169524q
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            int r6 = r0.f169521n
            java.lang.Object r7 = r0.f169520m
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r2 = r0.f169519l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r8)
            goto L57
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.m150695b(r8)
            r2 = r5
        L3f:
            boolean r8 = r6.hasRemaining()
            if (r8 == 0) goto L88
            r0.f169519l = r2
            r0.f169520m = r6
            r0.f169521n = r7
            r0.f169524q = r3
            java.lang.Object r8 = r2.m148285A1(r3, r0)
            if (r8 != r1) goto L54
            return r1
        L54:
            r4 = r7
            r7 = r6
            r6 = r4
        L57:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L68
            int r8 = r2.m148362h1(r7)
            int r6 = r6 + r8
            r4 = r7
            r7 = r6
            r6 = r4
            goto L3f
        L68:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r6 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Unexpected EOF: expected "
            r8.append(r0)
            int r7 = r7.remaining()
            r8.append(r7)
            java.lang.String r7 = " more bytes"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        L88:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.m151437e(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148395u1(java.nio.ByteBuffer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: u2 */
    static /* synthetic */ Object m148396u2(ByteBufferChannel byteBufferChannel, ByteBuffer byteBuffer, int i3, int i4, Continuation continuation) {
        Object objMo148452g = byteBufferChannel.mo148452g(Memory.m148716h(byteBuffer, i3, i4 - i3), continuation);
        return objMo148452g == IntrinsicsKt.m151432f() ? objMo148452g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0057 -> B:19:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: v1 */
    public final java.lang.Object m148398v1(byte[] r8, int r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof io.ktor.utils.p391io.ByteBufferChannel$readFullySuspend$3
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3 r0 = (io.ktor.utils.p391io.ByteBufferChannel$readFullySuspend$3) r0
            int r1 = r0.f169539s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169539s = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f169537q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169539s
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            int r8 = r0.f169536p
            int r9 = r0.f169535o
            int r10 = r0.f169534n
            java.lang.Object r2 = r0.f169533m
            byte[] r2 = (byte[]) r2
            java.lang.Object r4 = r0.f169532l
            io.ktor.utils.io.ByteBufferChannel r4 = (io.ktor.utils.p391io.ByteBufferChannel) r4
            kotlin.ResultKt.m150695b(r11)
            goto L5e
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3f:
            kotlin.ResultKt.m150695b(r11)
            r11 = 0
            r4 = r7
        L44:
            r0.f169532l = r4
            r0.f169533m = r8
            r0.f169534n = r9
            r0.f169535o = r10
            r0.f169536p = r11
            r0.f169539s = r3
            java.lang.Object r2 = r4.m148285A1(r3, r0)
            if (r2 != r1) goto L57
            return r1
        L57:
            r5 = r2
            r2 = r8
            r8 = r11
            r11 = r5
            r6 = r10
            r10 = r9
            r9 = r6
        L5e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L76
            int r10 = r10 + r8
            int r8 = r9 - r8
            int r11 = r4.m148364i1(r2, r10, r8)
            if (r11 < r8) goto L72
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        L72:
            r9 = r10
            r10 = r8
            r8 = r2
            goto L44
        L76:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r8 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unexpected EOF: expected "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = " more bytes"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148398v1(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0058 -> B:22:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: v2 */
    public final java.lang.Object m148399v2(io.ktor.utils.p391io.core.Buffer r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$3
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3 r0 = (io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$3) r0
            int r1 = r0.f169641p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169641p = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f169639n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169641p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m150695b(r8)
            goto L73
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f169638m
            io.ktor.utils.io.core.Buffer r7 = (io.ktor.utils.p391io.core.Buffer) r7
            java.lang.Object r2 = r0.f169637l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r8)
            goto L5b
        L40:
            kotlin.ResultKt.m150695b(r8)
            r2 = r6
        L44:
            int r8 = r7.getWritePosition()
            int r5 = r7.getReadPosition()
            if (r8 <= r5) goto L7a
            r0.f169637l = r2
            r0.f169638m = r7
            r0.f169641p = r4
            java.lang.Object r8 = r2.m148447c2(r4, r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            io.ktor.utils.io.internal.JoiningState r8 = r2.joining
            if (r8 == 0) goto L76
            io.ktor.utils.io.ByteBufferChannel r8 = r2.m148313K1(r2, r8)
            if (r8 == 0) goto L76
            r2 = 0
            r0.f169637l = r2
            r0.f169638m = r2
            r0.f169641p = r3
            java.lang.Object r7 = r8.mo148433Q(r7, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            kotlin.Unit r7 = kotlin.Unit.f175455a
            return r7
        L76:
            r2.m148354e2(r7)
            goto L44
        L7a:
            kotlin.Unit r7 = kotlin.Unit.f175455a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148399v2(io.ktor.utils.io.core.Buffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w1 */
    static /* synthetic */ Object m148401w1(ByteBufferChannel byteBufferChannel, int i3, Continuation continuation) throws Throwable {
        Throwable cause;
        ClosedElement closedElementM148328T0 = byteBufferChannel.m148328T0();
        if (closedElementM148328T0 != null && (cause = closedElementM148328T0.getCause()) != null) {
            ByteBufferChannelKt.m148485b(cause);
            throw new KotlinNothingValueException();
        }
        if (i3 == 0) {
            return ByteReadPacket.INSTANCE.m148836a();
        }
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, 0 == true ? 1 : 0);
        ByteBuffer byteBuffer = (ByteBuffer) ObjectPoolKt.m149063d().mo147450E1();
        while (i3 > 0) {
            try {
                byteBuffer.clear();
                if (byteBuffer.remaining() > i3) {
                    byteBuffer.limit(i3);
                }
                int iM148362h1 = byteBufferChannel.m148362h1(byteBuffer);
                if (iM148362h1 == 0) {
                    break;
                }
                byteBuffer.flip();
                OutputArraysJVMKt.m148940a(bytePacketBuilder, byteBuffer);
                i3 -= iM148362h1;
            } catch (Throwable th) {
                ObjectPoolKt.m149063d().mo148996J0(byteBuffer);
                bytePacketBuilder.release();
                throw th;
            }
        }
        if (i3 != 0) {
            return byteBufferChannel.m148404x1(i3, bytePacketBuilder, byteBuffer, continuation);
        }
        ObjectPoolKt.m149063d().mo148996J0(byteBuffer);
        return bytePacketBuilder.m148827r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0054 -> B:22:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: w2 */
    public final java.lang.Object m148402w2(java.nio.ByteBuffer r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$1) r0
            int r1 = r0.f169636p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169636p = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f169634n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169636p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m150695b(r7)
            goto L6f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f169633m
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r2 = r0.f169632l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r7)
            goto L57
        L40:
            kotlin.ResultKt.m150695b(r7)
            r2 = r5
        L44:
            boolean r7 = r6.hasRemaining()
            if (r7 == 0) goto L76
            r0.f169632l = r2
            r0.f169633m = r6
            r0.f169636p = r4
            java.lang.Object r7 = r2.m148447c2(r4, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            io.ktor.utils.io.internal.JoiningState r7 = r2.joining
            if (r7 == 0) goto L72
            io.ktor.utils.io.ByteBufferChannel r7 = r2.m148313K1(r2, r7)
            if (r7 == 0) goto L72
            r2 = 0
            r0.f169632l = r2
            r0.f169633m = r2
            r0.f169636p = r3
            java.lang.Object r6 = r7.mo148452g(r6, r0)
            if (r6 != r1) goto L6f
            return r1
        L6f:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        L72:
            r2.m148357f2(r6)
            goto L44
        L76:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148402w2(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #0 {all -> 0x0057, blocks: (B:28:0x006d, B:20:0x004a, B:22:0x0053, B:25:0x005c, B:29:0x007b), top: B:37:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:28:0x006d, B:20:0x004a, B:22:0x0053, B:25:0x005c, B:29:0x007b), top: B:37:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006a -> B:37:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: x1 */
    public final java.lang.Object m148404x1(int r6, io.ktor.utils.p391io.core.BytePacketBuilder r7, java.nio.ByteBuffer r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.p391io.ByteBufferChannel$readPacketSuspend$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1 r0 = (io.ktor.utils.p391io.ByteBufferChannel$readPacketSuspend$1) r0
            int r1 = r0.f169556r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169556r = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f169554p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169556r
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            int r6 = r0.f169553o
            java.lang.Object r7 = r0.f169552n
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r8 = r0.f169551m
            io.ktor.utils.io.core.BytePacketBuilder r8 = (io.ktor.utils.p391io.core.BytePacketBuilder) r8
            java.lang.Object r2 = r0.f169550l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r9)     // Catch: java.lang.Throwable -> L3a
            r4 = r8
            r8 = r7
            r7 = r4
            goto L6d
        L3a:
            r6 = move-exception
            goto L87
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            kotlin.ResultKt.m150695b(r9)
            r2 = r5
        L48:
            if (r6 <= 0) goto L7b
            r8.clear()     // Catch: java.lang.Throwable -> L57
            int r9 = r8.remaining()     // Catch: java.lang.Throwable -> L57
            if (r9 <= r6) goto L5c
            r8.limit(r6)     // Catch: java.lang.Throwable -> L57
            goto L5c
        L57:
            r6 = move-exception
            r4 = r8
            r8 = r7
            r7 = r4
            goto L87
        L5c:
            r0.f169550l = r2     // Catch: java.lang.Throwable -> L57
            r0.f169551m = r7     // Catch: java.lang.Throwable -> L57
            r0.f169552n = r8     // Catch: java.lang.Throwable -> L57
            r0.f169553o = r6     // Catch: java.lang.Throwable -> L57
            r0.f169556r = r3     // Catch: java.lang.Throwable -> L57
            java.lang.Object r9 = r2.m148470s1(r8, r0)     // Catch: java.lang.Throwable -> L57
            if (r9 != r1) goto L6d
            return r1
        L6d:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L57
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L57
            r8.flip()     // Catch: java.lang.Throwable -> L57
            io.ktor.utils.p391io.core.OutputArraysJVMKt.m148940a(r7, r8)     // Catch: java.lang.Throwable -> L57
            int r6 = r6 - r9
            goto L48
        L7b:
            io.ktor.utils.io.core.ByteReadPacket r6 = r7.m148827r0()     // Catch: java.lang.Throwable -> L57
            io.ktor.utils.io.pool.ObjectPool r7 = io.ktor.utils.p391io.internal.ObjectPoolKt.m149063d()
            r7.mo148996J0(r8)
            return r6
        L87:
            r8.release()     // Catch: java.lang.Throwable -> L8b
            throw r6     // Catch: java.lang.Throwable -> L8b
        L8b:
            r6 = move-exception
            io.ktor.utils.io.pool.ObjectPool r8 = io.ktor.utils.p391io.internal.ObjectPoolKt.m149063d()
            r8.mo148996J0(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148404x1(int, io.ktor.utils.io.core.BytePacketBuilder, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:20:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: x2 */
    public final java.lang.Object m148405x2(byte[] r6, int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$5
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5 r0 = (io.ktor.utils.p391io.ByteBufferChannel$writeFullySuspend$5) r0
            int r1 = r0.f169648r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169648r = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f169646p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169648r
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r6 = r0.f169645o
            int r7 = r0.f169644n
            java.lang.Object r8 = r0.f169643m
            byte[] r8 = (byte[]) r8
            java.lang.Object r2 = r0.f169642l
            io.ktor.utils.io.ByteBufferChannel r2 = (io.ktor.utils.p391io.ByteBufferChannel) r2
            kotlin.ResultKt.m150695b(r9)
            goto L57
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.m150695b(r9)
            r2 = r5
        L41:
            if (r8 <= 0) goto L63
            r0.f169642l = r2
            r0.f169643m = r6
            r0.f169644n = r7
            r0.f169645o = r8
            r0.f169648r = r3
            java.lang.Object r9 = r2.m148460k2(r6, r7, r8, r0)
            if (r9 != r1) goto L54
            return r1
        L54:
            r4 = r8
            r8 = r6
            r6 = r4
        L57:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r7 = r7 + r9
            int r6 = r6 - r9
            r4 = r8
            r8 = r6
            r6 = r4
            goto L41
        L63:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148405x2(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: y1 */
    static /* synthetic */ Object m148407y1(ByteBufferChannel byteBufferChannel, long j3, Continuation continuation) throws Throwable {
        if (!byteBufferChannel.mo148464o()) {
            return byteBufferChannel.m148410z1(j3, continuation);
        }
        Throwable thMo148463n = byteBufferChannel.mo148463n();
        if (thMo148463n == null) {
            return byteBufferChannel.m148309I1(j3);
        }
        ByteBufferChannelKt.m148485b(thMo148463n);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:96:0x00dd A[EXC_TOP_SPLITTER, PHI: r2 r3 r6 r8 r9
      0x00dd: PHI (r2v9 java.nio.ByteBuffer) = (r2v3 java.nio.ByteBuffer), (r2v10 java.nio.ByteBuffer) binds: [B:45:0x00db, B:66:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r3v2 int) = (r3v0 int), (r3v4 int) binds: [B:45:0x00db, B:66:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r6v4 io.ktor.utils.io.internal.RingBufferCapacity) = (r6v1 io.ktor.utils.io.internal.RingBufferCapacity), (r6v5 io.ktor.utils.io.internal.RingBufferCapacity) binds: [B:45:0x00db, B:66:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r8v10 io.ktor.utils.io.ByteBufferChannel) = (r8v0 io.ktor.utils.io.ByteBufferChannel), (r8v12 io.ktor.utils.io.ByteBufferChannel) binds: [B:45:0x00db, B:66:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r9v7 int) = (r9v0 int), (r9v9 int) binds: [B:45:0x00db, B:66:0x0150] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ee -> B:49:0x00f1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y2 */
    static /* synthetic */ java.lang.Object m148408y2(io.ktor.utils.p391io.ByteBufferChannel r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148408y2(io.ktor.utils.io.ByteBufferChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:12:0x0039, B:32:0x00a7, B:38:0x00b6, B:21:0x0061, B:23:0x0071, B:24:0x0075, B:26:0x008b, B:28:0x0091), top: B:55:0x0039, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x008b A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:12:0x0039, B:32:0x00a7, B:38:0x00b6, B:21:0x0061, B:23:0x0071, B:24:0x0075, B:26:0x008b, B:28:0x0091), top: B:55:0x0039, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:12:0x0039, B:32:0x00a7, B:38:0x00b6, B:21:0x0061, B:23:0x0071, B:24:0x0075, B:26:0x008b, B:28:0x0091), top: B:55:0x0039, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #2 {all -> 0x003e, blocks: (B:12:0x0039, B:32:0x00a7, B:38:0x00b6, B:21:0x0061, B:23:0x0071, B:24:0x0075, B:26:0x008b, B:28:0x0091), top: B:55:0x0039, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a4 -> B:32:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b3 -> B:37:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: z1 */
    public final java.lang.Object m148410z1(long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148410z1(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:96:0x00e2 A[EXC_TOP_SPLITTER, PHI: r2 r7 r10 r11 r12
      0x00e2: PHI (r2v9 java.nio.ByteBuffer) = (r2v3 java.nio.ByteBuffer), (r2v10 java.nio.ByteBuffer) binds: [B:45:0x00dd, B:66:0x0153] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r7v1 io.ktor.utils.io.internal.RingBufferCapacity) = (r7v0 io.ktor.utils.io.internal.RingBufferCapacity), (r7v2 io.ktor.utils.io.internal.RingBufferCapacity) binds: [B:45:0x00dd, B:66:0x0153] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r10v10 io.ktor.utils.io.ByteBufferChannel) = (r10v0 io.ktor.utils.io.ByteBufferChannel), (r10v12 io.ktor.utils.io.ByteBufferChannel) binds: [B:45:0x00dd, B:66:0x0153] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r11v6 int) = (r11v3 int), (r11v8 int) binds: [B:45:0x00dd, B:66:0x0153] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r12v3 long) = (r12v0 long), (r12v4 long) binds: [B:45:0x00dd, B:66:0x0153] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f3 -> B:49:0x00f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: z2 */
    static /* synthetic */ java.lang.Object m148411z2(io.ktor.utils.p391io.ByteBufferChannel r10, long r11, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148411z2(io.ktor.utils.io.ByteBufferChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: A */
    public Object mo148412A(ChunkBuffer chunkBuffer, Continuation continuation) {
        return m148368k1(this, chunkBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: B */
    public Object mo148413B(long j3, Continuation continuation) {
        return m148407y1(this, j3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x0053, B:22:0x0064, B:25:0x006b, B:27:0x0071, B:30:0x0077), top: B:49:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x0053, B:22:0x0064, B:25:0x006b, B:27:0x0071, B:30:0x0077), top: B:49:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ac -> B:42:0x00af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:39:0x00a2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: C */
    public final java.lang.Object mo148414C(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148414C(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: D */
    public Object mo148415D(Appendable appendable, int i3, Continuation continuation) {
        return m148300F1(appendable, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: E */
    public Object mo148416E(byte b3, Continuation continuation) {
        return m148386q2(this, b3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: F */
    public Object mo148417F(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148373m1(this, bArr, i3, i4, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x0053, B:22:0x0064, B:25:0x006b, B:27:0x0071, B:30:0x0077), top: B:48:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x0053, B:22:0x0064, B:25:0x006b, B:27:0x0071, B:30:0x0077), top: B:48:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:41:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00a2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: G */
    public final java.lang.Object mo148418G(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148418G(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: H */
    public Object mo148419H(Function2 function2, Continuation continuation) {
        return m148307H2(this, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x0073, TRY_ENTER, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:48:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:48:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009e -> B:41:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: I */
    public final java.lang.Object mo148420I(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148420I(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: J */
    public Object mo148421J(long j3, Continuation continuation) {
        return m148411z2(this, j3, continuation);
    }

    /* JADX INFO: renamed from: J1 */
    public final ByteBufferChannel m148422J1() {
        ByteBufferChannel byteBufferChannelM148313K1;
        JoiningState joiningState = this.joining;
        return (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) ? this : byteBufferChannelM148313K1;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: K */
    public Object mo148423K(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148393t2(this, bArr, i3, i4, continuation);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m148424K0(ByteBuffer buffer, RingBufferCapacity capacity, int count) {
        Intrinsics.m151744j(buffer, "buffer");
        Intrinsics.m151744j(capacity, "capacity");
        m148311J0(buffer, capacity, count);
    }

    @Override // io.ktor.utils.p391io.ByteChannel
    /* JADX INFO: renamed from: L */
    public void mo148425L(Job job) {
        Intrinsics.m151744j(job, "job");
        Job job2 = this.attachedJob;
        if (job2 != null) {
            Job.DefaultImpls.m158513a(job2, null, 1, null);
        }
        this.attachedJob = job;
        Job.DefaultImpls.m158516d(job, true, false, new Function1<Throwable, Unit>() { // from class: io.ktor.utils.io.ByteBufferChannel$attachJob$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                this.f169422g.attachedJob = null;
                if (th == null) {
                    return;
                }
                this.f169422g.mo148462m(ExceptionUtilsKt.m148689a(th));
            }
        }, 2, null);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: M */
    public Object mo148426M(ByteBuffer byteBuffer, int i3, int i4, Continuation continuation) {
        return m148396u2(this, byteBuffer, i3, i4, continuation);
    }

    /* JADX INFO: renamed from: M1 */
    public final void m148427M1() {
        Object value;
        ReadWriteBufferState readWriteBufferStateMo149076g;
        ReadWriteBufferState.IdleNonEmpty idleNonEmpty;
        AtomicRef atomicRef = this._state;
        ReadWriteBufferState readWriteBufferState = null;
        do {
            value = atomicRef.getValue();
            readWriteBufferStateMo149076g = ((ReadWriteBufferState) value).mo149076g();
            if ((readWriteBufferStateMo149076g instanceof ReadWriteBufferState.IdleNonEmpty) && readWriteBufferStateMo149076g.capacity.m149103j()) {
                readWriteBufferStateMo149076g = ReadWriteBufferState.IdleEmpty.f170202c;
                readWriteBufferState = readWriteBufferStateMo149076g;
            }
        } while (!atomicRef.m158237a(value, readWriteBufferStateMo149076g));
        if (readWriteBufferStateMo149076g != ReadWriteBufferState.IdleEmpty.f170202c || (idleNonEmpty = (ReadWriteBufferState.IdleNonEmpty) readWriteBufferState) == null) {
            return;
        }
        m148306H1(idleNonEmpty.getInitial());
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: N */
    public Object mo148428N(int i3, Function1 function1, Continuation continuation) {
        return m148356f1(this, i3, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0333 A[Catch: all -> 0x0056, TRY_ENTER, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:152:0x033b A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0347 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0352 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0358 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0361 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0384 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x0385  */
    /* JADX WARN: Code duplicated, block: B:165:0x0392  */
    /* JADX WARN: Code duplicated, block: B:166:0x0394 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:169:0x039b  */
    /* JADX WARN: Code duplicated, block: B:170:0x039d A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b4 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:197:0x0417 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x011e A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0122 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:14:0x0047, B:50:0x0118, B:52:0x011e, B:54:0x0122, B:57:0x0129, B:149:0x0333, B:152:0x033b, B:154:0x0347, B:155:0x0352, B:157:0x0358, B:159:0x0361, B:163:0x038a, B:166:0x0394, B:177:0x03b0, B:179:0x03b4, B:170:0x039d, B:60:0x0135, B:187:0x03f0, B:189:0x03f6, B:193:0x0401, B:194:0x040e, B:195:0x0414, B:191:0x03fc, B:197:0x0417, B:198:0x041a, B:21:0x0075), top: B:228:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x0347 -> B:50:0x0118). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x03b2 -> B:182:0x03d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x03d5 -> B:182:0x03d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: N0 */
    public final java.lang.Object m148429N0(io.ktor.utils.p391io.ByteBufferChannel r26, long r27, io.ktor.utils.p391io.internal.JoiningState r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instruction units count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.m148429N0(io.ktor.utils.io.ByteBufferChannel, long, io.ktor.utils.io.internal.JoiningState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: O, reason: from getter */
    public long getTotalBytesRead() {
        return this.totalBytesRead;
    }

    /* JADX INFO: renamed from: O0 */
    public final ReadWriteBufferState m148431O0() {
        return m148333W0();
    }

    @Override // io.ktor.utils.p391io.HasWriteSession
    /* JADX INFO: renamed from: P */
    public WriterSuspendSession mo148432P() {
        WriteSessionImpl writeSessionImpl = this.writeSession;
        writeSessionImpl.m149126e();
        return writeSessionImpl;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: Q */
    public Object mo148433Q(Buffer buffer, Continuation continuation) {
        return m148388r2(this, buffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: R */
    public Object mo148434R(int i3, Continuation continuation) {
        return m148294D1(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: S */
    public Object mo148435S(int i3, Continuation continuation) {
        return m148408y2(this, i3, continuation);
    }

    /* JADX INFO: renamed from: S1 */
    public void m148436S1(long j3) {
        this.totalBytesRead = j3;
    }

    @Override // io.ktor.utils.p391io.HasReadSession
    /* JADX INFO: renamed from: T */
    public void mo148437T() {
        this.readSession.m149068c();
        ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
        if ((readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Reading) || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting)) {
            m148316L1();
            m148444a2();
        }
    }

    /* JADX INFO: renamed from: T1 */
    public void m148438T1(long j3) {
        this.totalBytesWritten = j3;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: U */
    public boolean mo148439U() {
        return m148333W0() == ReadWriteBufferState.Terminated.f170212c && m148328T0() != null;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final JoiningState getJoining() {
        return this.joining;
    }

    /* JADX INFO: renamed from: V1 */
    public final ByteBuffer m148441V1() throws Throwable {
        Object value;
        ReadWriteBufferState readWriteBufferState;
        ReadWriteBufferState.IdleEmpty idleEmpty;
        ReadWriteBufferState readWriteBufferStateMo149074e;
        Continuation continuationM148338Y0 = m148338Y0();
        if (continuationM148338Y0 != null) {
            throw new IllegalStateException("Write operation is already in progress: " + continuationM148338Y0);
        }
        AtomicRef atomicRef = this._state;
        ReadWriteBufferState readWriteBufferState2 = null;
        ReadWriteBufferState.Initial initialM148346b1 = null;
        do {
            value = atomicRef.getValue();
            readWriteBufferState = (ReadWriteBufferState) value;
            if (this.joining != null) {
                if (initialM148346b1 != null) {
                    m148306H1(initialM148346b1);
                }
                return null;
            }
            if (m148328T0() != null) {
                if (initialM148346b1 != null) {
                    m148306H1(initialM148346b1);
                }
                ClosedElement closedElementM148328T0 = m148328T0();
                Intrinsics.m151741g(closedElementM148328T0);
                ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                throw new KotlinNothingValueException();
            }
            idleEmpty = ReadWriteBufferState.IdleEmpty.f170202c;
            if (readWriteBufferState == idleEmpty) {
                if (initialM148346b1 == null) {
                    initialM148346b1 = m148346b1();
                }
                readWriteBufferStateMo149074e = initialM148346b1.mo149074e();
            } else {
                if (readWriteBufferState == ReadWriteBufferState.Terminated.f170212c) {
                    if (initialM148346b1 != null) {
                        m148306H1(initialM148346b1);
                    }
                    if (this.joining != null) {
                        return null;
                    }
                    ClosedElement closedElementM148328T1 = m148328T0();
                    Intrinsics.m151741g(closedElementM148328T1);
                    ByteBufferChannelKt.m148485b(closedElementM148328T1.m149052c());
                    throw new KotlinNothingValueException();
                }
                readWriteBufferStateMo149074e = readWriteBufferState.mo149074e();
            }
        } while (!atomicRef.m158237a(value, readWriteBufferStateMo149074e));
        if (m148328T0() != null) {
            m148427M1();
            m148444a2();
            ClosedElement closedElementM148328T2 = m148328T0();
            Intrinsics.m151741g(closedElementM148328T2);
            ByteBufferChannelKt.m148485b(closedElementM148328T2.m149052c());
            throw new KotlinNothingValueException();
        }
        ByteBuffer writeBuffer = readWriteBufferStateMo149074e.getWriteBuffer();
        if (initialM148346b1 != null) {
            if (readWriteBufferState == null) {
                Intrinsics.m151734B("old");
            } else {
                readWriteBufferState2 = readWriteBufferState;
            }
            if (readWriteBufferState2 != idleEmpty) {
                m148306H1(initialM148346b1);
            }
        }
        m148351d1(writeBuffer, this.writePosition, readWriteBufferStateMo149074e.capacity._availableForWrite.getValue());
        return writeBuffer;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public long getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo148443a(int skip, int atLeast) {
        ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
        int value = readWriteBufferStateM148333W0.capacity._availableForRead.getValue();
        int i3 = this.readPosition;
        if (value < atLeast + skip) {
            return null;
        }
        if (readWriteBufferStateM148333W0.mo149070a() || !((readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.Reading) || (readWriteBufferStateM148333W0 instanceof ReadWriteBufferState.ReadingWriting))) {
            if (m148329U1() == null) {
                return null;
            }
            return mo148443a(skip, atLeast);
        }
        ByteBuffer readBuffer = readWriteBufferStateM148333W0.getReadBuffer();
        m148351d1(readBuffer, m148318M0(readBuffer, i3 + skip), value - skip);
        if (readBuffer.remaining() >= atLeast) {
            return readBuffer;
        }
        return null;
    }

    /* JADX INFO: renamed from: a2 */
    public final boolean m148444a2() {
        if (m148328T0() == null || !m148342Z1(false)) {
            return false;
        }
        JoiningState joiningState = this.joining;
        if (joiningState != null) {
            m148325R0(joiningState);
        }
        m148320O1();
        m148322P1();
        return true;
    }

    @Override // io.ktor.utils.p391io.LookAheadSuspendSession
    /* JADX INFO: renamed from: b */
    public final Object mo148445b(int i3, Continuation continuation) throws Throwable {
        if (i3 < 0) {
            throw new IllegalArgumentException(("atLeast parameter shouldn't be negative: " + i3).toString());
        }
        if (i3 > 4088) {
            throw new IllegalArgumentException(("atLeast parameter shouldn't be larger than max buffer size of 4088: " + i3).toString());
        }
        if (m148333W0().capacity._availableForRead.getValue() >= i3) {
            if (m148333W0().mo149070a() || (m148333W0() instanceof ReadWriteBufferState.Writing)) {
                m148329U1();
            }
            return Boxing.m151433a(true);
        }
        if (m148333W0().mo149070a() || (m148333W0() instanceof ReadWriteBufferState.Writing)) {
            return m148299F0(i3, continuation);
        }
        return i3 == 1 ? m148288B1(1, continuation) : m148285A1(i3, continuation);
    }

    @Override // io.ktor.utils.p391io.HasWriteSession
    /* JADX INFO: renamed from: c */
    public void mo148446c(int written) {
        this.writeSession.mo148589b(written);
        this.writeSession.m149127f();
    }

    /* JADX INFO: renamed from: c2 */
    public final Object m148447c2(int i3, Continuation continuation) throws Throwable {
        Throwable thM149052c;
        if (!m148304G2(i3)) {
            ClosedElement closedElementM148328T0 = m148328T0();
            if (closedElementM148328T0 == null || (thM149052c = closedElementM148328T0.m149052c()) == null) {
                return Unit.f175455a;
            }
            ByteBufferChannelKt.m148485b(thM149052c);
            throw new KotlinNothingValueException();
        }
        this.writeSuspensionSize = i3;
        if (this.attachedJob != null) {
            Object objInvoke = this.writeSuspension.invoke(continuation);
            if (objInvoke == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
        }
        CancellableReusableContinuation cancellableReusableContinuation = this.writeSuspendContinuationCache;
        this.writeSuspension.invoke(cancellableReusableContinuation);
        Object objM149046e = cancellableReusableContinuation.m149046e(IntrinsicsKt.m151429c(continuation));
        if (objM149046e == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM149046e == IntrinsicsKt.m151432f() ? objM149046e : Unit.f175455a;
    }

    @Override // io.ktor.utils.p391io.HasReadSession
    /* JADX INFO: renamed from: d */
    public SuspendableReadSession mo148448d() {
        return this.readSession;
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: e */
    public void mo148449e(int n2) {
        if (n2 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ReadWriteBufferState readWriteBufferStateM148333W0 = m148333W0();
        if (readWriteBufferStateM148333W0.capacity.m149109p(n2)) {
            if (n2 > 0) {
                m148308I0(readWriteBufferStateM148333W0.getReadBuffer(), readWriteBufferStateM148333W0.capacity, n2);
            }
        } else {
            throw new IllegalStateException("Unable to consume " + n2 + " bytes: not enough available bytes");
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m148450e1(ByteBuffer buffer, int lockedSpace) {
        Intrinsics.m151744j(buffer, "buffer");
        m148351d1(buffer, this.writePosition, lockedSpace);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: f */
    public boolean mo148451f(Throwable cause) {
        JoiningState joiningState;
        if (m148328T0() != null) {
            return false;
        }
        ClosedElement closedElementM149053a = cause == null ? ClosedElement.INSTANCE.m149053a() : new ClosedElement(cause);
        m148333W0().capacity.m149101h();
        if (!this._closed.m158237a(null, closedElementM149053a)) {
            return false;
        }
        m148333W0().capacity.m149101h();
        if (m148333W0().capacity.m149103j() || cause != null) {
            m148444a2();
        }
        m148319N1(cause);
        if (m148333W0() == ReadWriteBufferState.Terminated.f170212c && (joiningState = this.joining) != null) {
            m148325R0(joiningState);
        }
        if (cause == null) {
            this.writeSuspendContinuationCache.m149045d(new ClosedWriteChannelException("Byte channel was closed"));
            this.readSuspendContinuationCache.m149044c(Boolean.valueOf(m148333W0().capacity.m149101h()));
            return true;
        }
        Job job = this.attachedJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.readSuspendContinuationCache.m149045d(cause);
        this.writeSuspendContinuationCache.m149045d(cause);
        return true;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    public void flush() {
        m148327S0(1);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: g */
    public Object mo148452g(ByteBuffer byteBuffer, Continuation continuation) {
        return m148390s2(this, byteBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: h */
    public Object mo148453h(short s2, Continuation continuation) {
        return m148292C2(this, s2, continuation);
    }

    /* JADX INFO: renamed from: h2 */
    public int m148454h2(int min, Function1 block) throws Throwable {
        ByteBufferChannel byteBufferChannelM148313K1;
        int i3;
        Intrinsics.m151744j(block, "block");
        if (min <= 0) {
            throw new IllegalArgumentException("min should be positive");
        }
        if (min > 4088) {
            throw new IllegalArgumentException(("Min(" + min + ") shouldn't be greater than 4088").toString());
        }
        JoiningState joiningState = this.joining;
        if (joiningState == null || (byteBufferChannelM148313K1 = m148313K1(this, joiningState)) == null) {
            byteBufferChannelM148313K1 = this;
        }
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148313K1.m148441V1();
        boolean z2 = false;
        if (byteBufferM148441V1 == null) {
            i3 = 0;
        } else {
            RingBufferCapacity ringBufferCapacity = byteBufferChannelM148313K1.m148333W0().capacity;
            long totalBytesWritten = byteBufferChannelM148313K1.getTotalBytesWritten();
            try {
                ClosedElement closedElementM148328T0 = byteBufferChannelM148313K1.m148328T0();
                if (closedElementM148328T0 != null) {
                    ByteBufferChannelKt.m148485b(closedElementM148328T0.m149052c());
                    throw new KotlinNothingValueException();
                }
                int iM149110q = ringBufferCapacity.m149110q(min);
                if (iM149110q <= 0) {
                    i3 = 0;
                } else {
                    byteBufferChannelM148313K1.m148351d1(byteBufferM148441V1, byteBufferChannelM148313K1.writePosition, iM149110q);
                    int iPosition = byteBufferM148441V1.position();
                    int iLimit = byteBufferM148441V1.limit();
                    block.invoke(byteBufferM148441V1);
                    if (iLimit != byteBufferM148441V1.limit()) {
                        throw new IllegalStateException("Buffer limit modified");
                    }
                    int iPosition2 = byteBufferM148441V1.position() - iPosition;
                    if (iPosition2 < 0) {
                        throw new IllegalStateException("Position has been moved backward: pushback is not supported");
                    }
                    if (iPosition2 < 0) {
                        throw new IllegalStateException();
                    }
                    byteBufferChannelM148313K1.m148311J0(byteBufferM148441V1, ringBufferCapacity, iPosition2);
                    if (iPosition2 < iM149110q) {
                        ringBufferCapacity.m149099d(iM149110q - iPosition2);
                    }
                    i3 = iPosition2;
                    z2 = true;
                }
                if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                    byteBufferChannelM148313K1.flush();
                }
                if (byteBufferChannelM148313K1 != this) {
                    m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
                }
                byteBufferChannelM148313K1.m148427M1();
                byteBufferChannelM148313K1.m148444a2();
            } catch (Throwable th) {
                if (ringBufferCapacity.m149104k() || byteBufferChannelM148313K1.getAutoFlush()) {
                    byteBufferChannelM148313K1.flush();
                }
                if (byteBufferChannelM148313K1 != this) {
                    m148438T1(getTotalBytesWritten() + (byteBufferChannelM148313K1.getTotalBytesWritten() - totalBytesWritten));
                }
                byteBufferChannelM148313K1.m148427M1();
                byteBufferChannelM148313K1.m148444a2();
                throw th;
            }
        }
        if (z2) {
            return i3;
        }
        return -1;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: i */
    public Object mo148455i(ByteReadPacket byteReadPacket, Continuation continuation) {
        return m148286A2(this, byteReadPacket, continuation);
    }

    /* JADX INFO: renamed from: i2 */
    public Object m148456i2(ChunkBuffer chunkBuffer, Continuation continuation) {
        return m148371l2(this, chunkBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: j */
    public Object mo148457j(int i3, Function1 function1, Continuation continuation) {
        return m148352d2(this, i3, function1, continuation);
    }

    /* JADX INFO: renamed from: j2 */
    public Object m148458j2(ByteBuffer byteBuffer, Continuation continuation) {
        return m148374m2(this, byteBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: k */
    public Object mo148459k(Function1 function1, Continuation continuation) {
        return m148310I2(this, function1, continuation);
    }

    /* JADX INFO: renamed from: k2 */
    public Object m148460k2(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148377n2(this, bArr, i3, i4, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getAutoFlush() {
        return this.autoFlush;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: m */
    public boolean mo148462m(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel has been cancelled");
        }
        return mo148451f(cause);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel, io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: n */
    public Throwable mo148463n() {
        ClosedElement closedElementM148328T0 = m148328T0();
        if (closedElementM148328T0 != null) {
            return closedElementM148328T0.getCause();
        }
        return null;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel, io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: o */
    public boolean mo148464o() {
        return m148328T0() != null;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: p */
    public int mo148465p() {
        return m148333W0().capacity._availableForRead.getValue();
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: q */
    public Object mo148466q(int i3, Continuation continuation) {
        return m148401w1(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: r */
    public Object mo148467r(long j3, Continuation continuation) {
        return m148321P0(this, j3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r1 */
    public final Object m148468r1(Continuation continuation) throws Throwable {
        ByteBufferChannel$readBoolean$1 byteBufferChannel$readBoolean$1;
        if (continuation instanceof ByteBufferChannel$readBoolean$1) {
            byteBufferChannel$readBoolean$1 = (ByteBufferChannel$readBoolean$1) continuation;
            int i3 = byteBufferChannel$readBoolean$1.f169503n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteBufferChannel$readBoolean$1.f169503n = i3 - Integer.MIN_VALUE;
            } else {
                byteBufferChannel$readBoolean$1 = new ByteBufferChannel$readBoolean$1(this, continuation);
            }
        } else {
            byteBufferChannel$readBoolean$1 = new ByteBufferChannel$readBoolean$1(this, continuation);
        }
        Object objMo148474w = byteBufferChannel$readBoolean$1.f169501l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteBufferChannel$readBoolean$1.f169503n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148474w);
            byteBufferChannel$readBoolean$1.f169503n = 1;
            objMo148474w = mo148474w(byteBufferChannel$readBoolean$1);
            if (objMo148474w == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148474w);
        }
        return Boxing.m151433a(((Number) objMo148474w).byteValue() != 0);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: s */
    public Object mo148469s(Function2 function2, Continuation continuation) {
        return m148344a1(this, function2, continuation);
    }

    /* JADX INFO: renamed from: s1 */
    public final Object m148470s1(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        int iM148362h1 = m148362h1(byteBuffer);
        return !byteBuffer.hasRemaining() ? Boxing.m151437e(iM148362h1) : m148395u1(byteBuffer, iM148362h1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x0073, TRY_ENTER, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:48:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:48:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009e -> B:41:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: t */
    public final java.lang.Object mo148471t(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148471t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public String toString() {
        return "ByteBufferChannel(" + hashCode() + ", " + m148333W0() + ')';
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x0073, TRY_ENTER, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:49:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x0051, B:22:0x0062, B:25:0x0069, B:27:0x006f, B:30:0x0075), top: B:49:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00aa -> B:42:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:39:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: u */
    public final java.lang.Object mo148472u(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148472u(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: v */
    public final Object mo148473v(byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        Object objM148398v1;
        int iM148364i1 = m148364i1(bArr, i3, i4);
        return (iM148364i1 >= i4 || (objM148398v1 = m148398v1(bArr, i3 + iM148364i1, i4 - iM148364i1, continuation)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM148398v1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #0 {all -> 0x0072, blocks: (B:19:0x0050, B:22:0x0061, B:25:0x0068, B:27:0x006e, B:30:0x0074), top: B:48:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:19:0x0050, B:22:0x0061, B:25:0x0068, B:27:0x006e, B:30:0x0074), top: B:48:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009d -> B:41:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x009f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo148474w(kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteBufferChannel.mo148474w(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: x */
    public Object mo148475x(ByteBuffer byteBuffer, long j3, long j4, long j5, long j6, Continuation continuation) {
        return m148349c1(this, byteBuffer, j3, j4, j5, j6, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: y */
    public Object mo148476y(Function1 visitor) {
        Intrinsics.m151744j(visitor, "visitor");
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            return visitor.invoke(new FailedLookAhead(thMo148463n));
        }
        if (m148333W0() == ReadWriteBufferState.Terminated.f170212c) {
            return visitor.invoke(TerminatedLookAhead.f170236b);
        }
        boolean z2 = false;
        Object objInvoke = null;
        if (m148329U1() != null) {
            try {
                if (m148333W0().capacity._availableForRead.getValue() == 0) {
                    m148316L1();
                    m148444a2();
                } else {
                    objInvoke = visitor.invoke(this);
                    m148316L1();
                    m148444a2();
                    z2 = true;
                }
            } catch (Throwable th) {
                m148316L1();
                m148444a2();
                throw th;
            }
        }
        if (z2) {
            Intrinsics.m151741g(objInvoke);
            return objInvoke;
        }
        Throwable thMo148463n2 = mo148463n();
        return thMo148463n2 != null ? visitor.invoke(new FailedLookAhead(thMo148463n2)) : visitor.invoke(TerminatedLookAhead.f170236b);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: z */
    public Object mo148477z(ByteBuffer byteBuffer, Continuation continuation) {
        return m148370l1(this, byteBuffer, continuation);
    }
}
