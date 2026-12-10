package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BeanSerializerBuilder {

    /* JADX INFO: renamed from: i */
    private static final BeanPropertyWriter[] f71204i = new BeanPropertyWriter[0];

    /* JADX INFO: renamed from: a */
    protected final BeanDescription f71205a;

    /* JADX INFO: renamed from: b */
    protected SerializationConfig f71206b;

    /* JADX INFO: renamed from: c */
    protected List f71207c = Collections.emptyList();

    /* JADX INFO: renamed from: d */
    protected BeanPropertyWriter[] f71208d;

    /* JADX INFO: renamed from: e */
    protected AnyGetterWriter f71209e;

    /* JADX INFO: renamed from: f */
    protected Object f71210f;

    /* JADX INFO: renamed from: g */
    protected AnnotatedMember f71211g;

    /* JADX INFO: renamed from: h */
    protected ObjectIdWriter f71212h;

    public BeanSerializerBuilder(BeanDescription beanDescription) {
        this.f71205a = beanDescription;
    }

    /* JADX INFO: renamed from: a */
    public JsonSerializer m64991a() {
        BeanPropertyWriter[] beanPropertyWriterArr;
        if (this.f71211g != null && this.f71206b.m63500F(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            this.f71211g.m64483i(this.f71206b.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        AnyGetterWriter anyGetterWriter = this.f71209e;
        if (anyGetterWriter != null) {
            anyGetterWriter.m64922a(this.f71206b);
        }
        List list = this.f71207c;
        if (list == null || list.isEmpty()) {
            if (this.f71209e == null && this.f71212h == null) {
                return null;
            }
            beanPropertyWriterArr = f71204i;
        } else {
            List list2 = this.f71207c;
            beanPropertyWriterArr = (BeanPropertyWriter[]) list2.toArray(new BeanPropertyWriter[list2.size()]);
            if (this.f71206b.m63500F(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (BeanPropertyWriter beanPropertyWriter : beanPropertyWriterArr) {
                    beanPropertyWriter.m64975q(this.f71206b);
                }
            }
        }
        BeanPropertyWriter[] beanPropertyWriterArr2 = this.f71208d;
        if (beanPropertyWriterArr2 == null || beanPropertyWriterArr2.length == this.f71207c.size()) {
            return new BeanSerializer(this.f71205a.m62966z(), this, beanPropertyWriterArr, this.f71208d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f71207c.size()), Integer.valueOf(this.f71208d.length)));
    }

    /* JADX INFO: renamed from: b */
    public BeanSerializer m64992b() {
        return BeanSerializer.m64985K(this.f71205a.m62966z(), this);
    }

    /* JADX INFO: renamed from: c */
    public AnyGetterWriter m64993c() {
        return this.f71209e;
    }

    /* JADX INFO: renamed from: d */
    public BeanDescription m64994d() {
        return this.f71205a;
    }

    /* JADX INFO: renamed from: e */
    public Object m64995e() {
        return this.f71210f;
    }

    /* JADX INFO: renamed from: f */
    public ObjectIdWriter m64996f() {
        return this.f71212h;
    }

    /* JADX INFO: renamed from: g */
    public List m64997g() {
        return this.f71207c;
    }

    /* JADX INFO: renamed from: h */
    public AnnotatedMember m64998h() {
        return this.f71211g;
    }

    /* JADX INFO: renamed from: i */
    public void m64999i(AnyGetterWriter anyGetterWriter) {
        this.f71209e = anyGetterWriter;
    }

    /* JADX INFO: renamed from: j */
    protected void m65000j(SerializationConfig serializationConfig) {
        this.f71206b = serializationConfig;
    }

    /* JADX INFO: renamed from: k */
    public void m65001k(Object obj) {
        this.f71210f = obj;
    }

    /* JADX INFO: renamed from: l */
    public void m65002l(BeanPropertyWriter[] beanPropertyWriterArr) {
        if (beanPropertyWriterArr != null && beanPropertyWriterArr.length != this.f71207c.size()) {
            throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", Integer.valueOf(beanPropertyWriterArr.length), Integer.valueOf(this.f71207c.size())));
        }
        this.f71208d = beanPropertyWriterArr;
    }

    /* JADX INFO: renamed from: m */
    public void m65003m(ObjectIdWriter objectIdWriter) {
        this.f71212h = objectIdWriter;
    }

    /* JADX INFO: renamed from: n */
    public void m65004n(List list) {
        this.f71207c = list;
    }

    /* JADX INFO: renamed from: o */
    public void m65005o(AnnotatedMember annotatedMember) {
        if (this.f71211g == null) {
            this.f71211g = annotatedMember;
            return;
        }
        throw new IllegalArgumentException("Multiple type ids specified with " + this.f71211g + " and " + annotatedMember);
    }
}
