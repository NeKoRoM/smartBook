package io.ktor.utils.p391io;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InputArraysKt;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.core.OutputPrimitivesKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UTF8Kt;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import io.ktor.utils.p391io.internal.AwaitingSlot;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0013\u0010\u001e\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0019J\u0013\u0010 \u001a\u00020\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010\u0019J\u0013\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0019J#\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\u00020%2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00020\n2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u00020\n2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b0\u0010/J+\u00104\u001a\u00020\n2\u0006\u0010,\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b6\u0010\u0019J\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\fJ\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J#\u0010>\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u001b\u0010A\u001a\u00020\u00132\u0006\u0010@\u001a\u000209H\u0082@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ+\u0010C\u001a\u00020\u00132\u0006\u0010@\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\bC\u00105J\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0002¢\u0006\u0004\bG\u0010FJ\u001b\u0010H\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0080@ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u001b\u0010J\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0080@ø\u0001\u0000¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\fJ\u000f\u0010L\u001a\u00020\nH\u0004¢\u0006\u0004\bL\u0010\fJ\u001b\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u001b\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u001aH\u0096@ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ\u001b\u0010T\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\bT\u0010IJ\u001b\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u001b\u0010S\u001a\u00020\n2\u0006\u0010X\u001a\u00020%H\u0096@ø\u0001\u0000¢\u0006\u0004\bS\u0010YJ\u001b\u0010Z\u001a\u00020\n2\u0006\u0010@\u001a\u00020+H\u0096@ø\u0001\u0000¢\u0006\u0004\bZ\u0010[J+\u0010\\\u001a\u00020\n2\u0006\u0010@\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\\\u00105J1\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\u0013H\u0096@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\ba\u0010bJ\u001b\u0010c\u001a\u00020\u00132\u0006\u0010@\u001a\u000209H\u0096@ø\u0001\u0000¢\u0006\u0004\bc\u0010BJ+\u0010d\u001a\u00020\u00132\u0006\u0010@\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\bd\u00105J<\u0010k\u001a\u00020\n2'\u0010j\u001a#\b\u0001\u0012\u0004\u0012\u00020f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0g\u0012\u0006\u0012\u0004\u0018\u00010h0e¢\u0006\u0002\biH\u0097@ø\u0001\u0000¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020fH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\u0013H\u0016¢\u0006\u0004\bp\u0010FJ\u0013\u0010q\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\bq\u0010\u0019J\u0013\u0010r\u001a\u00020\u001aH\u0096@ø\u0001\u0000¢\u0006\u0004\br\u0010\u0019J\u0017\u0010s\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0004¢\u0006\u0004\bs\u0010FJ\u0013\u0010t\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\bt\u0010\u0019J\u0013\u0010u\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\bu\u0010\u0019J\u0013\u0010v\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\bv\u0010\u0019J\u0013\u0010w\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0004\bw\u0010\u0019J\u001b\u0010x\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\bx\u0010WJ\u001b\u0010y\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\by\u0010IJ\u001b\u0010z\u001a\u00020\u00132\u0006\u0010,\u001a\u000209H\u0096@ø\u0001\u0000¢\u0006\u0004\bz\u0010BJ\u001b\u0010{\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0080@ø\u0001\u0000¢\u0006\u0004\b{\u0010[J+\u0010|\u001a\u00020\u00132\u0006\u0010,\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b|\u00105J+\u0010}\u001a\u00020\n2\u0006\u0010,\u001a\u0002012\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b}\u00105J\u0013\u0010~\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b~\u0010\u0019J\u001b\u0010M\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\bM\u0010IJ\u0013\u0010\u007f\u001a\u00020\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u007f\u0010\u0019J\u001d\u0010\u0080\u0001\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0013H\u0084@ø\u0001\u0000¢\u0006\u0005\b\u0080\u0001\u0010IJ\u001a\u0010\u0081\u0001\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0083\u0001\u0010;J\u001d\u0010\u0084\u0001\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0005\b\u0084\u0001\u0010WJ\u0012\u0010\u0085\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0087\u0001\u0010\fJ?\u0010\u0089\u0001\u001a\u00020\n2(\u0010\u0088\u0001\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0g\u0012\u0006\u0012\u0004\u0018\u00010h0e¢\u0006\u0002\biH\u0097@ø\u0001\u0000¢\u0006\u0005\b\u0089\u0001\u0010lJ7\u0010\u008d\u0001\u001a\u00020\u0007\"\u000e\b\u0000\u0010z*\b0\u008a\u0001j\u0003`\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J \u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010$\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0005\b\u0090\u0001\u0010IJ\u001e\u0010\u0093\u0001\u001a\u00020\u00072\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00072\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0094\u0001J\"\u0010\u0096\u0001\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u001dH\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0019\u0010\u0098\u0001\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0098\u0001\u0010FJG\u0010\u009c\u0001\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020]2\u0007\u0010\u009a\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d2\u0007\u0010\u009b\u0001\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001dH\u0086@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009f\u0001\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\r\n\u0005\bM\u0010\u009e\u0001\u001a\u0004\bU\u0010\tR\u0017\u0010¢\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010¡\u0001R\u0018\u0010¦\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010¥\u0001R\u0018\u0010§\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010¥\u0001R!\u0010¬\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010©\u00010¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001e\u0010°\u0001\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\bQ\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R\u001e\u0010´\u0001\u001a\u00020%8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\bS\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001R2\u0010º\u0001\u001a\u00020\u00132\u0007\u0010µ\u0001\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b¶\u0001\u0010¥\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0005\b¹\u0001\u0010FR3\u0010À\u0001\u001a\u0002092\u0007\u0010µ\u0001\u001a\u0002098B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b»\u0001\u0010«\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u0017\u0010Ã\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010Â\u0001R\u001c\u0010Æ\u0001\u001a\u00070hj\u0003`Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010Å\u0001R\u0016\u0010Ç\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010\u00ad\u0001R\u0016\u0010É\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010\tR)\u0010Î\u0001\u001a\u00020\u00072\u0007\u0010Ê\u0001\u001a\u00020\u00078D@DX\u0084\u000e¢\u0006\u000f\u001a\u0005\bË\u0001\u0010\t\"\u0006\bÌ\u0001\u0010Í\u0001R\u0017\u0010Ð\u0001\u001a\u00020\u00138VX\u0096\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010¸\u0001R\u0017\u0010Ò\u0001\u001a\u00020\u00138VX\u0096\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010¸\u0001R\u0016\u0010Ô\u0001\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\tR\u0016\u0010Ö\u0001\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010\tR\u0017\u0010Ù\u0001\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\b×\u0001\u0010Ø\u0001R/\u0010Ý\u0001\u001a\u0005\u0018\u00010\u0091\u00012\n\u0010Ê\u0001\u001a\u0005\u0018\u00010\u0091\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b-\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006Þ\u0001"}, m150671d2 = {"Lio/ktor/utils/io/ByteChannelSequentialBase;", "Lio/ktor/utils/io/ByteChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/utils/io/SuspendableReadSession;", "Lio/ktor/utils/io/HasReadSession;", "Lio/ktor/utils/io/HasWriteSession;", "", "B0", "()Z", "", "C0", "()V", "y0", "z0", "Lio/ktor/utils/io/core/BytePacketBuilder;", "closeable", "A0", "(Lio/ktor/utils/io/core/BytePacketBuilder;)V", "", "remaining", "t0", "(ILio/ktor/utils/io/core/BytePacketBuilder;)V", "", "S0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "k1", "c1", "", "e1", "", "W0", "", "U0", "builder", "limit", "Lio/ktor/utils/io/core/ByteReadPacket;", "i1", "(Lio/ktor/utils/io/core/BytePacketBuilder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "g1", "(Lio/ktor/utils/io/core/BytePacketBuilder;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Buffer;", "dst", C13832nb.f102296q, "X0", "(Lio/ktor/utils/io/core/Buffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z0", "", "offset", "length", "a1", "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q0", "v0", "atLeast", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "p1", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", AppLovinMediationProvider.MAX, "discarded0", "x0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "src", "x1", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y1", "count", "j0", "(I)V", "k0", "p0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o0", "flush", "K0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "E", "(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "h", "(SLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "S", "l", "J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packet", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "Lio/ktor/utils/io/bits/Memory;", "memory", "startIndex", "endIndex", "M", "(Ljava/nio/ByteBuffer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t1", "u1", "Lkotlin/Function2;", "Lio/ktor/utils/io/WriterSuspendSession;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "visitor", "H", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "()Lio/ktor/utils/io/WriterSuspendSession;", "written", "c", "w", "I", "l0", "t", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "u", "C", "B", CampaignEx.JSON_KEY_AD_Q, "A", "L0", "F", "v", "O0", "r0", "s0", "e", "(I)I", "a", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/utils/io/SuspendableReadSession;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "consumer", "l1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "D", "(Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "R", "", "cause", "m", "(Ljava/lang/Throwable;)Z", "f", "s1", "(Lio/ktor/utils/io/ByteChannelSequentialBase;J)J", "m0", "destination", "destinationOffset", "min", "x", "(Ljava/nio/ByteBuffer;JJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "autoFlush", "Lkotlinx/atomicfu/AtomicLong;", "Lkotlinx/atomicfu/AtomicLong;", "_totalBytesRead", "_totalBytesWritten", "Lkotlinx/atomicfu/AtomicInt;", "Lkotlinx/atomicfu/AtomicInt;", "_availableForRead", "channelSize", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/utils/io/CloseElement;", "g", "Lkotlinx/atomicfu/AtomicRef;", "_closed", "Lio/ktor/utils/io/core/BytePacketBuilder;", "I0", "()Lio/ktor/utils/io/core/BytePacketBuilder;", "writable", "Lio/ktor/utils/io/core/ByteReadPacket;", "H0", "()Lio/ktor/utils/io/core/ByteReadPacket;", "readable", "<set-?>", "j", "F0", "()I", "q1", "lastReadAvailable", CampaignEx.JSON_KEY_AD_K, "G0", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "r1", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "lastReadView", "Lio/ktor/utils/io/internal/AwaitingSlot;", "Lio/ktor/utils/io/internal/AwaitingSlot;", "slot", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Ljava/lang/Object;", "flushMutex", "flushBuffer", "J0", "isCancelled", "<anonymous parameter 0>", "E0", "setClosed", "(Z)V", "closed", TtmlNode.TAG_P, "availableForRead", "D0", "availableForWrite", "U", "isClosedForRead", "o", "isClosedForWrite", "O", "()J", "totalBytesRead", "()Ljava/lang/Throwable;", "setClosedCause", "(Ljava/lang/Throwable;)V", "closedCause", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class ByteChannelSequentialBase implements ByteChannel, ByteReadChannel, ByteWriteChannel, SuspendableReadSession, HasReadSession, HasWriteSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean autoFlush;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicLong _totalBytesRead;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicLong _totalBytesWritten;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicInt _availableForRead;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicInt channelSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AtomicRef _closed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final BytePacketBuilder writable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ByteReadPacket readable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final AtomicInt lastReadAvailable;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AtomicRef lastReadView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AwaitingSlot slot;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Object flushMutex;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final BytePacketBuilder flushBuffer;

    /* JADX INFO: renamed from: A0 */
    private final void m148492A0(BytePacketBuilder closeable) throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n == null) {
            return;
        }
        closeable.release();
        throw thMo148463n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A1 */
    static /* synthetic */ Object m148493A1(ByteChannelSequentialBase byteChannelSequentialBase, double d3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeDouble$1 byteChannelSequentialBase$writeDouble$1;
        if (continuation instanceof ByteChannelSequentialBase$writeDouble$1) {
            byteChannelSequentialBase$writeDouble$1 = (ByteChannelSequentialBase$writeDouble$1) continuation;
            int i3 = byteChannelSequentialBase$writeDouble$1.f169870p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeDouble$1.f169870p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeDouble$1 = new ByteChannelSequentialBase$writeDouble$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeDouble$1 = new ByteChannelSequentialBase$writeDouble$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeDouble$1.f169868n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeDouble$1.f169870p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeDouble$1.f169866l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeDouble$1.f169867m = d3;
            byteChannelSequentialBase$writeDouble$1.f169870p = 1;
            if (byteChannelSequentialBase.m148582p0(8, byteChannelSequentialBase$writeDouble$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d3 = byteChannelSequentialBase$writeDouble$1.f169867m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeDouble$1.f169866l;
            ResultKt.m150695b(obj);
        }
        OutputPrimitivesKt.m148947a(byteChannelSequentialBase.writable, d3);
        byteChannelSequentialBase.m148580m0(8);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: B0 */
    private final boolean m148494B0() {
        if (this.writable.m148830y0()) {
            this.slot.m149037c();
            return false;
        }
        m148496C0();
        this.slot.m149037c();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B1 */
    static /* synthetic */ Object m148495B1(ByteChannelSequentialBase byteChannelSequentialBase, float f3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeFloat$1 byteChannelSequentialBase$writeFloat$1;
        if (continuation instanceof ByteChannelSequentialBase$writeFloat$1) {
            byteChannelSequentialBase$writeFloat$1 = (ByteChannelSequentialBase$writeFloat$1) continuation;
            int i3 = byteChannelSequentialBase$writeFloat$1.f169875p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeFloat$1.f169875p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeFloat$1 = new ByteChannelSequentialBase$writeFloat$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeFloat$1 = new ByteChannelSequentialBase$writeFloat$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeFloat$1.f169873n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeFloat$1.f169875p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeFloat$1.f169871l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeFloat$1.f169872m = f3;
            byteChannelSequentialBase$writeFloat$1.f169875p = 1;
            if (byteChannelSequentialBase.m148582p0(4, byteChannelSequentialBase$writeFloat$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = byteChannelSequentialBase$writeFloat$1.f169872m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeFloat$1.f169871l;
            ResultKt.m150695b(obj);
        }
        OutputPrimitivesKt.m148948b(byteChannelSequentialBase.writable, f3);
        byteChannelSequentialBase.m148580m0(4);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: C0 */
    private final void m148496C0() {
        synchronized (this.flushMutex) {
            int iM148828s0 = this.writable.m148828s0();
            ChunkBuffer chunkBufferM148921J = this.writable.m148921J();
            Intrinsics.m151741g(chunkBufferM148921J);
            this.flushBuffer.m148923W(chunkBufferM148921J);
            this._availableForRead.m158225a(iM148828s0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C1 */
    static /* synthetic */ Object m148497C1(ByteChannelSequentialBase byteChannelSequentialBase, Buffer buffer, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeFully$1 byteChannelSequentialBase$writeFully$1;
        if (continuation instanceof ByteChannelSequentialBase$writeFully$1) {
            byteChannelSequentialBase$writeFully$1 = (ByteChannelSequentialBase$writeFully$1) continuation;
            int i3 = byteChannelSequentialBase$writeFully$1.f169880p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeFully$1.f169880p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeFully$1 = new ByteChannelSequentialBase$writeFully$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeFully$1 = new ByteChannelSequentialBase$writeFully$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeFully$1.f169878n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeFully$1.f169880p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeFully$1.f169876l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeFully$1.f169877m = buffer;
            byteChannelSequentialBase$writeFully$1.f169880p = 1;
            if (byteChannelSequentialBase.m148582p0(1, byteChannelSequentialBase$writeFully$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            buffer = (Buffer) byteChannelSequentialBase$writeFully$1.f169877m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeFully$1.f169876l;
            ResultKt.m150695b(obj);
        }
        int writePosition = buffer.getWritePosition() - buffer.getReadPosition();
        OutputKt.m148943c(byteChannelSequentialBase.writable, buffer, 0, 2, null);
        byteChannelSequentialBase.m148580m0(writePosition);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0059 -> B:19:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: D1 */
    static /* synthetic */ java.lang.Object m148498D1(io.ktor.utils.p391io.ByteChannelSequentialBase r5, byte[] r6, int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.p391io.ByteChannelSequentialBase$writeFully$2
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2 r0 = (io.ktor.utils.p391io.ByteChannelSequentialBase$writeFully$2) r0
            int r1 = r0.f169887r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169887r = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f169885p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169887r
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            int r5 = r0.f169884o
            int r6 = r0.f169883n
            java.lang.Object r7 = r0.f169882m
            byte[] r7 = (byte[]) r7
            java.lang.Object r8 = r0.f169881l
            io.ktor.utils.io.ByteChannelSequentialBase r8 = (io.ktor.utils.p391io.ByteChannelSequentialBase) r8
            kotlin.ResultKt.m150695b(r9)
            r4 = r8
            r8 = r6
            r6 = r4
            goto L5c
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            kotlin.ResultKt.m150695b(r9)
            int r8 = r8 + r7
            r4 = r6
            r6 = r5
            r5 = r8
            r8 = r7
            r7 = r4
        L49:
            if (r8 >= r5) goto L70
            r0.f169881l = r6
            r0.f169882m = r7
            r0.f169883n = r8
            r0.f169884o = r5
            r0.f169887r = r3
            java.lang.Object r9 = r6.m148582p0(r3, r0)
            if (r9 != r1) goto L5c
            return r1
        L5c:
            int r9 = r6.m148568D0()
            int r2 = r5 - r8
            int r9 = java.lang.Math.min(r9, r2)
            io.ktor.utils.io.core.BytePacketBuilder r2 = r6.writable
            io.ktor.utils.p391io.core.OutputKt.m148942b(r2, r7, r8, r9)
            int r8 = r8 + r9
            r6.m148580m0(r9)
            goto L49
        L70:
            kotlin.Unit r5 = kotlin.Unit.f175455a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialBase.m148498D1(io.ktor.utils.io.ByteChannelSequentialBase, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0055 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: E1 */
    static /* synthetic */ java.lang.Object m148499E1(io.ktor.utils.p391io.ByteChannelSequentialBase r5, java.nio.ByteBuffer r6, int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.p391io.ByteChannelSequentialBase$writeFully$3
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3 r0 = (io.ktor.utils.p391io.ByteChannelSequentialBase$writeFully$3) r0
            int r1 = r0.f169894r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169894r = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f169892p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169894r
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r5 = r0.f169891o
            int r6 = r0.f169890n
            java.lang.Object r7 = r0.f169889m
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r8 = r0.f169888l
            io.ktor.utils.io.ByteChannelSequentialBase r8 = (io.ktor.utils.p391io.ByteChannelSequentialBase) r8
            kotlin.ResultKt.m150695b(r9)
            r4 = r7
            r7 = r5
            r5 = r8
            r8 = r6
            r6 = r4
            goto L58
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L42:
            kotlin.ResultKt.m150695b(r9)
        L45:
            if (r7 >= r8) goto L6c
            r0.f169888l = r5
            r0.f169889m = r6
            r0.f169890n = r8
            r0.f169891o = r7
            r0.f169894r = r3
            java.lang.Object r9 = r5.m148582p0(r3, r0)
            if (r9 != r1) goto L58
            return r1
        L58:
            int r9 = r5.m148568D0()
            int r2 = r8 - r7
            int r9 = java.lang.Math.min(r9, r2)
            io.ktor.utils.io.core.BytePacketBuilder r2 = r5.writable
            io.ktor.utils.p391io.core.OutputKt.m148945e(r2, r6, r7, r9)
            int r7 = r7 + r9
            r5.m148580m0(r9)
            goto L45
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f175455a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialBase.m148499E1(io.ktor.utils.io.ByteChannelSequentialBase, java.nio.ByteBuffer, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: F0 */
    private final int m148500F0() {
        return this.lastReadAvailable.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F1 */
    static /* synthetic */ Object m148501F1(ByteChannelSequentialBase byteChannelSequentialBase, int i3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeInt$1 byteChannelSequentialBase$writeInt$1;
        if (continuation instanceof ByteChannelSequentialBase$writeInt$1) {
            byteChannelSequentialBase$writeInt$1 = (ByteChannelSequentialBase$writeInt$1) continuation;
            int i4 = byteChannelSequentialBase$writeInt$1.f169899p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeInt$1.f169899p = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeInt$1 = new ByteChannelSequentialBase$writeInt$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeInt$1 = new ByteChannelSequentialBase$writeInt$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeInt$1.f169897n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$writeInt$1.f169899p;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeInt$1.f169895l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeInt$1.f169896m = i3;
            byteChannelSequentialBase$writeInt$1.f169899p = 1;
            if (byteChannelSequentialBase.m148582p0(4, byteChannelSequentialBase$writeInt$1) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialBase$writeInt$1.f169896m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeInt$1.f169895l;
            ResultKt.m150695b(obj);
        }
        OutputPrimitivesKt.m148949c(byteChannelSequentialBase.writable, i3);
        byteChannelSequentialBase.m148580m0(4);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: G0 */
    private final ChunkBuffer m148502G0() {
        return (ChunkBuffer) this.lastReadView.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G1 */
    static /* synthetic */ Object m148503G1(ByteChannelSequentialBase byteChannelSequentialBase, long j3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeLong$1 byteChannelSequentialBase$writeLong$1;
        if (continuation instanceof ByteChannelSequentialBase$writeLong$1) {
            byteChannelSequentialBase$writeLong$1 = (ByteChannelSequentialBase$writeLong$1) continuation;
            int i3 = byteChannelSequentialBase$writeLong$1.f169904p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeLong$1.f169904p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeLong$1 = new ByteChannelSequentialBase$writeLong$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeLong$1 = new ByteChannelSequentialBase$writeLong$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeLong$1.f169902n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeLong$1.f169904p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeLong$1.f169900l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeLong$1.f169901m = j3;
            byteChannelSequentialBase$writeLong$1.f169904p = 1;
            if (byteChannelSequentialBase.m148582p0(8, byteChannelSequentialBase$writeLong$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = byteChannelSequentialBase$writeLong$1.f169901m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeLong$1.f169900l;
            ResultKt.m150695b(obj);
        }
        OutputPrimitivesKt.m148951e(byteChannelSequentialBase.writable, j3);
        byteChannelSequentialBase.m148580m0(8);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H1 */
    static /* synthetic */ Object m148504H1(ByteChannelSequentialBase byteChannelSequentialBase, ByteReadPacket byteReadPacket, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writePacket$1 byteChannelSequentialBase$writePacket$1;
        if (continuation instanceof ByteChannelSequentialBase$writePacket$1) {
            byteChannelSequentialBase$writePacket$1 = (ByteChannelSequentialBase$writePacket$1) continuation;
            int i3 = byteChannelSequentialBase$writePacket$1.f169909p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writePacket$1.f169909p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writePacket$1 = new ByteChannelSequentialBase$writePacket$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writePacket$1 = new ByteChannelSequentialBase$writePacket$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writePacket$1.f169907n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writePacket$1.f169909p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writePacket$1.f169905l = byteChannelSequentialBase;
            byteChannelSequentialBase$writePacket$1.f169906m = byteReadPacket;
            byteChannelSequentialBase$writePacket$1.f169909p = 1;
            if (byteChannelSequentialBase.m148582p0(1, byteChannelSequentialBase$writePacket$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadPacket = (ByteReadPacket) byteChannelSequentialBase$writePacket$1.f169906m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writePacket$1.f169905l;
            ResultKt.m150695b(obj);
        }
        int iM148879Y = (int) byteReadPacket.m148879Y();
        byteChannelSequentialBase.writable.m148924Y(byteReadPacket);
        byteChannelSequentialBase.m148580m0(iM148879Y);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I1 */
    static /* synthetic */ Object m148505I1(ByteChannelSequentialBase byteChannelSequentialBase, short s2, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeShort$1 byteChannelSequentialBase$writeShort$1;
        if (continuation instanceof ByteChannelSequentialBase$writeShort$1) {
            byteChannelSequentialBase$writeShort$1 = (ByteChannelSequentialBase$writeShort$1) continuation;
            int i3 = byteChannelSequentialBase$writeShort$1.f169914p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeShort$1.f169914p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeShort$1 = new ByteChannelSequentialBase$writeShort$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeShort$1 = new ByteChannelSequentialBase$writeShort$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeShort$1.f169912n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeShort$1.f169914p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeShort$1.f169910l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeShort$1.f169911m = s2;
            byteChannelSequentialBase$writeShort$1.f169914p = 1;
            if (byteChannelSequentialBase.m148582p0(2, byteChannelSequentialBase$writeShort$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s2 = byteChannelSequentialBase$writeShort$1.f169911m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeShort$1.f169910l;
            ResultKt.m150695b(obj);
        }
        OutputPrimitivesKt.m148953g(byteChannelSequentialBase.writable, s2);
        byteChannelSequentialBase.m148580m0(2);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: J0 */
    private final boolean m148506J0() {
        CloseElement closeElement = (CloseElement) this._closed.getValue();
        return (closeElement != null ? closeElement.getCause() : null) != null;
    }

    /* JADX INFO: renamed from: J1 */
    static /* synthetic */ Object m148507J1(ByteChannelSequentialBase byteChannelSequentialBase, Function2 function2, Continuation continuation) {
        Object objInvoke = function2.invoke(byteChannelSequentialBase.mo148432P(), continuation);
        return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
    }

    /* JADX INFO: renamed from: M0 */
    static /* synthetic */ Object m148508M0(ByteChannelSequentialBase byteChannelSequentialBase, ChunkBuffer chunkBuffer, Continuation continuation) {
        Intrinsics.m151742h(chunkBuffer, "null cannot be cast to non-null type io.ktor.utils.io.core.Buffer");
        return byteChannelSequentialBase.m148573L0(chunkBuffer, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N0 */
    static /* synthetic */ Object m148509N0(ByteChannelSequentialBase byteChannelSequentialBase, byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$readAvailable$4 byteChannelSequentialBase$readAvailable$4;
        if (continuation instanceof ByteChannelSequentialBase$readAvailable$4) {
            byteChannelSequentialBase$readAvailable$4 = (ByteChannelSequentialBase$readAvailable$4) continuation;
            int i5 = byteChannelSequentialBase$readAvailable$4.f169775r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readAvailable$4.f169775r = i5 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readAvailable$4 = new ByteChannelSequentialBase$readAvailable$4(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$readAvailable$4 = new ByteChannelSequentialBase$readAvailable$4(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$readAvailable$4.f169773p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = byteChannelSequentialBase$readAvailable$4.f169775r;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            Throwable thMo148463n = byteChannelSequentialBase.mo148463n();
            if (thMo148463n != null) {
                throw thMo148463n;
            }
            if (byteChannelSequentialBase.m148569E0() && byteChannelSequentialBase.mo148465p() == 0) {
                return Boxing.m151437e(-1);
            }
            if (i4 == 0) {
                return Boxing.m151437e(0);
            }
            if (byteChannelSequentialBase.mo148465p() == 0) {
                byteChannelSequentialBase$readAvailable$4.f169769l = byteChannelSequentialBase;
                byteChannelSequentialBase$readAvailable$4.f169770m = bArr;
                byteChannelSequentialBase$readAvailable$4.f169771n = i3;
                byteChannelSequentialBase$readAvailable$4.f169772o = i4;
                byteChannelSequentialBase$readAvailable$4.f169775r = 1;
                if (byteChannelSequentialBase.m148584s0(1, byteChannelSequentialBase$readAvailable$4) == objF) {
                    return objF;
                }
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = byteChannelSequentialBase$readAvailable$4.f169772o;
            i3 = byteChannelSequentialBase$readAvailable$4.f169771n;
            bArr = (byte[]) byteChannelSequentialBase$readAvailable$4.f169770m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readAvailable$4.f169769l;
            ResultKt.m150695b(obj);
        }
        if (!byteChannelSequentialBase.readable.m148883e()) {
            byteChannelSequentialBase.m148572K0();
        }
        int iMin = (int) Math.min(i4, byteChannelSequentialBase.readable.m148879Y());
        InputArraysKt.m148900e(byteChannelSequentialBase.readable, bArr, i3, iMin);
        byteChannelSequentialBase.m148578l0(iMin);
        return Boxing.m151437e(iMin);
    }

    /* JADX INFO: renamed from: P0 */
    static /* synthetic */ Object m148510P0(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148883e()) {
            return byteChannelSequentialBase.m148511Q0(continuation);
        }
        boolean z2 = byteChannelSequentialBase.readable.readByte() == 1;
        byteChannelSequentialBase.m148578l0(1);
        return Boxing.m151433a(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Q0 */
    public final Object m148511Q0(Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$readBooleanSlow$1 byteChannelSequentialBase$readBooleanSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readBooleanSlow$1) {
            byteChannelSequentialBase$readBooleanSlow$1 = (ByteChannelSequentialBase$readBooleanSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readBooleanSlow$1.f169779o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readBooleanSlow$1.f169779o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readBooleanSlow$1 = new ByteChannelSequentialBase$readBooleanSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readBooleanSlow$1 = new ByteChannelSequentialBase$readBooleanSlow$1(this, continuation);
        }
        Object objM148574O0 = byteChannelSequentialBase$readBooleanSlow$1.f169777m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readBooleanSlow$1.f169779o;
        if (i4 != 0) {
            if (i4 == 1) {
                byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readBooleanSlow$1.f169776l;
                ResultKt.m150695b(objM148574O0);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148574O0);
            }
        }
        ResultKt.m150695b(objM148574O0);
        byteChannelSequentialBase$readBooleanSlow$1.f169776l = this;
        byteChannelSequentialBase$readBooleanSlow$1.f169779o = 1;
        if (m148584s0(1, byteChannelSequentialBase$readBooleanSlow$1) == objF) {
            return objF;
        }
        byteChannelSequentialBase = this;
        m148557u0(byteChannelSequentialBase, 1, null, 2, null);
        byteChannelSequentialBase$readBooleanSlow$1.f169776l = null;
        byteChannelSequentialBase$readBooleanSlow$1.f169779o = 2;
        objM148574O0 = byteChannelSequentialBase.m148574O0(byteChannelSequentialBase$readBooleanSlow$1);
        return objM148574O0 == objF ? objF : objM148574O0;
    }

    /* JADX INFO: renamed from: R0 */
    static /* synthetic */ Object m148512R0(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (byteChannelSequentialBase.readable.m148892w()) {
            return byteChannelSequentialBase.m148513S0(continuation);
        }
        byte b3 = byteChannelSequentialBase.readable.readByte();
        byteChannelSequentialBase.m148578l0(1);
        return Boxing.m151434b(b3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: S0 */
    public final java.lang.Object m148513S0(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.p391io.ByteChannelSequentialBase$readByteSlow$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1 r0 = (io.ktor.utils.p391io.ByteChannelSequentialBase$readByteSlow$1) r0
            int r1 = r0.f169783o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169783o = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f169781m
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169783o
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r2 = r0.f169780l
            io.ktor.utils.io.ByteChannelSequentialBase r2 = (io.ktor.utils.p391io.ByteChannelSequentialBase) r2
            kotlin.ResultKt.m150695b(r6)
            goto L44
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.m150695b(r6)
            r2 = r5
        L39:
            r0.f169780l = r2
            r0.f169783o = r3
            java.lang.Object r6 = r2.m148584s0(r3, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            io.ktor.utils.io.core.ByteReadPacket r6 = r2.readable
            boolean r6 = r6.m148892w()
            if (r6 != 0) goto L5d
            io.ktor.utils.io.core.ByteReadPacket r6 = r2.readable
            byte r6 = r6.readByte()
            java.lang.Byte r6 = kotlin.coroutines.jvm.internal.Boxing.m151434b(r6)
            r6.byteValue()
            r2.m148578l0(r3)
            return r6
        L5d:
            r6 = 2
            r4 = 0
            m148557u0(r2, r3, r4, r6, r4)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialBase.m148513S0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: T0 */
    static /* synthetic */ Object m148514T0(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148880Z(8)) {
            return byteChannelSequentialBase.m148515U0(continuation);
        }
        double dM148904a = InputPrimitivesKt.m148904a(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(8);
        return Boxing.m151435c(dM148904a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: U0 */
    public final Object m148515U0(Continuation continuation) {
        ByteChannelSequentialBase$readDoubleSlow$1 byteChannelSequentialBase$readDoubleSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readDoubleSlow$1) {
            byteChannelSequentialBase$readDoubleSlow$1 = (ByteChannelSequentialBase$readDoubleSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readDoubleSlow$1.f169787o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readDoubleSlow$1.f169787o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readDoubleSlow$1 = new ByteChannelSequentialBase$readDoubleSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readDoubleSlow$1 = new ByteChannelSequentialBase$readDoubleSlow$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readDoubleSlow$1.f169785m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readDoubleSlow$1.f169787o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$readDoubleSlow$1.f169784l = this;
            byteChannelSequentialBase$readDoubleSlow$1.f169787o = 1;
            if (m148584s0(8, byteChannelSequentialBase$readDoubleSlow$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readDoubleSlow$1.f169784l;
            ResultKt.m150695b(obj);
        }
        double dM148904a = InputPrimitivesKt.m148904a(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(8);
        return Boxing.m151435c(dM148904a);
    }

    /* JADX INFO: renamed from: V0 */
    static /* synthetic */ Object m148517V0(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148880Z(4)) {
            return byteChannelSequentialBase.m148519W0(continuation);
        }
        float fM148906c = InputPrimitivesKt.m148906c(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(4);
        return Boxing.m151436d(fM148906c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: W0 */
    public final Object m148519W0(Continuation continuation) {
        ByteChannelSequentialBase$readFloatSlow$1 byteChannelSequentialBase$readFloatSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readFloatSlow$1) {
            byteChannelSequentialBase$readFloatSlow$1 = (ByteChannelSequentialBase$readFloatSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readFloatSlow$1.f169791o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readFloatSlow$1.f169791o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readFloatSlow$1 = new ByteChannelSequentialBase$readFloatSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readFloatSlow$1 = new ByteChannelSequentialBase$readFloatSlow$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readFloatSlow$1.f169789m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readFloatSlow$1.f169791o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$readFloatSlow$1.f169788l = this;
            byteChannelSequentialBase$readFloatSlow$1.f169791o = 1;
            if (m148584s0(4, byteChannelSequentialBase$readFloatSlow$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readFloatSlow$1.f169788l;
            ResultKt.m150695b(obj);
        }
        float fM148906c = InputPrimitivesKt.m148906c(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(4);
        return Boxing.m151436d(fM148906c);
    }

    /* JADX INFO: renamed from: X0 */
    private final Object m148521X0(Buffer buffer, int i3, Continuation continuation) throws Throwable {
        if (i3 > buffer.getLimit() - buffer.getWritePosition()) {
            throw new IllegalArgumentException(("Not enough space in the destination buffer to write " + i3 + " bytes").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("n shouldn't be negative");
        }
        if (mo148463n() != null) {
            Throwable thMo148463n = mo148463n();
            Intrinsics.m151741g(thMo148463n);
            throw thMo148463n;
        }
        if (this.readable.m148879Y() >= i3) {
            InputArraysKt.m148899d(this.readable, buffer, i3);
            Unit unit = Unit.f175455a;
            m148578l0(i3);
            return Unit.f175455a;
        }
        if (!m148569E0()) {
            Object objM148525Z0 = m148525Z0(buffer, i3, continuation);
            return objM148525Z0 == IntrinsicsKt.m151432f() ? objM148525Z0 : Unit.f175455a;
        }
        throw new EOFException("Channel is closed and not enough bytes available: required " + i3 + " but " + mo148465p() + " available");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Y0 */
    static /* synthetic */ Object m148523Y0(ByteChannelSequentialBase byteChannelSequentialBase, byte[] bArr, int i3, int i4, Continuation continuation) throws EOFException {
        ByteChannelSequentialBase$readFully$6 byteChannelSequentialBase$readFully$6;
        if (continuation instanceof ByteChannelSequentialBase$readFully$6) {
            byteChannelSequentialBase$readFully$6 = (ByteChannelSequentialBase$readFully$6) continuation;
            int i5 = byteChannelSequentialBase$readFully$6.f169798r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readFully$6.f169798r = i5 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readFully$6 = new ByteChannelSequentialBase$readFully$6(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$readFully$6 = new ByteChannelSequentialBase$readFully$6(byteChannelSequentialBase, continuation);
        }
        Object objMo148417F = byteChannelSequentialBase$readFully$6.f169796p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = byteChannelSequentialBase$readFully$6.f169798r;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = byteChannelSequentialBase$readFully$6.f169795o;
                i3 = byteChannelSequentialBase$readFully$6.f169794n;
                bArr = (byte[]) byteChannelSequentialBase$readFully$6.f169793m;
                byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readFully$6.f169792l;
                ResultKt.m150695b(objMo148417F);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo148417F);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objMo148417F);
        byteChannelSequentialBase$readFully$6.f169792l = byteChannelSequentialBase;
        byteChannelSequentialBase$readFully$6.f169793m = bArr;
        byteChannelSequentialBase$readFully$6.f169794n = i3;
        byteChannelSequentialBase$readFully$6.f169795o = i4;
        byteChannelSequentialBase$readFully$6.f169798r = 1;
        objMo148417F = byteChannelSequentialBase.mo148417F(bArr, i3, i4, byteChannelSequentialBase$readFully$6);
        if (objMo148417F == objF) {
            return objF;
        }
        int iIntValue = ((Number) objMo148417F).intValue();
        if (iIntValue == i4) {
            return Unit.f175455a;
        }
        if (iIntValue == -1) {
            throw new EOFException("Unexpected end of stream");
        }
        byteChannelSequentialBase$readFully$6.f169792l = null;
        byteChannelSequentialBase$readFully$6.f169793m = null;
        byteChannelSequentialBase$readFully$6.f169798r = 2;
        if (byteChannelSequentialBase.m148527a1(bArr, i3 + iIntValue, i4 - iIntValue, byteChannelSequentialBase$readFully$6) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Z0 */
    public final Object m148525Z0(Buffer buffer, int i3, Continuation continuation) {
        ByteChannelSequentialBase$readFullySuspend$1 byteChannelSequentialBase$readFullySuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readFullySuspend$1) {
            byteChannelSequentialBase$readFullySuspend$1 = (ByteChannelSequentialBase$readFullySuspend$1) continuation;
            int i4 = byteChannelSequentialBase$readFullySuspend$1.f169804q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readFullySuspend$1.f169804q = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readFullySuspend$1 = new ByteChannelSequentialBase$readFullySuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readFullySuspend$1 = new ByteChannelSequentialBase$readFullySuspend$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readFullySuspend$1.f169802o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$readFullySuspend$1.f169804q;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = byteChannelSequentialBase$readFullySuspend$1.f169801n;
                buffer = (Buffer) byteChannelSequentialBase$readFullySuspend$1.f169800m;
                byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readFullySuspend$1.f169799l;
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
        byteChannelSequentialBase$readFullySuspend$1.f169799l = this;
        byteChannelSequentialBase$readFullySuspend$1.f169800m = buffer;
        byteChannelSequentialBase$readFullySuspend$1.f169801n = i3;
        byteChannelSequentialBase$readFullySuspend$1.f169804q = 1;
        if (m148584s0(i3, byteChannelSequentialBase$readFullySuspend$1) == objF) {
            return objF;
        }
        byteChannelSequentialBase = this;
        byteChannelSequentialBase$readFullySuspend$1.f169799l = null;
        byteChannelSequentialBase$readFullySuspend$1.f169800m = null;
        byteChannelSequentialBase$readFullySuspend$1.f169804q = 2;
        if (byteChannelSequentialBase.m148521X0(buffer, i3, byteChannelSequentialBase$readFullySuspend$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0065 -> B:12:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a1 */
    public final java.lang.Object m148527a1(byte[] r8, int r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof io.ktor.utils.p391io.ByteChannelSequentialBase$readFullySuspend$2
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2 r0 = (io.ktor.utils.p391io.ByteChannelSequentialBase$readFullySuspend$2) r0
            int r1 = r0.f169812s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169812s = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f169810q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169812s
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            int r8 = r0.f169809p
            int r9 = r0.f169808o
            int r10 = r0.f169807n
            java.lang.Object r2 = r0.f169806m
            byte[] r2 = (byte[]) r2
            java.lang.Object r4 = r0.f169805l
            io.ktor.utils.io.ByteChannelSequentialBase r4 = (io.ktor.utils.p391io.ByteChannelSequentialBase) r4
            kotlin.ResultKt.m150695b(r11)
            r6 = r0
            r0 = r9
            r9 = r2
        L39:
            r2 = r6
            goto L69
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            kotlin.ResultKt.m150695b(r11)
            r11 = 0
            r4 = r7
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = 0
        L4c:
            if (r8 >= r11) goto L7e
            int r2 = r10 + r8
            int r5 = r11 - r8
            r0.f169805l = r4
            r0.f169806m = r9
            r0.f169807n = r10
            r0.f169808o = r11
            r0.f169809p = r8
            r0.f169812s = r3
            java.lang.Object r2 = r4.mo148417F(r9, r2, r5, r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r6 = r0
            r0 = r11
            r11 = r2
            goto L39
        L69:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r5 = -1
            if (r11 == r5) goto L76
            int r8 = r8 + r11
            r11 = r0
            r0 = r2
            goto L4c
        L76:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r9 = "Unexpected end of stream"
            r8.<init>(r9)
            throw r8
        L7e:
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialBase.m148527a1(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: b1 */
    static /* synthetic */ Object m148529b1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148880Z(4)) {
            return byteChannelSequentialBase.m148531c1(continuation);
        }
        int iM148908e = InputPrimitivesKt.m148908e(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(4);
        return Boxing.m151437e(iM148908e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c1 */
    public final Object m148531c1(Continuation continuation) {
        ByteChannelSequentialBase$readIntSlow$1 byteChannelSequentialBase$readIntSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readIntSlow$1) {
            byteChannelSequentialBase$readIntSlow$1 = (ByteChannelSequentialBase$readIntSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readIntSlow$1.f169816o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readIntSlow$1.f169816o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readIntSlow$1 = new ByteChannelSequentialBase$readIntSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readIntSlow$1 = new ByteChannelSequentialBase$readIntSlow$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readIntSlow$1.f169814m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readIntSlow$1.f169816o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$readIntSlow$1.f169813l = this;
            byteChannelSequentialBase$readIntSlow$1.f169816o = 1;
            if (m148584s0(4, byteChannelSequentialBase$readIntSlow$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readIntSlow$1.f169813l;
            ResultKt.m150695b(obj);
        }
        int iM148908e = InputPrimitivesKt.m148908e(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(4);
        return Boxing.m151437e(iM148908e);
    }

    /* JADX INFO: renamed from: d1 */
    static /* synthetic */ Object m148533d1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148880Z(8)) {
            return byteChannelSequentialBase.m148535e1(continuation);
        }
        long jM148910g = InputPrimitivesKt.m148910g(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(8);
        return Boxing.m151438f(jM148910g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e1 */
    public final Object m148535e1(Continuation continuation) {
        ByteChannelSequentialBase$readLongSlow$1 byteChannelSequentialBase$readLongSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readLongSlow$1) {
            byteChannelSequentialBase$readLongSlow$1 = (ByteChannelSequentialBase$readLongSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readLongSlow$1.f169820o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readLongSlow$1.f169820o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readLongSlow$1 = new ByteChannelSequentialBase$readLongSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readLongSlow$1 = new ByteChannelSequentialBase$readLongSlow$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readLongSlow$1.f169818m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readLongSlow$1.f169820o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$readLongSlow$1.f169817l = this;
            byteChannelSequentialBase$readLongSlow$1.f169820o = 1;
            if (m148584s0(8, byteChannelSequentialBase$readLongSlow$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readLongSlow$1.f169817l;
            ResultKt.m150695b(obj);
        }
        long jM148910g = InputPrimitivesKt.m148910g(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(8);
        return Boxing.m151438f(jM148910g);
    }

    /* JADX INFO: renamed from: f1 */
    static /* synthetic */ Object m148537f1(ByteChannelSequentialBase byteChannelSequentialBase, int i3, Continuation continuation) throws Throwable {
        m148557u0(byteChannelSequentialBase, i3, null, 2, null);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        int iMin = (int) Math.min(i3, byteChannelSequentialBase.readable.m148879Y());
        int i4 = i3 - iMin;
        bytePacketBuilder.m148925Z(byteChannelSequentialBase.readable, iMin);
        byteChannelSequentialBase.m148578l0(iMin);
        byteChannelSequentialBase.m148556t0(i4, bytePacketBuilder);
        return i4 > 0 ? byteChannelSequentialBase.m148539g1(bytePacketBuilder, i4, continuation) : bytePacketBuilder.m148827r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g1 */
    public final Object m148539g1(BytePacketBuilder bytePacketBuilder, int i3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$readPacketSuspend$1 byteChannelSequentialBase$readPacketSuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readPacketSuspend$1) {
            byteChannelSequentialBase$readPacketSuspend$1 = (ByteChannelSequentialBase$readPacketSuspend$1) continuation;
            int i4 = byteChannelSequentialBase$readPacketSuspend$1.f169826q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readPacketSuspend$1.f169826q = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readPacketSuspend$1 = new ByteChannelSequentialBase$readPacketSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readPacketSuspend$1 = new ByteChannelSequentialBase$readPacketSuspend$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readPacketSuspend$1.f169824o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$readPacketSuspend$1.f169826q;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = byteChannelSequentialBase$readPacketSuspend$1.f169823n;
            BytePacketBuilder bytePacketBuilder2 = (BytePacketBuilder) byteChannelSequentialBase$readPacketSuspend$1.f169822m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readPacketSuspend$1.f169821l;
            ResultKt.m150695b(obj);
            i3 = i6;
            bytePacketBuilder = bytePacketBuilder2;
        }
        while (i3 > 0) {
            int iMin = (int) Math.min(i3, byteChannelSequentialBase.readable.m148879Y());
            i3 -= iMin;
            bytePacketBuilder.m148925Z(byteChannelSequentialBase.readable, iMin);
            byteChannelSequentialBase.m148578l0(iMin);
            byteChannelSequentialBase.m148556t0(i3, bytePacketBuilder);
            if (i3 > 0) {
                byteChannelSequentialBase$readPacketSuspend$1.f169821l = byteChannelSequentialBase;
                byteChannelSequentialBase$readPacketSuspend$1.f169822m = bytePacketBuilder;
                byteChannelSequentialBase$readPacketSuspend$1.f169823n = i3;
                byteChannelSequentialBase$readPacketSuspend$1.f169826q = 1;
                if (byteChannelSequentialBase.m148584s0(1, byteChannelSequentialBase$readPacketSuspend$1) == objF) {
                    return objF;
                }
            }
        }
        byteChannelSequentialBase.m148556t0(i3, bytePacketBuilder);
        return bytePacketBuilder.m148827r0();
    }

    /* JADX INFO: renamed from: h1 */
    static /* synthetic */ Object m148541h1(ByteChannelSequentialBase byteChannelSequentialBase, long j3, Continuation continuation) throws Throwable {
        byteChannelSequentialBase.m148566z0();
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        long jMin = Math.min(j3, byteChannelSequentialBase.readable.m148879Y());
        bytePacketBuilder.m148928b0(byteChannelSequentialBase.readable, jMin);
        byteChannelSequentialBase.m148578l0((int) jMin);
        if (j3 - ((long) bytePacketBuilder.m148828s0()) != 0 && !byteChannelSequentialBase.mo148439U()) {
            return byteChannelSequentialBase.m148543i1(bytePacketBuilder, j3, continuation);
        }
        byteChannelSequentialBase.m148492A0(bytePacketBuilder);
        return bytePacketBuilder.m148827r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i1 */
    public final Object m148543i1(BytePacketBuilder bytePacketBuilder, long j3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$readRemainingSuspend$1 byteChannelSequentialBase$readRemainingSuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readRemainingSuspend$1) {
            byteChannelSequentialBase$readRemainingSuspend$1 = (ByteChannelSequentialBase$readRemainingSuspend$1) continuation;
            int i3 = byteChannelSequentialBase$readRemainingSuspend$1.f169832q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readRemainingSuspend$1.f169832q = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readRemainingSuspend$1 = new ByteChannelSequentialBase$readRemainingSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readRemainingSuspend$1 = new ByteChannelSequentialBase$readRemainingSuspend$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readRemainingSuspend$1.f169830o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readRemainingSuspend$1.f169832q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = byteChannelSequentialBase$readRemainingSuspend$1.f169829n;
            BytePacketBuilder bytePacketBuilder2 = (BytePacketBuilder) byteChannelSequentialBase$readRemainingSuspend$1.f169828m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readRemainingSuspend$1.f169827l;
            ResultKt.m150695b(obj);
            bytePacketBuilder = bytePacketBuilder2;
            j3 = j4;
        }
        while (bytePacketBuilder.m148828s0() < j3) {
            long jMin = Math.min(j3 - ((long) bytePacketBuilder.m148828s0()), byteChannelSequentialBase.readable.m148879Y());
            bytePacketBuilder.m148928b0(byteChannelSequentialBase.readable, jMin);
            byteChannelSequentialBase.m148578l0((int) jMin);
            byteChannelSequentialBase.m148492A0(bytePacketBuilder);
            if (byteChannelSequentialBase.mo148439U() || bytePacketBuilder.m148828s0() == ((int) j3)) {
                break;
            }
            byteChannelSequentialBase$readRemainingSuspend$1.f169827l = byteChannelSequentialBase;
            byteChannelSequentialBase$readRemainingSuspend$1.f169828m = bytePacketBuilder;
            byteChannelSequentialBase$readRemainingSuspend$1.f169829n = j3;
            byteChannelSequentialBase$readRemainingSuspend$1.f169832q = 1;
            if (byteChannelSequentialBase.m148584s0(1, byteChannelSequentialBase$readRemainingSuspend$1) == objF) {
                return objF;
            }
        }
        byteChannelSequentialBase.m148492A0(bytePacketBuilder);
        return bytePacketBuilder.m148827r0();
    }

    /* JADX INFO: renamed from: j0 */
    private final void m148544j0(int count) {
        if (count < 0) {
            throw new IllegalArgumentException(("Can't read negative amount of bytes: " + count).toString());
        }
        int i3 = -count;
        this.channelSize.m158228d(i3);
        this._totalBytesRead.m158233a(count);
        this._availableForRead.m158228d(i3);
        if (this.channelSize.getValue() < 0) {
            throw new IllegalStateException(("Readable bytes count is negative: " + mo148465p() + ", " + count + " in " + this).toString());
        }
        if (mo148465p() >= 0) {
            return;
        }
        throw new IllegalStateException(("Readable bytes count is negative: " + mo148465p() + ", " + count + " in " + this).toString());
    }

    /* JADX INFO: renamed from: j1 */
    static /* synthetic */ Object m148545j1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        if (!byteChannelSequentialBase.readable.m148880Z(2)) {
            return byteChannelSequentialBase.m148547k1(continuation);
        }
        short sM148912i = InputPrimitivesKt.m148912i(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(2);
        return Boxing.m151439g(sM148912i);
    }

    /* JADX INFO: renamed from: k0 */
    private final void m148546k0(int count) {
        if (count < 0) {
            throw new IllegalArgumentException(("Can't write negative amount of bytes: " + count).toString());
        }
        this.channelSize.m158228d(count);
        this._totalBytesWritten.m158233a(count);
        if (this.channelSize.getValue() >= 0) {
            return;
        }
        throw new IllegalStateException(("Readable bytes count is negative: " + this.channelSize.getValue() + ", " + count + " in " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k1 */
    public final Object m148547k1(Continuation continuation) {
        ByteChannelSequentialBase$readShortSlow$1 byteChannelSequentialBase$readShortSlow$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readShortSlow$1) {
            byteChannelSequentialBase$readShortSlow$1 = (ByteChannelSequentialBase$readShortSlow$1) continuation;
            int i3 = byteChannelSequentialBase$readShortSlow$1.f169836o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readShortSlow$1.f169836o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readShortSlow$1 = new ByteChannelSequentialBase$readShortSlow$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readShortSlow$1 = new ByteChannelSequentialBase$readShortSlow$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readShortSlow$1.f169834m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readShortSlow$1.f169836o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$readShortSlow$1.f169833l = this;
            byteChannelSequentialBase$readShortSlow$1.f169836o = 1;
            if (m148584s0(2, byteChannelSequentialBase$readShortSlow$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readShortSlow$1.f169833l;
            ResultKt.m150695b(obj);
        }
        short sM148912i = InputPrimitivesKt.m148912i(byteChannelSequentialBase.readable);
        byteChannelSequentialBase.m148578l0(2);
        return Boxing.m151439g(sM148912i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.ktor.utils.io.ByteChannelSequentialBase, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.ktor.utils.io.ByteChannelSequentialBase] */
    /* JADX WARN: Type inference failed for: r4v2, types: [io.ktor.utils.io.ByteChannelSequentialBase] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX INFO: renamed from: m1 */
    static /* synthetic */ Object m148548m1(ByteChannelSequentialBase byteChannelSequentialBase, Function2 function2, Continuation continuation) {
        ByteChannelSequentialBase$readSuspendableSession$1 byteChannelSequentialBase$readSuspendableSession$1;
        ?? r4;
        if (continuation instanceof ByteChannelSequentialBase$readSuspendableSession$1) {
            byteChannelSequentialBase$readSuspendableSession$1 = (ByteChannelSequentialBase$readSuspendableSession$1) continuation;
            int i3 = byteChannelSequentialBase$readSuspendableSession$1.f169840o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readSuspendableSession$1.f169840o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readSuspendableSession$1 = new ByteChannelSequentialBase$readSuspendableSession$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$readSuspendableSession$1 = new ByteChannelSequentialBase$readSuspendableSession$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$readSuspendableSession$1.f169838m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readSuspendableSession$1.f169840o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                byteChannelSequentialBase$readSuspendableSession$1.f169837l = byteChannelSequentialBase;
                byteChannelSequentialBase$readSuspendableSession$1.f169840o = 1;
                Object objInvoke = function2.invoke(byteChannelSequentialBase, byteChannelSequentialBase$readSuspendableSession$1);
                r4 = byteChannelSequentialBase;
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ByteChannelSequentialBase byteChannelSequentialBase2 = (ByteChannelSequentialBase) byteChannelSequentialBase$readSuspendableSession$1.f169837l;
                ResultKt.m150695b(obj);
                r4 = byteChannelSequentialBase2;
            }
            r4.m148558v0();
            byteChannelSequentialBase = Unit.f175455a;
            return byteChannelSequentialBase;
        } catch (Throwable th) {
            byteChannelSequentialBase.m148558v0();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n0 */
    static /* synthetic */ Object m148549n0(ByteChannelSequentialBase byteChannelSequentialBase, int i3, Continuation continuation) {
        if (i3 < 0) {
            throw new IllegalArgumentException(("atLeast parameter shouldn't be negative: " + i3).toString());
        }
        long j3 = i3;
        if (j3 <= 4088) {
            byteChannelSequentialBase.m148558v0();
            if (i3 == 0) {
                return Boxing.m151433a(!byteChannelSequentialBase.mo148439U());
            }
            return byteChannelSequentialBase.readable.m148879Y() >= j3 ? Boxing.m151433a(true) : byteChannelSequentialBase.m148584s0(i3, continuation);
        }
        throw new IllegalArgumentException(("atLeast parameter shouldn't be larger than max buffer size of 4088: " + i3).toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n1 */
    static /* synthetic */ Object m148550n1(ByteChannelSequentialBase byteChannelSequentialBase, int i3, Continuation continuation) {
        ByteChannelSequentialBase$readUTF8Line$1 byteChannelSequentialBase$readUTF8Line$1;
        StringBuilder sb;
        if (continuation instanceof ByteChannelSequentialBase$readUTF8Line$1) {
            byteChannelSequentialBase$readUTF8Line$1 = (ByteChannelSequentialBase$readUTF8Line$1) continuation;
            int i4 = byteChannelSequentialBase$readUTF8Line$1.f169844o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readUTF8Line$1.f169844o = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readUTF8Line$1 = new ByteChannelSequentialBase$readUTF8Line$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$readUTF8Line$1 = new ByteChannelSequentialBase$readUTF8Line$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$readUTF8Line$1.f169842m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$readUTF8Line$1.f169844o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            StringBuilder sb2 = new StringBuilder();
            byteChannelSequentialBase$readUTF8Line$1.f169841l = sb2;
            byteChannelSequentialBase$readUTF8Line$1.f169844o = 1;
            Object objMo148415D = byteChannelSequentialBase.mo148415D(sb2, i3, byteChannelSequentialBase$readUTF8Line$1);
            if (objMo148415D == objF) {
                return objF;
            }
            obj = objMo148415D;
            sb = sb2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb = (StringBuilder) byteChannelSequentialBase$readUTF8Line$1.f169841l;
            ResultKt.m150695b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    static /* synthetic */ Object m148551o1(final ByteChannelSequentialBase byteChannelSequentialBase, Appendable appendable, int i3, Continuation continuation) throws Throwable {
        if (!byteChannelSequentialBase.mo148439U()) {
            return UTF8Kt.m149018b(appendable, i3, new ByteChannelSequentialBase$readUTF8LineTo$2(byteChannelSequentialBase, null), new Function1<Integer, Unit>() { // from class: io.ktor.utils.io.ByteChannelSequentialBase$readUTF8LineTo$3
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m148592b(int i4) {
                    this.f169848g.m148578l0(i4);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m148592b(((Number) obj).intValue());
                    return Unit.f175455a;
                }
            }, continuation);
        }
        Throwable thMo148463n = byteChannelSequentialBase.mo148463n();
        if (thMo148463n == null) {
            return Boxing.m151433a(false);
        }
        throw thMo148463n;
    }

    /* JADX INFO: renamed from: p1 */
    private final ChunkBuffer m148552p1(int atLeast) {
        if (this.readable.m148892w()) {
            m148572K0();
        }
        ChunkBuffer chunkBufferM148888l0 = this.readable.m148888l0(atLeast);
        if (chunkBufferM148888l0 == null) {
            m148555r1(ChunkBuffer.INSTANCE.m148993a());
            m148554q1(0);
        } else {
            m148555r1(chunkBufferM148888l0);
            m148554q1(chunkBufferM148888l0.getWritePosition() - chunkBufferM148888l0.getReadPosition());
        }
        return chunkBufferM148888l0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q0 */
    static /* synthetic */ Object m148553q0(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$awaitFreeSpace$1 byteChannelSequentialBase$awaitFreeSpace$1;
        if (continuation instanceof ByteChannelSequentialBase$awaitFreeSpace$1) {
            byteChannelSequentialBase$awaitFreeSpace$1 = (ByteChannelSequentialBase$awaitFreeSpace$1) continuation;
            int i3 = byteChannelSequentialBase$awaitFreeSpace$1.f169739o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$awaitFreeSpace$1.f169739o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$awaitFreeSpace$1 = new ByteChannelSequentialBase$awaitFreeSpace$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$awaitFreeSpace$1 = new ByteChannelSequentialBase$awaitFreeSpace$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$awaitFreeSpace$1.f169737m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$awaitFreeSpace$1.f169739o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase.flush();
            byteChannelSequentialBase$awaitFreeSpace$1.f169736l = byteChannelSequentialBase;
            byteChannelSequentialBase$awaitFreeSpace$1.f169739o = 1;
            if (byteChannelSequentialBase.m148582p0(1, byteChannelSequentialBase$awaitFreeSpace$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$awaitFreeSpace$1.f169736l;
            ResultKt.m150695b(obj);
        }
        byteChannelSequentialBase.m148564y0();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: q1 */
    private final void m148554q1(int i3) {
        this.lastReadAvailable.m158232h(i3);
    }

    /* JADX INFO: renamed from: r1 */
    private final void m148555r1(ChunkBuffer chunkBuffer) {
        this.lastReadView.m158240d(chunkBuffer);
    }

    /* JADX INFO: renamed from: t0 */
    private final void m148556t0(int remaining, BytePacketBuilder closeable) throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            if (closeable == null) {
                throw thMo148463n;
            }
            closeable.close();
            throw thMo148463n;
        }
        if (!m148569E0() || mo148465p() >= remaining) {
            return;
        }
        if (closeable != null) {
            closeable.close();
        }
        throw new EOFException(remaining + " bytes required but EOF reached");
    }

    /* JADX INFO: renamed from: u0 */
    static /* synthetic */ void m148557u0(ByteChannelSequentialBase byteChannelSequentialBase, int i3, BytePacketBuilder bytePacketBuilder, int i4, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkClosed");
        }
        if ((i4 & 2) != 0) {
            bytePacketBuilder = null;
        }
        byteChannelSequentialBase.m148556t0(i3, bytePacketBuilder);
    }

    /* JADX INFO: renamed from: v0 */
    private final void m148558v0() {
        ChunkBuffer chunkBufferM148502G0 = m148502G0();
        int iM148500F0 = m148500F0() - (chunkBufferM148502G0.getWritePosition() - chunkBufferM148502G0.getReadPosition());
        if (m148502G0() != Buffer.INSTANCE.m148777a()) {
            UnsafeKt.m149029a(this.readable, m148502G0());
        }
        if (iM148500F0 > 0) {
            m148578l0(iM148500F0);
        }
        m148554q1(0);
        m148555r1(ChunkBuffer.INSTANCE.m148993a());
    }

    /* JADX INFO: renamed from: v1 */
    static /* synthetic */ Object m148559v1(ByteChannelSequentialBase byteChannelSequentialBase, ChunkBuffer chunkBuffer, Continuation continuation) throws Throwable {
        int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
        if (writePosition == 0) {
            return Boxing.m151437e(0);
        }
        int iMin = Math.min(writePosition, byteChannelSequentialBase.m148568D0());
        if (iMin == 0) {
            return byteChannelSequentialBase.m148563x1(chunkBuffer, continuation);
        }
        OutputKt.m148941a(byteChannelSequentialBase.writable, chunkBuffer, iMin);
        byteChannelSequentialBase.m148580m0(iMin);
        return Boxing.m151437e(iMin);
    }

    /* JADX INFO: renamed from: w0 */
    static /* synthetic */ Object m148560w0(ByteChannelSequentialBase byteChannelSequentialBase, long j3, Continuation continuation) throws Throwable {
        long jM148885i = byteChannelSequentialBase.readable.m148885i(j3);
        byteChannelSequentialBase.m148578l0((int) jM148885i);
        if (jM148885i != j3 && !byteChannelSequentialBase.mo148439U()) {
            return byteChannelSequentialBase.m148562x0(j3, jM148885i, continuation);
        }
        byteChannelSequentialBase.m148566z0();
        return Boxing.m151438f(jM148885i);
    }

    /* JADX INFO: renamed from: w1 */
    static /* synthetic */ Object m148561w1(ByteChannelSequentialBase byteChannelSequentialBase, byte[] bArr, int i3, int i4, Continuation continuation) throws Throwable {
        if (i4 == 0) {
            return Boxing.m151437e(0);
        }
        int iMin = Math.min(i4, byteChannelSequentialBase.m148568D0());
        if (iMin == 0) {
            return byteChannelSequentialBase.m148565y1(bArr, i3, i4, continuation);
        }
        OutputKt.m148942b(byteChannelSequentialBase.writable, bArr, i3, iMin);
        byteChannelSequentialBase.m148580m0(iMin);
        return Boxing.m151437e(iMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r2.mo148439U() == false) goto L15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m148562x0(long j3, long j4, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$discardSuspend$1 byteChannelSequentialBase$discardSuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$discardSuspend$1) {
            byteChannelSequentialBase$discardSuspend$1 = (ByteChannelSequentialBase$discardSuspend$1) continuation;
            int i3 = byteChannelSequentialBase$discardSuspend$1.f169751q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$discardSuspend$1.f169751q = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$discardSuspend$1 = new ByteChannelSequentialBase$discardSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$discardSuspend$1 = new ByteChannelSequentialBase$discardSuspend$1(this, continuation);
        }
        Object objMo148576b = byteChannelSequentialBase$discardSuspend$1.f169749o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$discardSuspend$1.f169751q;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148576b);
            byteChannelSequentialBase = this;
            byteChannelSequentialBase$discardSuspend$1.f169746l = byteChannelSequentialBase;
            byteChannelSequentialBase$discardSuspend$1.f169747m = j3;
            byteChannelSequentialBase$discardSuspend$1.f169748n = j4;
            byteChannelSequentialBase$discardSuspend$1.f169751q = 1;
            objMo148576b = byteChannelSequentialBase.mo148576b(1, byteChannelSequentialBase$discardSuspend$1);
            if (objMo148576b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = byteChannelSequentialBase$discardSuspend$1.f169748n;
            long j6 = byteChannelSequentialBase$discardSuspend$1.f169747m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$discardSuspend$1.f169746l;
            ResultKt.m150695b(objMo148576b);
            j3 = j6;
            j4 = j5;
        }
        if (((Boolean) objMo148576b).booleanValue()) {
            long jM148885i = byteChannelSequentialBase.readable.m148885i(j3 - j4);
            byteChannelSequentialBase.m148578l0((int) jM148885i);
            j4 += jM148885i;
            if (j4 < j3) {
            }
        }
        byteChannelSequentialBase.m148566z0();
        return Boxing.m151438f(j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x1 */
    public final Object m148563x1(ChunkBuffer chunkBuffer, Continuation continuation) {
        ByteChannelSequentialBase$writeAvailableSuspend$1 byteChannelSequentialBase$writeAvailableSuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$writeAvailableSuspend$1) {
            byteChannelSequentialBase$writeAvailableSuspend$1 = (ByteChannelSequentialBase$writeAvailableSuspend$1) continuation;
            int i3 = byteChannelSequentialBase$writeAvailableSuspend$1.f169853p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeAvailableSuspend$1.f169853p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeAvailableSuspend$1 = new ByteChannelSequentialBase$writeAvailableSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$writeAvailableSuspend$1 = new ByteChannelSequentialBase$writeAvailableSuspend$1(this, continuation);
        }
        Object objM148586t1 = byteChannelSequentialBase$writeAvailableSuspend$1.f169851n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeAvailableSuspend$1.f169853p;
        if (i4 != 0) {
            if (i4 == 1) {
                chunkBuffer = (ChunkBuffer) byteChannelSequentialBase$writeAvailableSuspend$1.f169850m;
                byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeAvailableSuspend$1.f169849l;
                ResultKt.m150695b(objM148586t1);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148586t1);
            }
        }
        ResultKt.m150695b(objM148586t1);
        byteChannelSequentialBase$writeAvailableSuspend$1.f169849l = this;
        byteChannelSequentialBase$writeAvailableSuspend$1.f169850m = chunkBuffer;
        byteChannelSequentialBase$writeAvailableSuspend$1.f169853p = 1;
        if (m148582p0(1, byteChannelSequentialBase$writeAvailableSuspend$1) == objF) {
            return objF;
        }
        byteChannelSequentialBase = this;
        byteChannelSequentialBase$writeAvailableSuspend$1.f169849l = null;
        byteChannelSequentialBase$writeAvailableSuspend$1.f169850m = null;
        byteChannelSequentialBase$writeAvailableSuspend$1.f169853p = 2;
        objM148586t1 = byteChannelSequentialBase.m148586t1(chunkBuffer, byteChannelSequentialBase$writeAvailableSuspend$1);
        return objM148586t1 == objF ? objF : objM148586t1;
    }

    /* JADX INFO: renamed from: y0 */
    private final void m148564y0() throws Throwable {
        if (m148569E0()) {
            Throwable thMo148463n = mo148463n();
            if (thMo148463n != null) {
                throw thMo148463n;
            }
            throw new ClosedWriteChannelException("Channel " + this + " is already closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y1 */
    public final Object m148565y1(byte[] bArr, int i3, int i4, Continuation continuation) {
        ByteChannelSequentialBase$writeAvailableSuspend$2 byteChannelSequentialBase$writeAvailableSuspend$2;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$writeAvailableSuspend$2) {
            byteChannelSequentialBase$writeAvailableSuspend$2 = (ByteChannelSequentialBase$writeAvailableSuspend$2) continuation;
            int i5 = byteChannelSequentialBase$writeAvailableSuspend$2.f169860r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeAvailableSuspend$2.f169860r = i5 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeAvailableSuspend$2 = new ByteChannelSequentialBase$writeAvailableSuspend$2(this, continuation);
            }
        } else {
            byteChannelSequentialBase$writeAvailableSuspend$2 = new ByteChannelSequentialBase$writeAvailableSuspend$2(this, continuation);
        }
        Object objM148587u1 = byteChannelSequentialBase$writeAvailableSuspend$2.f169858p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = byteChannelSequentialBase$writeAvailableSuspend$2.f169860r;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = byteChannelSequentialBase$writeAvailableSuspend$2.f169857o;
                i3 = byteChannelSequentialBase$writeAvailableSuspend$2.f169856n;
                bArr = (byte[]) byteChannelSequentialBase$writeAvailableSuspend$2.f169855m;
                byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeAvailableSuspend$2.f169854l;
                ResultKt.m150695b(objM148587u1);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148587u1);
            }
        }
        ResultKt.m150695b(objM148587u1);
        byteChannelSequentialBase$writeAvailableSuspend$2.f169854l = this;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169855m = bArr;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169856n = i3;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169857o = i4;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169860r = 1;
        if (m148582p0(1, byteChannelSequentialBase$writeAvailableSuspend$2) == objF) {
            return objF;
        }
        byteChannelSequentialBase = this;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169854l = null;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169855m = null;
        byteChannelSequentialBase$writeAvailableSuspend$2.f169860r = 2;
        objM148587u1 = byteChannelSequentialBase.m148587u1(bArr, i3, i4, byteChannelSequentialBase$writeAvailableSuspend$2);
        return objM148587u1 == objF ? objF : objM148587u1;
    }

    /* JADX INFO: renamed from: z0 */
    private final void m148566z0() throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            throw thMo148463n;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z1 */
    static /* synthetic */ Object m148567z1(ByteChannelSequentialBase byteChannelSequentialBase, byte b3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$writeByte$1 byteChannelSequentialBase$writeByte$1;
        if (continuation instanceof ByteChannelSequentialBase$writeByte$1) {
            byteChannelSequentialBase$writeByte$1 = (ByteChannelSequentialBase$writeByte$1) continuation;
            int i3 = byteChannelSequentialBase$writeByte$1.f169865p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$writeByte$1.f169865p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$writeByte$1 = new ByteChannelSequentialBase$writeByte$1(byteChannelSequentialBase, continuation);
            }
        } else {
            byteChannelSequentialBase$writeByte$1 = new ByteChannelSequentialBase$writeByte$1(byteChannelSequentialBase, continuation);
        }
        Object obj = byteChannelSequentialBase$writeByte$1.f169863n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$writeByte$1.f169865p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase$writeByte$1.f169861l = byteChannelSequentialBase;
            byteChannelSequentialBase$writeByte$1.f169862m = b3;
            byteChannelSequentialBase$writeByte$1.f169865p = 1;
            if (byteChannelSequentialBase.m148582p0(1, byteChannelSequentialBase$writeByte$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b3 = byteChannelSequentialBase$writeByte$1.f169862m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$writeByte$1.f169861l;
            ResultKt.m150695b(obj);
        }
        byteChannelSequentialBase.writable.m148922K(b3);
        byteChannelSequentialBase.m148580m0(1);
        return Unit.f175455a;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: A */
    public Object mo148412A(ChunkBuffer chunkBuffer, Continuation continuation) {
        return m148508M0(this, chunkBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: B */
    public Object mo148413B(long j3, Continuation continuation) {
        return m148541h1(this, j3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: C */
    public Object mo148414C(Continuation continuation) {
        return m148514T0(this, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: D */
    public Object mo148415D(Appendable appendable, int i3, Continuation continuation) {
        return m148551o1(this, appendable, i3, continuation);
    }

    /* JADX INFO: renamed from: D0 */
    public int m148568D0() {
        return Math.max(0, 4088 - this.channelSize.getValue());
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: E */
    public Object mo148416E(byte b3, Continuation continuation) {
        return m148567z1(this, b3, continuation);
    }

    /* JADX INFO: renamed from: E0 */
    protected final boolean m148569E0() {
        return this._closed.getValue() != null;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: F */
    public Object mo148417F(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148509N0(this, bArr, i3, i4, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: G */
    public Object mo148418G(Continuation continuation) {
        return m148533d1(this, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: H */
    public Object mo148419H(Function2 function2, Continuation continuation) {
        return m148507J1(this, function2, continuation);
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    protected final ByteReadPacket getReadable() {
        return this.readable;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: I */
    public Object mo148420I(Continuation continuation) {
        return m148545j1(this, continuation);
    }

    /* JADX INFO: renamed from: I0, reason: from getter */
    protected final BytePacketBuilder getWritable() {
        return this.writable;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: J */
    public Object mo148421J(long j3, Continuation continuation) {
        return m148503G1(this, j3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: K */
    public Object mo148423K(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148498D1(this, bArr, i3, i4, continuation);
    }

    /* JADX INFO: renamed from: K0 */
    protected final void m148572K0() {
        synchronized (this.flushMutex) {
            UnsafeKt.m149033e(this.readable, this.flushBuffer);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L0 */
    public final Object m148573L0(Buffer buffer, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$readAvailable$2 byteChannelSequentialBase$readAvailable$2;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$readAvailable$2) {
            byteChannelSequentialBase$readAvailable$2 = (ByteChannelSequentialBase$readAvailable$2) continuation;
            int i3 = byteChannelSequentialBase$readAvailable$2.f169768p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$readAvailable$2.f169768p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$readAvailable$2 = new ByteChannelSequentialBase$readAvailable$2(this, continuation);
            }
        } else {
            byteChannelSequentialBase$readAvailable$2 = new ByteChannelSequentialBase$readAvailable$2(this, continuation);
        }
        Object obj = byteChannelSequentialBase$readAvailable$2.f169766n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$readAvailable$2.f169768p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Throwable thMo148463n = mo148463n();
            if (thMo148463n != null) {
                throw thMo148463n;
            }
            if (m148569E0() && mo148465p() == 0) {
                return Boxing.m151437e(-1);
            }
            if (buffer.getLimit() - buffer.getWritePosition() == 0) {
                return Boxing.m151437e(0);
            }
            if (mo148465p() == 0) {
                byteChannelSequentialBase$readAvailable$2.f169764l = this;
                byteChannelSequentialBase$readAvailable$2.f169765m = buffer;
                byteChannelSequentialBase$readAvailable$2.f169768p = 1;
                if (m148584s0(1, byteChannelSequentialBase$readAvailable$2) == objF) {
                    return objF;
                }
            }
            byteChannelSequentialBase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            buffer = (Buffer) byteChannelSequentialBase$readAvailable$2.f169765m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$readAvailable$2.f169764l;
            ResultKt.m150695b(obj);
        }
        if (!byteChannelSequentialBase.readable.m148883e()) {
            byteChannelSequentialBase.m148572K0();
        }
        int iMin = (int) Math.min(buffer.getLimit() - buffer.getWritePosition(), byteChannelSequentialBase.readable.m148879Y());
        InputArraysKt.m148899d(byteChannelSequentialBase.readable, buffer, iMin);
        byteChannelSequentialBase.m148578l0(iMin);
        return Boxing.m151437e(iMin);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: M */
    public Object mo148426M(ByteBuffer byteBuffer, int i3, int i4, Continuation continuation) {
        return m148499E1(this, byteBuffer, i3, i4, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: O */
    public long getTotalBytesRead() {
        return this._totalBytesRead.getValue();
    }

    /* JADX INFO: renamed from: O0 */
    public Object m148574O0(Continuation continuation) {
        return m148510P0(this, continuation);
    }

    @Override // io.ktor.utils.p391io.HasWriteSession
    /* JADX INFO: renamed from: P */
    public WriterSuspendSession mo148432P() {
        return new WriterSuspendSession() { // from class: io.ktor.utils.io.ByteChannelSequentialBase$beginWriteSession$1
            @Override // io.ktor.utils.p391io.WriterSession
            /* JADX INFO: renamed from: a */
            public ChunkBuffer mo148588a(int min) {
                if (this.f169745a.m148568D0() == 0) {
                    return null;
                }
                return this.f169745a.getWritable().m148938w(min);
            }

            @Override // io.ktor.utils.p391io.WriterSession
            /* JADX INFO: renamed from: b */
            public void mo148589b(int n2) throws Throwable {
                this.f169745a.getWritable().m148927b();
                this.f169745a.m148580m0(n2);
            }

            @Override // io.ktor.utils.p391io.WriterSuspendSession
            /* JADX INFO: renamed from: c */
            public Object mo148590c(int i3, Continuation continuation) {
                Object objM148582p0;
                return (this.f169745a.m148568D0() >= i3 || (objM148582p0 = this.f169745a.m148582p0(i3, continuation)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM148582p0;
            }
        };
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: Q */
    public Object mo148433Q(Buffer buffer, Continuation continuation) {
        return m148497C1(this, buffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: R */
    public Object mo148434R(int i3, Continuation continuation) {
        return m148550n1(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: S */
    public Object mo148435S(int i3, Continuation continuation) {
        return m148501F1(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.HasReadSession
    /* JADX INFO: renamed from: T */
    public void mo148437T() {
        m148558v0();
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: U */
    public boolean mo148439U() {
        return m148506J0() || (m148569E0() && this.channelSize.getValue() == 0);
    }

    @Override // io.ktor.utils.p391io.ReadSession
    /* JADX INFO: renamed from: a */
    public ChunkBuffer mo148575a(int atLeast) throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            throw thMo148463n;
        }
        m148558v0();
        return m148552p1(atLeast);
    }

    @Override // io.ktor.utils.p391io.SuspendableReadSession
    /* JADX INFO: renamed from: b */
    public Object mo148576b(int i3, Continuation continuation) {
        return m148549n0(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.HasWriteSession
    /* JADX INFO: renamed from: c */
    public void mo148446c(int written) throws Throwable {
        this.writable.m148927b();
        m148580m0(written);
    }

    @Override // io.ktor.utils.p391io.HasReadSession
    /* JADX INFO: renamed from: d */
    public SuspendableReadSession mo148448d() {
        return this;
    }

    @Override // io.ktor.utils.p391io.ReadSession
    /* JADX INFO: renamed from: e */
    public int mo148577e(int n2) throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            throw thMo148463n;
        }
        if (n2 == 0) {
            return 0;
        }
        int iM148884h = this.readable.m148884h(n2);
        m148578l0(n2);
        m148552p1(1);
        return iM148884h;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: f */
    public boolean mo148451f(Throwable cause) {
        if (!this._closed.m158237a(null, cause == null ? CloseElementKt.m148653a() : new CloseElement(cause))) {
            return false;
        }
        if (cause != null) {
            this.readable.release();
            this.writable.release();
            this.flushBuffer.release();
        } else {
            flush();
        }
        this.slot.m149036b(cause);
        return true;
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    public void flush() {
        m148494B0();
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: h */
    public Object mo148453h(short s2, Continuation continuation) {
        return m148505I1(this, s2, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: i */
    public Object mo148455i(ByteReadPacket byteReadPacket, Continuation continuation) {
        return m148504H1(this, byteReadPacket, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getAutoFlush() {
        return this.autoFlush;
    }

    /* JADX INFO: renamed from: l0 */
    protected final void m148578l0(int count) {
        m148544j0(count);
        this.slot.m149037c();
    }

    /* JADX INFO: renamed from: l1 */
    public Object m148579l1(Function2 function2, Continuation continuation) {
        return m148548m1(this, function2, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: m */
    public boolean mo148462m(Throwable cause) {
        if (mo148463n() != null || m148569E0()) {
            return false;
        }
        if (cause == null) {
            cause = new CancellationException("Channel cancelled");
        }
        return mo148451f(cause);
    }

    /* JADX INFO: renamed from: m0 */
    protected final void m148580m0(int count) throws Throwable {
        m148546k0(count);
        if (m148569E0()) {
            this.writable.release();
            m148564y0();
        }
        if (getAutoFlush() || m148568D0() == 0) {
            flush();
        }
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel, io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: n */
    public final Throwable mo148463n() {
        CloseElement closeElement = (CloseElement) this._closed.getValue();
        if (closeElement != null) {
            return closeElement.getCause();
        }
        return null;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel, io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: o */
    public boolean mo148464o() {
        return m148569E0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o0 */
    public final Object m148581o0(final int i3, Continuation continuation) {
        ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1;
        final ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1) {
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 = (ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1) continuation;
            int i4 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169726p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169726p = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 = new ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 = new ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169724n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169726p;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169723m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169722l;
            ResultKt.m150695b(obj);
        }
        while (byteChannelSequentialBase.mo148465p() < i3 && !byteChannelSequentialBase.mo148439U()) {
            AwaitingSlot awaitingSlot = byteChannelSequentialBase.slot;
            Function0<Boolean> function0 = new Function0<Boolean>() { // from class: io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(this.f169727g.mo148465p() < i3 && !this.f169727g.mo148439U());
                }
            };
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169722l = byteChannelSequentialBase;
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169723m = i3;
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1.f169726p = 1;
            if (awaitingSlot.m149038d(function0, byteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: p */
    public int mo148465p() {
        return this._availableForRead.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p0 */
    public final Object m148582p0(final int i3, Continuation continuation) {
        ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1;
        final ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1) {
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 = (ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1) continuation;
            int i4 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169733p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169733p = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 = new ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 = new ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169731n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169733p;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            byteChannelSequentialBase = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169730m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169729l;
            ResultKt.m150695b(obj);
        }
        while (byteChannelSequentialBase.m148568D0() < i3 && !byteChannelSequentialBase.m148569E0()) {
            if (!byteChannelSequentialBase.m148494B0()) {
                AwaitingSlot awaitingSlot = byteChannelSequentialBase.slot;
                Function0<Boolean> function0 = new Function0<Boolean>() { // from class: io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(this.f169734g.m148568D0() < i3 && !this.f169734g.m148569E0());
                    }
                };
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169729l = byteChannelSequentialBase;
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169730m = i3;
                byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1.f169733p = 1;
                if (awaitingSlot.m149038d(function0, byteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1) == objF) {
                    return objF;
                }
            }
        }
        return Unit.f175455a;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: q */
    public Object mo148466q(int i3, Continuation continuation) {
        return m148537f1(this, i3, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: r */
    public Object mo148467r(long j3, Continuation continuation) {
        return m148560w0(this, j3, continuation);
    }

    /* JADX INFO: renamed from: r0 */
    public final Object m148583r0(Continuation continuation) {
        return !this.readable.m148892w() ? Boxing.m151433a(true) : m148584s0(1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s0 */
    protected final Object m148584s0(int i3, Continuation continuation) throws Throwable {
        ByteChannelSequentialBase$awaitSuspend$1 byteChannelSequentialBase$awaitSuspend$1;
        ByteChannelSequentialBase byteChannelSequentialBase;
        if (continuation instanceof ByteChannelSequentialBase$awaitSuspend$1) {
            byteChannelSequentialBase$awaitSuspend$1 = (ByteChannelSequentialBase$awaitSuspend$1) continuation;
            int i4 = byteChannelSequentialBase$awaitSuspend$1.f169744p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$awaitSuspend$1.f169744p = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$awaitSuspend$1 = new ByteChannelSequentialBase$awaitSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$awaitSuspend$1 = new ByteChannelSequentialBase$awaitSuspend$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$awaitSuspend$1.f169742n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialBase$awaitSuspend$1.f169744p;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            if (i3 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            byteChannelSequentialBase$awaitSuspend$1.f169740l = this;
            byteChannelSequentialBase$awaitSuspend$1.f169741m = i3;
            byteChannelSequentialBase$awaitSuspend$1.f169744p = 1;
            if (m148581o0(i3, byteChannelSequentialBase$awaitSuspend$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialBase$awaitSuspend$1.f169741m;
            byteChannelSequentialBase = (ByteChannelSequentialBase) byteChannelSequentialBase$awaitSuspend$1.f169740l;
            ResultKt.m150695b(obj);
        }
        byteChannelSequentialBase.m148572K0();
        Throwable thMo148463n = byteChannelSequentialBase.mo148463n();
        if (thMo148463n == null) {
            return Boxing.m151433a(!byteChannelSequentialBase.mo148439U() && byteChannelSequentialBase.mo148465p() >= i3);
        }
        throw thMo148463n;
    }

    /* JADX INFO: renamed from: s1 */
    public final long m148585s1(ByteChannelSequentialBase dst, long limit) throws Throwable {
        Intrinsics.m151744j(dst, "dst");
        long jM148879Y = this.readable.m148879Y();
        if (jM148879Y > limit) {
            return 0L;
        }
        dst.writable.m148924Y(this.readable);
        int i3 = (int) jM148879Y;
        dst.m148580m0(i3);
        m148578l0(i3);
        return jM148879Y;
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: t */
    public Object mo148471t(Continuation continuation) {
        return m148529b1(this, continuation);
    }

    /* JADX INFO: renamed from: t1 */
    public Object m148586t1(ChunkBuffer chunkBuffer, Continuation continuation) {
        return m148559v1(this, chunkBuffer, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: u */
    public Object mo148472u(Continuation continuation) {
        return m148517V0(this, continuation);
    }

    /* JADX INFO: renamed from: u1 */
    public Object m148587u1(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148561w1(this, bArr, i3, i4, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: v */
    public Object mo148473v(byte[] bArr, int i3, int i4, Continuation continuation) {
        return m148523Y0(this, bArr, i3, i4, continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: w */
    public Object mo148474w(Continuation continuation) {
        return m148512R0(this, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: x */
    public final Object mo148475x(ByteBuffer byteBuffer, long j3, long j4, long j5, long j6, Continuation continuation) {
        ByteChannelSequentialBase$peekTo$1 byteChannelSequentialBase$peekTo$1;
        Ref.LongRef longRef;
        if (continuation instanceof ByteChannelSequentialBase$peekTo$1) {
            byteChannelSequentialBase$peekTo$1 = (ByteChannelSequentialBase$peekTo$1) continuation;
            int i3 = byteChannelSequentialBase$peekTo$1.f169755o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialBase$peekTo$1.f169755o = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialBase$peekTo$1 = new ByteChannelSequentialBase$peekTo$1(this, continuation);
            }
        } else {
            byteChannelSequentialBase$peekTo$1 = new ByteChannelSequentialBase$peekTo$1(this, continuation);
        }
        Object obj = byteChannelSequentialBase$peekTo$1.f169753m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialBase$peekTo$1.f169755o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            Function2 byteChannelSequentialBase$peekTo$2 = new ByteChannelSequentialBase$peekTo$2(j5, j4, longRef2, j6, byteBuffer, j3, null);
            byteChannelSequentialBase$peekTo$1.f169752l = longRef2;
            byteChannelSequentialBase$peekTo$1.f169755o = 1;
            if (m148579l1(byteChannelSequentialBase$peekTo$2, byteChannelSequentialBase$peekTo$1) == objF) {
                return objF;
            }
            longRef = longRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) byteChannelSequentialBase$peekTo$1.f169752l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151438f(longRef.f175968b);
    }
}
