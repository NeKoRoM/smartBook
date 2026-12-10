package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AnnotatedClass extends Annotated implements TypeResolutionContext {

    /* JADX INFO: renamed from: q */
    private static final Creators f70803q = new Creators(null, Collections.emptyList(), Collections.emptyList());

    /* JADX INFO: renamed from: b */
    protected final JavaType f70804b;

    /* JADX INFO: renamed from: c */
    protected final Class f70805c;

    /* JADX INFO: renamed from: d */
    protected final TypeBindings f70806d;

    /* JADX INFO: renamed from: f */
    protected final List f70807f;

    /* JADX INFO: renamed from: g */
    protected final AnnotationIntrospector f70808g;

    /* JADX INFO: renamed from: h */
    protected final TypeFactory f70809h;

    /* JADX INFO: renamed from: i */
    protected final ClassIntrospector.MixInResolver f70810i;

    /* JADX INFO: renamed from: j */
    protected final Class f70811j;

    /* JADX INFO: renamed from: k */
    protected final boolean f70812k;

    /* JADX INFO: renamed from: l */
    protected final Annotations f70813l;

    /* JADX INFO: renamed from: m */
    protected Creators f70814m;

    /* JADX INFO: renamed from: n */
    protected AnnotatedMethodMap f70815n;

    /* JADX INFO: renamed from: o */
    protected List f70816o;

    /* JADX INFO: renamed from: p */
    protected transient Boolean f70817p;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Creators {

        /* JADX INFO: renamed from: a */
        public final AnnotatedConstructor f70818a;

        /* JADX INFO: renamed from: b */
        public final List f70819b;

        /* JADX INFO: renamed from: c */
        public final List f70820c;

        public Creators(AnnotatedConstructor annotatedConstructor, List list, List list2) {
            this.f70818a = annotatedConstructor;
            this.f70819b = list;
            this.f70820c = list2;
        }
    }

    AnnotatedClass(JavaType javaType, Class cls, List list, Class cls2, Annotations annotations, TypeBindings typeBindings, AnnotationIntrospector annotationIntrospector, ClassIntrospector.MixInResolver mixInResolver, TypeFactory typeFactory, boolean z2) {
        this.f70804b = javaType;
        this.f70805c = cls;
        this.f70807f = list;
        this.f70811j = cls2;
        this.f70813l = annotations;
        this.f70806d = typeBindings;
        this.f70808g = annotationIntrospector;
        this.f70810i = mixInResolver;
        this.f70809h = typeFactory;
        this.f70812k = z2;
    }

    AnnotatedClass(Class cls) {
        this.f70804b = null;
        this.f70805c = cls;
        this.f70807f = Collections.emptyList();
        this.f70811j = null;
        this.f70813l = AnnotationCollector.m64505d();
        this.f70806d = TypeBindings.m65397j();
        this.f70808g = null;
        this.f70810i = null;
        this.f70809h = null;
        this.f70812k = false;
    }

    /* JADX INFO: renamed from: i */
    private final Creators m64419i() {
        Creators creatorsM64467p = this.f70814m;
        if (creatorsM64467p == null) {
            JavaType javaType = this.f70804b;
            creatorsM64467p = javaType == null ? f70803q : AnnotatedCreatorCollector.m64467p(this.f70808g, this.f70809h, this, javaType, this.f70811j, this.f70812k);
            this.f70814m = creatorsM64467p;
        }
        return creatorsM64467p;
    }

    /* JADX INFO: renamed from: j */
    private final List m64420j() {
        List listEmptyList = this.f70816o;
        if (listEmptyList == null) {
            JavaType javaType = this.f70804b;
            listEmptyList = javaType == null ? Collections.emptyList() : AnnotatedFieldCollector.m64480m(this.f70808g, this, this.f70810i, this.f70809h, javaType, this.f70812k);
            this.f70816o = listEmptyList;
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: k */
    private final AnnotatedMethodMap m64421k() {
        AnnotatedMethodMap annotatedMethodMap = this.f70815n;
        if (annotatedMethodMap == null) {
            JavaType javaType = this.f70804b;
            annotatedMethodMap = javaType == null ? new AnnotatedMethodMap() : AnnotatedMethodCollector.m64494m(this.f70808g, this, this.f70810i, this.f70809h, javaType, this.f70807f, this.f70811j, this.f70812k);
            this.f70815n = annotatedMethodMap;
        }
        return annotatedMethodMap;
    }

    @Override // com.fasterxml.jackson.databind.introspect.TypeResolutionContext
    /* JADX INFO: renamed from: a */
    public JavaType mo64422a(Type type) {
        return this.f70809h.m65431P(type, this.f70806d);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: c */
    public Annotation mo64413c(Class cls) {
        return this.f70813l.mo64511a(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70805c;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70804b;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ClassUtil.m65489H(obj, AnnotatedClass.class) && ((AnnotatedClass) obj).f70805c == this.f70805c;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: f */
    public boolean mo64416f(Class cls) {
        return this.f70813l.mo64513c(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: g */
    public boolean mo64417g(Class[] clsArr) {
        return this.f70813l.mo64512b(clsArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return this.f70805c.getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70805c.getName().hashCode();
    }

    /* JADX INFO: renamed from: m */
    public Iterable m64423m() {
        return m64420j();
    }

    /* JADX INFO: renamed from: n */
    public AnnotatedMethod m64424n(String str, Class[] clsArr) {
        return m64421k().m64498a(str, clsArr);
    }

    /* JADX INFO: renamed from: o */
    public Class m64425o() {
        return this.f70805c;
    }

    /* JADX INFO: renamed from: p */
    public Annotations m64426p() {
        return this.f70813l;
    }

    /* JADX INFO: renamed from: q */
    public List m64427q() {
        return m64419i().f70819b;
    }

    /* JADX INFO: renamed from: r */
    public AnnotatedConstructor m64428r() {
        return m64419i().f70818a;
    }

    /* JADX INFO: renamed from: s */
    public List m64429s() {
        return m64419i().f70820c;
    }

    /* JADX INFO: renamed from: t */
    public boolean m64430t() {
        return this.f70813l.size() > 0;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        return "[AnnotedClass " + this.f70805c.getName() + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: u */
    public boolean m64431u() {
        Boolean boolValueOf = this.f70817p;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(ClassUtil.m65498Q(this.f70805c));
            this.f70817p = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public Iterable m64432v() {
        return m64421k();
    }
}
