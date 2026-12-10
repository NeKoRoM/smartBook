package com.google.android.material.color;

import android.content.Context;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class ColorResourcesTableCreator {

    /* JADX INFO: renamed from: a */
    private static byte f82910a;

    /* JADX INFO: renamed from: b */
    private static final PackageInfo f82911b = new PackageInfo(1, "android");

    /* JADX INFO: renamed from: c */
    private static final Comparator f82912c = new Comparator<ColorResource>() { // from class: com.google.android.material.color.ColorResourcesTableCreator.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ColorResource colorResource, ColorResource colorResource2) {
            return colorResource.f82915c - colorResource2.f82915c;
        }
    };

    /* JADX INFO: loaded from: classes6.dex */
    static class ColorResource {

        /* JADX INFO: renamed from: a */
        private final byte f82913a;

        /* JADX INFO: renamed from: b */
        private final byte f82914b;

        /* JADX INFO: renamed from: c */
        private final short f82915c;

        /* JADX INFO: renamed from: d */
        private final String f82916d;

        /* JADX INFO: renamed from: e */
        private final int f82917e;

        ColorResource(int i3, String str, int i4) {
            this.f82916d = str;
            this.f82917e = i4;
            this.f82915c = (short) (65535 & i3);
            this.f82914b = (byte) ((i3 >> 16) & 255);
            this.f82913a = (byte) ((i3 >> 24) & 255);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class PackageChunk {

        /* JADX INFO: renamed from: a */
        private final ResChunkHeader f82918a;

        /* JADX INFO: renamed from: b */
        private final PackageInfo f82919b;

        /* JADX INFO: renamed from: c */
        private final StringPoolChunk f82920c = new StringPoolChunk(false, "?1", "?2", "?3", "?4", "?5", "color");

        /* JADX INFO: renamed from: d */
        private final StringPoolChunk f82921d;

        /* JADX INFO: renamed from: e */
        private final TypeSpecChunk f82922e;

        PackageChunk(PackageInfo packageInfo, List list) {
            this.f82919b = packageInfo;
            String[] strArr = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                strArr[i3] = ((ColorResource) list.get(i3)).f82916d;
            }
            this.f82921d = new StringPoolChunk(true, strArr);
            this.f82922e = new TypeSpecChunk(list);
            this.f82918a = new ResChunkHeader((short) 512, (short) 288, m75867a());
        }

        /* JADX INFO: renamed from: a */
        int m75867a() {
            return this.f82920c.m75876a() + 288 + this.f82921d.m75876a() + this.f82922e.m75885b();
        }

        /* JADX INFO: renamed from: b */
        void m75868b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f82918a.m75871a(byteArrayOutputStream);
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82919b.f82923a));
            char[] charArray = this.f82919b.f82924b.toCharArray();
            for (int i3 = 0; i3 < 128; i3++) {
                if (i3 < charArray.length) {
                    byteArrayOutputStream.write(ColorResourcesTableCreator.m75855h(charArray[i3]));
                } else {
                    byteArrayOutputStream.write(ColorResourcesTableCreator.m75855h((char) 0));
                }
            }
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(288));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(0));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82920c.m75876a() + 288));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(0));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(0));
            this.f82920c.m75877c(byteArrayOutputStream);
            this.f82921d.m75877c(byteArrayOutputStream);
            this.f82922e.m75886c(byteArrayOutputStream);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class PackageInfo {

        /* JADX INFO: renamed from: a */
        private final int f82923a;

        /* JADX INFO: renamed from: b */
        private final String f82924b;

        PackageInfo(int i3, String str) {
            this.f82923a = i3;
            this.f82924b = str;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class ResChunkHeader {

        /* JADX INFO: renamed from: a */
        private final short f82925a;

        /* JADX INFO: renamed from: b */
        private final short f82926b;

        /* JADX INFO: renamed from: c */
        private final int f82927c;

        ResChunkHeader(short s2, short s3, int i3) {
            this.f82925a = s2;
            this.f82926b = s3;
            this.f82927c = i3;
        }

        /* JADX INFO: renamed from: a */
        void m75871a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75858k(this.f82925a));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75858k(this.f82926b));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82927c));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class ResEntry {

        /* JADX INFO: renamed from: a */
        private final int f82928a;

        /* JADX INFO: renamed from: b */
        private final int f82929b;

        ResEntry(int i3, int i4) {
            this.f82928a = i3;
            this.f82929b = i4;
        }

        /* JADX INFO: renamed from: a */
        void m75872a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75858k((short) 8));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75858k((short) 2));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82928a));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75858k((short) 8));
            byteArrayOutputStream.write(new byte[]{0, Ascii.f52483FS});
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82929b));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class ResTable {

        /* JADX INFO: renamed from: a */
        private final ResChunkHeader f82930a;

        /* JADX INFO: renamed from: b */
        private final int f82931b;

        /* JADX INFO: renamed from: d */
        private final List f82933d = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final StringPoolChunk f82932c = new StringPoolChunk(new String[0]);

        ResTable(Map map) {
            this.f82931b = map.size();
            for (Map.Entry entry : map.entrySet()) {
                List list = (List) entry.getValue();
                Collections.sort(list, ColorResourcesTableCreator.f82912c);
                this.f82933d.add(new PackageChunk((PackageInfo) entry.getKey(), list));
            }
            this.f82930a = new ResChunkHeader((short) 2, (short) 12, m75873a());
        }

        /* JADX INFO: renamed from: a */
        private int m75873a() {
            Iterator it = this.f82933d.iterator();
            int iM75867a = 0;
            while (it.hasNext()) {
                iM75867a += ((PackageChunk) it.next()).m75867a();
            }
            return this.f82932c.m75876a() + 12 + iM75867a;
        }

        /* JADX INFO: renamed from: b */
        void m75874b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f82930a.m75871a(byteArrayOutputStream);
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82931b));
            this.f82932c.m75877c(byteArrayOutputStream);
            Iterator it = this.f82933d.iterator();
            while (it.hasNext()) {
                ((PackageChunk) it.next()).m75868b(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class StringPoolChunk {

        /* JADX INFO: renamed from: a */
        private final ResChunkHeader f82934a;

        /* JADX INFO: renamed from: b */
        private final int f82935b;

        /* JADX INFO: renamed from: c */
        private final int f82936c;

        /* JADX INFO: renamed from: d */
        private final int f82937d;

        /* JADX INFO: renamed from: e */
        private final int f82938e;

        /* JADX INFO: renamed from: f */
        private final List f82939f;

        /* JADX INFO: renamed from: g */
        private final List f82940g;

        /* JADX INFO: renamed from: h */
        private final List f82941h;

        /* JADX INFO: renamed from: i */
        private final List f82942i;

        /* JADX INFO: renamed from: j */
        private final boolean f82943j;

        /* JADX INFO: renamed from: k */
        private final int f82944k;

        /* JADX INFO: renamed from: l */
        private final int f82945l;

        StringPoolChunk(boolean z2, String... strArr) {
            this.f82939f = new ArrayList();
            this.f82940g = new ArrayList();
            this.f82941h = new ArrayList();
            this.f82942i = new ArrayList();
            this.f82943j = z2;
            int length = 0;
            for (String str : strArr) {
                Pair pairM75875b = m75875b(str);
                this.f82939f.add(Integer.valueOf(length));
                Object obj = pairM75875b.first;
                length += ((byte[]) obj).length;
                this.f82941h.add((byte[]) obj);
                this.f82942i.add((List) pairM75875b.second);
            }
            int size = 0;
            for (List<StringStyledSpan> list : this.f82942i) {
                for (StringStyledSpan stringStyledSpan : list) {
                    this.f82939f.add(Integer.valueOf(length));
                    length += stringStyledSpan.f82946a.length;
                    this.f82941h.add(stringStyledSpan.f82946a);
                }
                this.f82940g.add(Integer.valueOf(size));
                size += (list.size() * 12) + 4;
            }
            int i3 = length % 4;
            int i4 = i3 == 0 ? 0 : 4 - i3;
            this.f82944k = i4;
            int size2 = this.f82941h.size();
            this.f82935b = size2;
            this.f82936c = this.f82941h.size() - strArr.length;
            boolean z3 = this.f82941h.size() - strArr.length > 0;
            if (!z3) {
                this.f82940g.clear();
                this.f82942i.clear();
            }
            int size3 = (size2 * 4) + 28 + (this.f82940g.size() * 4);
            this.f82937d = size3;
            int i5 = length + i4;
            this.f82938e = z3 ? size3 + i5 : 0;
            int i6 = size3 + i5 + (z3 ? size : 0);
            this.f82945l = i6;
            this.f82934a = new ResChunkHeader((short) 1, (short) 28, i6);
        }

        StringPoolChunk(String... strArr) {
            this(false, strArr);
        }

        /* JADX INFO: renamed from: b */
        private Pair m75875b(String str) {
            return new Pair(this.f82943j ? ColorResourcesTableCreator.m75860m(str) : ColorResourcesTableCreator.m75859l(str), Collections.emptyList());
        }

        /* JADX INFO: renamed from: a */
        int m75876a() {
            return this.f82945l;
        }

        /* JADX INFO: renamed from: c */
        void m75877c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f82934a.m75871a(byteArrayOutputStream);
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82935b));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82936c));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82943j ? 256 : 0));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82937d));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82938e));
            Iterator it = this.f82939f.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(((Integer) it.next()).intValue()));
            }
            Iterator it2 = this.f82940g.iterator();
            while (it2.hasNext()) {
                byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(((Integer) it2.next()).intValue()));
            }
            Iterator it3 = this.f82941h.iterator();
            while (it3.hasNext()) {
                byteArrayOutputStream.write((byte[]) it3.next());
            }
            int i3 = this.f82944k;
            if (i3 > 0) {
                byteArrayOutputStream.write(new byte[i3]);
            }
            Iterator it4 = this.f82942i.iterator();
            while (it4.hasNext()) {
                Iterator it5 = ((List) it4.next()).iterator();
                while (it5.hasNext()) {
                    ((StringStyledSpan) it5.next()).m75879b(byteArrayOutputStream);
                }
                byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(-1));
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class StringStyledSpan {

        /* JADX INFO: renamed from: a */
        private byte[] f82946a;

        /* JADX INFO: renamed from: b */
        private int f82947b;

        /* JADX INFO: renamed from: c */
        private int f82948c;

        /* JADX INFO: renamed from: d */
        private int f82949d;

        /* JADX INFO: renamed from: b */
        void m75879b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82947b));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82948c));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82949d));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class TypeChunk {

        /* JADX INFO: renamed from: a */
        private final ResChunkHeader f82950a;

        /* JADX INFO: renamed from: b */
        private final int f82951b;

        /* JADX INFO: renamed from: c */
        private final byte[] f82952c;

        /* JADX INFO: renamed from: d */
        private final int[] f82953d;

        /* JADX INFO: renamed from: e */
        private final ResEntry[] f82954e;

        TypeChunk(List list, Set set, int i3) {
            byte[] bArr = new byte[64];
            this.f82952c = bArr;
            this.f82951b = i3;
            bArr[0] = 64;
            this.f82954e = new ResEntry[list.size()];
            for (int i4 = 0; i4 < list.size(); i4++) {
                this.f82954e[i4] = new ResEntry(i4, ((ColorResource) list.get(i4)).f82917e);
            }
            this.f82953d = new int[i3];
            int i5 = 0;
            for (short s2 = 0; s2 < i3; s2 = (short) (s2 + 1)) {
                if (set.contains(Short.valueOf(s2))) {
                    this.f82953d[s2] = i5;
                    i5 += 16;
                } else {
                    this.f82953d[s2] = -1;
                }
            }
            this.f82950a = new ResChunkHeader((short) 513, (short) 84, m75882a());
        }

        /* JADX INFO: renamed from: b */
        private int m75880b() {
            return m75881c() + 84;
        }

        /* JADX INFO: renamed from: c */
        private int m75881c() {
            return this.f82953d.length * 4;
        }

        /* JADX INFO: renamed from: a */
        int m75882a() {
            return m75880b() + (this.f82954e.length * 16);
        }

        /* JADX INFO: renamed from: d */
        void m75883d(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f82950a.m75871a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{ColorResourcesTableCreator.f82910a, 0, 0, 0});
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82951b));
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(m75880b()));
            byteArrayOutputStream.write(this.f82952c);
            for (int i3 : this.f82953d) {
                byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(i3));
            }
            for (ResEntry resEntry : this.f82954e) {
                resEntry.m75872a(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class TypeSpecChunk {

        /* JADX INFO: renamed from: a */
        private final ResChunkHeader f82955a;

        /* JADX INFO: renamed from: b */
        private final int f82956b;

        /* JADX INFO: renamed from: c */
        private final int[] f82957c;

        /* JADX INFO: renamed from: d */
        private final TypeChunk f82958d;

        TypeSpecChunk(List list) {
            this.f82956b = ((ColorResource) list.get(list.size() - 1)).f82915c + 1;
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(Short.valueOf(((ColorResource) it.next()).f82915c));
            }
            this.f82957c = new int[this.f82956b];
            for (short s2 = 0; s2 < this.f82956b; s2 = (short) (s2 + 1)) {
                if (hashSet.contains(Short.valueOf(s2))) {
                    this.f82957c[s2] = 1073741824;
                }
            }
            this.f82955a = new ResChunkHeader((short) 514, (short) 16, m75884a());
            this.f82958d = new TypeChunk(list, hashSet, this.f82956b);
        }

        /* JADX INFO: renamed from: a */
        private int m75884a() {
            return (this.f82956b * 4) + 16;
        }

        /* JADX INFO: renamed from: b */
        int m75885b() {
            return m75884a() + this.f82958d.m75882a();
        }

        /* JADX INFO: renamed from: c */
        void m75886c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f82955a.m75871a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{ColorResourcesTableCreator.f82910a, 0, 0, 0});
            byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(this.f82956b));
            for (int i3 : this.f82957c) {
                byteArrayOutputStream.write(ColorResourcesTableCreator.m75857j(i3));
            }
            this.f82958d.m75883d(byteArrayOutputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static byte[] m75855h(char c3) {
        return new byte[]{(byte) (c3 & 255), (byte) ((c3 >> '\b') & 255)};
    }

    /* JADX INFO: renamed from: i */
    static byte[] m75856i(Context context, Map map) throws IOException {
        PackageInfo packageInfo;
        if (map.entrySet().isEmpty()) {
            throw new IllegalArgumentException("No color resources provided for harmonization.");
        }
        PackageInfo packageInfo2 = new PackageInfo(127, context.getPackageName());
        HashMap map2 = new HashMap();
        ColorResource colorResource = null;
        for (Map.Entry entry : map.entrySet()) {
            ColorResource colorResource2 = new ColorResource(((Integer) entry.getKey()).intValue(), context.getResources().getResourceName(((Integer) entry.getKey()).intValue()), ((Integer) entry.getValue()).intValue());
            if (!context.getResources().getResourceTypeName(((Integer) entry.getKey()).intValue()).equals("color")) {
                throw new IllegalArgumentException("Non color resource found: name=" + colorResource2.f82916d + ", typeId=" + Integer.toHexString(colorResource2.f82914b & 255));
            }
            if (colorResource2.f82913a == 1) {
                packageInfo = f82911b;
            } else {
                if (colorResource2.f82913a != 127) {
                    throw new IllegalArgumentException("Not supported with unknown package id: " + ((int) colorResource2.f82913a));
                }
                packageInfo = packageInfo2;
            }
            if (!map2.containsKey(packageInfo)) {
                map2.put(packageInfo, new ArrayList());
            }
            ((List) map2.get(packageInfo)).add(colorResource2);
            colorResource = colorResource2;
        }
        byte b3 = colorResource.f82914b;
        f82910a = b3;
        if (b3 == 0) {
            throw new IllegalArgumentException("No color resources found for harmonization.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new ResTable(map2).m75874b(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static byte[] m75857j(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static byte[] m75858k(short s2) {
        return new byte[]{(byte) (s2 & 255), (byte) ((s2 >> 8) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static byte[] m75859l(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length * 2;
        byte[] bArr = new byte[length + 4];
        byte[] bArrM75858k = m75858k((short) charArray.length);
        bArr[0] = bArrM75858k[0];
        bArr[1] = bArrM75858k[1];
        for (int i3 = 0; i3 < charArray.length; i3++) {
            byte[] bArrM75855h = m75855h(charArray[i3]);
            int i4 = i3 * 2;
            bArr[i4 + 2] = bArrM75855h[0];
            bArr[i4 + 3] = bArrM75855h[1];
        }
        bArr[length + 2] = 0;
        bArr[length + 3] = 0;
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static byte[] m75860m(String str) {
        byte[] bytes = str.getBytes(Charset.forName(C16907C.UTF8_NAME));
        byte length = (byte) bytes.length;
        int length2 = bytes.length;
        byte[] bArr = new byte[length2 + 3];
        System.arraycopy(bytes, 0, bArr, 2, length);
        bArr[1] = length;
        bArr[0] = length;
        bArr[length2 + 2] = 0;
        return bArr;
    }
}
