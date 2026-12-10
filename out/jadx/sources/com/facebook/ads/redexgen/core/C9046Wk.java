package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9046Wk extends C8108HT {
    public static byte[] A00;
    public static final Pattern A01;
    public static final Pattern A02;
    public static final Pattern A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C9046Wk A00(File file, C8112HX c8112hx) {
        String name = file.getName();
        if (!name.endsWith(A06(1, 7, 72))) {
            file = A05(file, c8112hx);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = A03.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String strA0C = c8112hx.A0C(Integer.parseInt(matcher.group(1)));
        if (strA0C == null) {
            return null;
        }
        return new C9046Wk(strA0C, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{60, 123, 35, 102, 123, 48, 45, 58, 69, 51, 53, 48, 50, 71, 53, 51, 71, Ascii.DEL, 48, 50, 71, 53, 51, 71, Ascii.DEL, 48, 50, 71, 53, 109, 42, 71, 53, 126, 99, 116, Utf8.REPLACEMENT_BYTE, 112, 6, 0, 5, 7, 114, 0, 6, 114, 74, 5, 7, 114, 0, 6, 114, 74, 5, 7, 114, 0, 88, Ascii.f52483FS, 114, 0, 75, 86, 65, 10, 99, Ascii.NAK, 97, 89, Ascii.SYN, Ascii.DC4, 97, 19, Ascii.NAK, 97, 89, Ascii.SYN, Ascii.DC4, 97, 19, Ascii.NAK, 97, 89, Ascii.SYN, Ascii.DC4, 97, 19, 75, Ascii.f52490SO, 97, 19, 88, 69, 82, Ascii.f52481EM};
    }

    static {
        A07();
        A01 = Pattern.compile(A06(8, 29, 6), 32);
        A02 = Pattern.compile(A06(37, 29, 51), 32);
        A03 = Pattern.compile(A06(66, 30, 32), 32);
    }

    public C9046Wk(String str, long j3, long j4, long j5, File file) {
        super(str, j3, j4, j5, file);
    }

    public static C9046Wk A01(String str, long j3) {
        return new C9046Wk(str, j3, -1L, C16907C.TIME_UNSET, null);
    }

    public static C9046Wk A02(String str, long j3) {
        return new C9046Wk(str, j3, -1L, C16907C.TIME_UNSET, null);
    }

    public static C9046Wk A03(String str, long j3, long j4) {
        return new C9046Wk(str, j3, j4, C16907C.TIME_UNSET, null);
    }

    public static File A04(File file, int i3, long j3, long j4) {
        StringBuilder sbAppend = new StringBuilder().append(i3);
        String strA06 = A06(0, 1, 15);
        return new File(file, sbAppend.append(strA06).append(j3).append(strA06).append(j4).append(A06(1, 7, 72)).toString());
    }

    public static File A05(File file, C8112HX c8112hx) {
        String filename;
        String name = file.getName();
        Matcher matcher = A02.matcher(name);
        if (matcher.matches()) {
            String filename2 = matcher.group(1);
            filename = AbstractC8161IK.A0O(filename2);
            if (filename == null) {
                return null;
            }
        } else {
            matcher = A01.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            filename = matcher.group(1);
        }
        File parentFile = file.getParentFile();
        int iA08 = c8112hx.A08(filename);
        String filename3 = matcher.group(2);
        long j3 = Long.parseLong(filename3);
        String filename4 = matcher.group(3);
        File fileA04 = A04(parentFile, iA08, j3, Long.parseLong(filename4));
        if (file.renameTo(fileA04)) {
            return fileA04;
        }
        return null;
    }

    public final C9046Wk A08(int i3) {
        AbstractC8120Hf.A04(this.A05);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new C9046Wk(this.A04, this.A02, this.A01, jCurrentTimeMillis, A04(this.A03.getParentFile(), i3, this.A02, jCurrentTimeMillis));
    }
}
