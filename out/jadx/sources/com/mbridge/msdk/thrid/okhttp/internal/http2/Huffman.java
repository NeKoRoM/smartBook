package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14244x8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.thrid.okio.BufferedSink;
import com.mbridge.msdk.thrid.okio.ByteString;
import io.appmetrica.analytics.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
class Huffman {
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, C14244x8.f104567l, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.f99513d, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.f99516g, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99519j, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, 252, BuildConfig.API_LEVEL, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    private static final byte[] CODE_LENGTHS = {Ascii.f52480CR, Ascii.ETB, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.CAN, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, 6, 10, 10, Ascii.f52482FF, Ascii.f52480CR, 6, 8, Ascii.f52493VT, 10, 10, 8, Ascii.f52493VT, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, Ascii.f52489SI, 6, Ascii.f52482FF, 10, Ascii.f52480CR, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, Ascii.f52480CR, 19, Ascii.f52480CR, Ascii.f52490SO, 6, Ascii.f52489SI, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52490SO, Ascii.f52480CR, Ascii.f52483FS, Ascii.DC4, Ascii.SYN, Ascii.DC4, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.CAN, Ascii.CAN, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.SYN, Ascii.NAK, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.CAN, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.NAK, Ascii.SYN, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SUB, Ascii.SUB, Ascii.DC4, 19, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.f52481EM, Ascii.SUB, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.CAN, Ascii.f52481EM, 19, Ascii.NAK, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.ESC, Ascii.CAN, Ascii.NAK, Ascii.NAK, Ascii.SUB, Ascii.SUB, Ascii.f52483FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.DC4, Ascii.CAN, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.NAK, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.f52481EM, Ascii.f52481EM, Ascii.CAN, Ascii.CAN, Ascii.SUB, Ascii.ETB, Ascii.SUB, Ascii.ESC, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.f52483FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.SUB};
    private static final Huffman INSTANCE = new Huffman();
    private final Node root = new Node();

    private static final class Node {
        final Node[] children;
        final int symbol;
        final int terminalBits;

        Node() {
            this.children = new Node[256];
            this.symbol = 0;
            this.terminalBits = 0;
        }

        Node(int i3, int i4) {
            this.children = null;
            this.symbol = i3;
            int i5 = i4 & 7;
            this.terminalBits = i5 == 0 ? 8 : i5;
        }
    }

    private Huffman() {
        buildTree();
    }

    private void addCode(int i3, int i4, byte b3) {
        Node node = new Node(i3, b3);
        Node node2 = this.root;
        while (b3 > 8) {
            b3 = (byte) (b3 - 8);
            int i5 = (i4 >>> b3) & 255;
            Node[] nodeArr = node2.children;
            if (nodeArr == null) {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
            if (nodeArr[i5] == null) {
                nodeArr[i5] = new Node();
            }
            node2 = node2.children[i5];
        }
        int i6 = 8 - b3;
        int i7 = (i4 << i6) & 255;
        int i8 = 1 << i6;
        for (int i9 = i7; i9 < i7 + i8; i9++) {
            node2.children[i9] = node;
        }
    }

    private void buildTree() {
        int i3 = 0;
        while (true) {
            byte[] bArr = CODE_LENGTHS;
            if (i3 >= bArr.length) {
                return;
            }
            addCode(i3, CODES[i3], bArr[i3]);
            i3++;
        }
    }

    public static Huffman get() {
        return INSTANCE;
    }

    byte[] decode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Node node = this.root;
        int i3 = 0;
        int i4 = 0;
        for (byte b3 : bArr) {
            i3 = (i3 << 8) | (b3 & 255);
            i4 += 8;
            while (i4 >= 8) {
                node = node.children[(i3 >>> (i4 - 8)) & 255];
                if (node.children == null) {
                    byteArrayOutputStream.write(node.symbol);
                    i4 -= node.terminalBits;
                    node = this.root;
                } else {
                    i4 -= 8;
                }
            }
        }
        while (i4 > 0) {
            Node node2 = node.children[(i3 << (8 - i4)) & 255];
            if (node2.children != null || node2.terminalBits > i4) {
                break;
            }
            byteArrayOutputStream.write(node2.symbol);
            i4 -= node2.terminalBits;
            node = this.root;
        }
        return byteArrayOutputStream.toByteArray();
    }

    void encode(ByteString byteString, BufferedSink bufferedSink) throws IOException {
        long j3 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < byteString.size(); i4++) {
            int i5 = byteString.getByte(i4) & 255;
            int i6 = CODES[i5];
            byte b3 = CODE_LENGTHS[i5];
            j3 = (j3 << b3) | ((long) i6);
            i3 += b3;
            while (i3 >= 8) {
                i3 -= 8;
                bufferedSink.writeByte((int) (j3 >> i3));
            }
        }
        if (i3 > 0) {
            bufferedSink.writeByte((int) ((j3 << (8 - i3)) | ((long) (255 >>> i3))));
        }
    }

    int encodedLength(ByteString byteString) {
        long j3 = 0;
        for (int i3 = 0; i3 < byteString.size(); i3++) {
            j3 += (long) CODE_LENGTHS[byteString.getByte(i3) & 255];
        }
        return (int) ((j3 + 7) >> 3);
    }
}
