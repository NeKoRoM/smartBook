package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* JADX INFO: renamed from: j */
    static final ImmutableMap f87196j = new RegularImmutableMap(null, new Object[0], 0);

    /* JADX INFO: renamed from: g */
    private final transient Object f87197g;

    /* JADX INFO: renamed from: h */
    final transient Object[] f87198h;

    /* JADX INFO: renamed from: i */
    private final transient int f87199i;

    /* JADX INFO: loaded from: classes10.dex */
    static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d */
        private final transient ImmutableMap f87200d;

        /* JADX INFO: renamed from: f */
        private final transient Object[] f87201f;

        /* JADX INFO: renamed from: g */
        private final transient int f87202g;

        /* JADX INFO: renamed from: h */
        private final transient int f87203h;

        EntrySet(ImmutableMap immutableMap, Object[] objArr, int i3, int i4) {
            this.f87200d = immutableMap;
            this.f87201f = objArr;
            this.f87202g = i3;
            this.f87203h = i4;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f87200d.get(key));
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: d */
        int mo80181d(Object[] objArr, int i3) {
            return mo80015b().mo80181d(objArr, i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return mo80015b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f87203h;
        }

        @Override // com.google.common.collect.ImmutableSet
        /* JADX INFO: renamed from: y */
        ImmutableList mo80251y() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public Map.Entry get(int i3) {
                    Preconditions.m79301o(i3, EntrySet.this.f87203h);
                    int i4 = i3 * 2;
                    Object obj = EntrySet.this.f87201f[EntrySet.this.f87202g + i4];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.f87201f[i4 + (EntrySet.this.f87202g ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }

                @Override // com.google.common.collect.ImmutableCollection
                /* JADX INFO: renamed from: j */
                public boolean mo79766j() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f87203h;
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class KeySet<K> extends ImmutableSet<K> {

        /* JADX INFO: renamed from: d */
        private final transient ImmutableMap f87205d;

        /* JADX INFO: renamed from: f */
        private final transient ImmutableList f87206f;

        KeySet(ImmutableMap immutableMap, ImmutableList immutableList) {
            this.f87205d = immutableMap;
            this.f87206f = immutableList;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: b */
        public ImmutableList mo80015b() {
            return this.f87206f;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f87205d.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: d */
        int mo80181d(Object[] objArr, int i3) {
            return mo80015b().mo80181d(objArr, i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return mo80015b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f87205d.size();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class KeysOrValuesAsList extends ImmutableList<Object> {

        /* JADX INFO: renamed from: d */
        private final transient Object[] f87207d;

        /* JADX INFO: renamed from: f */
        private final transient int f87208f;

        /* JADX INFO: renamed from: g */
        private final transient int f87209g;

        KeysOrValuesAsList(Object[] objArr, int i3, int i4) {
            this.f87207d = objArr;
            this.f87208f = i3;
            this.f87209g = i4;
        }

        @Override // java.util.List
        public Object get(int i3) {
            Preconditions.m79301o(i3, this.f87209g);
            Object obj = this.f87207d[(i3 * 2) + this.f87208f];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f87209g;
        }
    }

    private RegularImmutableMap(Object obj, Object[] objArr, int i3) {
        this.f87197g = obj;
        this.f87198h = objArr;
        this.f87199i = i3;
    }

    /* JADX INFO: renamed from: A */
    static Object m80961A(Object obj, Object[] objArr, int i3, int i4, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i3 == 1) {
            Object obj3 = objArr[i4];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i4 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM80158c = Hashing.m80158c(obj2.hashCode());
            while (true) {
                int i5 = iM80158c & length;
                int i6 = bArr[i5] & 255;
                if (i6 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iM80158c = i5 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM80158c2 = Hashing.m80158c(obj2.hashCode());
            while (true) {
                int i7 = iM80158c2 & length2;
                int i8 = sArr[i7] & 65535;
                if (i8 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iM80158c2 = i7 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM80158c3 = Hashing.m80158c(obj2.hashCode());
            while (true) {
                int i9 = iM80158c3 & length3;
                int i10 = iArr[i9];
                if (i10 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i10])) {
                    return objArr[i10 ^ 1];
                }
                iM80158c3 = i9 + 1;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    static RegularImmutableMap m80962w(int i3, Object[] objArr) {
        return m80963x(i3, objArr, null);
    }

    /* JADX INFO: renamed from: x */
    static RegularImmutableMap m80963x(int i3, Object[] objArr, ImmutableMap.Builder builder) {
        if (i3 == 0) {
            return (RegularImmutableMap) f87196j;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            CollectPreconditions.m79767a(obj, obj2);
            return new RegularImmutableMap(null, objArr, 1);
        }
        Preconditions.m79306t(i3, objArr.length >> 1);
        Object objM80964y = m80964y(objArr, i3, ImmutableSet.m80308p(i3), 0);
        if (objM80964y instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM80964y;
            ImmutableMap.Builder.DuplicateKey duplicateKey = (ImmutableMap.Builder.DuplicateKey) objArr2[2];
            if (builder == null) {
                throw duplicateKey.m80246a();
            }
            builder.f86697e = duplicateKey;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM80964y = obj3;
            i3 = iIntValue;
        }
        return new RegularImmutableMap(objM80964y, objArr, i3);
    }

    /* JADX INFO: renamed from: y */
    private static Object m80964y(Object[] objArr, int i3, int i4, int i5) {
        ImmutableMap.Builder.DuplicateKey duplicateKey = null;
        if (i3 == 1) {
            Object obj = objArr[i5];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i5 ^ 1];
            Objects.requireNonNull(obj2);
            CollectPreconditions.m79767a(obj, obj2);
            return null;
        }
        int i6 = i4 - 1;
        int i7 = -1;
        if (i4 <= 128) {
            byte[] bArr = new byte[i4];
            Arrays.fill(bArr, (byte) -1);
            int i8 = 0;
            for (int i9 = 0; i9 < i3; i9++) {
                int i10 = (i9 * 2) + i5;
                int i11 = (i8 * 2) + i5;
                Object obj3 = objArr[i10];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i10 ^ 1];
                Objects.requireNonNull(obj4);
                CollectPreconditions.m79767a(obj3, obj4);
                int iM80158c = Hashing.m80158c(obj3.hashCode());
                while (true) {
                    int i12 = iM80158c & i6;
                    int i13 = bArr[i12] & 255;
                    if (i13 == 255) {
                        bArr[i12] = (byte) i11;
                        if (i8 < i9) {
                            objArr[i11] = obj3;
                            objArr[i11 ^ 1] = obj4;
                        }
                        i8++;
                        break;
                    }
                    if (obj3.equals(objArr[i13])) {
                        int i14 = i13 ^ 1;
                        Object obj5 = objArr[i14];
                        Objects.requireNonNull(obj5);
                        duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj3, obj4, obj5);
                        objArr[i14] = obj4;
                        break;
                    }
                    iM80158c = i12 + 1;
                }
            }
            return i8 == i3 ? bArr : new Object[]{bArr, Integer.valueOf(i8), duplicateKey};
        }
        if (i4 <= 32768) {
            short[] sArr = new short[i4];
            Arrays.fill(sArr, (short) -1);
            int i15 = 0;
            for (int i16 = 0; i16 < i3; i16++) {
                int i17 = (i16 * 2) + i5;
                int i18 = (i15 * 2) + i5;
                Object obj6 = objArr[i17];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i17 ^ 1];
                Objects.requireNonNull(obj7);
                CollectPreconditions.m79767a(obj6, obj7);
                int iM80158c2 = Hashing.m80158c(obj6.hashCode());
                while (true) {
                    int i19 = iM80158c2 & i6;
                    int i20 = sArr[i19] & 65535;
                    if (i20 == 65535) {
                        sArr[i19] = (short) i18;
                        if (i15 < i16) {
                            objArr[i18] = obj6;
                            objArr[i18 ^ 1] = obj7;
                        }
                        i15++;
                        break;
                    }
                    if (obj6.equals(objArr[i20])) {
                        int i21 = i20 ^ 1;
                        Object obj8 = objArr[i21];
                        Objects.requireNonNull(obj8);
                        duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj6, obj7, obj8);
                        objArr[i21] = obj7;
                        break;
                    }
                    iM80158c2 = i19 + 1;
                }
            }
            return i15 == i3 ? sArr : new Object[]{sArr, Integer.valueOf(i15), duplicateKey};
        }
        int[] iArr = new int[i4];
        Arrays.fill(iArr, -1);
        int i22 = 0;
        int i23 = 0;
        while (i22 < i3) {
            int i24 = (i22 * 2) + i5;
            int i25 = (i23 * 2) + i5;
            Object obj9 = objArr[i24];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i24 ^ 1];
            Objects.requireNonNull(obj10);
            CollectPreconditions.m79767a(obj9, obj10);
            int iM80158c3 = Hashing.m80158c(obj9.hashCode());
            while (true) {
                int i26 = iM80158c3 & i6;
                int i27 = iArr[i26];
                if (i27 == i7) {
                    iArr[i26] = i25;
                    if (i23 < i22) {
                        objArr[i25] = obj9;
                        objArr[i25 ^ 1] = obj10;
                    }
                    i23++;
                    break;
                }
                if (obj9.equals(objArr[i27])) {
                    int i28 = i27 ^ 1;
                    Object obj11 = objArr[i28];
                    Objects.requireNonNull(obj11);
                    duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj9, obj10, obj11);
                    objArr[i28] = obj10;
                    break;
                }
                iM80158c3 = i26 + 1;
                i7 = -1;
            }
            i22++;
            i7 = -1;
        }
        return i23 == i3 ? iArr : new Object[]{iArr, Integer.valueOf(i23), duplicateKey};
    }

    /* JADX INFO: renamed from: z */
    static Object m80965z(Object[] objArr, int i3, int i4, int i5) {
        Object objM80964y = m80964y(objArr, i3, i4, i5);
        if (objM80964y instanceof Object[]) {
            throw ((ImmutableMap.Builder.DuplicateKey) ((Object[]) objM80964y)[2]).m80246a();
        }
        return objM80964y;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: d */
    ImmutableSet mo80238d() {
        return new EntrySet(this, this.f87198h, 0, this.f87199i);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: f */
    ImmutableSet mo79973f() {
        return new KeySet(this, new KeysOrValuesAsList(this.f87198h, 0, this.f87199i));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: g */
    ImmutableCollection mo80162g() {
        return new KeysOrValuesAsList(this.f87198h, 1, this.f87199i);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objM80961A = m80961A(this.f87197g, this.f87198h, this.f87199i, 0, obj);
        if (objM80961A == null) {
            return null;
        }
        return objM80961A;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: k */
    boolean mo79969k() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f87199i;
    }
}
