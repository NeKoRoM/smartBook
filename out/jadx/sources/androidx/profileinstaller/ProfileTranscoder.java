package androidx.profileinstaller;

import androidx.annotation.RequiresApi;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
class ProfileTranscoder {

    /* JADX INFO: renamed from: a */
    static final byte[] f46372a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b */
    static final byte[] f46373b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: A */
    private static void m39496A(InputStream inputStream) {
        Encoding.m39454h(inputStream);
        int iM39456j = Encoding.m39456j(inputStream);
        if (iM39456j == 6 || iM39456j == 7) {
            return;
        }
        while (iM39456j > 0) {
            Encoding.m39456j(inputStream);
            for (int iM39456j2 = Encoding.m39456j(inputStream); iM39456j2 > 0; iM39456j2--) {
                Encoding.m39454h(inputStream);
            }
            iM39456j--;
        }
    }

    /* JADX INFO: renamed from: B */
    static boolean m39497B(OutputStream outputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        if (Arrays.equals(bArr, ProfileVersion.f46384a)) {
            m39509N(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f46385b)) {
            m39508M(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f46387d)) {
            m39506K(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f46386c)) {
            m39507L(outputStream, dexProfileDataArr);
            return true;
        }
        if (!Arrays.equals(bArr, ProfileVersion.f46388e)) {
            return false;
        }
        m39505J(outputStream, dexProfileDataArr);
        return true;
    }

