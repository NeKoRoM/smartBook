package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
@JacksonStdImpl
public class StdValueInstantiator extends ValueInstantiator implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final String f70733b;

    /* JADX INFO: renamed from: c */
    protected final Class f70734c;

    /* JADX INFO: renamed from: d */
    protected AnnotatedWithParams f70735d;

    /* JADX INFO: renamed from: f */
    protected AnnotatedWithParams f70736f;

    /* JADX INFO: renamed from: g */
    protected SettableBeanProperty[] f70737g;

    /* JADX INFO: renamed from: h */
    protected JavaType f70738h;

    /* JADX INFO: renamed from: i */
    protected AnnotatedWithParams f70739i;

    /* JADX INFO: renamed from: j */
    protected SettableBeanProperty[] f70740j;

    /* JADX INFO: renamed from: k */
    protected JavaType f70741k;

    /* JADX INFO: renamed from: l */
    protected AnnotatedWithParams f70742l;

    /* JADX INFO: renamed from: m */
    protected SettableBeanProperty[] f70743m;

    /* JADX INFO: renamed from: n */
    protected AnnotatedWithParams f70744n;

    /* JADX INFO: renamed from: o */
    protected AnnotatedWithParams f70745o;

    /* JADX INFO: renamed from: p */
    protected AnnotatedWithParams f70746p;

    /* JADX INFO: renamed from: q */
    protected AnnotatedWithParams f70747q;

    /* JADX INFO: renamed from: r */
    protected AnnotatedWithParams f70748r;

    /* JADX INFO: renamed from: s */
    protected AnnotatedWithParams f70749s;

    /* JADX INFO: renamed from: t */
    protected AnnotatedWithParams f70750t;

    public StdValueInstantiator(DeserializationConfig deserializationConfig, JavaType javaType) {
        this.f70733b = javaType == null ? "UNKNOWN TYPE" : javaType.toString();
        this.f70734c = javaType == null ? Object.class : javaType.m63133s();
    }

    protected StdValueInstantiator(StdValueInstantiator stdValueInstantiator) {
        this.f70733b = stdValueInstantiator.f70733b;
        this.f70734c = stdValueInstantiator.f70734c;
        this.f70735d = stdValueInstantiator.f70735d;
        this.f70737g = stdValueInstantiator.f70737g;
        this.f70736f = stdValueInstantiator.f70736f;
        this.f70738h = stdValueInstantiator.f70738h;
        this.f70739i = stdValueInstantiator.f70739i;
        this.f70740j = stdValueInstantiator.f70740j;
        this.f70741k = stdValueInstantiator.f70741k;
        this.f70742l = stdValueInstantiator.f70742l;
        this.f70743m = stdValueInstantiator.f70743m;
        this.f70744n = stdValueInstantiator.f70744n;
        this.f70745o = stdValueInstantiator.f70745o;
        this.f70746p = stdValueInstantiator.f70746p;
        this.f70747q = stdValueInstantiator.f70747q;
        this.f70748r = stdValueInstantiator.f70748r;
        this.f70749s = stdValueInstantiator.f70749s;
        this.f70750t = stdValueInstantiator.f70750t;
    }

    /* JADX INFO: renamed from: I */
    private Object m64307I(AnnotatedWithParams annotatedWithParams, SettableBeanProperty[] settableBeanPropertyArr, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        if (annotatedWithParams == null) {
            throw new IllegalStateException("No delegate constructor for " + m64318S());
        }
        try {
            if (settableBeanPropertyArr == null) {
                return annotatedWithParams.mo64457t(obj);
            }
            int length = settableBeanPropertyArr.length;
            Object[] objArr = new Object[length];
            for (int i3 = 0; i3 < length; i3++) {
                SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
                if (settableBeanProperty == null) {
                    objArr[i3] = obj;
                } else {
                    objArr[i3] = deserializationContext.m63031K(settableBeanProperty.mo63779t(), settableBeanProperty, null);
                }
            }
            return annotatedWithParams.mo64456s(objArr);
        } catch (Throwable th) {
            throw m64319T(deserializationContext, th);
        }
    }

    /* JADX INFO: renamed from: U */
    static Double m64308U(BigDecimal bigDecimal) {
        double dDoubleValue = bigDecimal.doubleValue();
        if (Double.isInfinite(dDoubleValue)) {
            return null;
        }
        return Double.valueOf(dDoubleValue);
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: A */
    public Object mo63863A(DeserializationContext deserializationContext, Object obj) {
        AnnotatedWithParams annotatedWithParams;
        AnnotatedWithParams annotatedWithParams2 = this.f70739i;
        return (annotatedWithParams2 != null || (annotatedWithParams = this.f70742l) == null) ? m64307I(annotatedWithParams2, this.f70740j, deserializationContext, obj) : m64307I(annotatedWithParams, this.f70743m, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: B */
    public AnnotatedWithParams mo63864B() {
        return this.f70742l;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: C */
    public JavaType mo63865C(DeserializationConfig deserializationConfig) {
        return this.f70741k;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: D */
    public AnnotatedWithParams mo63866D() {
        return this.f70735d;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: E */
    public AnnotatedWithParams mo63867E() {
        return this.f70739i;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: F */
    public JavaType mo63868F(DeserializationConfig deserializationConfig) {
        return this.f70738h;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: G */
    public SettableBeanProperty[] mo63869G(DeserializationConfig deserializationConfig) {
        return this.f70737g;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: H */
    public Class mo63870H() {
        return this.f70734c;
    }

    /* JADX INFO: renamed from: J */
    public void m64309J(AnnotatedWithParams annotatedWithParams, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr) {
        this.f70742l = annotatedWithParams;
        this.f70741k = javaType;
        this.f70743m = settableBeanPropertyArr;
    }

    /* JADX INFO: renamed from: K */
    public void m64310K(AnnotatedWithParams annotatedWithParams) {
        this.f70749s = annotatedWithParams;
    }

    /* JADX INFO: renamed from: L */
    public void m64311L(AnnotatedWithParams annotatedWithParams) {
        this.f70747q = annotatedWithParams;
    }

    /* JADX INFO: renamed from: M */
    public void m64312M(AnnotatedWithParams annotatedWithParams) {
        this.f70750t = annotatedWithParams;
    }

    /* JADX INFO: renamed from: N */
    public void m64313N(AnnotatedWithParams annotatedWithParams) {
        this.f70748r = annotatedWithParams;
    }

    /* JADX INFO: renamed from: O */
    public void m64314O(AnnotatedWithParams annotatedWithParams) {
        this.f70745o = annotatedWithParams;
    }

    /* JADX INFO: renamed from: P */
    public void m64315P(AnnotatedWithParams annotatedWithParams) {
        this.f70746p = annotatedWithParams;
    }

    /* JADX INFO: renamed from: Q */
    public void m64316Q(AnnotatedWithParams annotatedWithParams, AnnotatedWithParams annotatedWithParams2, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr, AnnotatedWithParams annotatedWithParams3, SettableBeanProperty[] settableBeanPropertyArr2) {
        this.f70735d = annotatedWithParams;
        this.f70739i = annotatedWithParams2;
        this.f70738h = javaType;
        this.f70740j = settableBeanPropertyArr;
        this.f70736f = annotatedWithParams3;
        this.f70737g = settableBeanPropertyArr2;
    }

    /* JADX INFO: renamed from: R */
    public void m64317R(AnnotatedWithParams annotatedWithParams) {
        this.f70744n = annotatedWithParams;
    }

    /* JADX INFO: renamed from: S */
    public String m64318S() {
        return this.f70733b;
    }

    /* JADX INFO: renamed from: T */
    protected JsonMappingException m64319T(DeserializationContext deserializationContext, Throwable th) {
        Throwable cause;
        if (((th instanceof ExceptionInInitializerError) || (th instanceof InvocationTargetException)) && (cause = th.getCause()) != null) {
            th = cause;
        }
        return m64320V(deserializationContext, th);
    }

    /* JADX INFO: renamed from: V */
    protected JsonMappingException m64320V(DeserializationContext deserializationContext, Throwable th) {
        return th instanceof JsonMappingException ? (JsonMappingException) th : deserializationContext.m63078s0(mo63870H(), th);
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: a */
    public boolean mo63871a() {
        return this.f70749s != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: b */
    public boolean mo63872b() {
        return this.f70747q != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: c */
    public boolean mo63873c() {
        return this.f70750t != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: d */
    public boolean mo63874d() {
        return this.f70748r != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: e */
    public boolean mo63875e() {
        return this.f70745o != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: f */
    public boolean mo63876f() {
        return this.f70746p != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: g */
    public boolean mo63877g() {
        return this.f70736f != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: i */
    public boolean mo63878i() {
        return this.f70744n != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: j */
    public boolean mo63879j() {
        return this.f70741k != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: k */
    public boolean mo63880k() {
        return this.f70735d != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: m */
    public boolean mo63881m() {
        return this.f70738h != null;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: n */
    public boolean mo63882n() {
        return mo63880k() || mo63881m() || mo63879j() || mo63877g() || mo63878i() || mo63875e() || mo63876f() || mo63874d() || mo63873c();
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: p */
    public Object mo63884p(DeserializationContext deserializationContext, BigDecimal bigDecimal) {
        Double dM64308U;
        AnnotatedWithParams annotatedWithParams = this.f70749s;
        if (annotatedWithParams != null) {
            try {
                return annotatedWithParams.mo64457t(bigDecimal);
            } catch (Throwable th) {
                return deserializationContext.m63062b0(this.f70749s.mo64450k(), bigDecimal, m64319T(deserializationContext, th));
            }
        }
        if (this.f70748r == null || (dM64308U = m64308U(bigDecimal)) == null) {
            return super.mo63884p(deserializationContext, bigDecimal);
        }
        try {
            return this.f70748r.mo64457t(dM64308U);
        } catch (Throwable th2) {
            return deserializationContext.m63062b0(this.f70748r.mo64450k(), dM64308U, m64319T(deserializationContext, th2));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: q */
    public Object mo63885q(DeserializationContext deserializationContext, BigInteger bigInteger) {
        AnnotatedWithParams annotatedWithParams = this.f70747q;
        if (annotatedWithParams == null) {
            return super.mo63885q(deserializationContext, bigInteger);
        }
        try {
            return annotatedWithParams.mo64457t(bigInteger);
        } catch (Throwable th) {
            return deserializationContext.m63062b0(this.f70747q.mo64450k(), bigInteger, m64319T(deserializationContext, th));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: r */
    public Object mo63886r(DeserializationContext deserializationContext, boolean z2) {
        if (this.f70750t == null) {
            return super.mo63886r(deserializationContext, z2);
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        try {
            return this.f70750t.mo64457t(boolValueOf);
        } catch (Throwable th) {
            return deserializationContext.m63062b0(this.f70750t.mo64450k(), boolValueOf, m64319T(deserializationContext, th));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: s */
    public Object mo63887s(DeserializationContext deserializationContext, double d3) {
        if (this.f70748r != null) {
            Double dValueOf = Double.valueOf(d3);
            try {
                return this.f70748r.mo64457t(dValueOf);
            } catch (Throwable th) {
                return deserializationContext.m63062b0(this.f70748r.mo64450k(), dValueOf, m64319T(deserializationContext, th));
            }
        }
        if (this.f70749s == null) {
            return super.mo63887s(deserializationContext, d3);
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d3);
        try {
            return this.f70749s.mo64457t(bigDecimalValueOf);
        } catch (Throwable th2) {
            return deserializationContext.m63062b0(this.f70749s.mo64450k(), bigDecimalValueOf, m64319T(deserializationContext, th2));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: t */
    public Object mo63888t(DeserializationContext deserializationContext, int i3) {
        if (this.f70745o != null) {
            Integer numValueOf = Integer.valueOf(i3);
            try {
                return this.f70745o.mo64457t(numValueOf);
            } catch (Throwable th) {
                return deserializationContext.m63062b0(this.f70745o.mo64450k(), numValueOf, m64319T(deserializationContext, th));
            }
        }
        if (this.f70746p != null) {
            Long lValueOf = Long.valueOf(i3);
            try {
                return this.f70746p.mo64457t(lValueOf);
            } catch (Throwable th2) {
                return deserializationContext.m63062b0(this.f70746p.mo64450k(), lValueOf, m64319T(deserializationContext, th2));
            }
        }
        if (this.f70747q == null) {
            return super.mo63888t(deserializationContext, i3);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i3);
        try {
            return this.f70747q.mo64457t(bigIntegerValueOf);
        } catch (Throwable th3) {
            return deserializationContext.m63062b0(this.f70747q.mo64450k(), bigIntegerValueOf, m64319T(deserializationContext, th3));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: u */
    public Object mo63889u(DeserializationContext deserializationContext, long j3) {
        if (this.f70746p != null) {
            Long lValueOf = Long.valueOf(j3);
            try {
                return this.f70746p.mo64457t(lValueOf);
            } catch (Throwable th) {
                return deserializationContext.m63062b0(this.f70746p.mo64450k(), lValueOf, m64319T(deserializationContext, th));
            }
        }
        if (this.f70747q == null) {
            return super.mo63889u(deserializationContext, j3);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j3);
        try {
            return this.f70747q.mo64457t(bigIntegerValueOf);
        } catch (Throwable th2) {
            return deserializationContext.m63062b0(this.f70747q.mo64450k(), bigIntegerValueOf, m64319T(deserializationContext, th2));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: w */
    public Object mo63891w(DeserializationContext deserializationContext, Object[] objArr) {
        AnnotatedWithParams annotatedWithParams = this.f70736f;
        if (annotatedWithParams == null) {
            return super.mo63891w(deserializationContext, objArr);
        }
        try {
            return annotatedWithParams.mo64456s(objArr);
        } catch (Exception e3) {
            return deserializationContext.m63062b0(this.f70734c, objArr, m64319T(deserializationContext, e3));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: x */
    public Object mo63892x(DeserializationContext deserializationContext, String str) {
        AnnotatedWithParams annotatedWithParams = this.f70744n;
        if (annotatedWithParams == null) {
            return super.mo63892x(deserializationContext, str);
        }
        try {
            return annotatedWithParams.mo64457t(str);
        } catch (Throwable th) {
            return deserializationContext.m63062b0(this.f70744n.mo64450k(), str, m64319T(deserializationContext, th));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: y */
    public Object mo63893y(DeserializationContext deserializationContext, Object obj) {
        AnnotatedWithParams annotatedWithParams = this.f70742l;
        return (annotatedWithParams != null || this.f70739i == null) ? m64307I(annotatedWithParams, this.f70743m, deserializationContext, obj) : mo63863A(deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: z */
    public Object mo63894z(DeserializationContext deserializationContext) {
        AnnotatedWithParams annotatedWithParams = this.f70735d;
        if (annotatedWithParams == null) {
            return super.mo63894z(deserializationContext);
        }
        try {
            return annotatedWithParams.mo64455r();
        } catch (Exception e3) {
            return deserializationContext.m63062b0(this.f70734c, null, m64319T(deserializationContext, e3));
        }
    }
}
