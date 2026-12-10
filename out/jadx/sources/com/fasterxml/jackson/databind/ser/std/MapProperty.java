package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.PropertyWriter;

/* JADX INFO: loaded from: classes10.dex */
public class MapProperty extends PropertyWriter {

    /* JADX INFO: renamed from: k */
    private static final BeanProperty f71335k = new BeanProperty.Bogus();

    /* JADX INFO: renamed from: d */
    protected final TypeSerializer f71336d;

    /* JADX INFO: renamed from: f */
    protected final BeanProperty f71337f;

    /* JADX INFO: renamed from: g */
    protected Object f71338g;

    /* JADX INFO: renamed from: h */
    protected Object f71339h;

    /* JADX INFO: renamed from: i */
    protected JsonSerializer f71340i;

    /* JADX INFO: renamed from: j */
    protected JsonSerializer f71341j;

    public MapProperty(TypeSerializer typeSerializer, BeanProperty beanProperty) {
        super(beanProperty == null ? PropertyMetadata.f70161l : beanProperty.getMetadata());
        this.f71336d = typeSerializer;
        this.f71337f = beanProperty == null ? f71335k : beanProperty;
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f71337f.mo62967a();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: b */
    public PropertyName mo62968b() {
        return new PropertyName(getName());
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: g */
    public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        this.f71340i.mo63179f(this.f71338g, jsonGenerator, serializerProvider);
        TypeSerializer typeSerializer = this.f71336d;
        if (typeSerializer == null) {
            this.f71341j.mo63179f(this.f71339h, jsonGenerator, serializerProvider);
        } else {
            this.f71341j.mo63180g(this.f71339h, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.Named
    public String getName() {
        Object obj = this.f71338g;
        return obj instanceof String ? (String) obj : String.valueOf(obj);
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public JavaType getType() {
        return this.f71337f.getType();
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: i */
    public void mo64968i(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (jsonGenerator.mo61937g()) {
            return;
        }
        jsonGenerator.mo61940h1(getName());
    }

    /* JADX INFO: renamed from: j */
    public void m65218j(Object obj, Object obj2, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2) {
        this.f71338g = obj;
        this.f71339h = obj2;
        this.f71340i = jsonSerializer;
        this.f71341j = jsonSerializer2;
    }
}
