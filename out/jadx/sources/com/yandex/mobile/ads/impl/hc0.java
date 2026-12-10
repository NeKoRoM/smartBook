package com.yandex.mobile.ads.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13293am;
import com.json.C14330zk;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class hc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final ib0[] f153137a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Map<ByteString, Integer> f153138b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f153139c = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hc0$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C21724a {

        /* JADX INFO: renamed from: a */
        private int f153140a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ArrayList f153141b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final BufferedSource f153142c;

        /* JADX INFO: renamed from: d */
        @JvmField
        @NotNull
        public ib0[] f153143d;

        /* JADX INFO: renamed from: e */
        private int f153144e;

        /* JADX INFO: renamed from: f */
        @JvmField
        public int f153145f;

        /* JADX INFO: renamed from: g */
        @JvmField
        public int f153146g;

        public /* synthetic */ C21724a(jd0.C21861b c21861b) {
            this(c21861b, 4096);
        }

        @JvmOverloads
        public C21724a(@NotNull jd0.C21861b source, int i3) {
            Intrinsics.m151744j(source, "source");
            this.f153140a = i3;
            this.f153141b = new ArrayList();
            this.f153142c = Okio.buffer(source);
            this.f153143d = new ib0[8];
            this.f153144e = 7;
        }

        /* JADX INFO: renamed from: a */
        private final int m136950a(int i3) {
            int i4;
            int i5 = 0;
            if (i3 > 0) {
                int length = this.f153143d.length;
                while (true) {
                    length--;
                    i4 = this.f153144e;
                    if (length < i4 || i3 <= 0) {
                        break;
                    }
                    ib0 ib0Var = this.f153143d[length];
                    Intrinsics.m151741g(ib0Var);
                    int i6 = ib0Var.f153702c;
                    i3 -= i6;
                    this.f153146g -= i6;
                    this.f153145f--;
                    i5++;
                }
                ib0[] ib0VarArr = this.f153143d;
                int i7 = i4 + 1;
                System.arraycopy(ib0VarArr, i7, ib0VarArr, i7 + i5, this.f153145f);
                this.f153144e += i5;
            }
            return i5;
        }

        /* JADX INFO: renamed from: a */
        private final void m136951a(ib0 ib0Var) {
            this.f153141b.add(ib0Var);
            int i3 = ib0Var.f153702c;
            int i4 = this.f153140a;
            if (i3 > i4) {
                ArraysKt.m150848C(this.f153143d, null, 0, 0, 6, null);
                this.f153144e = this.f153143d.length - 1;
                this.f153145f = 0;
                this.f153146g = 0;
                return;
            }
            m136950a((this.f153146g + i3) - i4);
            int i5 = this.f153145f + 1;
            ib0[] ib0VarArr = this.f153143d;
            if (i5 > ib0VarArr.length) {
                ib0[] ib0VarArr2 = new ib0[ib0VarArr.length * 2];
                System.arraycopy(ib0VarArr, 0, ib0VarArr2, ib0VarArr.length, ib0VarArr.length);
                this.f153144e = this.f153143d.length - 1;
                this.f153143d = ib0VarArr2;
            }
            int i6 = this.f153144e;
            this.f153144e = i6 - 1;
            this.f153143d[i6] = ib0Var;
            this.f153145f++;
            this.f153146g += i3;
        }

        /* JADX INFO: renamed from: b */
        private final ByteString m136952b(int i3) throws IOException {
            if (i3 >= 0 && i3 <= hc0.m136949b().length - 1) {
                return hc0.m136949b()[i3].f153700a;
            }
            int length = this.f153144e + 1 + (i3 - hc0.m136949b().length);
            if (length >= 0) {
                ib0[] ib0VarArr = this.f153143d;
                if (length < ib0VarArr.length) {
                    ib0 ib0Var = ib0VarArr[length];
                    Intrinsics.m151741g(ib0Var);
                    return ib0Var.f153700a;
                }
            }
            throw new IOException("Header index too large " + (i3 + 1));
        }

        /* JADX INFO: renamed from: c */
        private final void m136953c(int i3) throws IOException {
            if (i3 >= 0 && i3 <= hc0.m136949b().length - 1) {
                this.f153141b.add(hc0.m136949b()[i3]);
                return;
            }
            int length = this.f153144e + 1 + (i3 - hc0.m136949b().length);
            if (length >= 0) {
                ib0[] ib0VarArr = this.f153143d;
                if (length < ib0VarArr.length) {
                    ArrayList arrayList = this.f153141b;
                    ib0 ib0Var = ib0VarArr[length];
                    Intrinsics.m151741g(ib0Var);
                    arrayList.add(ib0Var);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i3 + 1));
        }

        /* JADX INFO: renamed from: a */
        public final int m136954a(int i3, int i4) throws IOException {
            int i5 = i3 & i4;
            if (i5 < i4) {
                return i5;
            }
            int i6 = 0;
            while (true) {
                byte b3 = this.f153142c.readByte();
                byte[] bArr = v12.f159682a;
                int i7 = b3 & 255;
                if ((b3 & 128) == 0) {
                    return i4 + (i7 << i6);
                }
                i4 += (b3 & Ascii.DEL) << i6;
                i6 += 7;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<ib0> m136955a() {
            List<ib0> listO1 = CollectionsKt.m151137o1(this.f153141b);
            this.f153141b.clear();
            return listO1;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final ByteString m136956b() throws IOException {
            byte b3 = this.f153142c.readByte();
            byte[] bArr = v12.f159682a;
            int i3 = b3 & 255;
            boolean z2 = (b3 & 128) == 128;
            long jM136954a = m136954a(i3, 127);
            if (!z2) {
                return this.f153142c.readByteString(jM136954a);
            }
            Buffer buffer = new Buffer();
            int i4 = de0.f151489d;
            de0.m135438a(this.f153142c, jM136954a, buffer);
            return buffer.readByteString();
        }

        /* JADX INFO: renamed from: c */
        public final void m136957c() throws IOException {
            while (!this.f153142c.exhausted()) {
                int iM141821a = v12.m141821a(this.f153142c.readByte());
                if (iM141821a == 128) {
                    throw new IOException("index == 0");
                }
                if ((iM141821a & 128) == 128) {
                    m136953c(m136954a(iM141821a, 127) - 1);
                } else if (iM141821a == 64) {
                    int i3 = hc0.f153139c;
                    m136951a(new ib0(hc0.m136948a(m136956b()), m136956b()));
                } else if ((iM141821a & 64) == 64) {
                    m136951a(new ib0(m136952b(m136954a(iM141821a, 63) - 1), m136956b()));
                } else if ((iM141821a & 32) == 32) {
                    int iM136954a = m136954a(iM141821a, 31);
                    this.f153140a = iM136954a;
                    if (iM136954a < 0 || iM136954a > 4096) {
                        throw new IOException("Invalid dynamic table size update " + this.f153140a);
                    }
                    int i4 = this.f153146g;
                    if (iM136954a < i4) {
                        if (iM136954a == 0) {
                            ArraysKt.m150848C(this.f153143d, null, 0, 0, 6, null);
                            this.f153144e = this.f153143d.length - 1;
                            this.f153145f = 0;
                            this.f153146g = 0;
                        } else {
                            m136950a(i4 - iM136954a);
                        }
                    }
                } else if (iM141821a == 16 || iM141821a == 0) {
                    int i5 = hc0.f153139c;
                    this.f153141b.add(new ib0(hc0.m136948a(m136956b()), m136956b()));
                } else {
                    this.f153141b.add(new ib0(m136952b(m136954a(iM141821a, 15) - 1), m136956b()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hc0$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C21725b {

        /* JADX INFO: renamed from: a */
        private final boolean f153147a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Buffer f153148b;

        /* JADX INFO: renamed from: c */
        private int f153149c;

        /* JADX INFO: renamed from: d */
        private boolean f153150d;

        /* JADX INFO: renamed from: e */
        @JvmField
        public int f153151e;

        /* JADX INFO: renamed from: f */
        @JvmField
        @NotNull
        public ib0[] f153152f;

        /* JADX INFO: renamed from: g */
        private int f153153g;

        /* JADX INFO: renamed from: h */
        @JvmField
        public int f153154h;

        /* JADX INFO: renamed from: i */
        @JvmField
        public int f153155i;

        @JvmOverloads
        public C21725b(int i3, boolean z2, @NotNull Buffer out) {
            Intrinsics.m151744j(out, "out");
            this.f153147a = z2;
            this.f153148b = out;
            this.f153149c = Integer.MAX_VALUE;
            this.f153151e = i3;
            this.f153152f = new ib0[8];
            this.f153153g = 7;
        }

        public /* synthetic */ C21725b(Buffer buffer) {
            this(4096, true, buffer);
        }

        /* JADX INFO: renamed from: a */
        private final void m136958a(int i3) {
            int i4;
            if (i3 > 0) {
                int length = this.f153152f.length - 1;
                int i5 = 0;
                while (true) {
                    i4 = this.f153153g;
                    if (length < i4 || i3 <= 0) {
                        break;
                    }
                    ib0 ib0Var = this.f153152f[length];
                    Intrinsics.m151741g(ib0Var);
                    i3 -= ib0Var.f153702c;
                    int i6 = this.f153155i;
                    ib0 ib0Var2 = this.f153152f[length];
                    Intrinsics.m151741g(ib0Var2);
                    this.f153155i = i6 - ib0Var2.f153702c;
                    this.f153154h--;
                    i5++;
                    length--;
                }
                ib0[] ib0VarArr = this.f153152f;
                int i7 = i4 + 1;
                System.arraycopy(ib0VarArr, i7, ib0VarArr, i7 + i5, this.f153154h);
                ib0[] ib0VarArr2 = this.f153152f;
                int i8 = this.f153153g + 1;
                Arrays.fill(ib0VarArr2, i8, i8 + i5, (Object) null);
                this.f153153g += i5;
            }
        }

        /* JADX INFO: renamed from: a */
        private final void m136959a(ib0 ib0Var) {
            int i3 = ib0Var.f153702c;
            int i4 = this.f153151e;
            if (i3 > i4) {
                ArraysKt.m150848C(this.f153152f, null, 0, 0, 6, null);
                this.f153153g = this.f153152f.length - 1;
                this.f153154h = 0;
                this.f153155i = 0;
                return;
            }
            m136958a((this.f153155i + i3) - i4);
            int i5 = this.f153154h + 1;
            ib0[] ib0VarArr = this.f153152f;
            if (i5 > ib0VarArr.length) {
                ib0[] ib0VarArr2 = new ib0[ib0VarArr.length * 2];
                System.arraycopy(ib0VarArr, 0, ib0VarArr2, ib0VarArr.length, ib0VarArr.length);
                this.f153153g = this.f153152f.length - 1;
                this.f153152f = ib0VarArr2;
            }
            int i6 = this.f153153g;
            this.f153153g = i6 - 1;
            this.f153152f[i6] = ib0Var;
            this.f153154h++;
            this.f153155i += i3;
        }

        /* JADX INFO: renamed from: a */
        public final void m136960a(int i3, int i4, int i5) {
            if (i3 < i4) {
                this.f153148b.writeByte(i3 | i5);
                return;
            }
            this.f153148b.writeByte(i5 | i4);
            int i6 = i3 - i4;
            while (i6 >= 128) {
                this.f153148b.writeByte(128 | (i6 & 127));
                i6 >>>= 7;
            }
            this.f153148b.writeByte(i6);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x007d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0086  */
        /* JADX WARN: Code duplicated, block: B:30:0x0095  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ae A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:41:0x00da  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:55:0x00a4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00ba A[SYNTHETIC] */
        /* JADX INFO: renamed from: a */
        public final void m136961a(@NotNull ArrayList headerBlock) throws IOException {
            int length;
            int length2;
            int i3;
            int length3;
            ib0 ib0Var;
            ib0 ib0Var2;
            Intrinsics.m151744j(headerBlock, "headerBlock");
            if (this.f153150d) {
                int i4 = this.f153149c;
                if (i4 < this.f153151e) {
                    m136960a(i4, 31, 32);
                }
                this.f153150d = false;
                this.f153149c = Integer.MAX_VALUE;
                m136960a(this.f153151e, 31, 32);
            }
            int size = headerBlock.size();
            for (int i5 = 0; i5 < size; i5++) {
                ib0 ib0Var3 = (ib0) headerBlock.get(i5);
                ByteString asciiLowercase = ib0Var3.f153700a.toAsciiLowercase();
                ByteString byteString = ib0Var3.f153701b;
                Integer num = (Integer) hc0.m136947a().get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 <= length2 && length2 < 8) {
                        if (Intrinsics.m151739e(hc0.m136949b()[iIntValue].f153701b, byteString)) {
                            length = length2;
                        } else if (Intrinsics.m151739e(hc0.m136949b()[length2].f153701b, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.f153152f.length;
                            for (i3 = this.f153153g + 1; i3 < length3; i3++) {
                                ib0Var = this.f153152f[i3];
                                Intrinsics.m151741g(ib0Var);
                                if (Intrinsics.m151739e(ib0Var.f153700a, asciiLowercase)) {
                                    ib0Var2 = this.f153152f[i3];
                                    Intrinsics.m151741g(ib0Var2);
                                    if (Intrinsics.m151739e(ib0Var2.f153701b, byteString)) {
                                        length2 = hc0.m136949b().length + (i3 - this.f153153g);
                                        break;
                                    } else if (length == -1) {
                                        length = (i3 - this.f153153g) + hc0.m136949b().length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            m136960a(length2, 127, 128);
                        } else if (length == -1) {
                            this.f153148b.writeByte(64);
                            m136962a(asciiLowercase);
                            m136962a(byteString);
                            m136959a(ib0Var3);
                        } else if (asciiLowercase.startsWith(ib0.f153694d) || Intrinsics.m151739e(ib0.f153699i, asciiLowercase)) {
                            m136960a(length, 63, 64);
                            m136962a(byteString);
                            m136959a(ib0Var3);
                        } else {
                            m136960a(length, 15, 0);
                            m136962a(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.f153152f.length;
                    while (i3 < length3) {
                        ib0Var = this.f153152f[i3];
                        Intrinsics.m151741g(ib0Var);
                        if (Intrinsics.m151739e(ib0Var.f153700a, asciiLowercase)) {
                            ib0Var2 = this.f153152f[i3];
                            Intrinsics.m151741g(ib0Var2);
                            if (Intrinsics.m151739e(ib0Var2.f153701b, byteString)) {
                                length2 = hc0.m136949b().length + (i3 - this.f153153g);
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.f153153g) + hc0.m136949b().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    m136960a(length2, 127, 128);
                } else if (length == -1) {
                    this.f153148b.writeByte(64);
                    m136962a(asciiLowercase);
                    m136962a(byteString);
                    m136959a(ib0Var3);
                } else if (asciiLowercase.startsWith(ib0.f153694d)) {
                    m136960a(length, 63, 64);
                    m136962a(byteString);
                    m136959a(ib0Var3);
                } else {
                    m136960a(length, 63, 64);
                    m136962a(byteString);
                    m136959a(ib0Var3);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m136962a(@NotNull ByteString data) throws IOException {
            Intrinsics.m151744j(data, "data");
            if (!this.f153147a || de0.m135436a(data) >= data.size()) {
                m136960a(data.size(), 127, 0);
                this.f153148b.write(data);
                return;
            }
            Buffer buffer = new Buffer();
            de0.m135439a(data, buffer);
            ByteString byteString = buffer.readByteString();
            m136960a(byteString.size(), 127, 128);
            this.f153148b.write(byteString);
        }

        /* JADX INFO: renamed from: b */
        public final void m136963b(int i3) {
            int iMin = Math.min(i3, Http2.INITIAL_MAX_FRAME_SIZE);
            int i4 = this.f153151e;
            if (i4 == iMin) {
                return;
            }
            if (iMin < i4) {
                this.f153149c = Math.min(this.f153149c, iMin);
            }
            this.f153150d = true;
            this.f153151e = iMin;
            int i5 = this.f153155i;
            if (iMin < i5) {
                if (iMin != 0) {
                    m136958a(i5 - iMin);
                    return;
                }
                ArraysKt.m150848C(this.f153152f, null, 0, 0, 6, null);
                this.f153153g = this.f153152f.length - 1;
                this.f153154h = 0;
                this.f153155i = 0;
            }
        }
    }

    static {
        ib0 ib0Var = new ib0(ib0.f153699i, "");
        ByteString name = ib0.f153696f;
        ib0 ib0Var2 = new ib0(name, C13293am.f99294a);
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(C13293am.f99295b, "value");
        ByteString.Companion companion = ByteString.INSTANCE;
        ib0 ib0Var3 = new ib0(name, companion.encodeUtf8(C13293am.f99295b));
        ByteString name2 = ib0.f153697g;
        ib0 ib0Var4 = new ib0(name2, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        Intrinsics.m151744j(name2, "name");
        Intrinsics.m151744j("/index.html", "value");
        ib0 ib0Var5 = new ib0(name2, companion.encodeUtf8("/index.html"));
        ByteString name3 = ib0.f153698h;
        ib0 ib0Var6 = new ib0(name3, "http");
        Intrinsics.m151744j(name3, "name");
        Intrinsics.m151744j(HttpRequest.DEFAULT_SCHEME, "value");
        ib0 ib0Var7 = new ib0(name3, companion.encodeUtf8(HttpRequest.DEFAULT_SCHEME));
        ByteString name4 = ib0.f153695e;
        ib0 ib0Var8 = new ib0(name4, "200");
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("204", "value");
        ib0 ib0Var9 = new ib0(name4, companion.encodeUtf8("204"));
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("206", "value");
        ib0 ib0Var10 = new ib0(name4, companion.encodeUtf8("206"));
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("304", "value");
        ib0 ib0Var11 = new ib0(name4, companion.encodeUtf8("304"));
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("400", "value");
        ib0 ib0Var12 = new ib0(name4, companion.encodeUtf8("400"));
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("404", "value");
        ib0 ib0Var13 = new ib0(name4, companion.encodeUtf8("404"));
        Intrinsics.m151744j(name4, "name");
        Intrinsics.m151744j("500", "value");
        ib0 ib0Var14 = new ib0(name4, companion.encodeUtf8("500"));
        Intrinsics.m151744j("accept-charset", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var15 = new ib0(companion.encodeUtf8("accept-charset"), companion.encodeUtf8(""));
        Intrinsics.m151744j("accept-encoding", "name");
        Intrinsics.m151744j("gzip, deflate", "value");
        ib0 ib0Var16 = new ib0(companion.encodeUtf8("accept-encoding"), companion.encodeUtf8("gzip, deflate"));
        Intrinsics.m151744j("accept-language", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var17 = new ib0(companion.encodeUtf8("accept-language"), companion.encodeUtf8(""));
        Intrinsics.m151744j("accept-ranges", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var18 = new ib0(companion.encodeUtf8("accept-ranges"), companion.encodeUtf8(""));
        Intrinsics.m151744j("accept", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var19 = new ib0(companion.encodeUtf8("accept"), companion.encodeUtf8(""));
        Intrinsics.m151744j("access-control-allow-origin", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var20 = new ib0(companion.encodeUtf8("access-control-allow-origin"), companion.encodeUtf8(""));
        Intrinsics.m151744j(IronSourceSegment.AGE, "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var21 = new ib0(companion.encodeUtf8(IronSourceSegment.AGE), companion.encodeUtf8(""));
        Intrinsics.m151744j("allow", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var22 = new ib0(companion.encodeUtf8("allow"), companion.encodeUtf8(""));
        Intrinsics.m151744j("authorization", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var23 = new ib0(companion.encodeUtf8("authorization"), companion.encodeUtf8(""));
        Intrinsics.m151744j("cache-control", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var24 = new ib0(companion.encodeUtf8("cache-control"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-disposition", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var25 = new ib0(companion.encodeUtf8("content-disposition"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-encoding", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var26 = new ib0(companion.encodeUtf8("content-encoding"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-language", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var27 = new ib0(companion.encodeUtf8("content-language"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-length", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var28 = new ib0(companion.encodeUtf8("content-length"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-location", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var29 = new ib0(companion.encodeUtf8("content-location"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-range", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var30 = new ib0(companion.encodeUtf8("content-range"), companion.encodeUtf8(""));
        Intrinsics.m151744j("content-type", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var31 = new ib0(companion.encodeUtf8("content-type"), companion.encodeUtf8(""));
        Intrinsics.m151744j("cookie", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var32 = new ib0(companion.encodeUtf8("cookie"), companion.encodeUtf8(""));
        Intrinsics.m151744j("date", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var33 = new ib0(companion.encodeUtf8("date"), companion.encodeUtf8(""));
        Intrinsics.m151744j(DownloadModel.ETAG, "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var34 = new ib0(companion.encodeUtf8(DownloadModel.ETAG), companion.encodeUtf8(""));
        Intrinsics.m151744j("expect", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var35 = new ib0(companion.encodeUtf8("expect"), companion.encodeUtf8(""));
        Intrinsics.m151744j("expires", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var36 = new ib0(companion.encodeUtf8("expires"), companion.encodeUtf8(""));
        Intrinsics.m151744j("from", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var37 = new ib0(companion.encodeUtf8("from"), companion.encodeUtf8(""));
        Intrinsics.m151744j("host", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var38 = new ib0(companion.encodeUtf8("host"), companion.encodeUtf8(""));
        Intrinsics.m151744j("if-match", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var39 = new ib0(companion.encodeUtf8("if-match"), companion.encodeUtf8(""));
        Intrinsics.m151744j("if-modified-since", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var40 = new ib0(companion.encodeUtf8("if-modified-since"), companion.encodeUtf8(""));
        Intrinsics.m151744j("if-none-match", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var41 = new ib0(companion.encodeUtf8("if-none-match"), companion.encodeUtf8(""));
        Intrinsics.m151744j("if-range", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var42 = new ib0(companion.encodeUtf8("if-range"), companion.encodeUtf8(""));
        Intrinsics.m151744j("if-unmodified-since", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var43 = new ib0(companion.encodeUtf8("if-unmodified-since"), companion.encodeUtf8(""));
        Intrinsics.m151744j("last-modified", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var44 = new ib0(companion.encodeUtf8("last-modified"), companion.encodeUtf8(""));
        Intrinsics.m151744j("link", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var45 = new ib0(companion.encodeUtf8("link"), companion.encodeUtf8(""));
        Intrinsics.m151744j("location", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var46 = new ib0(companion.encodeUtf8("location"), companion.encodeUtf8(""));
        Intrinsics.m151744j("max-forwards", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var47 = new ib0(companion.encodeUtf8("max-forwards"), companion.encodeUtf8(""));
        Intrinsics.m151744j("proxy-authenticate", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var48 = new ib0(companion.encodeUtf8("proxy-authenticate"), companion.encodeUtf8(""));
        Intrinsics.m151744j("proxy-authorization", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var49 = new ib0(companion.encodeUtf8("proxy-authorization"), companion.encodeUtf8(""));
        Intrinsics.m151744j("range", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var50 = new ib0(companion.encodeUtf8("range"), companion.encodeUtf8(""));
        Intrinsics.m151744j("referer", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var51 = new ib0(companion.encodeUtf8("referer"), companion.encodeUtf8(""));
        Intrinsics.m151744j(ToolBar.REFRESH, "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var52 = new ib0(companion.encodeUtf8(ToolBar.REFRESH), companion.encodeUtf8(""));
        Intrinsics.m151744j("retry-after", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var53 = new ib0(companion.encodeUtf8("retry-after"), companion.encodeUtf8(""));
        Intrinsics.m151744j(C14330zk.f104882a, "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var54 = new ib0(companion.encodeUtf8(C14330zk.f104882a), companion.encodeUtf8(""));
        Intrinsics.m151744j("set-cookie", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var55 = new ib0(companion.encodeUtf8("set-cookie"), companion.encodeUtf8(""));
        Intrinsics.m151744j("strict-transport-security", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var56 = new ib0(companion.encodeUtf8("strict-transport-security"), companion.encodeUtf8(""));
        Intrinsics.m151744j("transfer-encoding", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var57 = new ib0(companion.encodeUtf8("transfer-encoding"), companion.encodeUtf8(""));
        Intrinsics.m151744j("user-agent", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var58 = new ib0(companion.encodeUtf8("user-agent"), companion.encodeUtf8(""));
        Intrinsics.m151744j("vary", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var59 = new ib0(companion.encodeUtf8("vary"), companion.encodeUtf8(""));
        Intrinsics.m151744j("via", "name");
        Intrinsics.m151744j("", "value");
        ib0 ib0Var60 = new ib0(companion.encodeUtf8("via"), companion.encodeUtf8(""));
        Intrinsics.m151744j("www-authenticate", "name");
        Intrinsics.m151744j("", "value");
        f153137a = new ib0[]{ib0Var, ib0Var2, ib0Var3, ib0Var4, ib0Var5, ib0Var6, ib0Var7, ib0Var8, ib0Var9, ib0Var10, ib0Var11, ib0Var12, ib0Var13, ib0Var14, ib0Var15, ib0Var16, ib0Var17, ib0Var18, ib0Var19, ib0Var20, ib0Var21, ib0Var22, ib0Var23, ib0Var24, ib0Var25, ib0Var26, ib0Var27, ib0Var28, ib0Var29, ib0Var30, ib0Var31, ib0Var32, ib0Var33, ib0Var34, ib0Var35, ib0Var36, ib0Var37, ib0Var38, ib0Var39, ib0Var40, ib0Var41, ib0Var42, ib0Var43, ib0Var44, ib0Var45, ib0Var46, ib0Var47, ib0Var48, ib0Var49, ib0Var50, ib0Var51, ib0Var52, ib0Var53, ib0Var54, ib0Var55, ib0Var56, ib0Var57, ib0Var58, ib0Var59, ib0Var60, new ib0(companion.encodeUtf8("www-authenticate"), companion.encodeUtf8(""))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i3 = 0; i3 < 61; i3++) {
            ib0[] ib0VarArr = f153137a;
            if (!linkedHashMap.containsKey(ib0VarArr[i3].f153700a)) {
                linkedHashMap.put(ib0VarArr[i3].f153700a, Integer.valueOf(i3));
            }
        }
        Map<ByteString, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.m151743i(mapUnmodifiableMap, "unmodifiableMap(...)");
        f153138b = mapUnmodifiableMap;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static Map m136947a() {
        return f153138b;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static ByteString m136948a(@NotNull ByteString name) throws IOException {
        Intrinsics.m151744j(name, "name");
        int size = name.size();
        for (int i3 = 0; i3 < size; i3++) {
            byte b3 = name.getByte(i3);
            if (65 <= b3 && b3 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
        return name;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static ib0[] m136949b() {
        return f153137a;
    }
}
