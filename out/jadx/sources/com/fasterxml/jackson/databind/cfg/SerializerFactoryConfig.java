package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ArrayIterator;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class SerializerFactoryConfig implements Serializable {

    /* JADX INFO: renamed from: f */
    protected static final Serializers[] f70356f = new Serializers[0];

    /* JADX INFO: renamed from: g */
    protected static final BeanSerializerModifier[] f70357g = new BeanSerializerModifier[0];

    /* JADX INFO: renamed from: b */
    protected final Serializers[] f70358b;

    /* JADX INFO: renamed from: c */
    protected final Serializers[] f70359c;

    /* JADX INFO: renamed from: d */
    protected final BeanSerializerModifier[] f70360d;

    public SerializerFactoryConfig() {
        this(null, null, null);
    }

    protected SerializerFactoryConfig(Serializers[] serializersArr, Serializers[] serializersArr2, BeanSerializerModifier[] beanSerializerModifierArr) {
        this.f70358b = serializersArr == null ? f70356f : serializersArr;
        this.f70359c = serializersArr2 == null ? f70356f : serializersArr2;
        this.f70360d = beanSerializerModifierArr == null ? f70357g : beanSerializerModifierArr;
    }

    /* JADX INFO: renamed from: a */
    public boolean m63545a() {
        return this.f70359c.length > 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m63546b() {
        return this.f70360d.length > 0;
    }

    /* JADX INFO: renamed from: c */
    public Iterable m63547c() {
        return new ArrayIterator(this.f70359c);
    }

    /* JADX INFO: renamed from: d */
    public Iterable m63548d() {
        return new ArrayIterator(this.f70360d);
    }

    /* JADX INFO: renamed from: e */
    public Iterable m63549e() {
        return new ArrayIterator(this.f70358b);
    }

    /* JADX INFO: renamed from: f */
    public SerializerFactoryConfig m63550f(Serializers serializers) {
        if (serializers == null) {
            throw new IllegalArgumentException("Cannot pass null Serializers");
        }
        return new SerializerFactoryConfig(this.f70358b, (Serializers[]) ArrayBuilders.m65461i(this.f70359c, serializers), this.f70360d);
    }

    /* JADX INFO: renamed from: g */
    public SerializerFactoryConfig m63551g(Serializers serializers) {
        if (serializers != null) {
            return new SerializerFactoryConfig((Serializers[]) ArrayBuilders.m65461i(this.f70358b, serializers), this.f70359c, this.f70360d);
        }
        throw new IllegalArgumentException("Cannot pass null Serializers");
    }

    /* JADX INFO: renamed from: i */
    public SerializerFactoryConfig m63552i(BeanSerializerModifier beanSerializerModifier) {
        if (beanSerializerModifier == null) {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
        return new SerializerFactoryConfig(this.f70358b, this.f70359c, (BeanSerializerModifier[]) ArrayBuilders.m65461i(this.f70360d, beanSerializerModifier));
    }
}
