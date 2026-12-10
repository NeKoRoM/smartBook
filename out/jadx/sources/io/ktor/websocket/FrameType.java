package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/websocket/FrameType;", "", "", "controlFrame", "", "opcode", "<init>", "(Ljava/lang/String;IZI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "c", "I", "e", "()I", "Companion", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public enum FrameType {
    TEXT(false, 1),
    BINARY(false, 2),
    CLOSE(true, 8),
    PING(true, 9),
    PONG(true, 10);


    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final int f170458f;

    /* JADX INFO: renamed from: g */
    private static final FrameType[] f170459g;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean controlFrame;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int opcode;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lio/ktor/websocket/FrameType$Companion;", "", "<init>", "()V", "", "opcode", "Lio/ktor/websocket/FrameType;", "a", "(I)Lio/ktor/websocket/FrameType;", "", "byOpcodeArray", "[Lio/ktor/websocket/FrameType;", "maxOpcode", "I", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FrameType m149264a(int opcode) {
            if (opcode < 0 || opcode > FrameType.f170458f) {
                return null;
            }
            return FrameType.f170459g[opcode];
        }
    }

    static {
        FrameType frameType;
        FrameType[] frameTypeArrValues = values();
        if (frameTypeArrValues.length == 0) {
            frameType = null;
        } else {
            frameType = frameTypeArrValues[0];
            int iW0 = ArraysKt.m151008w0(frameTypeArrValues);
            if (iW0 != 0) {
                int i3 = frameType.opcode;
                IntIterator it = new IntRange(1, iW0).iterator();
                while (it.hasNext()) {
                    FrameType frameType2 = frameTypeArrValues[it.mo2657a()];
                    int i4 = frameType2.opcode;
                    if (i3 < i4) {
                        frameType = frameType2;
                        i3 = i4;
                    }
                }
            }
        }
        Intrinsics.m151741g(frameType);
        int i5 = frameType.opcode;
        f170458f = i5;
        int i6 = i5 + 1;
        FrameType[] frameTypeArr = new FrameType[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            FrameType[] frameTypeArrValues2 = values();
            int length = frameTypeArrValues2.length;
            FrameType frameType3 = null;
            int i8 = 0;
            boolean z2 = false;
            while (true) {
                if (i8 >= length) {
                    if (z2) {
                        break;
                    }
                } else {
                    FrameType frameType4 = frameTypeArrValues2[i8];
                    if (frameType4.opcode == i7) {
                        if (!z2) {
                            frameType3 = frameType4;
                            z2 = true;
                        }
                    }
                    i8++;
                }
                frameType3 = null;
                break;
            }
            frameTypeArr[i7] = frameType3;
        }
        f170459g = frameTypeArr;
    }

    FrameType(boolean z2, int i3) {
        this.controlFrame = z2;
        this.opcode = i3;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getControlFrame() {
        return this.controlFrame;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getOpcode() {
        return this.opcode;
    }
}
