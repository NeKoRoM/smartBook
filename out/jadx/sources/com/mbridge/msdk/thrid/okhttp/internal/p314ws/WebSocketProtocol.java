package com.mbridge.msdk.thrid.okhttp.internal.p314ws;

import com.mbridge.msdk.thrid.okio.Buffer;
import com.mbridge.msdk.thrid.okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocketProtocol {
    static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    static final int B0_FLAG_FIN = 128;
    static final int B0_FLAG_RSV1 = 64;
    static final int B0_FLAG_RSV2 = 32;
    static final int B0_FLAG_RSV3 = 16;
    static final int B0_MASK_OPCODE = 15;
    static final int B1_FLAG_MASK = 128;
    static final int B1_MASK_LENGTH = 127;
    static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    static final long CLOSE_MESSAGE_MAX = 123;
    static final int CLOSE_NO_STATUS_CODE = 1005;
    static final int OPCODE_BINARY = 2;
    static final int OPCODE_CONTINUATION = 0;
    static final int OPCODE_CONTROL_CLOSE = 8;
    static final int OPCODE_CONTROL_PING = 9;
    static final int OPCODE_CONTROL_PONG = 10;
    static final int OPCODE_FLAG_CONTROL = 8;
    static final int OPCODE_TEXT = 1;
    static final long PAYLOAD_BYTE_MAX = 125;
    static final int PAYLOAD_LONG = 127;
    static final int PAYLOAD_SHORT = 126;
    static final long PAYLOAD_SHORT_MAX = 65535;

    private WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }

    public static String acceptHeader(String str) {
        return ByteString.encodeUtf8(str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
    }

    static String closeCodeExceptionMessage(int i3) {
        if (i3 < 1000 || i3 >= 5000) {
            return "Code must be in range [1000,5000): " + i3;
        }
        if ((i3 < 1004 || i3 > 1006) && (i3 < 1012 || i3 > 2999)) {
            return null;
        }
        return "Code " + i3 + " is reserved and may not be used.";
    }

    static void toggleMask(Buffer.UnsafeCursor unsafeCursor, byte[] bArr) {
        int length = bArr.length;
        int i3 = 0;
        do {
            byte[] bArr2 = unsafeCursor.data;
            int i4 = unsafeCursor.start;
            int i5 = unsafeCursor.end;
            while (i4 < i5) {
                int i6 = i3 % length;
                bArr2[i4] = (byte) (bArr2[i4] ^ bArr[i6]);
                i4++;
                i3 = i6 + 1;
            }
        } while (unsafeCursor.next() != -1);
    }

    static void validateCloseCode(int i3) {
        String strCloseCodeExceptionMessage = closeCodeExceptionMessage(i3);
        if (strCloseCodeExceptionMessage != null) {
            throw new IllegalArgumentException(strCloseCodeExceptionMessage);
        }
    }
}
