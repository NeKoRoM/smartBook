package com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.publicsuffix;

import com.yandex.mobile.ads.impl.qb1;
import com.yandex.mobile.ads.impl.v12;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lcom/monetization/ads/embedded/okhttp/src/main/kotlin/okhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "a", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final byte[] f127346e = {42};

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final List<String> f127347f = CollectionsKt.m151033e("*");

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final PublicSuffixDatabase f127348g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f127349h = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AtomicBoolean f127350a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    @NotNull
    private final CountDownLatch f127351b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    private byte[] f127352c;

    /* JADX INFO: renamed from: d */
    private byte[] f127353d;

    /* JADX INFO: renamed from: com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C17564a {
        private C17564a() {
        }

        public /* synthetic */ C17564a(int i3) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0079  */
        /* JADX INFO: renamed from: a */
        public static final String m116087a(byte[] bArr, byte[][] bArr2, int i3) {
            int i4;
            boolean z2;
            int i5;
            int i6;
            int i7 = -1;
            int i8 = PublicSuffixDatabase.f127349h;
            int length = bArr.length;
            int i9 = 0;
            while (i9 < length) {
                int i10 = (i9 + length) / 2;
                while (i10 > i7 && bArr[i10] != 10) {
                    i10 += i7;
                }
                int i11 = i10 + 1;
                int i12 = 1;
                while (true) {
                    i4 = i11 + i12;
                    if (bArr[i4] == 10) {
                        break;
                    }
                    i12++;
                }
                int i13 = i4 - i11;
                int i14 = i3;
                boolean z3 = false;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    if (z3) {
                        i5 = 46;
                        z2 = false;
                    } else {
                        byte b3 = bArr2[i14][i15];
                        byte[] bArr3 = v12.f159682a;
                        int i17 = b3 & 255;
                        z2 = z3;
                        i5 = i17;
                    }
                    byte b4 = bArr[i11 + i16];
                    byte[] bArr4 = v12.f159682a;
                    i6 = i5 - (b4 & 255);
                    if (i6 != 0) {
                        break;
                    }
                    i16++;
                    i15++;
                    if (i16 == i13) {
                        break;
                    }
                    if (bArr2[i14].length != i15) {
                        z3 = z2;
                    } else {
                        if (i14 == bArr2.length - 1) {
                            break;
                        }
                        i14++;
                        z3 = true;
                        i15 = -1;
                    }
                }
                if (i6 >= 0) {
                    if (i6 <= 0) {
                        int i18 = i13 - i16;
                        int length2 = bArr2[i14].length - i15;
                        int length3 = bArr2.length;
                        for (int i19 = i14 + 1; i19 < length3; i19++) {
                            length2 += bArr2[i19].length;
                        }
                        if (length2 < i18) {
                            length = i10;
                        } else if (length2 <= i18) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.m151743i(UTF_8, "UTF_8");
                            return new String(bArr, i11, i13, UTF_8);
                        }
                    }
                    i9 = i4 + 1;
                } else {
                    length = i10;
                }
                i7 = -1;
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX INFO: renamed from: a */
    private final List<String> m116084a(List<String> list) {
        String str;
        String strM116087a;
        String str2;
        List<String> listN;
        List<String> listN2;
        if (this.f127350a.get() || !this.f127350a.compareAndSet(false, true)) {
            try {
                this.f127351b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        m116085b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z2 = true;
                    } catch (IOException e3) {
                        int i3 = qb1.f157239c;
                        qb1.f157237a.getClass();
                        qb1.m140020a(5, "Failed to read public suffix list", e3);
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f127352c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i4 = 0; i4 < size; i4++) {
            String str3 = list.get(i4);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.m151743i(UTF_8, "UTF_8");
            byte[] bytes = str3.getBytes(UTF_8);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            bArr[i4] = bytes;
        }
        int i5 = 0;
        while (true) {
            str = null;
            if (i5 >= size) {
                strM116087a = null;
                break;
            }
            byte[] bArr2 = this.f127352c;
            if (bArr2 == null) {
                Intrinsics.m151734B("publicSuffixListBytes");
                bArr2 = null;
            }
            strM116087a = C17564a.m116087a(bArr2, bArr, i5);
            if (strM116087a != null) {
                break;
            }
            i5++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                str2 = null;
                break;
            }
            bArr3[i6] = f127346e;
            byte[] bArr4 = this.f127352c;
            if (bArr4 == null) {
                Intrinsics.m151734B("publicSuffixListBytes");
                bArr4 = null;
            }
            String strM116087a2 = C17564a.m116087a(bArr4, bArr3, i6);
            if (strM116087a2 != null) {
                str2 = strM116087a2;
                break;
            }
            i6++;
        }
        if (str2 != null) {
            int i7 = size - 1;
            for (int i8 = 0; i8 < i7; i8++) {
                byte[] bArr5 = this.f127353d;
                if (bArr5 == null) {
                    Intrinsics.m151734B("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strM116087a3 = C17564a.m116087a(bArr5, bArr, i8);
                if (strM116087a3 != null) {
                    str = strM116087a3;
                    break;
                }
            }
        }
        if (str != null) {
            return StringsKt.m157994N0("!" + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strM116087a == null && str2 == null) {
            return f127347f;
        }
        if (strM116087a == null || (listN = StringsKt.m157994N0(strM116087a, new char[]{'.'}, false, 0, 6, null)) == null) {
            listN = CollectionsKt.m151042n();
        }
        if (str2 == null || (listN2 = StringsKt.m157994N0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listN2 = CollectionsKt.m151042n();
        }
        return listN.size() > listN2.size() ? listN : listN2;
    }

    /* JADX INFO: renamed from: b */
    private final void m116085b() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        BufferedSource bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(resourceAsStream)));
        try {
            byte[] byteArray = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
            byte[] byteArray2 = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(bufferedSourceBuffer, null);
            synchronized (this) {
                Intrinsics.m151741g(byteArray);
                this.f127352c = byteArray;
                Intrinsics.m151741g(byteArray2);
                this.f127353d = byteArray2;
            }
            this.f127351b.countDown();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(bufferedSourceBuffer, th);
                throw th2;
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m116086a(@NotNull String domain) {
        int size;
        int size2;
        Intrinsics.m151744j(domain, "domain");
        String unicode = IDN.toUnicode(domain);
        Intrinsics.m151741g(unicode);
        List<String> listN0 = StringsKt.m157994N0(unicode, new char[]{'.'}, false, 0, 6, null);
        if (Intrinsics.m151739e(CollectionsKt.m151093G0(listN0), "")) {
            listN0 = CollectionsKt.m151134n0(listN0, 1);
        }
        List<String> listM116084a = m116084a(listN0);
        if (listN0.size() == listM116084a.size() && listM116084a.get(0).charAt(0) != '!') {
            return null;
        }
        if (listM116084a.get(0).charAt(0) == '!') {
            size = listN0.size();
            size2 = listM116084a.size();
        } else {
            size = listN0.size();
            size2 = listM116084a.size() + 1;
        }
        int i3 = size - size2;
        List listN1 = StringsKt.m157994N0(domain, new char[]{'.'}, false, 0, 6, null);
        if (Intrinsics.m151739e(CollectionsKt.m151093G0(listN1), "")) {
            listN1 = CollectionsKt.m151134n0(listN1, 1);
        }
        return SequencesKt.m157794B(SequencesKt.m157814q(CollectionsKt.m151120g0(listN1), i3), ".", null, null, 0, null, null, 62, null);
    }
}
