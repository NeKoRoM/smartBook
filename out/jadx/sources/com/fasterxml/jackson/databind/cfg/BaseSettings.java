package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy;
import com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseSettings implements Serializable {

    /* JADX INFO: renamed from: o */
    private static final TimeZone f70259o = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: b */
    protected final TypeFactory f70260b;

    /* JADX INFO: renamed from: c */
    protected final ClassIntrospector f70261c;

    /* JADX INFO: renamed from: d */
    protected final AnnotationIntrospector f70262d;

    /* JADX INFO: renamed from: f */
    protected final PropertyNamingStrategy f70263f;

    /* JADX INFO: renamed from: g */
    protected final AccessorNamingStrategy.Provider f70264g;

    /* JADX INFO: renamed from: h */
    protected final TypeResolverBuilder f70265h;

    /* JADX INFO: renamed from: i */
    protected final PolymorphicTypeValidator f70266i;

    /* JADX INFO: renamed from: j */
    protected final DateFormat f70267j;

    /* JADX INFO: renamed from: k */
    protected final HandlerInstantiator f70268k;

    /* JADX INFO: renamed from: l */
    protected final Locale f70269l;

    /* JADX INFO: renamed from: m */
    protected final TimeZone f70270m;

    /* JADX INFO: renamed from: n */
    protected final Base64Variant f70271n;

    public BaseSettings(ClassIntrospector classIntrospector, AnnotationIntrospector annotationIntrospector, PropertyNamingStrategy propertyNamingStrategy, TypeFactory typeFactory, TypeResolverBuilder typeResolverBuilder, DateFormat dateFormat, HandlerInstantiator handlerInstantiator, Locale locale, TimeZone timeZone, Base64Variant base64Variant, PolymorphicTypeValidator polymorphicTypeValidator, AccessorNamingStrategy.Provider provider) {
        this.f70261c = classIntrospector;
        this.f70262d = annotationIntrospector;
        this.f70263f = propertyNamingStrategy;
        this.f70260b = typeFactory;
        this.f70265h = typeResolverBuilder;
        this.f70267j = dateFormat;
        this.f70268k = handlerInstantiator;
        this.f70269l = locale;
        this.f70270m = timeZone;
        this.f70271n = base64Variant;
        this.f70266i = polymorphicTypeValidator;
        this.f70264g = provider;
    }

    /* JADX INFO: renamed from: a */
    public AccessorNamingStrategy.Provider m63416a() {
        return this.f70264g;
    }

    /* JADX INFO: renamed from: b */
    public AnnotationIntrospector m63417b() {
        return this.f70262d;
    }

    /* JADX INFO: renamed from: c */
    public Base64Variant m63418c() {
        return this.f70271n;
    }

    /* JADX INFO: renamed from: d */
    public ClassIntrospector m63419d() {
        return this.f70261c;
    }

    /* JADX INFO: renamed from: e */
    public DateFormat m63420e() {
        return this.f70267j;
    }

    /* JADX INFO: renamed from: f */
    public HandlerInstantiator m63421f() {
        return this.f70268k;
    }

    /* JADX INFO: renamed from: g */
    public Locale m63422g() {
        return this.f70269l;
    }

    /* JADX INFO: renamed from: i */
    public PolymorphicTypeValidator m63423i() {
        return this.f70266i;
    }

    /* JADX INFO: renamed from: j */
    public PropertyNamingStrategy m63424j() {
        return this.f70263f;
    }

    /* JADX INFO: renamed from: k */
    public TimeZone m63425k() {
        TimeZone timeZone = this.f70270m;
        return timeZone == null ? f70259o : timeZone;
    }

    /* JADX INFO: renamed from: m */
    public TypeFactory m63426m() {
        return this.f70260b;
    }

    /* JADX INFO: renamed from: n */
    public TypeResolverBuilder m63427n() {
        return this.f70265h;
    }

    /* JADX INFO: renamed from: o */
    public BaseSettings m63428o(AnnotationIntrospector annotationIntrospector) {
        return this.f70262d == annotationIntrospector ? this : new BaseSettings(this.f70261c, annotationIntrospector, this.f70263f, this.f70260b, this.f70265h, this.f70267j, this.f70268k, this.f70269l, this.f70270m, this.f70271n, this.f70266i, this.f70264g);
    }

    /* JADX INFO: renamed from: p */
    public BaseSettings m63429p(AnnotationIntrospector annotationIntrospector) {
        return m63428o(AnnotationIntrospectorPair.m64514C0(this.f70262d, annotationIntrospector));
    }

    /* JADX INFO: renamed from: q */
    public BaseSettings m63430q(ClassIntrospector classIntrospector) {
        return this.f70261c == classIntrospector ? this : new BaseSettings(classIntrospector, this.f70262d, this.f70263f, this.f70260b, this.f70265h, this.f70267j, this.f70268k, this.f70269l, this.f70270m, this.f70271n, this.f70266i, this.f70264g);
    }

    /* JADX INFO: renamed from: r */
    public BaseSettings m63431r(AnnotationIntrospector annotationIntrospector) {
        return m63428o(AnnotationIntrospectorPair.m64514C0(annotationIntrospector, this.f70262d));
    }

    /* JADX INFO: renamed from: s */
    public BaseSettings m63432s(PropertyNamingStrategy propertyNamingStrategy) {
        return this.f70263f == propertyNamingStrategy ? this : new BaseSettings(this.f70261c, this.f70262d, propertyNamingStrategy, this.f70260b, this.f70265h, this.f70267j, this.f70268k, this.f70269l, this.f70270m, this.f70271n, this.f70266i, this.f70264g);
    }
}
