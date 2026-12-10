package com.facebook.ads.redexgen.core;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8035GG {
    public static byte[] A0B;
    public static String[] A0C = {"JDfSV5wyrXHyMXmfYo4khX4qY", "sKIWSmPUwCcQTj66G2u6KGbEKZveKmo3", "UxOb46GnXn9Nptn2tTFDr9Gk0", "uDv9SVgfUW39IIs8tNcz758bHakFPicZ", "FmyptmPbirw6sb6YbpxE4nvRyKHlbC66", "YMIkwLqj3iEd2G3rmnP9ybBw", "PNyVGYryxs48kh5nTOpWyZqB", "dBJrsGAcHV4edhw9dfAhPQoXUspDKIy9"};
    public List<C8035GG> A00;
    public final long A01;
    public final long A02;
    public final C8041GM A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final HashMap<String, Integer> A08;
    public final HashMap<String, Integer> A09;
    public final String[] A0A;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0B = new byte[]{53, 69, 39, Ascii.f52492US, 46, Ascii.ESC, Ascii.f52488RS, Ascii.ESC, 46, Ascii.ESC, 46};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A08(long j3, Map<String, C8041GM> map, Map<String, SpannableStringBuilder> map2) {
        if (A0C(j3)) {
            for (Map.Entry<String, Integer> entry : this.A08.entrySet()) {
                String key = entry.getKey();
                int iIntValue = this.A09.containsKey(key) ? this.A09.get(key).intValue() : 0;
                int iIntValue2 = entry.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    A0A(map, map2.get(key), iIntValue, iIntValue2);
                }
            }
            for (int i3 = 0; i3 < A00(); i3++) {
                A03(i3).A08(j3, map, map2);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 28 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final List<C8011Fs> A0D(long j3, Map<String, C8041GM> map, Map<String, C8036GH> map2) {
        TreeMap treeMap = new TreeMap();
        A09(j3, false, this.A04, treeMap);
        A08(j3, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            C8036GH c8036gh = map2.get(entry.getKey());
            arrayList.add(new C8011Fs(A01((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, c8036gh.A00, c8036gh.A05, c8036gh.A04, c8036gh.A01, Integer.MIN_VALUE, c8036gh.A03, c8036gh.A06, c8036gh.A02));
        }
        return arrayList;
    }

    static {
        A07();
    }

    public C8035GG(String str, String str2, long j3, long j4, C8041GM c8041gm, String[] strArr, String str3) {
        this.A05 = str;
        this.A06 = str2;
        this.A03 = c8041gm;
        this.A0A = strArr;
        this.A07 = str2 != null;
        this.A02 = j3;
        this.A01 = j4;
        this.A04 = (String) AbstractC8120Hf.A01(str3);
        this.A09 = new HashMap<>();
        this.A08 = new HashMap<>();
    }

    private final int A00() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.size();
    }

    private SpannableStringBuilder A01(SpannableStringBuilder spannableStringBuilder) {
        int j3 = spannableStringBuilder.length();
        for (int spacesToDelete = 0; spacesToDelete < j3; spacesToDelete++) {
            int builderLength = spannableStringBuilder.charAt(spacesToDelete);
            if (builderLength == 32) {
                int i3 = spacesToDelete + 1;
                while (i3 < builderLength) {
                    int builderLength2 = spannableStringBuilder.charAt(i3);
                    if (builderLength2 != 32) {
                        break;
                    }
                    i3++;
                }
                int builderLength3 = spacesToDelete + 1;
                int i4 = i3 - builderLength3;
                if (i4 > 0) {
                    int builderLength4 = spacesToDelete + i4;
                    spannableStringBuilder.delete(spacesToDelete, builderLength4);
                    j3 -= i4;
                }
            }
        }
        if (j3 > 0) {
            int builderLength5 = spannableStringBuilder.charAt(0);
            if (builderLength5 == 32) {
                spannableStringBuilder.delete(0, 1);
                j3--;
            }
        }
        for (int i5 = 0; i5 < builderLength; i5++) {
            int builderLength6 = spannableStringBuilder.charAt(i5);
            if (builderLength6 == 10) {
                int builderLength7 = i5 + 1;
                if (spannableStringBuilder.charAt(builderLength7) == 32) {
                    int i6 = i5 + 1;
                    int builderLength8 = i5 + 2;
                    spannableStringBuilder.delete(i6, builderLength8);
                    j3--;
                }
            }
        }
        if (j3 > 0) {
            int i7 = j3 - 1;
            String[] strArr = A0C;
            String str = strArr[2];
            String str2 = strArr[0];
            int length = str.length();
            int builderLength9 = str2.length();
            if (length != builderLength9) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "TDuno9pHlCredo5aNiY0XERi";
            strArr2[6] = "pBdvjRb433p85efB78hwWLEg";
            int builderLength10 = spannableStringBuilder.charAt(i7);
            if (builderLength10 == 32) {
                int builderLength11 = j3 - 1;
                spannableStringBuilder.delete(builderLength11, j3);
                if (A0C[3].charAt(30) != 'c') {
                    String[] strArr3 = A0C;
                    strArr3[5] = "iHdziTN63dbfxf9TDl4asLIF";
                    strArr3[6] = "yVotv3k3QQIRgMKV5MbU4w7A";
                    j3--;
                } else {
                    String[] strArr4 = A0C;
                    strArr4[2] = "1mfmZid8qDUWPWNjelwjU7uaY";
                    strArr4[0] = "TMlUamkf9ZzUNuUmUEqLFNDYF";
                    j3--;
                }
            }
        }
        for (int i8 = 0; i8 < builderLength; i8++) {
            int builderLength12 = spannableStringBuilder.charAt(i8);
            if (builderLength12 == 32) {
                int builderLength13 = i8 + 1;
                if (spannableStringBuilder.charAt(builderLength13) == 10) {
                    int builderLength14 = i8 + 1;
                    spannableStringBuilder.delete(i8, builderLength14);
                    j3--;
                }
            }
        }
        if (j3 > 0) {
            int builderLength15 = j3 - 1;
            if (spannableStringBuilder.charAt(builderLength15) == 10) {
                int i9 = j3 - 1;
                if (A0C[3].charAt(30) != 'c') {
                    spannableStringBuilder.delete(i9, j3);
                } else {
                    A0C[4] = "77nY8oBWpidVHbM4I1vmA2HaFAJ9JryL";
                    spannableStringBuilder.delete(i9, j3);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder A02(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        SpannableStringBuilder spannableStringBuilder = map.get(str);
        String[] strArr = A0C;
        if (strArr[5].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[5] = "XtAWwxpd4uEFjP1Jw3oVJWQN";
        strArr2[6] = "cGrjAdGDUe9ay7NJgvLzegtX";
        return spannableStringBuilder;
    }

    private final C8035GG A03(int i3) {
        if (this.A00 != null) {
            return this.A00.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    public static C8035GG A04(String str) {
        return new C8035GG(null, AbstractC8037GI.A02(str), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, A06(0, 0, 60));
    }

    public static C8035GG A05(String str, long j3, long j4, C8041GM c8041gm, String[] strArr, String str2) {
        return new C8035GG(str, null, j3, j4, c8041gm, strArr, str2);
    }

    private void A09(long j3, boolean z2, String str, Map<String, SpannableStringBuilder> regionOutputs) {
        String str2 = str;
        this.A09.clear();
        this.A08.clear();
        if (A06(2, 8, 99).equals(this.A05)) {
            return;
        }
        if (!A06(0, 0, 60).equals(this.A04)) {
            str2 = this.A04;
        }
        if (this.A07 && z2) {
            SpannableStringBuilder spannableStringBuilderA02 = A02(str2, regionOutputs);
            String resolvedRegionId = this.A06;
            spannableStringBuilderA02.append((CharSequence) resolvedRegionId);
            return;
        }
        String strA06 = A06(0, 2, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        String resolvedRegionId2 = this.A05;
        if (strA06.equals(resolvedRegionId2) && z2) {
            A02(str2, regionOutputs).append('\n');
            return;
        }
        if (!A0C(j3)) {
            return;
        }
        for (Map.Entry<String, SpannableStringBuilder> entry : regionOutputs.entrySet()) {
            this.A09.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
        }
        String strA07 = A06(10, 1, InterfaceC13347c3.d.b.f99513d);
        String resolvedRegionId3 = this.A05;
        boolean zEquals = strA07.equals(resolvedRegionId3);
        for (int i3 = 0; i3 < A00(); i3++) {
            A03(i3).A09(j3, z2 || zEquals, str2, regionOutputs);
        }
        if (zEquals) {
            SpannableStringBuilder spannableStringBuilderA03 = A02(str2, regionOutputs);
            String[] strArr = A0C;
            String str3 = strArr[2];
            String resolvedRegionId4 = strArr[0];
            if (str3.length() != resolvedRegionId4.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "yvEq3zaiQGZNygn4ZYaSJQ0D";
            strArr2[6] = "Pd1rV5k1uSm041xQLz3VYcWj";
            AbstractC8037GI.A04(spannableStringBuilderA03);
        }
        for (Map.Entry<String, SpannableStringBuilder> entry2 : regionOutputs.entrySet()) {
            this.A08.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
        }
    }

    private void A0A(Map<String, C8041GM> map, SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        C8041GM resolvedStyle = AbstractC8037GI.A00(this.A03, this.A0A, map);
        if (resolvedStyle != null) {
            AbstractC8037GI.A05(spannableStringBuilder, i3, i4, resolvedStyle);
        }
    }

    private void A0B(TreeSet<Long> out, boolean z2) {
        boolean zEquals = A06(10, 1, InterfaceC13347c3.d.b.f99513d).equals(this.A05);
        if (z2 || zEquals) {
            if (this.A02 != C16907C.TIME_UNSET) {
                out.add(Long.valueOf(this.A02));
            }
            if (this.A01 != C16907C.TIME_UNSET) {
                out.add(Long.valueOf(this.A01));
            }
        }
        if (this.A00 == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            List<C8035GG> list = this.A00;
            String[] strArr = A0C;
            String str = strArr[1];
            String str2 = strArr[7];
            int i4 = str.charAt(19);
            if (i4 == str2.charAt(19)) {
                throw new RuntimeException();
            }
            A0C[3] = "vNUGiZzveS47Opw4EGvIArAbOiQyEFcc";
            if (i3 < list.size()) {
                C8035GG c8035gg = this.A00.get(i3);
                boolean isPNode = z2 || zEquals;
                c8035gg.A0B(out, isPNode);
                i3++;
            } else {
                return;
            }
        }
    }

    private final boolean A0C(long j3) {
        return (this.A02 == C16907C.TIME_UNSET && this.A01 == C16907C.TIME_UNSET) || (this.A02 <= j3 && this.A01 == C16907C.TIME_UNSET) || ((this.A02 == C16907C.TIME_UNSET && j3 < this.A01) || (this.A02 <= j3 && j3 < this.A01));
    }

    public final void A0E(C8035GG c8035gg) {
        if (this.A00 == null) {
            this.A00 = new ArrayList();
        }
        this.A00.add(c8035gg);
    }

    public final long[] A0F() {
        TreeSet<Long> treeSet = new TreeSet<>();
        A0B(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        int i3 = 0;
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = it.next().longValue();
            i3++;
        }
        return jArr;
    }
}
