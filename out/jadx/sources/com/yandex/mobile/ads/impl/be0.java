package com.yandex.mobile.ads.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.sdk.AppLovinEventParameters;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.Buffer;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class be0 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private static final char[] f150343j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150344a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150345b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f150346c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f150347d;

    /* JADX INFO: renamed from: e */
    private final int f150348e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final List<String> f150349f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f150350g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final String f150351h;

    /* JADX INFO: renamed from: i */
    private final boolean f150352i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.be0$a */
    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class C21333a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f150353a;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f150356d;

        /* JADX INFO: renamed from: f */
        @NotNull
        private final ArrayList f150358f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private ArrayList f150359g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f150360h;

        /* JADX INFO: renamed from: b */
        @NotNull
        private String f150354b = "";

        /* JADX INFO: renamed from: c */
        @NotNull
        private String f150355c = "";

        /* JADX INFO: renamed from: e */
        private int f150357e = -1;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.be0$a$a */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(int i3) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public static final int m134389a(String str, int i3, int i4) {
                try {
                    int i5 = Integer.parseInt(C21334b.m134394a(str, i3, i4, "", false, false, false, false, 248));
                    if (1 > i5 || i5 >= 65536) {
                        return -1;
                    }
                    return i5;
                } catch (NumberFormatException unused) {
                }
            }

            /* JADX INFO: renamed from: b */
            public static final int m134390b(String str, int i3, int i4) {
                while (i3 < i4) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt == '[') {
                        do {
                            i3++;
                            if (i3 >= i4) {
                                break;
                            }
                        } while (str.charAt(i3) != ']');
                    } else if (cCharAt == ':') {
                        return i3;
                    }
                    i3++;
                }
                return i4;
            }

            /* JADX INFO: renamed from: c */
            public static final int m134391c(String str, int i3, int i4) {
                if (i4 - i3 >= 2) {
                    char cCharAt = str.charAt(i3);
                    if ((Intrinsics.m151746l(cCharAt, 97) >= 0 && Intrinsics.m151746l(cCharAt, 122) <= 0) || (Intrinsics.m151746l(cCharAt, 65) >= 0 && Intrinsics.m151746l(cCharAt, 90) <= 0)) {
                        while (true) {
                            i3++;
                            if (i3 >= i4) {
                                break;
                            }
                            char cCharAt2 = str.charAt(i3);
                            if ('a' > cCharAt2 || cCharAt2 >= '{') {
                                if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                    if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                        if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                            if (cCharAt2 == ':') {
                                                return i3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: renamed from: d */
            public static final int m134392d(String str, int i3, int i4) {
                int i5 = 0;
                while (i3 < i4) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i5++;
                    i3++;
                }
                return i5;
            }
        }

        public C21333a() {
            ArrayList arrayList = new ArrayList();
            this.f150358f = arrayList;
            arrayList.add("");
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21333a m134373a(int i3) {
            if (1 <= i3 && i3 < 65536) {
                this.f150357e = i3;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i3).toString());
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21333a m134374a(@Nullable be0 be0Var, @NotNull String input) throws EOFException {
            int iM141824a;
            int i3;
            char c3;
            Intrinsics.m151744j(input, "input");
            int iM141823a = v12.m141823a(0, input.length(), input);
            int iM141851b = v12.m141851b(iM141823a, input.length(), input);
            int iM134391c = a.m134391c(input, iM141823a, iM141851b);
            byte b3 = -1;
            if (iM134391c != -1) {
                if (StringsKt.m157968O(input, "https:", iM141823a, true)) {
                    this.f150353a = HttpRequest.DEFAULT_SCHEME;
                    iM141823a += 6;
                } else {
                    if (!StringsKt.m157968O(input, "http:", iM141823a, true)) {
                        String strSubstring = input.substring(0, iM134391c);
                        Intrinsics.m151743i(strSubstring, "substring(...)");
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + strSubstring + "'");
                    }
                    this.f150353a = "http";
                    iM141823a += 5;
                }
            } else {
                if (be0Var == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f150353a = be0Var.m134370k();
            }
            int iM134392d = a.m134392d(input, iM141823a, iM141851b);
            byte b4 = Utf8.REPLACEMENT_BYTE;
            byte b5 = 92;
            byte b6 = 47;
            byte b7 = 35;
            if (iM134392d >= 2 || be0Var == null || !Intrinsics.m151739e(be0Var.m134370k(), this.f150353a)) {
                int i4 = iM141823a + iM134392d;
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    iM141824a = v12.m141824a(i4, iM141851b, input, "@/\\?#");
                    byte bCharAt = iM141824a != iM141851b ? input.charAt(iM141824a) : (byte) -1;
                    if (bCharAt == b3 || bCharAt == b7 || bCharAt == b6 || bCharAt == b5 || bCharAt == b4) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z2) {
                            i3 = iM141824a;
                            this.f150355c = this.f150355c + "%40" + C21334b.m134394a(input, i4, i3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                        } else {
                            int iM141827a = v12.m141827a(input, ':', i4, iM141824a);
                            i3 = iM141824a;
                            String strM134394a = C21334b.m134394a(input, i4, iM141827a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                            if (z3) {
                                strM134394a = this.f150354b + "%40" + strM134394a;
                            }
                            this.f150354b = strM134394a;
                            if (iM141827a != i3) {
                                this.f150355c = C21334b.m134394a(input, iM141827a + 1, i3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                                z2 = true;
                            }
                            z3 = true;
                        }
                        i4 = i3 + 1;
                        b7 = 35;
                        b6 = 47;
                        b5 = 92;
                        b4 = Utf8.REPLACEMENT_BYTE;
                        b3 = -1;
                    }
                }
                int iM134390b = a.m134390b(input, i4, iM141824a);
                int i5 = iM134390b + 1;
                if (i5 < iM141824a) {
                    this.f150356d = gc0.m136639a(C21334b.m134395a(input, i4, iM134390b, false, 4));
                    int iM134389a = a.m134389a(input, i5, iM141824a);
                    this.f150357e = iM134389a;
                    if (iM134389a == -1) {
                        String strSubstring2 = input.substring(i5, iM141824a);
                        Intrinsics.m151743i(strSubstring2, "substring(...)");
                        throw new IllegalArgumentException(("Invalid URL port: \"" + strSubstring2 + "\"").toString());
                    }
                } else {
                    this.f150356d = gc0.m136639a(C21334b.m134395a(input, i4, iM134390b, false, 4));
                    String str = this.f150353a;
                    Intrinsics.m151741g(str);
                    this.f150357e = C21334b.m134393a(str);
                }
                if (this.f150356d == null) {
                    String strSubstring3 = input.substring(i4, iM134390b);
                    Intrinsics.m151743i(strSubstring3, "substring(...)");
                    throw new IllegalArgumentException(("Invalid URL host: \"" + strSubstring3 + "\"").toString());
                }
                iM141823a = iM141824a;
            } else {
                this.f150354b = be0Var.m134365f();
                this.f150355c = be0Var.m134361b();
                this.f150356d = be0Var.m134366g();
                this.f150357e = be0Var.m134368i();
                this.f150358f.clear();
                this.f150358f.addAll(be0Var.m134363d());
                if (iM141823a == iM141851b || input.charAt(iM141823a) == '#') {
                    m134376a(be0Var.m134364e());
                }
            }
            int iM141824a2 = v12.m141824a(iM141823a, iM141851b, input, "?#");
            if (iM141823a != iM141824a2) {
                char cCharAt = input.charAt(iM141823a);
                if (cCharAt == '/' || cCharAt == '\\') {
                    this.f150358f.clear();
                    this.f150358f.add("");
                    iM141823a++;
                } else {
                    ArrayList arrayList = this.f150358f;
                    arrayList.set(arrayList.size() - 1, "");
                }
                int i6 = iM141823a;
                while (i6 < iM141824a2) {
                    int iM141824a3 = v12.m141824a(i6, iM141824a2, input, "/\\");
                    boolean z4 = iM141824a3 < iM141824a2;
                    String strM134394a2 = C21334b.m134394a(input, i6, iM141824a3, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                    if (!Intrinsics.m151739e(strM134394a2, ".") && !StringsKt.m157954A(strM134394a2, "%2e", true)) {
                        if (Intrinsics.m151739e(strM134394a2, "..") || StringsKt.m157954A(strM134394a2, "%2e.", true) || StringsKt.m157954A(strM134394a2, ".%2e", true) || StringsKt.m157954A(strM134394a2, "%2e%2e", true)) {
                            ArrayList arrayList2 = this.f150358f;
                            if (((String) arrayList2.remove(arrayList2.size() - 1)).length() != 0 || this.f150358f.isEmpty()) {
                                this.f150358f.add("");
                            } else {
                                ArrayList arrayList3 = this.f150358f;
                                arrayList3.set(arrayList3.size() - 1, "");
                            }
                        } else {
                            ArrayList arrayList4 = this.f150358f;
                            if (((CharSequence) arrayList4.get(arrayList4.size() - 1)).length() == 0) {
                                ArrayList arrayList5 = this.f150358f;
                                arrayList5.set(arrayList5.size() - 1, strM134394a2);
                            } else {
                                this.f150358f.add(strM134394a2);
                            }
                            if (z4) {
                                this.f150358f.add("");
                            }
                        }
                    }
                    i6 = z4 ? iM141824a3 + 1 : iM141824a3;
                }
            }
            if (iM141824a2 >= iM141851b || input.charAt(iM141824a2) != '?') {
                c3 = '#';
            } else {
                c3 = '#';
                int iM141827a2 = v12.m141827a(input, '#', iM141824a2, iM141851b);
                this.f150359g = C21334b.m134396b(C21334b.m134394a(input, iM141824a2 + 1, iM141827a2, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, 208));
                iM141824a2 = iM141827a2;
            }
            if (iM141824a2 < iM141851b && input.charAt(iM141824a2) == c3) {
                this.f150360h = C21334b.m134394a(input, iM141824a2 + 1, iM141851b, "", true, false, false, true, 176);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final be0 m134375a() {
            ArrayList arrayList;
            String str = this.f150353a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strM134395a = C21334b.m134395a(this.f150354b, 0, 0, false, 7);
            String strM134395a2 = C21334b.m134395a(this.f150355c, 0, 0, false, 7);
            String str2 = this.f150356d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int i3 = this.f150357e;
            int i4 = -1;
            if (i3 != -1) {
                i4 = i3;
            } else {
                String scheme = this.f150353a;
                Intrinsics.m151741g(scheme);
                Intrinsics.m151744j(scheme, "scheme");
                if (Intrinsics.m151739e(scheme, "http")) {
                    i4 = 80;
                } else if (Intrinsics.m151739e(scheme, HttpRequest.DEFAULT_SCHEME)) {
                    i4 = 443;
                }
            }
            ArrayList arrayList2 = this.f150358f;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(C21334b.m134395a((String) it.next(), 0, 0, false, 7));
            }
            ArrayList<String> arrayList4 = this.f150359g;
            if (arrayList4 != null) {
                arrayList = new ArrayList(CollectionsKt.m151055y(arrayList4, 10));
                for (String str3 : arrayList4) {
                    arrayList.add(str3 != null ? C21334b.m134395a(str3, 0, 0, true, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.f150360h;
            return new be0(str, strM134395a, strM134395a2, str2, i4, arrayList3, arrayList, str4 != null ? C21334b.m134395a(str4, 0, 0, false, 7) : null, toString());
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m134376a(@Nullable String str) {
            String strM134394a;
            this.f150359g = (str == null || (strM134394a = C21334b.m134394a(str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, 211)) == null) ? null : C21334b.m134396b(strM134394a);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21333a m134377b(@NotNull String host) {
            Intrinsics.m151744j(host, "host");
            String strM136639a = gc0.m136639a(C21334b.m134395a(host, 0, 0, false, 7));
            if (strM136639a != null) {
                this.f150356d = strM136639a;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final ArrayList m134378b() {
            return this.f150358f;
        }

        /* JADX INFO: renamed from: b */
        public final void m134379b(int i3) {
            this.f150357e = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21333a m134380c() {
            Intrinsics.m151744j("", "password");
            this.f150355c = C21334b.m134394a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21333a m134381c(@NotNull String scheme) {
            Intrinsics.m151744j(scheme, "scheme");
            if (StringsKt.m157954A(scheme, "http", true)) {
                this.f150353a = "http";
            } else {
                if (!StringsKt.m157954A(scheme, HttpRequest.DEFAULT_SCHEME, true)) {
                    throw new IllegalArgumentException("unexpected scheme: " + scheme);
                }
                this.f150353a = HttpRequest.DEFAULT_SCHEME;
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21333a m134382d() {
            String str = this.f150356d;
            this.f150356d = str != null ? new Regex("[\"<>^`{|}]").m157912j(str, "") : null;
            int size = this.f150358f.size();
            for (int i3 = 0; i3 < size; i3++) {
                ArrayList arrayList = this.f150358f;
                arrayList.set(i3, C21334b.m134394a((String) arrayList.get(i3), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, 227));
            }
            ArrayList arrayList2 = this.f150359g;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String str2 = (String) arrayList2.get(i4);
                    arrayList2.set(i4, str2 != null ? C21334b.m134394a(str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, 195) : null);
                }
            }
            String str3 = this.f150360h;
            this.f150360h = str3 != null ? C21334b.m134394a(str3, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, 163) : null;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final void m134383d(@Nullable String str) {
            this.f150360h = str;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C21333a m134384e() {
            Intrinsics.m151744j("", AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
            this.f150354b = C21334b.m134394a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final void m134385e(@NotNull String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.f150355c = str;
        }

        /* JADX INFO: renamed from: f */
        public final void m134386f(@NotNull String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.f150354b = str;
        }

        /* JADX INFO: renamed from: g */
        public final void m134387g(@Nullable String str) {
            this.f150356d = str;
        }

        /* JADX INFO: renamed from: h */
        public final void m134388h(@Nullable String str) {
            this.f150353a = str;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
        @NotNull
        public final String toString() {
            StringBuilder out = new StringBuilder();
            String str = this.f150353a;
            if (str != null) {
                out.append(str);
                out.append("://");
            } else {
                out.append("//");
            }
            if (this.f150354b.length() > 0 || this.f150355c.length() > 0) {
                out.append(this.f150354b);
                if (this.f150355c.length() > 0) {
                    out.append(':');
                    out.append(this.f150355c);
                }
                out.append('@');
            }
            String str2 = this.f150356d;
            if (str2 != null) {
                Intrinsics.m151741g(str2);
                if (StringsKt.m158005V(str2, ':', false, 2, null)) {
                    out.append('[');
                    out.append(this.f150356d);
                    out.append(']');
                } else {
                    out.append(this.f150356d);
                }
            }
            int i3 = this.f150357e;
            int i4 = -1;
            if (i3 != -1 || this.f150353a != null) {
                if (i3 == -1) {
                    String scheme = this.f150353a;
                    Intrinsics.m151741g(scheme);
                    Intrinsics.m151744j(scheme, "scheme");
                    i3 = Intrinsics.m151739e(scheme, "http") ? 80 : Intrinsics.m151739e(scheme, HttpRequest.DEFAULT_SCHEME) ? 443 : -1;
                }
                String scheme2 = this.f150353a;
                if (scheme2 != null) {
                    Intrinsics.m151741g(scheme2);
                    Intrinsics.m151744j(scheme2, "scheme");
                    if (Intrinsics.m151739e(scheme2, "http")) {
                        i4 = 80;
                    } else if (Intrinsics.m151739e(scheme2, HttpRequest.DEFAULT_SCHEME)) {
                        i4 = 443;
                    }
                    if (i3 != i4) {
                        out.append(':');
                        out.append(i3);
                    }
                } else {
                    out.append(':');
                    out.append(i3);
                }
            }
            ArrayList arrayList = this.f150358f;
            Intrinsics.m151744j(arrayList, "<this>");
            Intrinsics.m151744j(out, "out");
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                out.append('/');
                out.append((String) arrayList.get(i5));
            }
            if (this.f150359g != null) {
                out.append('?');
                ArrayList arrayList2 = this.f150359g;
                Intrinsics.m151741g(arrayList2);
                Intrinsics.m151744j(arrayList2, "<this>");
                Intrinsics.m151744j(out, "out");
                IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, arrayList2.size()), 2);
                int first = intProgressionT.getFirst();
                int last = intProgressionT.getLast();
                int step = intProgressionT.getStep();
                if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                    while (true) {
                        String str3 = (String) arrayList2.get(first);
                        String str4 = (String) arrayList2.get(first + 1);
                        if (first > 0) {
                            out.append('&');
                        }
                        out.append(str3);
                        if (str4 != null) {
                            out.append(C13832nb.f102278T);
                            out.append(str4);
                        }
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                }
            }
            if (this.f150360h != null) {
                out.append('#');
                out.append(this.f150360h);
            }
            String string = out.toString();
            Intrinsics.m151743i(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.be0$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C21334b {
        private C21334b() {
        }

        public /* synthetic */ C21334b(int i3) {
            this();
        }

        @JvmStatic
        /* JADX INFO: renamed from: a */
        public static int m134393a(@NotNull String scheme) {
            Intrinsics.m151744j(scheme, "scheme");
            if (Intrinsics.m151739e(scheme, "http")) {
                return 80;
            }
            return Intrinsics.m151739e(scheme, HttpRequest.DEFAULT_SCHEME) ? 443 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0122 A[LOOP:2: B:100:0x011c->B:102:0x0122, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:94:0x010b  */
        /* JADX WARN: Code duplicated, block: B:98:0x0114  */
        /* JADX INFO: renamed from: a */
        public static String m134394a(String str, int i3, int i4, String encodeSet, boolean z2, boolean z3, boolean z4, boolean z5, int i5) throws EOFException {
            int i6;
            boolean z6 = false;
            int i7 = (i5 & 1) != 0 ? 0 : i3;
            int length = (i5 & 2) != 0 ? str.length() : i4;
            boolean z7 = (i5 & 8) != 0 ? false : z2;
            boolean z8 = (i5 & 16) != 0 ? false : z3;
            boolean z9 = (i5 & 32) != 0 ? false : z4;
            boolean z10 = (i5 & 64) != 0 ? false : z5;
            Intrinsics.m151744j(str, "<this>");
            Intrinsics.m151744j(encodeSet, "encodeSet");
            int iCharCount = i7;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i8 = 127;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z10) || StringsKt.m158005V(encodeSet, (char) iCodePointAt, z6, 2, null) || ((iCodePointAt == 37 && (!z7 || (z8 && ((i6 = iCharCount + 2) >= length || str.charAt(iCharCount) != '%' || v12.m141822a(str.charAt(iCharCount + 1)) == -1 || v12.m141822a(str.charAt(i6)) == -1)))) || (iCodePointAt == 43 && z9)))) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(str, i7, iCharCount);
                    Buffer buffer2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z7 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z9) {
                                buffer.writeUtf8(z7 ? "+" : "%2B");
                            } else if (iCodePointAt2 < 32 || iCodePointAt2 == i8 || ((iCodePointAt2 >= 128 && !z10) || StringsKt.m158005V(encodeSet, (char) iCodePointAt2, false, 2, null))) {
                                if (buffer2 == null) {
                                    buffer2 = new Buffer();
                                }
                                buffer2.writeUtf8CodePoint(iCodePointAt2);
                                while (!buffer2.exhausted()) {
                                    byte b3 = buffer2.readByte();
                                    buffer.writeByte(37);
                                    buffer.writeByte((int) be0.f150343j[((b3 & 255) >> 4) & 15]);
                                    buffer.writeByte((int) be0.f150343j[b3 & Ascii.f52489SI]);
                                }
                            } else {
                                if (iCodePointAt2 == 37) {
                                    if (z7) {
                                        if (z8) {
                                            int i9 = iCharCount + 2;
                                            if (i9 < length && str.charAt(iCharCount) == '%') {
                                                if (v12.m141822a(str.charAt(iCharCount + 1)) == -1 || v12.m141822a(str.charAt(i9)) == -1) {
                                                }
                                            }
                                        }
                                    }
                                    if (buffer2 == null) {
                                        buffer2 = new Buffer();
                                    }
                                    buffer2.writeUtf8CodePoint(iCodePointAt2);
                                    while (!buffer2.exhausted()) {
                                        byte b4 = buffer2.readByte();
                                        buffer.writeByte(37);
                                        buffer.writeByte((int) be0.f150343j[((b4 & 255) >> 4) & 15]);
                                        buffer.writeByte((int) be0.f150343j[b4 & Ascii.f52489SI]);
                                    }
                                }
                                buffer.writeUtf8CodePoint(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i8 = 127;
                    }
                    return buffer.readUtf8();
                }
                iCharCount += Character.charCount(iCodePointAt);
                z6 = false;
            }
            String strSubstring = str.substring(i7, length);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            return strSubstring;
        }

        /* JADX INFO: renamed from: a */
        public static String m134395a(String str, int i3, int i4, boolean z2, int i5) {
            int i6;
            if ((i5 & 1) != 0) {
                i3 = 0;
            }
            if ((i5 & 2) != 0) {
                i4 = str.length();
            }
            if ((i5 & 4) != 0) {
                z2 = false;
            }
            Intrinsics.m151744j(str, "<this>");
            int iCharCount = i3;
            while (iCharCount < i4) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(str, i3, iCharCount);
                    while (iCharCount < i4) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i6 = iCharCount + 2) < i4) {
                            int iM141822a = v12.m141822a(str.charAt(iCharCount + 1));
                            int iM141822a2 = v12.m141822a(str.charAt(i6));
                            if (iM141822a == -1 || iM141822a2 == -1) {
                                buffer.writeUtf8CodePoint(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                buffer.writeByte((iM141822a << 4) + iM141822a2);
                                iCharCount = Character.charCount(iCodePointAt) + i6;
                            }
                        } else if (iCodePointAt == 43 && z2) {
                            buffer.writeByte(32);
                            iCharCount++;
                        } else {
                            buffer.writeUtf8CodePoint(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return buffer.readUtf8();
                }
                iCharCount++;
            }
            String strSubstring = str.substring(i3, i4);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            return strSubstring;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public static ArrayList m134396b(@NotNull String str) {
            Intrinsics.m151744j(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 <= str.length()) {
                int iJ0 = StringsKt.m158033j0(str, '&', i3, false, 4, null);
                if (iJ0 == -1) {
                    iJ0 = str.length();
                }
                int i4 = iJ0;
                int iJ1 = StringsKt.m158033j0(str, C13832nb.f102278T, i3, false, 4, null);
                if (iJ1 == -1 || iJ1 > i4) {
                    String strSubstring = str.substring(i3, i4);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i3, iJ1);
                    Intrinsics.m151743i(strSubstring2, "substring(...)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iJ1 + 1, i4);
                    Intrinsics.m151743i(strSubstring3, "substring(...)");
                    arrayList.add(strSubstring3);
                }
                i3 = i4 + 1;
            }
            return arrayList;
        }
    }

    public be0(@NotNull String scheme, @NotNull String username, @NotNull String password, @NotNull String host, int i3, @NotNull ArrayList pathSegments, @Nullable ArrayList arrayList, @Nullable String str, @NotNull String url) {
        Intrinsics.m151744j(scheme, "scheme");
        Intrinsics.m151744j(username, "username");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(pathSegments, "pathSegments");
        Intrinsics.m151744j(url, "url");
        this.f150344a = scheme;
        this.f150345b = username;
        this.f150346c = password;
        this.f150347d = host;
        this.f150348e = i3;
        this.f150349f = arrayList;
        this.f150350g = str;
        this.f150351h = url;
        this.f150352i = Intrinsics.m151739e(scheme, HttpRequest.DEFAULT_SCHEME);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m134361b() {
        if (this.f150346c.length() == 0) {
            return "";
        }
        String strSubstring = this.f150351h.substring(StringsKt.m158033j0(this.f150351h, ':', this.f150344a.length() + 3, false, 4, null) + 1, StringsKt.m158033j0(this.f150351h, '@', 0, false, 6, null));
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m134362c() {
        int iJ0 = StringsKt.m158033j0(this.f150351h, '/', this.f150344a.length() + 3, false, 4, null);
        String str = this.f150351h;
        String strSubstring = this.f150351h.substring(iJ0, v12.m141824a(iJ0, str.length(), str, "?#"));
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ArrayList m134363d() {
        int iJ0 = StringsKt.m158033j0(this.f150351h, '/', this.f150344a.length() + 3, false, 4, null);
        String str = this.f150351h;
        int iM141824a = v12.m141824a(iJ0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iJ0 < iM141824a) {
            int i3 = iJ0 + 1;
            int iM141827a = v12.m141827a(this.f150351h, '/', i3, iM141824a);
            String strSubstring = this.f150351h.substring(i3, iM141827a);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            iJ0 = iM141827a;
        }
        return arrayList;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m134364e() {
        if (this.f150349f == null) {
            return null;
        }
        int iJ0 = StringsKt.m158033j0(this.f150351h, '?', 0, false, 6, null) + 1;
        String str = this.f150351h;
        String strSubstring = this.f150351h.substring(iJ0, v12.m141827a(str, '#', iJ0, str.length()));
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof be0) && Intrinsics.m151739e(((be0) obj).f150351h, this.f150351h);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m134365f() {
        if (this.f150345b.length() == 0) {
            return "";
        }
        int length = this.f150344a.length() + 3;
        String str = this.f150351h;
        String strSubstring = this.f150351h.substring(length, v12.m141824a(length, str.length(), str, ":@"));
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m134366g() {
        return this.f150347d;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m134367h() {
        return this.f150352i;
    }

    public final int hashCode() {
        return this.f150351h.hashCode();
    }

    @JvmName
    /* JADX INFO: renamed from: i */
    public final int m134368i() {
        return this.f150348e;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final String m134369j() throws EOFException {
        C21333a c21333aM134374a;
        Intrinsics.m151744j("/...", "link");
        try {
            c21333aM134374a = new C21333a().m134374a(this, "/...");
        } catch (IllegalArgumentException unused) {
            c21333aM134374a = null;
        }
        Intrinsics.m151741g(c21333aM134374a);
        return c21333aM134374a.m134384e().m134380c().m134375a().f150351h;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: k */
    public final String m134370k() {
        return this.f150344a;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: l */
    public final URI m134371l() {
        String strSubstring;
        C21333a c21333a = new C21333a();
        c21333a.m134388h(this.f150344a);
        c21333a.m134386f(m134365f());
        c21333a.m134385e(m134361b());
        c21333a.m134387g(this.f150347d);
        c21333a.m134379b(this.f150348e != C21334b.m134393a(this.f150344a) ? this.f150348e : -1);
        c21333a.m134378b().clear();
        c21333a.m134378b().addAll(m134363d());
        c21333a.m134376a(m134364e());
        if (this.f150350g == null) {
            strSubstring = null;
        } else {
            strSubstring = this.f150351h.substring(StringsKt.m158033j0(this.f150351h, '#', 0, false, 6, null) + 1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
        }
        c21333a.m134383d(strSubstring);
        String string = c21333a.m134382d().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e3) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").m157912j(string, ""));
                Intrinsics.m151741g(uriCreate);
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: m */
    public final URL m134372m() {
        try {
            return new URL(this.f150351h);
        } catch (MalformedURLException e3) {
            throw new RuntimeException(e3);
        }
    }

    @NotNull
    public final String toString() {
        return this.f150351h;
    }
}
