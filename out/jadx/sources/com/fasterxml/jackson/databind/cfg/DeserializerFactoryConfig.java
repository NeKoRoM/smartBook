package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ArrayIterator;
import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public class DeserializerFactoryConfig implements Serializable {

    /* JADX INFO: renamed from: h */
    protected static final Deserializers[] f70328h = new Deserializers[0];

    /* JADX INFO: renamed from: i */
    protected static final BeanDeserializerModifier[] f70329i = new BeanDeserializerModifier[0];

    /* JADX INFO: renamed from: j */
    protected static final AbstractTypeResolver[] f70330j = new AbstractTypeResolver[0];

    /* JADX INFO: renamed from: k */
    protected static final ValueInstantiators[] f70331k = new ValueInstantiators[0];

    /* JADX INFO: renamed from: l */
    protected static final KeyDeserializers[] f70332l = {new StdKeyDeserializers()};

    /* JADX INFO: renamed from: b */
    protected final Deserializers[] f70333b;

    /* JADX INFO: renamed from: c */
    protected final KeyDeserializers[] f70334c;

    /* JADX INFO: renamed from: d */
    protected final BeanDeserializerModifier[] f70335d;

    /* JADX INFO: renamed from: f */
    protected final AbstractTypeResolver[] f70336f;

    /* JADX INFO: renamed from: g */
    protected final ValueInstantiators[] f70337g;

    public DeserializerFactoryConfig() {
        this(null, null, null, null, null);
    }

    protected DeserializerFactoryConfig(Deserializers[] deserializersArr, KeyDeserializers[] keyDeserializersArr, BeanDeserializerModifier[] beanDeserializerModifierArr, AbstractTypeResolver[] abstractTypeResolverArr, ValueInstantiators[] valueInstantiatorsArr) {
        this.f70333b = deserializersArr == null ? f70328h : deserializersArr;
        this.f70334c = keyDeserializersArr == null ? f70332l : keyDeserializersArr;
        this.f70335d = beanDeserializerModifierArr == null ? f70329i : beanDeserializerModifierArr;
        this.f70336f = abstractTypeResolverArr == null ? f70330j : abstractTypeResolverArr;
        this.f70337g = valueInstantiatorsArr == null ? f70331k : valueInstantiatorsArr;
    }

    /* JADX INFO: renamed from: a */
    public Iterable m63465a() {
        return new ArrayIterator(this.f70336f);
    }

    /* JADX INFO: renamed from: b */
    public Iterable m63466b() {
        return new ArrayIterator(this.f70335d);
    }

    /* JADX INFO: renamed from: c */
    public Iterable m63467c() {
        return new ArrayIterator(this.f70333b);
    }

    /* JADX INFO: renamed from: d */
    public boolean m63468d() {
        return this.f70336f.length > 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m63469e() {
        return this.f70335d.length > 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m63470f() {
        return this.f70334c.length > 0;
    }

    /* JADX INFO: renamed from: g */
    public boolean m63471g() {
        return this.f70337g.length > 0;
    }

    /* JADX INFO: renamed from: i */
    public Iterable m63472i() {
        return new ArrayIterator(this.f70334c);
    }

    /* JADX INFO: renamed from: j */
    public Iterable m63473j() {
        return new ArrayIterator(this.f70337g);
    }

    /* JADX INFO: renamed from: k */
    public DeserializerFactoryConfig m63474k(AbstractTypeResolver abstractTypeResolver) {
        if (abstractTypeResolver == null) {
            throw new IllegalArgumentException("Cannot pass null resolver");
        }
        return new DeserializerFactoryConfig(this.f70333b, this.f70334c, this.f70335d, (AbstractTypeResolver[]) ArrayBuilders.m65461i(this.f70336f, abstractTypeResolver), this.f70337g);
    }

    /* JADX INFO: renamed from: m */
    public DeserializerFactoryConfig m63475m(Deserializers deserializers) {
        if (deserializers != null) {
            return new DeserializerFactoryConfig((Deserializers[]) ArrayBuilders.m65461i(this.f70333b, deserializers), this.f70334c, this.f70335d, this.f70336f, this.f70337g);
        }
        throw new IllegalArgumentException("Cannot pass null Deserializers");
    }

    /* JADX INFO: renamed from: n */
    public DeserializerFactoryConfig m63476n(KeyDeserializers keyDeserializers) {
        if (keyDeserializers == null) {
            throw new IllegalArgumentException("Cannot pass null KeyDeserializers");
        }
        return new DeserializerFactoryConfig(this.f70333b, (KeyDeserializers[]) ArrayBuilders.m65461i(this.f70334c, keyDeserializers), this.f70335d, this.f70336f, this.f70337g);
    }

    /* JADX INFO: renamed from: o */
    public DeserializerFactoryConfig m63477o(BeanDeserializerModifier beanDeserializerModifier) {
        if (beanDeserializerModifier == null) {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
        return new DeserializerFactoryConfig(this.f70333b, this.f70334c, (BeanDeserializerModifier[]) ArrayBuilders.m65461i(this.f70335d, beanDeserializerModifier), this.f70336f, this.f70337g);
    }

    /* JADX INFO: renamed from: p */
    public DeserializerFactoryConfig m63478p(ValueInstantiators valueInstantiators) {
        if (valueInstantiators == null) {
            throw new IllegalArgumentException("Cannot pass null resolver");
        }
        return new DeserializerFactoryConfig(this.f70333b, this.f70334c, this.f70335d, this.f70336f, (ValueInstantiators[]) ArrayBuilders.m65461i(this.f70337g, valueInstantiators));
    }
}
