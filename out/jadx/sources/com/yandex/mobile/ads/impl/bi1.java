package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
final class bi1<K, V> extends zf0<K, V> {

    /* JADX INFO: renamed from: h */
    static final zf0<Object, Object> f150426h = new bi1(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e */
    @CheckForNull
    private final transient Object f150427e;

    /* JADX INFO: renamed from: f */
    final transient Object[] f150428f;

    /* JADX INFO: renamed from: g */
    private final transient int f150429g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bi1$a */
    /* JADX INFO: loaded from: classes10.dex */
    static class C21343a<K, V> extends ag0<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d */
        private final transient zf0<K, V> f150430d;

        /* JADX INFO: renamed from: e */
        private final transient Object[] f150431e;

        /* JADX INFO: renamed from: f */
        private final transient int f150432f = 0;

        /* JADX INFO: renamed from: g */
        private final transient int f150433g;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bi1$a$a */
        /* JADX INFO: loaded from: classes13.dex */
        final class a extends yf0<Map.Entry<K, V>> {
            a() {
            }

            @Override // com.yandex.mobile.ads.impl.wf0
            /* JADX INFO: renamed from: f */
            public final boolean mo133998f() {
                return true;
            }

            @Override // java.util.List
            public final Object get(int i3) {
                ud1.m141396a(i3, C21343a.this.f150433g);
                C21343a c21343a = C21343a.this;
                int i4 = i3 * 2;
                Object obj = c21343a.f150431e[c21343a.f150432f + i4];
                Objects.requireNonNull(obj);
                C21343a c21343a2 = C21343a.this;
                Object obj2 = c21343a2.f150431e[i4 + (c21343a2.f150432f ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return C21343a.this.f150433g;
            }
        }

        C21343a(zf0 zf0Var, Object[] objArr, int i3) {
            this.f150430d = zf0Var;
            this.f150431e = objArr;
            this.f150433g = i3;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: a */
        final int mo133994a(int i3, Object[] objArr) {
            return mo133948b().mo133994a(i3, objArr);
        }

        @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f150430d.get(key));
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: f */
        final boolean mo133998f() {
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.ag0
        /* JADX INFO: renamed from: g */
        final yf0<Map.Entry<K, V>> mo133949g() {
            return new a();
        }

        @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final z02<Map.Entry<K, V>> iterator() {
            return mo133948b().listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f150433g;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bi1$b */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C21344b<K> extends ag0<K> {

        /* JADX INFO: renamed from: d */
        private final transient zf0<K, ?> f150435d;

        /* JADX INFO: renamed from: e */
        private final transient yf0<K> f150436e;

        C21344b(zf0<K, ?> zf0Var, yf0<K> yf0Var) {
            this.f150435d = zf0Var;
            this.f150436e = yf0Var;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: a */
        final int mo133994a(int i3, Object[] objArr) {
            return this.f150436e.mo133994a(i3, objArr);
        }

        @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: b */
        public final yf0<K> mo133948b() {
            return this.f150436e;
        }

        @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(@CheckForNull Object obj) {
            return this.f150435d.get(obj) != null;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: f */
        final boolean mo133998f() {
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final z02<K> iterator() {
            return this.f150436e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f150435d.size();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bi1$c */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C21345c extends yf0<Object> {

        /* JADX INFO: renamed from: e */
        private final transient Object[] f150437e;

        /* JADX INFO: renamed from: f */
        private final transient int f150438f;

        /* JADX INFO: renamed from: g */
        private final transient int f150439g;

        C21345c(Object[] objArr, int i3, int i4) {
            this.f150437e = objArr;
            this.f150438f = i3;
            this.f150439g = i4;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: f */
        final boolean mo133998f() {
            return true;
        }

        @Override // java.util.List
        public final Object get(int i3) {
            ud1.m141396a(i3, this.f150439g);
            Object obj = this.f150437e[(i3 * 2) + this.f150438f];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f150439g;
        }
    }

    private bi1(@CheckForNull Object obj, Object[] objArr, int i3) {
        this.f150427e = obj;
        this.f150428f = objArr;
        this.f150429g = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX INFO: renamed from: a */
    static <K, V> bi1<K, V> m134488a(int i3, Object[] objArr) {
        byte[] bArr;
        int i4;
        int i5;
        int i6;
        if (i3 == 0) {
            return (bi1) f150426h;
        }
        ?? r2 = 0;
        int i7 = 0;
        if (i3 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new bi1<>(null, objArr, 1);
        }
        ud1.m141399b(i3, objArr.length >> 1);
        int iM133942a = ag0.m133942a(i3);
        if (i3 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
        } else {
            int i8 = iM133942a - 1;
            if (iM133942a <= 128) {
                bArr = new byte[iM133942a];
                Arrays.fill(bArr, (byte) -1);
                while (i7 < i3) {
                    int i9 = i7 * 2;
                    Object obj = objArr[i9];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArr[i9 ^ 1];
                    Objects.requireNonNull(obj2);
                    int iM136632a = gb0.m136632a(obj.hashCode());
                    while (true) {
                        i6 = iM136632a & i8;
                        int i10 = bArr[i6] & 255;
                        if (i10 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i10])) {
                            throw m134489a(obj, obj2, objArr, i10);
                        }
                        iM136632a = i6 + 1;
                    }
                    bArr[i6] = (byte) i9;
                    i7++;
                }
            } else if (iM133942a <= 32768) {
                bArr = new short[iM133942a];
                Arrays.fill(bArr, (short) -1);
                while (i7 < i3) {
                    int i11 = i7 * 2;
                    Object obj3 = objArr[i11];
                    Objects.requireNonNull(obj3);
                    Object obj4 = objArr[i11 ^ 1];
                    Objects.requireNonNull(obj4);
                    int iM136632a2 = gb0.m136632a(obj3.hashCode());
                    while (true) {
                        i5 = iM136632a2 & i8;
                        int i12 = bArr[i5] & 65535;
                        if (i12 == 65535) {
                            break;
                        }
                        if (obj3.equals(objArr[i12])) {
                            throw m134489a(obj3, obj4, objArr, i12);
                        }
                        iM136632a2 = i5 + 1;
                    }
                    bArr[i5] = (short) i11;
                    i7++;
                }
            } else {
                bArr = new int[iM133942a];
                Arrays.fill((int[]) bArr, -1);
                while (i7 < i3) {
                    int i13 = i7 * 2;
                    Object obj5 = objArr[i13];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArr[i13 ^ 1];
                    Objects.requireNonNull(obj6);
                    int iM136632a3 = gb0.m136632a(obj5.hashCode());
                    while (true) {
                        i4 = iM136632a3 & i8;
                        ?? r8 = bArr[i4];
                        if (r8 == -1) {
                            break;
                        }
                        if (obj5.equals(objArr[r8])) {
                            throw m134489a(obj5, obj6, objArr, r8);
                        }
                        iM136632a3 = i4 + 1;
                    }
                    bArr[i4] = i13;
                    i7++;
                }
            }
            r2 = bArr;
        }
        return new bi1<>(r2, objArr, i3);
    }

    /* JADX INFO: renamed from: a */
    private static IllegalArgumentException m134489a(Object obj, Object obj2, Object[] objArr, int i3) {
        return new IllegalArgumentException("Multiple entries with same key: " + obj + C14170v8.i.f104242b + obj2 + " and " + objArr[i3] + C14170v8.i.f104242b + objArr[i3 ^ 1]);
    }

    @Override // com.yandex.mobile.ads.impl.zf0
    /* JADX INFO: renamed from: b */
    final ag0<Map.Entry<K, V>> mo134490b() {
        return new C21343a(this, this.f150428f, this.f150429g);
    }

    @Override // com.yandex.mobile.ads.impl.zf0
    /* JADX INFO: renamed from: c */
    final ag0<K> mo134491c() {
        return new C21344b(this, new C21345c(this.f150428f, 0, this.f150429g));
    }

    @Override // com.yandex.mobile.ads.impl.zf0
    /* JADX INFO: renamed from: d */
    final wf0<V> mo134492d() {
        return new C21345c(this.f150428f, 1, this.f150429g);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008d A[EDGE_INSN: B:43:0x008d->B:35:0x008d BREAK  A[LOOP:0: B:15:0x0036->B:21:0x004c], EDGE_INSN: B:45:0x008d->B:35:0x008d BREAK  A[LOOP:1: B:25:0x0061->B:31:0x0078], EDGE_INSN: B:47:0x008d->B:35:0x008d BREAK  A[LOOP:2: B:33:0x0087->B:42:0x009f]] */
    @Override // com.yandex.mobile.ads.impl.zf0, java.util.Map
    @CheckForNull
    public final V get(@CheckForNull Object obj) {
        V v2;
        Object obj2 = this.f150427e;
        Object[] objArr = this.f150428f;
        int i3 = this.f150429g;
        if (obj == null) {
            v2 = null;
        } else if (i3 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                v2 = (V) objArr[1];
                Objects.requireNonNull(v2);
            } else {
                v2 = null;
            }
        } else if (obj2 == null) {
            v2 = null;
        } else if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iM136632a = gb0.m136632a(obj.hashCode());
            while (true) {
                int i4 = iM136632a & length;
                int i5 = bArr[i4] & 255;
                if (i5 == 255) {
                    break;
                }
                if (obj.equals(objArr[i5])) {
                    v2 = (V) objArr[i5 ^ 1];
                } else {
                    iM136632a = i4 + 1;
                }
            }
            v2 = null;
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iM136632a2 = gb0.m136632a(obj.hashCode());
            while (true) {
                int i6 = iM136632a2 & length2;
                int i7 = sArr[i6] & 65535;
                if (i7 == 65535) {
                    break;
                }
                if (obj.equals(objArr[i7])) {
                    v2 = (V) objArr[i7 ^ 1];
                } else {
                    iM136632a2 = i6 + 1;
                }
            }
            v2 = null;
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iM136632a3 = gb0.m136632a(obj.hashCode());
            while (true) {
                int i8 = iM136632a3 & length3;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                }
                if (obj.equals(objArr[i9])) {
                    v2 = (V) objArr[i9 ^ 1];
                } else {
                    iM136632a3 = i8 + 1;
                }
            }
            v2 = null;
        }
        if (v2 == null) {
            return null;
        }
        return v2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f150429g;
    }
}
