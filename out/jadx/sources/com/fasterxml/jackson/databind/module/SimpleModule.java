package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public class SimpleModule extends Module implements Serializable {

    /* JADX INFO: renamed from: q */
    private static final AtomicInteger f71095q = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    protected final String f71096b;

    /* JADX INFO: renamed from: c */
    protected final Version f71097c;

    /* JADX INFO: renamed from: d */
    protected final boolean f71098d;

    /* JADX INFO: renamed from: f */
    protected SimpleSerializers f71099f;

    /* JADX INFO: renamed from: g */
    protected SimpleDeserializers f71100g;

    /* JADX INFO: renamed from: h */
    protected SimpleSerializers f71101h;

    /* JADX INFO: renamed from: i */
    protected SimpleKeyDeserializers f71102i;

    /* JADX INFO: renamed from: j */
    protected SimpleAbstractTypeResolver f71103j;

    /* JADX INFO: renamed from: k */
    protected SimpleValueInstantiators f71104k;

    /* JADX INFO: renamed from: l */
    protected BeanDeserializerModifier f71105l;

    /* JADX INFO: renamed from: m */
    protected BeanSerializerModifier f71106m;

    /* JADX INFO: renamed from: n */
    protected HashMap f71107n;

    /* JADX INFO: renamed from: o */
    protected LinkedHashSet f71108o;

    /* JADX INFO: renamed from: p */
    protected PropertyNamingStrategy f71109p;

    public SimpleModule() {
        String name;
        this.f71099f = null;
        this.f71100g = null;
        this.f71101h = null;
        this.f71102i = null;
        this.f71103j = null;
        this.f71104k = null;
        this.f71105l = null;
        this.f71106m = null;
        this.f71107n = null;
        this.f71108o = null;
        this.f71109p = null;
        if (getClass() == SimpleModule.class) {
            name = "SimpleModule-" + f71095q.getAndIncrement();
        } else {
            name = getClass().getName();
        }
        this.f71096b = name;
        this.f71097c = Version.m62098c();
        this.f71098d = false;
    }

    public SimpleModule(String str, Version version) {
        this.f71099f = null;
        this.f71100g = null;
        this.f71101h = null;
        this.f71102i = null;
        this.f71103j = null;
        this.f71104k = null;
        this.f71105l = null;
        this.f71106m = null;
        this.f71107n = null;
        this.f71108o = null;
        this.f71109p = null;
        this.f71096b = str;
        this.f71097c = version;
        this.f71098d = true;
    }

    @Override // com.fasterxml.jackson.databind.Module
    /* JADX INFO: renamed from: b */
    public String mo63195b() {
        return this.f71096b;
    }

    @Override // com.fasterxml.jackson.databind.Module
    /* JADX INFO: renamed from: c */
    public Object mo63196c() {
        if (!this.f71098d && getClass() != SimpleModule.class) {
            return super.mo63196c();
        }
        return this.f71096b;
    }

    @Override // com.fasterxml.jackson.databind.Module
    /* JADX INFO: renamed from: d */
    public void mo63197d(Module.SetupContext setupContext) {
        SimpleSerializers simpleSerializers = this.f71099f;
        if (simpleSerializers != null) {
            setupContext.mo63200b(simpleSerializers);
        }
        SimpleDeserializers simpleDeserializers = this.f71100g;
        if (simpleDeserializers != null) {
            setupContext.mo63201c(simpleDeserializers);
        }
        SimpleSerializers simpleSerializers2 = this.f71101h;
        if (simpleSerializers2 != null) {
            setupContext.mo63207i(simpleSerializers2);
        }
        SimpleKeyDeserializers simpleKeyDeserializers = this.f71102i;
        if (simpleKeyDeserializers != null) {
            setupContext.mo63205g(simpleKeyDeserializers);
        }
        SimpleAbstractTypeResolver simpleAbstractTypeResolver = this.f71103j;
        if (simpleAbstractTypeResolver != null) {
            setupContext.mo63199a(simpleAbstractTypeResolver);
        }
        SimpleValueInstantiators simpleValueInstantiators = this.f71104k;
        if (simpleValueInstantiators != null) {
            setupContext.mo63202d(simpleValueInstantiators);
        }
        BeanDeserializerModifier beanDeserializerModifier = this.f71105l;
        if (beanDeserializerModifier != null) {
            setupContext.mo63212n(beanDeserializerModifier);
        }
        BeanSerializerModifier beanSerializerModifier = this.f71106m;
        if (beanSerializerModifier != null) {
            setupContext.mo63211m(beanSerializerModifier);
        }
        LinkedHashSet linkedHashSet = this.f71108o;
        if (linkedHashSet != null && linkedHashSet.size() > 0) {
            LinkedHashSet linkedHashSet2 = this.f71108o;
            setupContext.mo63206h((NamedType[]) linkedHashSet2.toArray(new NamedType[linkedHashSet2.size()]));
        }
        PropertyNamingStrategy propertyNamingStrategy = this.f71109p;
        if (propertyNamingStrategy != null) {
            setupContext.mo63213o(propertyNamingStrategy);
        }
        HashMap map = this.f71107n;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                setupContext.mo63210l((Class) entry.getKey(), (Class) entry.getValue());
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.Module
    /* JADX INFO: renamed from: e */
    public Version mo63198e() {
        return this.f71097c;
    }

    /* JADX INFO: renamed from: f */
    protected void m64862f(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("Cannot pass `null` as %s", str));
        }
    }

    /* JADX INFO: renamed from: g */
    public SimpleModule m64863g(Class cls, JsonDeserializer jsonDeserializer) {
        m64862f(cls, "type to register deserializer for");
        m64862f(jsonDeserializer, "deserializer");
        if (this.f71100g == null) {
            this.f71100g = new SimpleDeserializers();
        }
        this.f71100g.m64861m(cls, jsonDeserializer);
        return this;
    }
}
