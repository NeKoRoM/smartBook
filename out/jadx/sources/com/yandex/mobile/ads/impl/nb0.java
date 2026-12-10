package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class nb0 implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String[] f155860b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nb0$a */
    @SourceDebugExtension
    public static final class C22120a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ArrayList f155861a = new ArrayList(20);

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22120a m139101a(@NotNull String name) {
            Intrinsics.m151744j(name, "name");
            int i3 = 0;
            while (i3 < this.f155861a.size()) {
                if (StringsKt.m157954A(name, (String) this.f155861a.get(i3), true)) {
                    this.f155861a.remove(i3);
                    this.f155861a.remove(i3);
                    i3 -= 2;
                }
                i3 += 2;
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final nb0 m139102a() {
            return new nb0((String[]) this.f155861a.toArray(new String[0]), 0);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m139103a(@NotNull String name, @NotNull String value) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            this.f155861a.add(name);
            this.f155861a.add(StringsKt.m158044o1(value).toString());
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final ArrayList m139104b() {
            return this.f155861a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nb0$b */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class C22121b {
        private C22121b() {
        }

        public /* synthetic */ C22121b(int i3) {
            this();
        }

        @JvmStatic
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: a */
        public static nb0 m139105a(@NotNull Map map) {
            Intrinsics.m151744j(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i3 = 0;
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String string = StringsKt.m158044o1(str).toString();
                String string2 = StringsKt.m158044o1(str2).toString();
                m139109b(string);
                m139110b(string2, string);
                strArr[i4] = string;
                strArr[i4 + 1] = string2;
                i4 += 2;
            }
            return new nb0(strArr, i3);
        }

        @JvmStatic
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: a */
        public static nb0 m139106a(@NotNull String... namesAndValues) {
            Intrinsics.m151744j(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                String str = strArr[i4];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr[i4] = StringsKt.m158044o1(str).toString();
            }
            int iM151463c = ProgressionUtilKt.m151463c(0, strArr.length - 1, 2);
            if (iM151463c >= 0) {
                int i5 = 0;
                while (true) {
                    String str2 = strArr[i5];
                    String str3 = strArr[i5 + 1];
                    m139109b(str2);
                    m139110b(str3, str2);
                    if (i5 == iM151463c) {
                        break;
                    }
                    i5 += 2;
                }
            }
            return new nb0(strArr, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m139109b(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(v12.m141839a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i3), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m139110b(String str, String str2) {
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    throw new IllegalArgumentException((v12.m141839a("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i3), str2) + (v12.m141857c(str2) ? "" : ": " + str)).toString());
                }
            }
        }
    }

    private nb0(String[] strArr) {
        this.f155860b = strArr;
    }

    public /* synthetic */ nb0(String[] strArr, int i3) {
        this(strArr);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139095a(int i3) {
        return this.f155860b[i3 * 2];
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m139096a(@NotNull String name) {
        Intrinsics.m151744j(name, "name");
        String[] strArr = this.f155860b;
        int length = strArr.length - 2;
        int iM151463c = ProgressionUtilKt.m151463c(length, 0, -2);
        if (iM151463c <= length) {
            while (!StringsKt.m157954A(name, strArr[length], true)) {
                if (length != iM151463c) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22120a m139097b() {
        C22120a c22120a = new C22120a();
        CollectionsKt.m151062G(c22120a.m139104b(), this.f155860b);
        return c22120a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m139098b(int i3) {
        return this.f155860b[(i3 * 2) + 1];
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final TreeMap m139099c() {
        TreeMap treeMap = new TreeMap(StringsKt.m157956C(StringCompanionObject.f175975a));
        int length = this.f155860b.length / 2;
        for (int i3 = 0; i3 < length; i3++) {
            String str = this.f155860b[i3 * 2];
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m139098b(i3));
        }
        return treeMap;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List m139100d() {
        Intrinsics.m151744j("Set-Cookie", "name");
        int length = this.f155860b.length / 2;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < length; i3++) {
            if (StringsKt.m157954A("Set-Cookie", this.f155860b[i3 * 2], true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m139098b(i3));
            }
        }
        if (arrayList == null) {
            return CollectionsKt.m151042n();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.m151741g(listUnmodifiableList);
        return listUnmodifiableList;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof nb0) && Arrays.equals(this.f155860b, ((nb0) obj).f155860b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f155860b);
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<Pair<? extends String, ? extends String>> iterator() {
        int length = this.f155860b.length / 2;
        Pair[] pairArr = new Pair[length];
        for (int i3 = 0; i3 < length; i3++) {
            pairArr[i3] = TuplesKt.m150704a(this.f155860b[i3 * 2], m139098b(i3));
        }
        return ArrayIteratorKt.m151696a(pairArr);
    }

    @JvmName
    public final int size() {
        return this.f155860b.length / 2;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.f155860b.length / 2;
        for (int i3 = 0; i3 < length; i3++) {
            String str = this.f155860b[i3 * 2];
            String strM139098b = m139098b(i3);
            sb.append(str);
            sb.append(": ");
            if (v12.m141857c(str)) {
                strM139098b = "██";
            }
            sb.append(strM139098b);
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
