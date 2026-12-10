package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Member;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CreatorCollector {

    /* JADX INFO: renamed from: j */
    protected static final String[] f70504j = {"default", "from-String", "from-int", "from-long", "from-big-integer", "from-double", "from-big-decimal", "from-boolean", "delegate", "property-based", "array-delegate"};

    /* JADX INFO: renamed from: a */
    protected final BeanDescription f70505a;

    /* JADX INFO: renamed from: b */
    protected final boolean f70506b;

    /* JADX INFO: renamed from: c */
    protected final boolean f70507c;

    /* JADX INFO: renamed from: d */
    protected final AnnotatedWithParams[] f70508d = new AnnotatedWithParams[11];

    /* JADX INFO: renamed from: e */
    protected int f70509e = 0;

    /* JADX INFO: renamed from: f */
    protected boolean f70510f = false;

    /* JADX INFO: renamed from: g */
    protected SettableBeanProperty[] f70511g;

    /* JADX INFO: renamed from: h */
    protected SettableBeanProperty[] f70512h;

    /* JADX INFO: renamed from: i */
    protected SettableBeanProperty[] f70513i;

    public CreatorCollector(BeanDescription beanDescription, MapperConfig mapperConfig) {
        this.f70505a = beanDescription;
        this.f70506b = mapperConfig.m63504b();
        this.f70507c = mapperConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    /* JADX INFO: renamed from: a */
    private JavaType m63935a(DeserializationContext deserializationContext, AnnotatedWithParams annotatedWithParams, SettableBeanProperty[] settableBeanPropertyArr) {
        if (!this.f70510f || annotatedWithParams == null) {
            return null;
        }
        int i3 = 0;
        if (settableBeanPropertyArr != null) {
            int length = settableBeanPropertyArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (settableBeanPropertyArr[i4] == null) {
                    i3 = i4;
                    break;
                }
            }
        }
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JavaType javaTypeMo64459x = annotatedWithParams.mo64459x(i3);
        AnnotationIntrospector annotationIntrospectorM63508g = deserializationConfigMo62982m.m63508g();
        if (annotationIntrospectorM63508g == null) {
            return javaTypeMo64459x;
        }
        AnnotatedParameter annotatedParameterM64502u = annotatedWithParams.m64502u(i3);
        Object objMo62910o = annotationIntrospectorM63508g.mo62910o(annotatedParameterM64502u);
        return objMo62910o != null ? javaTypeMo64459x.mo63121Z(deserializationContext.mo63019E(annotatedParameterM64502u, objMo62910o)) : annotationIntrospectorM63508g.mo62928x0(deserializationConfigMo62982m, annotatedParameterM64502u, javaTypeMo64459x);
    }

    /* JADX INFO: renamed from: b */
    private AnnotatedMember m63936b(AnnotatedMember annotatedMember) {
        if (annotatedMember != null && this.f70506b) {
            ClassUtil.m65520g((Member) annotatedMember.mo64412b(), this.f70507c);
        }
        return annotatedMember;
    }

    /* JADX INFO: renamed from: c */
    protected boolean m63937c(AnnotatedWithParams annotatedWithParams) {
        return ClassUtil.m65493L(annotatedWithParams.mo64450k()) && "valueOf".equals(annotatedWithParams.getName());
    }

    /* JADX INFO: renamed from: d */
    protected void m63938d(int i3, boolean z2, AnnotatedWithParams annotatedWithParams, AnnotatedWithParams annotatedWithParams2) {
        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", f70504j[i3], z2 ? "explicitly marked" : "implicitly discovered", annotatedWithParams, annotatedWithParams2));
    }

    /* JADX INFO: renamed from: e */
    public void m63939e(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 6, z2);
    }

    /* JADX INFO: renamed from: f */
    public void m63940f(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 4, z2);
    }

    /* JADX INFO: renamed from: g */
    public void m63941g(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 7, z2);
    }

    /* JADX INFO: renamed from: h */
    public void m63942h(AnnotatedWithParams annotatedWithParams, boolean z2, SettableBeanProperty[] settableBeanPropertyArr, int i3) {
        if (annotatedWithParams.mo64459x(i3).mo63099D()) {
            if (m63953s(annotatedWithParams, 10, z2)) {
                this.f70512h = settableBeanPropertyArr;
            }
        } else if (m63953s(annotatedWithParams, 8, z2)) {
            this.f70511g = settableBeanPropertyArr;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m63943i(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 5, z2);
    }

    /* JADX INFO: renamed from: j */
    public void m63944j(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 2, z2);
    }

    /* JADX INFO: renamed from: k */
    public void m63945k(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 3, z2);
    }

    /* JADX INFO: renamed from: l */
    public void m63946l(AnnotatedWithParams annotatedWithParams, boolean z2, SettableBeanProperty[] settableBeanPropertyArr) {
        Integer num;
        if (m63953s(annotatedWithParams, 9, z2)) {
            if (settableBeanPropertyArr.length > 1) {
                HashMap map = new HashMap();
                int length = settableBeanPropertyArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    String name = settableBeanPropertyArr[i3].getName();
                    if ((!name.isEmpty() || settableBeanPropertyArr[i3].mo63779t() == null) && (num = (Integer) map.put(name, Integer.valueOf(i3))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", name, num, Integer.valueOf(i3), ClassUtil.m65505X(this.f70505a.m62957q())));
                    }
                }
            }
            this.f70513i = settableBeanPropertyArr;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m63947m(AnnotatedWithParams annotatedWithParams, boolean z2) {
        m63953s(annotatedWithParams, 1, z2);
    }

    /* JADX INFO: renamed from: n */
    public ValueInstantiator m63948n(DeserializationContext deserializationContext) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JavaType javaTypeM63935a = m63935a(deserializationContext, this.f70508d[8], this.f70511g);
        JavaType javaTypeM63935a2 = m63935a(deserializationContext, this.f70508d[10], this.f70512h);
        StdValueInstantiator stdValueInstantiator = new StdValueInstantiator(deserializationConfigMo62982m, this.f70505a.m62966z());
        AnnotatedWithParams[] annotatedWithParamsArr = this.f70508d;
        stdValueInstantiator.m64316Q(annotatedWithParamsArr[0], annotatedWithParamsArr[8], javaTypeM63935a, this.f70511g, annotatedWithParamsArr[9], this.f70513i);
        stdValueInstantiator.m64309J(this.f70508d[10], javaTypeM63935a2, this.f70512h);
        stdValueInstantiator.m64317R(this.f70508d[1]);
        stdValueInstantiator.m64314O(this.f70508d[2]);
        stdValueInstantiator.m64315P(this.f70508d[3]);
        stdValueInstantiator.m64311L(this.f70508d[4]);
        stdValueInstantiator.m64313N(this.f70508d[5]);
        stdValueInstantiator.m64310K(this.f70508d[6]);
        stdValueInstantiator.m64312M(this.f70508d[7]);
        return stdValueInstantiator;
    }

    /* JADX INFO: renamed from: o */
    public boolean m63949o() {
        return this.f70508d[0] != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m63950p() {
        return this.f70508d[8] != null;
    }

    /* JADX INFO: renamed from: q */
    public boolean m63951q() {
        return this.f70508d[9] != null;
    }

    /* JADX INFO: renamed from: r */
    public void m63952r(AnnotatedWithParams annotatedWithParams) {
        this.f70508d[0] = (AnnotatedWithParams) m63936b(annotatedWithParams);
    }

    /* JADX INFO: renamed from: s */
    protected boolean m63953s(AnnotatedWithParams annotatedWithParams, int i3, boolean z2) {
        boolean z3;
        int i4 = 1 << i3;
        this.f70510f = true;
        AnnotatedWithParams annotatedWithParams2 = this.f70508d[i3];
        if (annotatedWithParams2 != null) {
            if ((this.f70509e & i4) == 0) {
                z3 = !z2;
            } else {
                if (!z2) {
                    return false;
                }
                z3 = true;
            }
            if (z3 && annotatedWithParams2.getClass() == annotatedWithParams.getClass()) {
                Class clsMo64460y = annotatedWithParams2.mo64460y(0);
                Class<?> clsMo64460y2 = annotatedWithParams.mo64460y(0);
                if (clsMo64460y == clsMo64460y2) {
                    if (m63937c(annotatedWithParams)) {
                        return false;
                    }
                    if (!m63937c(annotatedWithParams2)) {
                        m63938d(i3, z2, annotatedWithParams2, annotatedWithParams);
                    }
                } else {
                    if (clsMo64460y2.isAssignableFrom(clsMo64460y)) {
                        return false;
                    }
                    if (!clsMo64460y.isAssignableFrom(clsMo64460y2)) {
                        if (clsMo64460y.isPrimitive() == clsMo64460y2.isPrimitive()) {
                            m63938d(i3, z2, annotatedWithParams2, annotatedWithParams);
                        } else if (clsMo64460y.isPrimitive()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (z2) {
            this.f70509e |= i4;
        }
        this.f70508d[i3] = (AnnotatedWithParams) m63936b(annotatedWithParams);
        return true;
    }
}
