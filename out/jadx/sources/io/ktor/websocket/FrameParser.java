package io.ktor.websocket;

import androidx.compose.animation.core.AbstractC0565k;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R$\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R$\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R$\u0010!\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R$\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R$\u0010.\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b\"\u0010-R(\u00101\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b&\u00100R\u0011\u00104\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b\u001f\u00103R\u0011\u00105\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u00067"}, m150671d2 = {"Lio/ktor/websocket/FrameParser;", "", "<init>", "()V", "Ljava/nio/ByteBuffer;", "bb", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Z", "l", "m", C13832nb.f102296q, "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/ktor/websocket/FrameParser$State;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "<set-?>", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "fin", "c", "h", "rsv1", "i", "rsv2", "e", "j", "rsv3", "f", "getMask", "mask", "", "g", "I", "opcode", "lastOpcode", "lengthLength", "", "J", "()J", "length", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "maskKey", "Lio/ktor/websocket/FrameType;", "()Lio/ktor/websocket/FrameType;", "frameType", "bodyReady", "State", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FrameParser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AtomicReference state = new AtomicReference(State.HEADER0);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean fin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean rsv1;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean rsv2;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean rsv3;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean mask;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int opcode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int lastOpcode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int lengthLength;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long length;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Integer maskKey;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/websocket/FrameParser$State;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum State {
        HEADER0,
        LENGTH,
        MASK_KEY,
        BODY
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f170455a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.HEADER0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.MASK_KEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.BODY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f170455a = iArr;
        }
    }

    /* JADX INFO: renamed from: k */
    private final boolean m149243k(ByteBuffer bb) {
        Object obj = this.state.get();
        Intrinsics.m151741g(obj);
        int i3 = WhenMappings.f170455a[((State) obj).ordinal()];
        if (i3 == 1) {
            return m149244l(bb);
        }
        if (i3 == 2) {
            return m149245m(bb);
        }
        if (i3 == 3) {
            return m149246n(bb);
        }
        if (i3 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l */
    private final boolean m149244l(ByteBuffer bb) {
        int i3 = 0;
        if (bb.remaining() < 2) {
            return false;
        }
        byte b3 = bb.get();
        byte b4 = bb.get();
        this.fin = (b3 & 128) != 0;
        this.rsv1 = (b3 & 64) != 0;
        this.rsv2 = (b3 & 32) != 0;
        this.rsv3 = (b3 & Ascii.DLE) != 0;
        int i4 = b3 & Ascii.f52489SI;
        if (i4 == 0) {
            i4 = this.lastOpcode;
        }
        this.opcode = i4;
        if (!m149251e().getControlFrame()) {
            this.lastOpcode = this.opcode;
        }
        boolean z2 = (b4 & 128) != 0;
        this.mask = z2;
        int i5 = b4 & Ascii.DEL;
        if (i5 == 126) {
            i3 = 2;
        } else if (i5 == 127) {
            i3 = 8;
        }
        this.lengthLength = i3;
        this.length = i3 == 0 ? i5 : 0L;
        if (i3 > 0) {
            this.state.set(State.LENGTH);
        } else if (z2) {
            this.state.set(State.MASK_KEY);
        } else {
            this.state.set(State.BODY);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m149245m(ByteBuffer bb) {
        long j3;
        int iRemaining = bb.remaining();
        int i3 = this.lengthLength;
        if (iRemaining < i3) {
            return false;
        }
        if (i3 == 2) {
            j3 = ((long) bb.getShort()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        } else {
            if (i3 != 8) {
                throw new IllegalStateException();
            }
            j3 = bb.getLong();
        }
        this.length = j3;
        this.state.set(this.mask ? State.MASK_KEY : State.BODY);
        return true;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m149246n(ByteBuffer bb) {
        if (bb.remaining() < 4) {
            return false;
        }
        this.maskKey = Integer.valueOf(bb.getInt());
        this.state.set(State.BODY);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m149247a() {
        if (!AbstractC0565k.m3758a(this.state, State.BODY, State.HEADER0)) {
            throw new IllegalStateException("It should be state BODY but it is " + this.state.get());
        }
        this.opcode = 0;
        this.length = 0L;
        this.lengthLength = 0;
        this.maskKey = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m149248b(ByteBuffer bb) {
        Intrinsics.m151744j(bb, "bb");
        if (Intrinsics.m151739e(bb.order(), ByteOrder.BIG_ENDIAN)) {
            while (m149243k(bb)) {
            }
            return;
        }
        throw new IllegalArgumentException(("Buffer order should be BIG_ENDIAN but it is " + bb.order()).toString());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m149249c() {
        return this.state.get() == State.BODY;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getFin() {
        return this.fin;
    }

    /* JADX INFO: renamed from: e */
    public final FrameType m149251e() {
        FrameType frameTypeM149264a = FrameType.INSTANCE.m149264a(this.opcode);
        if (frameTypeM149264a != null) {
            return frameTypeM149264a;
        }
        throw new IllegalStateException("Unsupported opcode " + Integer.toHexString(this.opcode));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getMaskKey() {
        return this.maskKey;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getRsv1() {
        return this.rsv1;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getRsv2() {
        return this.rsv2;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getRsv3() {
        return this.rsv3;
    }
}
