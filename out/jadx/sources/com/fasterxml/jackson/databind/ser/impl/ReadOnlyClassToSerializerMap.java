package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.util.TypeKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ReadOnlyClassToSerializerMap {

    /* JADX INFO: renamed from: a */
    private final Bucket[] f71268a;

    /* JADX INFO: renamed from: b */
    private final int f71269b;

    /* JADX INFO: renamed from: c */
    private final int f71270c;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class Bucket {

        /* JADX INFO: renamed from: a */
        public final JsonSerializer f71271a;

        /* JADX INFO: renamed from: b */
        public final Bucket f71272b;

        /* JADX INFO: renamed from: c */
        protected final Class f71273c;

        /* JADX INFO: renamed from: d */
        protected final JavaType f71274d;

        /* JADX INFO: renamed from: e */
        protected final boolean f71275e;

        public Bucket(Bucket bucket, TypeKey typeKey, JsonSerializer jsonSerializer) {
            this.f71272b = bucket;
            this.f71271a = jsonSerializer;
            this.f71275e = typeKey.m65710c();
            this.f71273c = typeKey.m65708a();
            this.f71274d = typeKey.m65709b();
        }

        /* JADX INFO: renamed from: a */
        public boolean m65132a(JavaType javaType) {
            return this.f71275e && javaType.equals(this.f71274d);
        }

        /* JADX INFO: renamed from: b */
        public boolean m65133b(Class cls) {
            return this.f71273c == cls && this.f71275e;
        }

        /* JADX INFO: renamed from: c */
        public boolean m65134c(JavaType javaType) {
            return !this.f71275e && javaType.equals(this.f71274d);
        }

        /* JADX INFO: renamed from: d */
        public boolean m65135d(Class cls) {
            return this.f71273c == cls && !this.f71275e;
        }
    }

    public ReadOnlyClassToSerializerMap(Map map) {
        int iM65126a = m65126a(map.size());
        this.f71269b = iM65126a;
        this.f71270c = iM65126a - 1;
        Bucket[] bucketArr = new Bucket[iM65126a];
        for (Map.Entry entry : map.entrySet()) {
            TypeKey typeKey = (TypeKey) entry.getKey();
            int iHashCode = typeKey.hashCode() & this.f71270c;
            bucketArr[iHashCode] = new Bucket(bucketArr[iHashCode], typeKey, (JsonSerializer) entry.getValue());
        }
        this.f71268a = bucketArr;
    }

    /* JADX INFO: renamed from: a */
    private static final int m65126a(int i3) {
        int i4 = 8;
        while (i4 < (i3 <= 64 ? i3 + i3 : i3 + (i3 >> 2))) {
            i4 += i4;
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    public static ReadOnlyClassToSerializerMap m65127b(HashMap map) {
        return new ReadOnlyClassToSerializerMap(map);
    }

    /* JADX INFO: renamed from: c */
    public JsonSerializer m65128c(JavaType javaType) {
        Bucket bucket = this.f71268a[TypeKey.m65704d(javaType) & this.f71270c];
        if (bucket == null) {
            return null;
        }
        if (bucket.m65132a(javaType)) {
            return bucket.f71271a;
        }
        do {
            bucket = bucket.f71272b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.m65132a(javaType));
        return bucket.f71271a;
    }

    /* JADX INFO: renamed from: d */
    public JsonSerializer m65129d(Class cls) {
        Bucket bucket = this.f71268a[TypeKey.m65705e(cls) & this.f71270c];
        if (bucket == null) {
            return null;
        }
        if (bucket.m65133b(cls)) {
            return bucket.f71271a;
        }
        do {
            bucket = bucket.f71272b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.m65133b(cls));
        return bucket.f71271a;
    }

    /* JADX INFO: renamed from: e */
    public JsonSerializer m65130e(JavaType javaType) {
        Bucket bucket = this.f71268a[TypeKey.m65706f(javaType) & this.f71270c];
        if (bucket == null) {
            return null;
        }
        if (bucket.m65134c(javaType)) {
            return bucket.f71271a;
        }
        do {
            bucket = bucket.f71272b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.m65134c(javaType));
        return bucket.f71271a;
    }

    /* JADX INFO: renamed from: f */
    public JsonSerializer m65131f(Class cls) {
        Bucket bucket = this.f71268a[TypeKey.m65707g(cls) & this.f71270c];
        if (bucket == null) {
            return null;
        }
        if (bucket.m65135d(cls)) {
            return bucket.f71271a;
        }
        do {
            bucket = bucket.f71272b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.m65135d(cls));
        return bucket.f71271a;
    }
}
