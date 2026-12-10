package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.SimpleObjectIdResolver;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes5.dex */
public class ObjectIdInfo {

    /* JADX INFO: renamed from: f */
    private static final ObjectIdInfo f70922f = new ObjectIdInfo(PropertyName.f70172g, Object.class, null, false, null);

    /* JADX INFO: renamed from: a */
    protected final PropertyName f70923a;

    /* JADX INFO: renamed from: b */
    protected final Class f70924b;

    /* JADX INFO: renamed from: c */
    protected final Class f70925c;

    /* JADX INFO: renamed from: d */
    protected final Class f70926d;

    /* JADX INFO: renamed from: e */
    protected final boolean f70927e;

    public ObjectIdInfo(PropertyName propertyName, Class cls, Class cls2, Class cls3) {
        this(propertyName, cls, cls2, false, cls3);
    }

    protected ObjectIdInfo(PropertyName propertyName, Class cls, Class cls2, boolean z2, Class cls3) {
        this.f70923a = propertyName;
        this.f70926d = cls;
        this.f70924b = cls2;
        this.f70927e = z2;
        this.f70925c = cls3 == null ? SimpleObjectIdResolver.class : cls3;
    }

    /* JADX INFO: renamed from: a */
    public static ObjectIdInfo m64616a() {
        return f70922f;
    }

    /* JADX INFO: renamed from: b */
    public boolean m64617b() {
        return this.f70927e;
    }

    /* JADX INFO: renamed from: c */
    public Class m64618c() {
        return this.f70924b;
    }

    /* JADX INFO: renamed from: d */
    public PropertyName m64619d() {
        return this.f70923a;
    }

    /* JADX INFO: renamed from: e */
    public Class m64620e() {
        return this.f70925c;
    }

    /* JADX INFO: renamed from: f */
    public Class m64621f() {
        return this.f70926d;
    }

    /* JADX INFO: renamed from: g */
    public ObjectIdInfo m64622g(boolean z2) {
        return this.f70927e == z2 ? this : new ObjectIdInfo(this.f70923a, this.f70926d, this.f70924b, z2, this.f70925c);
    }

    public String toString() {
        return "ObjectIdInfo: propName=" + this.f70923a + ", scope=" + ClassUtil.m65505X(this.f70926d) + ", generatorType=" + ClassUtil.m65505X(this.f70924b) + ", alwaysAsId=" + this.f70927e;
    }
}