    /* JADX INFO: renamed from: C */
    private static void m39498C(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int[] iArr = dexProfileData.f46360h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            Encoding.m39462p(outputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: D */
    private static WritableFileSection m39499D(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Encoding.m39462p(byteArrayOutputStream, dexProfileDataArr.length);
            int i3 = 2;
            for (DexProfileData dexProfileData : dexProfileDataArr) {
                Encoding.m39463q(byteArrayOutputStream, dexProfileData.f46355c);
                Encoding.m39463q(byteArrayOutputStream, dexProfileData.f46356d);
                Encoding.m39463q(byteArrayOutputStream, dexProfileData.f46359g);
                String strM39520j = m39520j(dexProfileData.f46353a, dexProfileData.f46354b, ProfileVersion.f46384a);
                int iM39457k = Encoding.m39457k(strM39520j);
                Encoding.m39462p(byteArrayOutputStream, iM39457k);
                i3 = i3 + 14 + iM39457k;
                Encoding.m39460n(byteArrayOutputStream, strM39520j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i3 == byteArray.length) {
                WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.DEX_FILES, i3, byteArray, false);
                byteArrayOutputStream.close();
                return writableFileSection;
            }
            throw Encoding.m39449c("Expected size " + i3 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    static void m39500E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f46372a);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: F */
    private static void m39501F(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        m39504I(outputStream, dexProfileData);
        m39498C(outputStream, dexProfileData);
        m39503H(outputStream, dexProfileData);
    }

    /* JADX INFO: renamed from: G */
    private static void m39502G(OutputStream outputStream, DexProfileData dexProfileData, String str) throws IOException {
        Encoding.m39462p(outputStream, Encoding.m39457k(str));
        Encoding.m39462p(outputStream, dexProfileData.f46357e);
        Encoding.m39463q(outputStream, dexProfileData.f46358f);
        Encoding.m39463q(outputStream, dexProfileData.f46355c);
        Encoding.m39463q(outputStream, dexProfileData.f46359g);
        Encoding.m39460n(outputStream, str);
    }

    /* JADX INFO: renamed from: H */
    private static void m39503H(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        byte[] bArr = new byte[m39521k(dexProfileData.f46359g)];
        for (Map.Entry entry : dexProfileData.f46361i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                m39536z(bArr, 2, iIntValue, dexProfileData);
            }
            if ((iIntValue2 & 4) != 0) {
                m39536z(bArr, 4, iIntValue, dexProfileData);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: I */
    private static void m39504I(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int i3 = 0;
        for (Map.Entry entry : dexProfileData.f46361i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                Encoding.m39462p(outputStream, iIntValue - i3);
                Encoding.m39462p(outputStream, 0);
                i3 = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private static void m39505J(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        Encoding.m39462p(outputStream, dexProfileDataArr.length);
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            String strM39520j = m39520j(dexProfileData.f46353a, dexProfileData.f46354b, ProfileVersion.f46388e);
            Encoding.m39462p(outputStream, Encoding.m39457k(strM39520j));
            Encoding.m39462p(outputStream, dexProfileData.f46361i.size());
            Encoding.m39462p(outputStream, dexProfileData.f46360h.length);
            Encoding.m39463q(outputStream, dexProfileData.f46355c);
            Encoding.m39460n(outputStream, strM39520j);
            Iterator it = dexProfileData.f46361i.keySet().iterator();
            while (it.hasNext()) {
                Encoding.m39462p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i3 : dexProfileData.f46360h) {
                Encoding.m39462p(outputStream, i3);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private static void m39506K(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        Encoding.m39464r(outputStream, dexProfileDataArr.length);
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            int size = dexProfileData.f46361i.size() * 4;
            String strM39520j = m39520j(dexProfileData.f46353a, dexProfileData.f46354b, ProfileVersion.f46387d);
            Encoding.m39462p(outputStream, Encoding.m39457k(strM39520j));
            Encoding.m39462p(outputStream, dexProfileData.f46360h.length);
            Encoding.m39463q(outputStream, size);
            Encoding.m39463q(outputStream, dexProfileData.f46355c);
            Encoding.m39460n(outputStream, strM39520j);
            Iterator it = dexProfileData.f46361i.keySet().iterator();
            while (it.hasNext()) {
                Encoding.m39462p(outputStream, ((Integer) it.next()).intValue());
                Encoding.m39462p(outputStream, 0);
            }
            for (int i3 : dexProfileData.f46360h) {
                Encoding.m39462p(outputStream, i3);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private static void m39507L(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        byte[] bArrM39512b = m39512b(dexProfileDataArr, ProfileVersion.f46386c);
        Encoding.m39464r(outputStream, dexProfileDataArr.length);
        Encoding.m39459m(outputStream, bArrM39512b);
    }

    /* JADX INFO: renamed from: M */
    private static void m39508M(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        byte[] bArrM39512b = m39512b(dexProfileDataArr, ProfileVersion.f46385b);
        Encoding.m39464r(outputStream, dexProfileDataArr.length);
        Encoding.m39459m(outputStream, bArrM39512b);
    }

    /* JADX INFO: renamed from: N */
    private static void m39509N(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        m39510O(outputStream, dexProfileDataArr);
    }

    /* JADX INFO: renamed from: O */
    private static void m39510O(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m39499D(dexProfileDataArr));
        arrayList.add(m39513c(dexProfileDataArr));
        arrayList.add(m39514d(dexProfileDataArr));
        long length2 = ((long) ProfileVersion.f46384a.length) + ((long) f46372a.length) + 4 + ((long) (arrayList.size() * 16));
        Encoding.m39463q(outputStream, arrayList.size());
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            WritableFileSection writableFileSection = (WritableFileSection) arrayList.get(i3);
            Encoding.m39463q(outputStream, writableFileSection.f46391a.m39466b());
            Encoding.m39463q(outputStream, length2);
            if (writableFileSection.f46394d) {
                byte[] bArr = writableFileSection.f46393c;
                long length3 = bArr.length;
                byte[] bArrM39448b = Encoding.m39448b(bArr);
                arrayList2.add(bArrM39448b);
                Encoding.m39463q(outputStream, bArrM39448b.length);
                Encoding.m39463q(outputStream, length3);
                length = bArrM39448b.length;
            } else {
                arrayList2.add(writableFileSection.f46393c);
                Encoding.m39463q(outputStream, writableFileSection.f46393c.length);
                Encoding.m39463q(outputStream, 0L);
                length = writableFileSection.f46393c.length;
            }
            length2 += (long) length;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            outputStream.write((byte[]) arrayList2.get(i4));
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m39511a(DexProfileData dexProfileData) {
        Iterator it = dexProfileData.f46361i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m39512b(DexProfileData[] dexProfileDataArr, byte[] bArr) throws IOException {
        int i3 = 0;
        int iM39457k = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            iM39457k += Encoding.m39457k(m39520j(dexProfileData.f46353a, dexProfileData.f46354b, bArr)) + 16 + (dexProfileData.f46357e * 2) + dexProfileData.f46358f + m39521k(dexProfileData.f46359g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM39457k);
        if (Arrays.equals(bArr, ProfileVersion.f46386c)) {
            int length = dexProfileDataArr.length;
            while (i3 < length) {
                DexProfileData dexProfileData2 = dexProfileDataArr[i3];
                m39502G(byteArrayOutputStream, dexProfileData2, m39520j(dexProfileData2.f46353a, dexProfileData2.f46354b, bArr));
                m39501F(byteArrayOutputStream, dexProfileData2);
                i3++;
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                m39502G(byteArrayOutputStream, dexProfileData3, m39520j(dexProfileData3.f46353a, dexProfileData3.f46354b, bArr));
            }
            int length2 = dexProfileDataArr.length;
            while (i3 < length2) {
                m39501F(byteArrayOutputStream, dexProfileDataArr[i3]);
                i3++;
            }
        }
        if (byteArrayOutputStream.size() == iM39457k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw Encoding.m39449c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM39457k);
    }

    /* JADX INFO: renamed from: c */
    private static WritableFileSection m39513c(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = 0;
        for (int i4 = 0; i4 < dexProfileDataArr.length; i4++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i4];
                Encoding.m39462p(byteArrayOutputStream, i4);
                Encoding.m39462p(byteArrayOutputStream, dexProfileData.f46357e);
                i3 = i3 + 4 + (dexProfileData.f46357e * 2);
                m39498C(byteArrayOutputStream, dexProfileData);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i3 == byteArray.length) {
            WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.CLASSES, i3, byteArray, true);
            byteArrayOutputStream.close();
            return writableFileSection;
        }
        throw Encoding.m39449c("Expected size " + i3 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: d */
    private static WritableFileSection m39514d(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = 0;
        for (int i4 = 0; i4 < dexProfileDataArr.length; i4++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i4];
                int iM39511a = m39511a(dexProfileData);
                byte[] bArrM39515e = m39515e(dexProfileData);
                byte[] bArrM39516f = m39516f(dexProfileData);
                Encoding.m39462p(byteArrayOutputStream, i4);
                int length = bArrM39515e.length + 2 + bArrM39516f.length;
                Encoding.m39463q(byteArrayOutputStream, length);
                Encoding.m39462p(byteArrayOutputStream, iM39511a);
                byteArrayOutputStream.write(bArrM39515e);
                byteArrayOutputStream.write(bArrM39516f);
                i3 = i3 + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i3 == byteArray.length) {
            WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.METHODS, i3, byteArray, true);
            byteArrayOutputStream.close();
            return writableFileSection;
        }
        throw Encoding.m39449c("Expected size " + i3 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m39515e(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m39503H(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private static byte[] m39516f(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m39504I(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m39517g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "!");
        }
        return StringUtils.PROCESS_POSTFIX_DELIMITER.equals(str2) ? str.replace("!", StringUtils.PROCESS_POSTFIX_DELIMITER) : str;
    }

    /* JADX INFO: renamed from: h */
    private static String m39518h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: i */
    private static DexProfileData m39519i(DexProfileData[] dexProfileDataArr, String str) {
        if (dexProfileDataArr.length <= 0) {
            return null;
        }
        String strM39518h = m39518h(str);
        for (int i3 = 0; i3 < dexProfileDataArr.length; i3++) {
            if (dexProfileDataArr[i3].f46354b.equals(strM39518h)) {
                return dexProfileDataArr[i3];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static String m39520j(String str, String str2, byte[] bArr) {
        String strM39543a = ProfileVersion.m39543a(bArr);
        if (str.length() <= 0) {
            return m39517g(str2, strM39543a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return m39517g(str2, strM39543a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + ProfileVersion.m39543a(bArr) + str2;
    }

    /* JADX INFO: renamed from: k */
    private static int m39521k(int i3) {
        return m39535y(i3 * 2) / 8;
    }

    /* JADX INFO: renamed from: l */
    private static int m39522l(int i3, int i4, int i5) {
        if (i3 == 1) {
            throw Encoding.m39449c("HOT methods are not stored in the bitmap");
        }
        if (i3 == 2) {
            return i4;
        }
        if (i3 == 4) {
            return i4 + i5;
        }
        throw Encoding.m39449c("Unexpected flag: " + i3);
    }

    /* JADX INFO: renamed from: m */
    private static int[] m39523m(InputStream inputStream, int i3) {
        int[] iArr = new int[i3];
        int iM39454h = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iM39454h += Encoding.m39454h(inputStream);
            iArr[i4] = iM39454h;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    private static int m39524n(BitSet bitSet, int i3, int i4) {
        int i5 = bitSet.get(m39522l(2, i3, i4)) ? 2 : 0;
        return bitSet.get(m39522l(4, i3, i4)) ? i5 | 4 : i5;
    }

    /* JADX INFO: renamed from: o */
    static byte[] m39525o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, Encoding.m39450d(inputStream, bArr.length))) {
            return Encoding.m39450d(inputStream, ProfileVersion.f46385b.length);
        }
        throw Encoding.m39449c("Invalid magic");
    }

    /* JADX INFO: renamed from: p */
    private static void m39526p(InputStream inputStream, DexProfileData dexProfileData) {
        int iAvailable = inputStream.available() - dexProfileData.f46358f;
        int iM39454h = 0;
        while (inputStream.available() > iAvailable) {
            iM39454h += Encoding.m39454h(inputStream);
            dexProfileData.f46361i.put(Integer.valueOf(iM39454h), 1);
            for (int iM39454h2 = Encoding.m39454h(inputStream); iM39454h2 > 0; iM39454h2--) {
                m39496A(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw Encoding.m39449c("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: renamed from: q */
    static DexProfileData[] m39527q(InputStream inputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) {
        if (Arrays.equals(bArr, ProfileVersion.f46389f)) {
            if (Arrays.equals(ProfileVersion.f46384a, bArr2)) {
                throw Encoding.m39449c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m39528r(inputStream, bArr, dexProfileDataArr);
        }
        if (Arrays.equals(bArr, ProfileVersion.f46390g)) {
            return m39530t(inputStream, bArr2, dexProfileDataArr);
        }
        throw Encoding.m39449c("Unsupported meta version");
    }

    /* JADX INFO: renamed from: r */
    static DexProfileData[] m39528r(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        if (!Arrays.equals(bArr, ProfileVersion.f46389f)) {
            throw Encoding.m39449c("Unsupported meta version");
        }
        int iM39456j = Encoding.m39456j(inputStream);
        byte[] bArrM39451e = Encoding.m39451e(inputStream, (int) Encoding.m39455i(inputStream), (int) Encoding.m39455i(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m39449c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM39451e);
        try {
            DexProfileData[] dexProfileDataArrM39529s = m39529s(byteArrayInputStream, iM39456j, dexProfileDataArr);
            byteArrayInputStream.close();
            return dexProfileDataArrM39529s;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    private static DexProfileData[] m39529s(InputStream inputStream, int i3, DexProfileData[] dexProfileDataArr) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i3 != dexProfileDataArr.length) {
            throw Encoding.m39449c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i3];
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM39454h = Encoding.m39454h(inputStream);
            iArr[i4] = Encoding.m39454h(inputStream);
            strArr[i4] = Encoding.m39452f(inputStream, iM39454h);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            DexProfileData dexProfileData = dexProfileDataArr[i5];
            if (!dexProfileData.f46354b.equals(strArr[i5])) {
                throw Encoding.m39449c("Order of dexfiles in metadata did not match baseline");
            }
            int i6 = iArr[i5];
            dexProfileData.f46357e = i6;
            dexProfileData.f46360h = m39523m(inputStream, i6);
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: t */
    static DexProfileData[] m39530t(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        int iM39454h = Encoding.m39454h(inputStream);
        byte[] bArrM39451e = Encoding.m39451e(inputStream, (int) Encoding.m39455i(inputStream), (int) Encoding.m39455i(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m39449c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM39451e);
        try {
            DexProfileData[] dexProfileDataArrM39531u = m39531u(byteArrayInputStream, bArr, iM39454h, dexProfileDataArr);
            byteArrayInputStream.close();
            return dexProfileDataArrM39531u;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    private static DexProfileData[] m39531u(InputStream inputStream, byte[] bArr, int i3, DexProfileData[] dexProfileDataArr) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i3 != dexProfileDataArr.length) {
            throw Encoding.m39449c("Mismatched number of dex files found in metadata");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            Encoding.m39454h(inputStream);
            String strM39452f = Encoding.m39452f(inputStream, Encoding.m39454h(inputStream));
            long jM39455i = Encoding.m39455i(inputStream);
            int iM39454h = Encoding.m39454h(inputStream);
            DexProfileData dexProfileDataM39519i = m39519i(dexProfileDataArr, strM39452f);
            if (dexProfileDataM39519i == null) {
                throw Encoding.m39449c("Missing profile key: " + strM39452f);
            }
            dexProfileDataM39519i.f46356d = jM39455i;
            int[] iArrM39523m = m39523m(inputStream, iM39454h);
            if (Arrays.equals(bArr, ProfileVersion.f46388e)) {
                dexProfileDataM39519i.f46357e = iM39454h;
                dexProfileDataM39519i.f46360h = iArrM39523m;
            }
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: v */
    private static void m39532v(InputStream inputStream, DexProfileData dexProfileData) {
        BitSet bitSetValueOf = BitSet.valueOf(Encoding.m39450d(inputStream, Encoding.m39447a(dexProfileData.f46359g * 2)));
        int i3 = 0;
        while (true) {
            int i4 = dexProfileData.f46359g;
            if (i3 >= i4) {
                return;
            }
            int iM39524n = m39524n(bitSetValueOf, i3, i4);
            if (iM39524n != 0) {
                Integer num = (Integer) dexProfileData.f46361i.get(Integer.valueOf(i3));
                if (num == null) {
                    num = 0;
                }
                dexProfileData.f46361i.put(Integer.valueOf(i3), Integer.valueOf(iM39524n | num.intValue()));
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: w */
    static DexProfileData[] m39533w(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ProfileVersion.f46385b)) {
            throw Encoding.m39449c("Unsupported version");
        }
        int iM39456j = Encoding.m39456j(inputStream);
        byte[] bArrM39451e = Encoding.m39451e(inputStream, (int) Encoding.m39455i(inputStream), (int) Encoding.m39455i(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m39449c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM39451e);
        try {
            DexProfileData[] dexProfileDataArrM39534x = m39534x(byteArrayInputStream, str, iM39456j);
            byteArrayInputStream.close();
            return dexProfileDataArrM39534x;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    private static DexProfileData[] m39534x(InputStream inputStream, String str, int i3) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        DexProfileData[] dexProfileDataArr = new DexProfileData[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM39454h = Encoding.m39454h(inputStream);
            int iM39454h2 = Encoding.m39454h(inputStream);
            long jM39455i = Encoding.m39455i(inputStream);
            dexProfileDataArr[i4] = new DexProfileData(str, Encoding.m39452f(inputStream, iM39454h), Encoding.m39455i(inputStream), 0L, iM39454h2, (int) jM39455i, (int) Encoding.m39455i(inputStream), new int[iM39454h2], new TreeMap());
        }
        for (int i5 = 0; i5 < i3; i5++) {
            DexProfileData dexProfileData = dexProfileDataArr[i5];
            m39526p(inputStream, dexProfileData);
            dexProfileData.f46360h = m39523m(inputStream, dexProfileData.f46357e);
            m39532v(inputStream, dexProfileData);
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: y */
    private static int m39535y(int i3) {
        return (i3 + 7) & (-8);
    }

    /* JADX INFO: renamed from: z */
    private static void m39536z(byte[] bArr, int i3, int i4, DexProfileData dexProfileData) {
        int iM39522l = m39522l(i3, i4, dexProfileData.f46359g);
        int i5 = iM39522l / 8;
        bArr[i5] = (byte) ((1 << (iM39522l % 8)) | bArr[i5]);
    }
}
