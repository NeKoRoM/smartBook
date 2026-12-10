package com.facebook.ads.redexgen.core;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$SelectionOverride;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.D1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7855D1 extends AbstractC9073XB {
    public static byte[] A02;
    public static String[] A03 = {"Khlodgv4nm1JN7pvDudzhLshYnVFJMYj", "c7ah86gyOlUD", "JoZr7ruM8P1CDzAkdNZ", "HjL2B3NAdMNeR5iFqDiYNYNkxiWEx", "oQm2ks6hNiY41q9vro", "ayV7y67njefchB5PWBkMMUfanflb38Cr", "oO7X36UNtbffgy2V6l3ztlPOg46Wx", "Y52Q59EloTeftRYp1OS0iD4QyyXWfCYD"};
    public static final int[] A04;
    public final InterfaceC8063Gk A00;
    public final AtomicReference<DefaultTrackSelector$Parameters> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TrackGroup trackGroup, int[] iArr, int i3, String str, int i4, int i5, int i6, List<Integer> list) {
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            int iIntValue = list.get(i8).intValue();
            if (A0L(trackGroup.A01(iIntValue), str, iArr[iIntValue], i3, i4, i5, i6)) {
                i7++;
            }
        }
        return i7;
    }

    public static String A0C(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A02 = new byte[]{7, Ascii.f52483FS, Ascii.SYN};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0F(TrackGroup trackGroup, int[] iArr, int i3, String str, int i4, int i5, int i6, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!A0L(trackGroup.A01(iIntValue), str, iArr[iIntValue], i3, i4, i5, i6)) {
                list.remove(size);
            }
        }
    }

    static {
        A0E();
        A04 = new int[0];
    }

    public C7855D1() {
        this(null);
    }

    public C7855D1(InterfaceC8063Gk interfaceC8063Gk) {
        this.A00 = interfaceC8063Gk;
        this.A01 = new AtomicReference<>(DefaultTrackSelector$Parameters.A0J);
    }

    public static int A00(int i3, int i4) {
        if (i3 == -1) {
            return i4 == -1 ? 0 : -1;
        }
        if (i4 == -1) {
            return 1;
        }
        return i3 - i4;
    }

    public static int A01(int i3, int i4) {
        if (i3 > i4) {
            return 1;
        }
        return i4 > i3 ? -1 : 0;
    }

    public static int A04(TrackGroup trackGroup, int[] iArr, C8056Gb c8056Gb) {
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            Format formatA01 = trackGroup.A01(i4);
            int count = iArr[i4];
            if (A0J(formatA01, count, c8056Gb)) {
                i3++;
            }
        }
        return i3;
    }

    public static Point A05(boolean z2, int tempViewportWidth, int i3, int i4, int i5) {
        if (z2) {
            if ((i4 > i5) != (tempViewportWidth > i3)) {
                tempViewportWidth = i3;
                i3 = tempViewportWidth;
            }
        }
        if (i4 * i3 >= i5 * tempViewportWidth) {
            return new Point(tempViewportWidth, AbstractC8161IK.A04(tempViewportWidth * i5, i4));
        }
        return new Point(AbstractC8161IK.A04(i3 * i4, i5), i3);
    }

    private final C7836Ci A06(int i3, TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C76529h {
        TrackGroup trackGroup = null;
        int trackIndex = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < trackGroupArray.A01; i5++) {
            TrackGroup trackGroup2 = trackGroupArray.A01(i5);
            int[] iArr2 = iArr[i5];
            for (int groupIndex = 0; groupIndex < trackGroup2.A01; groupIndex++) {
                if (A0H(iArr2[groupIndex], defaultTrackSelector$Parameters.A0B)) {
                    int selectedTrackScore = (trackGroup2.A01(groupIndex).A0D & 1) != 0 ? 2 : 1;
                    boolean isDefault = A0H(iArr2[groupIndex], false);
                    String[] strArr = A03;
                    if (strArr[6].length() != strArr[3].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A03;
                    strArr2[0] = "dNPOXoA5s2XMMA0mWcPJLidwRtPmHQYg";
                    strArr2[7] = "mpqhGybSHlFRTMufKuA4cMMwx1NmszYZ";
                    if (isDefault) {
                        selectedTrackScore += 1000;
                    }
                    if (selectedTrackScore > i4) {
                        trackGroup = trackGroup2;
                        trackIndex = groupIndex;
                        i4 = selectedTrackScore;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C7836Ci(trackGroup, trackIndex);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    public static C7836Ci A07(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) {
        boolean selectTrack;
        int iA00;
        TrackGroup trackGroup = null;
        int i3 = 0;
        int trackIndex = 0;
        int i4 = -1;
        int iA0E = -1;
        for (int i5 = 0; i5 < trackGroupArray.A01; i5++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i5);
            List<Integer> listA0D = A0D(trackGroupA01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            int[] iArr2 = iArr[i5];
            for (int selectedBitrate = 0; selectedBitrate < trackGroupA01.A01; selectedBitrate++) {
                if (A0H(iArr2[selectedBitrate], defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(selectedBitrate);
                    if (!listA0D.contains(Integer.valueOf(selectedBitrate)) || (formatA01.A0F != -1 && formatA01.A0F > defaultTrackSelector$Parameters.A03)) {
                        selectTrack = false;
                    } else if (formatA01.A08 != -1) {
                        int i6 = formatA01.A08;
                        if (A03[2].length() != 19) {
                            throw new RuntimeException();
                        }
                        A03[5] = "Jqa8SH6zQFngYnrJuBfynJsdrfKJwvTt";
                        if (i6 <= defaultTrackSelector$Parameters.A02) {
                            if (formatA01.A04 != -1 || formatA01.A04 <= defaultTrackSelector$Parameters.A01) {
                                selectTrack = true;
                            } else {
                                selectTrack = false;
                            }
                        } else {
                            selectTrack = false;
                        }
                    } else {
                        if (formatA01.A04 != -1) {
                        }
                        selectTrack = true;
                    }
                    if (selectTrack || defaultTrackSelector$Parameters.A0C) {
                        int selectedTrackIndex = selectTrack ? 2 : 1;
                        boolean zA0H = A0H(iArr2[selectedBitrate], false);
                        if (zA0H) {
                            selectedTrackIndex += 1000;
                        }
                        int comparisonResult = selectedTrackIndex > trackIndex ? 1 : 0;
                        if (selectedTrackIndex == trackIndex) {
                            if (defaultTrackSelector$Parameters.A0D) {
                                int iA01 = A00(formatA01.A04, i4);
                                if (A03[2].length() != 19) {
                                    String[] strArr = A03;
                                    strArr[0] = "m3ds9XgIPqyPftSNBn8aSUwJnsw9CqYT";
                                    strArr[7] = "5BLrdMdZC8Kc5nZO9R4t3v0sVWSorMYk";
                                    if (iA01 < 0) {
                                        comparisonResult = 1;
                                    } else {
                                        comparisonResult = 0;
                                    }
                                } else {
                                    String[] strArr2 = A03;
                                    strArr2[6] = "P9BQk28vFHJO7D0xI7VGyuhbl8Z7G";
                                    strArr2[3] = "bLLGJo7EuJ7yRp1OLug6pheIhfDjI";
                                    if (iA01 < 0) {
                                        comparisonResult = 1;
                                    } else {
                                        comparisonResult = 0;
                                    }
                                }
                            } else {
                                int formatPixelCount = formatA01.A0E();
                                if (formatPixelCount != iA0E) {
                                    iA00 = A00(formatPixelCount, iA0E);
                                    if (A03[2].length() == 19) {
                                        A03[1] = "qH";
                                    }
                                } else {
                                    int comparisonResult2 = formatA01.A04;
                                    iA00 = A00(comparisonResult2, i4);
                                }
                                if (zA0H && selectTrack) {
                                    comparisonResult = iA00 > 0 ? 1 : 0;
                                } else {
                                    comparisonResult = iA00 < 0 ? 1 : 0;
                                }
                            }
                        }
                        if (comparisonResult != 0) {
                            trackGroup = trackGroupA01;
                            i3 = selectedBitrate;
                            trackIndex = selectedTrackIndex;
                            i4 = formatA01.A04;
                            iA0E = formatA01.A0E();
                        }
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C7836Ci(trackGroup, i3);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab A[SYNTHETIC] */
    private final C7836Ci A08(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C76529h {
        int i3;
        int i4;
        TrackGroup trackGroup = null;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < trackGroupArray.A01; i7++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i7);
            int[] iArr2 = iArr[i7];
            int i8 = 0;
            while (true) {
                int i9 = trackGroupA01.A01;
                if (A03[5].charAt(17) != 'B') {
                    throw new RuntimeException();
                }
                A03[5] = "37qTTd5O8cPtS1sjjBrsz0hoz4Lfr2xO";
                if (i8 < i9) {
                    int i10 = iArr2[i8];
                    boolean z2 = defaultTrackSelector$Parameters.A0B;
                    if (A03[1].length() == 16) {
                        throw new RuntimeException();
                    }
                    A03[2] = "edD2epHaH2femKSefM7";
                    if (A0H(i10, z2)) {
                        Format formatA01 = trackGroupA01.A01(i8);
                        int i11 = formatA01.A0D & (defaultTrackSelector$Parameters.A00 ^ (-1));
                        boolean z3 = (i11 & 1) != 0;
                        int i12 = (i11 & 2) == 0 ? 0 : 1;
                        boolean zA0K = A0K(formatA01, defaultTrackSelector$Parameters.A08);
                        if (!zA0K) {
                            boolean z4 = defaultTrackSelector$Parameters.A0E;
                            if (A03[2].length() != 19) {
                                throw new RuntimeException();
                            }
                            A03[5] = "kGMFgeSM9gOqj0RHEBB3hX7mWDGPaalc";
                            if (z4 && A0I(formatA01)) {
                                if (z3) {
                                    i3 = 8;
                                } else if (i12 == 0) {
                                    i3 = 6;
                                } else {
                                    i3 = 4;
                                }
                                i4 = i3 + (zA0K ? 1 : 0);
                            } else if (z3) {
                                i4 = 3;
                            } else if (i12 != 0) {
                                if (A0K(formatA01, defaultTrackSelector$Parameters.A07)) {
                                    i4 = 2;
                                } else {
                                    i4 = 1;
                                }
                            }
                            if (A0H(iArr2[i8], false)) {
                                i4 += 1000;
                            }
                            if (i4 > i6) {
                                trackGroup = trackGroupA01;
                                i5 = i8;
                                i6 = i4;
                            }
                        } else {
                            if (z3) {
                                i3 = 8;
                            } else if (i12 == 0) {
                                i3 = 6;
                            } else {
                                i3 = 4;
                            }
                            i4 = i3 + (zA0K ? 1 : 0);
                            if (A0H(iArr2[i8], false)) {
                                i4 += 1000;
                            }
                            if (i4 > i6) {
                                trackGroup = trackGroupA01;
                                i5 = i8;
                                i6 = i4;
                            }
                        }
                    }
                    i8++;
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C7836Ci(trackGroup, i5);
    }

    public static InterfaceC8064Gl A09(TrackGroupArray trackGroupArray, int[][] iArr, int i3, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, InterfaceC8063Gk interfaceC8063Gk) throws C76529h {
        int i4;
        if (defaultTrackSelector$Parameters.A0A) {
            i4 = 24;
        } else {
            i4 = 16;
        }
        boolean z2 = defaultTrackSelector$Parameters.A09 && (i3 & i4) != 0;
        for (int i5 = 0; i5 < trackGroupArray.A01; i5++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i5);
            int[] iArrA0O = A0O(trackGroupA01, iArr[i5], z2, i4, defaultTrackSelector$Parameters.A03, defaultTrackSelector$Parameters.A02, defaultTrackSelector$Parameters.A01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            if (iArrA0O.length > 0) {
                return ((InterfaceC8063Gk) AbstractC8120Hf.A01(interfaceC8063Gk)).A5A(trackGroupA01, iArrA0O);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    private final InterfaceC8064Gl A0A(TrackGroupArray trackGroupArray, int[][] iArr, int i3, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, InterfaceC8063Gk interfaceC8063Gk) throws C76529h {
        int groupIndex = -1;
        int i4 = -1;
        C8057Gc c8057Gc = null;
        for (int trackIndex = 0; trackIndex < selectedTrackIndex; trackIndex++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(trackIndex);
            int[] iArr2 = iArr[trackIndex];
            String[] strArr = A03;
            String str = strArr[0];
            String str2 = strArr[7];
            int selectedGroupIndex = str.charAt(30);
            int selectedTrackIndex = str2.charAt(30);
            if (selectedGroupIndex != selectedTrackIndex) {
                throw new RuntimeException();
            }
            A03[4] = "5kgCAopkMsZg7F4ZV1xgY9";
            for (int selectedTrackIndex2 = 0; selectedTrackIndex2 < selectedGroupIndex; selectedTrackIndex2++) {
                if (A0H(iArr2[selectedTrackIndex2], defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(selectedTrackIndex2);
                    int selectedGroupIndex2 = iArr2[selectedTrackIndex2];
                    C8057Gc selectedTrackScore = new C8057Gc(formatA01, defaultTrackSelector$Parameters, selectedGroupIndex2);
                    if (c8057Gc != null) {
                        int selectedGroupIndex3 = selectedTrackScore.A00(c8057Gc);
                        if (selectedGroupIndex3 > 0) {
                            i4 = trackIndex;
                            groupIndex = selectedTrackIndex2;
                            c8057Gc = selectedTrackScore;
                        }
                    } else {
                        i4 = trackIndex;
                        groupIndex = selectedTrackIndex2;
                        c8057Gc = selectedTrackScore;
                    }
                }
            }
        }
        String[] strArr2 = A03;
        String str3 = strArr2[0];
        String str4 = strArr2[7];
        int selectedGroupIndex4 = str3.charAt(30);
        int selectedTrackIndex3 = str4.charAt(30);
        if (selectedGroupIndex4 != selectedTrackIndex3) {
            throw new RuntimeException();
        }
        String[] strArr3 = A03;
        strArr3[0] = "M5FLJD12PT3lmaOUQ9XFglzutSHDLZYg";
        strArr3[7] = "9xRNKXhRIKwGRNoeZY9pf18L4ABxNHYN";
        if (i4 == -1) {
            return null;
        }
        TrackGroup trackGroupA02 = trackGroupArray.A01(i4);
        if (!defaultTrackSelector$Parameters.A0D && interfaceC8063Gk != null) {
            int[] iArrA0N = A0N(trackGroupA02, iArr[i4], defaultTrackSelector$Parameters.A09);
            int selectedTrackIndex4 = iArrA0N.length;
            if (selectedTrackIndex4 > 0) {
                return interfaceC8063Gk.A5A(trackGroupA02, iArrA0N);
            }
        }
        return new C7836Ci(trackGroupA02, groupIndex);
    }

    private final InterfaceC8064Gl A0B(TrackGroupArray trackGroupArray, int[][] iArr, int i3, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, InterfaceC8063Gk interfaceC8063Gk) throws C76529h {
        InterfaceC8064Gl interfaceC8064GlA09 = null;
        if (!defaultTrackSelector$Parameters.A0D && interfaceC8063Gk != null) {
            interfaceC8064GlA09 = A09(trackGroupArray, iArr, i3, defaultTrackSelector$Parameters, interfaceC8063Gk);
        }
        if (interfaceC8064GlA09 == null) {
            return A07(trackGroupArray, iArr, defaultTrackSelector$Parameters);
        }
        return interfaceC8064GlA09;
    }

    public static List<Integer> A0D(TrackGroup trackGroup, int i3, int i4, boolean z2) {
        ArrayList arrayList = new ArrayList(trackGroup.A01);
        for (int i5 = 0; i5 < trackGroup.A01; i5++) {
            arrayList.add(Integer.valueOf(i5));
        }
        if (i3 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) {
            return arrayList;
        }
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < trackGroup.A01; i7++) {
            Format formatA01 = trackGroup.A01(i7);
            if (A03[1].length() == 16) {
                throw new RuntimeException();
            }
            A03[4] = "AsRc";
            if (formatA01.A0F > 0 && formatA01.A08 > 0) {
                Point pointA05 = A05(z2, i3, i4, formatA01.A0F, formatA01.A08);
                int i8 = formatA01.A0F * formatA01.A08;
                if (formatA01.A0F >= ((int) (pointA05.x * 0.98f)) && formatA01.A08 >= ((int) (pointA05.y * 0.98f)) && i8 < i6) {
                    i6 = i8;
                }
            }
        }
        if (i6 != Integer.MAX_VALUE) {
            int size = arrayList.size();
            if (A03[2].length() != 19) {
                throw new RuntimeException();
            }
            A03[4] = "XusxMXAKD";
            for (int i9 = size - 1; i9 >= 0; i9--) {
                int i10 = ((Integer) arrayList.get(i9)).intValue();
                int maxVideoPixelsToRetain = trackGroup.A01(i10).A0E();
                if (maxVideoPixelsToRetain == -1 || maxVideoPixelsToRetain > i6) {
                    arrayList.remove(i9);
                }
            }
        }
        return arrayList;
    }

    public static void A0G(C8062Gj c8062Gj, int[][][] iArr, C7686AG[] c7686agArr, InterfaceC8064Gl[] interfaceC8064GlArr, int i3) {
        if (i3 == 0) {
            return;
        }
        int i4 = -1;
        int i5 = -1;
        boolean z2 = true;
        int i6 = 0;
        while (true) {
            int tunnelingAudioRendererIndex = c8062Gj.A00();
            if (i6 >= tunnelingAudioRendererIndex) {
                break;
            }
            int i7 = c8062Gj.A01(i6);
            InterfaceC8064Gl interfaceC8064Gl = interfaceC8064GlArr[i6];
            if ((i7 == 1 || i7 == 2) && interfaceC8064Gl != null) {
                boolean zA0M = A0M(iArr[i6], c8062Gj.A02(i6), interfaceC8064Gl);
                int tunnelingVideoRendererIndex = A03[1].length();
                if (tunnelingVideoRendererIndex == 16) {
                    throw new RuntimeException();
                }
                A03[1] = "";
                if (!zA0M) {
                    continue;
                } else if (i7 == 1) {
                    if (i4 != -1) {
                        z2 = false;
                        break;
                    }
                    i4 = i6;
                } else {
                    if (i5 != -1) {
                        z2 = false;
                        break;
                    }
                    i5 = i6;
                }
            }
            i6++;
        }
        if (z2 & ((i4 == -1 || i5 == -1) ? false : true)) {
            C7686AG c7686ag = new C7686AG(i3);
            c7686agArr[i4] = c7686ag;
            c7686agArr[i5] = c7686ag;
        }
    }

    public static boolean A0H(int i3, boolean z2) {
        int i4 = i3 & 7;
        return i4 == 4 || (z2 && i4 == 3);
    }

    public static boolean A0I(Format format) {
        return TextUtils.isEmpty(format.A0N) || A0K(format, A0C(0, 3, 61));
    }

    public static boolean A0J(Format format, int i3, C8056Gb c8056Gb) {
        if (!A0H(i3, false) || format.A05 != c8056Gb.A00) {
            return false;
        }
        int i4 = format.A0C;
        String[] strArr = A03;
        if (strArr[6].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        A03[5] = "i1Rv3RXs3qomVMYLbBToUnjZJyACCjVo";
        if (i4 == c8056Gb.A01) {
            return c8056Gb.A02 == null || TextUtils.equals(c8056Gb.A02, format.A0O);
        }
        return false;
    }

    public static boolean A0K(Format format, String str) {
        return str != null && TextUtils.equals(str, AbstractC8161IK.A0L(format.A0N));
    }

    public static boolean A0L(Format format, String str, int i3, int i4, int i5, int i6, int i7) {
        if (!A0H(i3, false) || (i3 & i4) == 0) {
            return false;
        }
        if (str != null && !AbstractC8161IK.A0g(format.A0O, str)) {
            return false;
        }
        if (format.A0F != -1 && format.A0F > i5) {
            return false;
        }
        if (format.A08 == -1 || format.A08 <= i6) {
            return format.A04 == -1 || format.A04 <= i7;
        }
        return false;
    }

    public static boolean A0M(int[][] iArr, TrackGroupArray trackGroupArray, InterfaceC8064Gl interfaceC8064Gl) {
        if (interfaceC8064Gl == null) {
            return false;
        }
        int iA00 = trackGroupArray.A00(interfaceC8064Gl.A8Y());
        for (int i3 = 0; i3 < interfaceC8064Gl.length(); i3++) {
            int trackGroupIndex = iArr[iA00][interfaceC8064Gl.A7a(i3)] & 32;
            if (trackGroupIndex != 32) {
                return false;
            }
        }
        int trackGroupIndex2 = A03[5].charAt(17);
        if (trackGroupIndex2 != 66) {
            throw new RuntimeException();
        }
        A03[5] = "tG1y1zDJKZkfF9elCBgE5pr6FloJMK6B";
        return true;
    }

    public static int[] A0N(TrackGroup trackGroup, int[] iArr, boolean z2) {
        int i3;
        int i4 = 0;
        C8056Gb c8056Gb = null;
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < selectedConfigurationTrackCount; i5++) {
            Format formatA01 = trackGroup.A01(i5);
            C8056Gb c8056Gb2 = new C8056Gb(formatA01.A05, formatA01.A0C, z2 ? null : formatA01.A0O);
            if (hashSet.add(c8056Gb2) && (i3 = A04(trackGroup, iArr, c8056Gb2)) > i4) {
                c8056Gb = c8056Gb2;
                if (A03[4].length() == 30) {
                    throw new RuntimeException();
                }
                A03[2] = "QSRO8bxNHUTwbsCCzbG";
                i4 = i3;
            }
        }
        if (i4 > 1) {
            int[] iArr2 = new int[i4];
            int index = 0;
            for (int i6 = 0; i6 < selectedConfigurationTrackCount; i6++) {
                if (A0J(trackGroup.A01(i6), iArr[i6], (C8056Gb) AbstractC8120Hf.A01(c8056Gb))) {
                    int selectedConfigurationTrackCount = index + 1;
                    iArr2[index] = i6;
                    index = selectedConfigurationTrackCount;
                }
            }
            return iArr2;
        }
        return A04;
    }

    public static int[] A0O(TrackGroup trackGroup, int[] iArr, boolean z2, int i3, int i4, int selectedMimeTypeTrackCount, int i5, int i6, int i7, boolean z3) {
        int countForMimeType;
        if (trackGroup.A01 >= 2) {
            List<Integer> listA0D = A0D(trackGroup, i6, i7, z3);
            if (listA0D.size() < 2) {
                return A04;
            }
            String selectedMimeType = null;
            if (!z2) {
                HashSet hashSet = new HashSet();
                int i8 = 0;
                for (int selectedMimeTypeTrackCount2 = 0; selectedMimeTypeTrackCount2 < listA0D.size(); selectedMimeTypeTrackCount2++) {
                    String str = trackGroup.A01(listA0D.get(selectedMimeTypeTrackCount2).intValue()).A0O;
                    if (hashSet.add(str) && (countForMimeType = A03(trackGroup, iArr, i3, str, i4, selectedMimeTypeTrackCount, i5, listA0D)) > i8) {
                        selectedMimeType = str;
                        i8 = countForMimeType;
                    }
                }
            }
            A0F(trackGroup, iArr, i3, selectedMimeType, i4, selectedMimeTypeTrackCount, i5, listA0D);
            return listA0D.size() < 2 ? A04 : AbstractC8161IK.A0j(listA0D);
        }
        return A04;
    }

    private final InterfaceC8064Gl[] A0P(C8062Gj c8062Gj, int[][][] iArr, int[] iArr2, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C76529h {
        int iA00 = c8062Gj.A00();
        InterfaceC8064Gl[] interfaceC8064GlArr = new InterfaceC8064Gl[iA00];
        boolean seenVideoRendererWithMappedTracks = false;
        boolean z2 = false;
        for (int i3 = 0; i3 < iA00; i3++) {
            if (2 == c8062Gj.A01(i3)) {
                if (!z2) {
                    interfaceC8064GlArr[i3] = A0B(c8062Gj.A02(i3), iArr[i3], iArr2[i3], defaultTrackSelector$Parameters, this.A00);
                    z2 = interfaceC8064GlArr[i3] != null;
                }
                seenVideoRendererWithMappedTracks |= c8062Gj.A02(i3).A01 > 0;
            }
        }
        boolean z3 = false;
        int rendererCount = 0;
        for (int i4 = 0; i4 < iA00; i4++) {
            int iA01 = c8062Gj.A01(i4);
            switch (iA01) {
                case 1:
                    if (!z3) {
                        TrackGroupArray trackGroupArrayA02 = c8062Gj.A02(i4);
                        int[][] iArr3 = iArr[i4];
                        int i5 = iArr2[i4];
                        interfaceC8064GlArr[i4] = A0A(trackGroupArrayA02, iArr3, i5, defaultTrackSelector$Parameters, seenVideoRendererWithMappedTracks ? null : this.A00);
                        z3 = interfaceC8064GlArr[i4] != null;
                    }
                    break;
                case 2:
                    break;
                case 3:
                    if (rendererCount == 0) {
                        interfaceC8064GlArr[i4] = A08(c8062Gj.A02(i4), iArr[i4], defaultTrackSelector$Parameters);
                        InterfaceC8064Gl interfaceC8064Gl = interfaceC8064GlArr[i4];
                        if (A03[4].length() == 30) {
                            throw new RuntimeException();
                        }
                        A03[4] = "uYzutQ7tTIwb8kcWwqH9k";
                        rendererCount = interfaceC8064Gl != null ? 1 : 0;
                    } else {
                        continue;
                    }
                    break;
                default:
                    interfaceC8064GlArr[i4] = A06(iA01, c8062Gj.A02(i4), iArr[i4], defaultTrackSelector$Parameters);
                    break;
            }
        }
        return interfaceC8064GlArr;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    @Override // com.facebook.ads.redexgen.core.AbstractC9073XB
    public final Pair<C7686AG[], InterfaceC8064Gl[]> A0V(C8062Gj c8062Gj, int[][][] iArr, int[] iArr2) throws C76529h {
        boolean z2;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = this.A01.get();
        int iA00 = c8062Gj.A00();
        InterfaceC8064Gl[] interfaceC8064GlArrA0P = A0P(c8062Gj, iArr, iArr2, defaultTrackSelector$Parameters);
        int i3 = 0;
        while (rendererCount != 16) {
            String[] strArr = A03;
            strArr[0] = "ZmrexZRrRHgZEMsoEd2PcKeNAMWqImYj";
            strArr[7] = "Uret7BWMfXvFMqMEqRmkUne58E39DlYX";
            if (i3 < iA00) {
                if (defaultTrackSelector$Parameters.A06(i3)) {
                    interfaceC8064GlArrA0P[i3] = null;
                } else {
                    TrackGroupArray trackGroupArrayA02 = c8062Gj.A02(i3);
                    if (defaultTrackSelector$Parameters.A07(i3, trackGroupArrayA02)) {
                        DefaultTrackSelector$SelectionOverride override = defaultTrackSelector$Parameters.A05(i3, trackGroupArrayA02);
                        if (override == null) {
                            interfaceC8064GlArrA0P[i3] = null;
                        } else {
                            int rendererCount = override.A01;
                            if (rendererCount == 1) {
                                TrackGroup trackGroupA01 = trackGroupArrayA02.A01(override.A00);
                                int rendererCount2 = override.A02[0];
                                interfaceC8064GlArrA0P[i3] = new C7836Ci(trackGroupA01, rendererCount2);
                            } else {
                                InterfaceC8063Gk interfaceC8063Gk = (InterfaceC8063Gk) AbstractC8120Hf.A01(this.A00);
                                int i4 = override.A00;
                                int rendererCount3 = A03[1].length();
                                if (rendererCount3 == 16) {
                                    break;
                                }
                                A03[1] = "EeGbVnU9RpDUR9Bf8iFyWWXvjq6";
                                interfaceC8064GlArrA0P[i3] = interfaceC8063Gk.A5A(trackGroupArrayA02.A01(i4), override.A02);
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i3++;
            } else {
                C7686AG[] c7686agArr = new C7686AG[iA00];
                for (int i5 = 0; i5 < iA00; i5++) {
                    if (!defaultTrackSelector$Parameters.A06(i5)) {
                        int rendererCount4 = c8062Gj.A01(i5);
                        if (rendererCount4 == 5 || interfaceC8064GlArrA0P[i5] != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    c7686agArr[i5] = z2 ? C7686AG.A01 : null;
                }
                int i6 = defaultTrackSelector$Parameters.A04;
                String[] strArr2 = A03;
                String str = strArr2[6];
                String str2 = strArr2[3];
                int rendererCount5 = str.length();
                if (rendererCount5 != str2.length()) {
                    break;
                }
                String[] strArr3 = A03;
                strArr3[6] = "J9zHD1fjeZawh2cumA969EJRDnEyZ";
                strArr3[3] = "uEShLyBsBMive1cEFt5NvU7odiWqS";
                A0G(c8062Gj, iArr, c7686agArr, interfaceC8064GlArrA0P, i6);
                return Pair.create(c7686agArr, interfaceC8064GlArrA0P);
            }
        }
        throw new RuntimeException();
    }
}
