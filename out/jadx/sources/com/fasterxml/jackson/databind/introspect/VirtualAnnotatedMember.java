package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes14.dex */
public class VirtualAnnotatedMember extends AnnotatedMember implements Serializable {

    /* JADX INFO: renamed from: d */
    protected final Class f70980d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f70981f;

    /* JADX INFO: renamed from: g */
    protected final String f70982g;

    public VirtualAnnotatedMember(TypeResolutionContext typeResolutionContext, Class cls, String str, JavaType javaType) {
        super(typeResolutionContext, null);
        this.f70980d = cls;
        this.f70981f = javaType;
        this.f70982g = str;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70981f.m63133s();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70981f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, getClass())) {
            return false;
        }
        VirtualAnnotatedMember virtualAnnotatedMember = (VirtualAnnotatedMember) obj;
        return virtualAnnotatedMember.f70980d == this.f70980d && virtualAnnotatedMember.f70982g.equals(this.f70982g);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return this.f70982g;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70982g.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: k */
    public Class mo64450k() {
        return this.f70980d;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: n */
    public Member mo64451n() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: o */
    public Object mo64452o(Object obj) {
        throw new IllegalArgumentException("Cannot get virtual property '" + this.f70982g + "'");
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: p */
    public void mo64453p(Object obj, Object obj2) {
        throw new IllegalArgumentException("Cannot set virtual property '" + this.f70982g + "'");
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: q */
    public Annotated mo64454q(AnnotationMap annotationMap) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Field mo64412b() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        return "[virtual " + mo64485m() + C14170v8.i.f104248e;
    }
}
