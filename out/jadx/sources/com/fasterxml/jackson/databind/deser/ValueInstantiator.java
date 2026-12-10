package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ValueInstantiator {

    /* JADX INFO: loaded from: classes.dex */
    public static class Base extends ValueInstantiator implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final Class f70480b;

        public Base(JavaType javaType) {
            this.f70480b = javaType.m63133s();
        }

        public Base(Class cls) {
            this.f70480b = cls;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: H */
        public Class mo63870H() {
            return this.f70480b;
        }
    }

    public static class Delegating extends ValueInstantiator implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final ValueInstantiator f70481b;

        protected Delegating(ValueInstantiator valueInstantiator) {
            this.f70481b = valueInstantiator;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: A */
        public Object mo63863A(DeserializationContext deserializationContext, Object obj) {
            return m63895I().mo63863A(deserializationContext, obj);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: B */
        public AnnotatedWithParams mo63864B() {
            return m63895I().mo63864B();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: C */
        public JavaType mo63865C(DeserializationConfig deserializationConfig) {
            return m63895I().mo63865C(deserializationConfig);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: D */
        public AnnotatedWithParams mo63866D() {
            return m63895I().mo63866D();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: E */
        public AnnotatedWithParams mo63867E() {
            return m63895I().mo63867E();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: F */
        public JavaType mo63868F(DeserializationConfig deserializationConfig) {
            return m63895I().mo63868F(deserializationConfig);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: G */
        public SettableBeanProperty[] mo63869G(DeserializationConfig deserializationConfig) {
            return m63895I().mo63869G(deserializationConfig);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: H */
        public Class mo63870H() {
            return m63895I().mo63870H();
        }

        /* JADX INFO: renamed from: I */
        protected ValueInstantiator m63895I() {
            return this.f70481b;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: c */
        public boolean mo63873c() {
            return m63895I().mo63873c();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: d */
        public boolean mo63874d() {
            return m63895I().mo63874d();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: e */
        public boolean mo63875e() {
            return m63895I().mo63875e();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: f */
        public boolean mo63876f() {
            return m63895I().mo63876f();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: g */
        public boolean mo63877g() {
            return m63895I().mo63877g();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: i */
        public boolean mo63878i() {
            return m63895I().mo63878i();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: j */
        public boolean mo63879j() {
            return m63895I().mo63879j();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: k */
        public boolean mo63880k() {
            return m63895I().mo63880k();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: m */
        public boolean mo63881m() {
            return m63895I().mo63881m();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: n */
        public boolean mo63882n() {
            return m63895I().mo63882n();
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: o */
        public ValueInstantiator mo63883o(DeserializationContext deserializationContext, BeanDescription beanDescription) {
            ValueInstantiator valueInstantiatorMo63883o = this.f70481b.mo63883o(deserializationContext, beanDescription);
            return valueInstantiatorMo63883o == this.f70481b ? this : new Delegating(valueInstantiatorMo63883o);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: p */
        public Object mo63884p(DeserializationContext deserializationContext, BigDecimal bigDecimal) {
            return m63895I().mo63884p(deserializationContext, bigDecimal);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: q */
        public Object mo63885q(DeserializationContext deserializationContext, BigInteger bigInteger) {
            return m63895I().mo63885q(deserializationContext, bigInteger);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: r */
        public Object mo63886r(DeserializationContext deserializationContext, boolean z2) {
            return m63895I().mo63886r(deserializationContext, z2);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: s */
        public Object mo63887s(DeserializationContext deserializationContext, double d3) {
            return m63895I().mo63887s(deserializationContext, d3);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: t */
        public Object mo63888t(DeserializationContext deserializationContext, int i3) {
            return m63895I().mo63888t(deserializationContext, i3);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: u */
        public Object mo63889u(DeserializationContext deserializationContext, long j3) {
            return m63895I().mo63889u(deserializationContext, j3);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: v */
        public Object mo63890v(DeserializationContext deserializationContext, SettableBeanProperty[] settableBeanPropertyArr, PropertyValueBuffer propertyValueBuffer) {
            return m63895I().mo63890v(deserializationContext, settableBeanPropertyArr, propertyValueBuffer);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: w */
        public Object mo63891w(DeserializationContext deserializationContext, Object[] objArr) {
            return m63895I().mo63891w(deserializationContext, objArr);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: x */
        public Object mo63892x(DeserializationContext deserializationContext, String str) {
            return m63895I().mo63892x(deserializationContext, str);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: y */
        public Object mo63893y(DeserializationContext deserializationContext, Object obj) {
            return m63895I().mo63893y(deserializationContext, obj);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: z */
        public Object mo63894z(DeserializationContext deserializationContext) {
            return m63895I().mo63894z(deserializationContext);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface Gettable {
    }

    /* JADX INFO: renamed from: A */
    public Object mo63863A(DeserializationContext deserializationContext, Object obj) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no delegate creator specified", new Object[0]);
    }

    /* JADX INFO: renamed from: B */
    public AnnotatedWithParams mo63864B() {
        return null;
    }

    /* JADX INFO: renamed from: C */
    public JavaType mo63865C(DeserializationConfig deserializationConfig) {
        return null;
    }

    /* JADX INFO: renamed from: D */
    public AnnotatedWithParams mo63866D() {
        return null;
    }

    /* JADX INFO: renamed from: E */
    public AnnotatedWithParams mo63867E() {
        return null;
    }

    /* JADX INFO: renamed from: F */
    public JavaType mo63868F(DeserializationConfig deserializationConfig) {
        return null;
    }

    /* JADX INFO: renamed from: G */
    public SettableBeanProperty[] mo63869G(DeserializationConfig deserializationConfig) {
        return null;
    }

    /* JADX INFO: renamed from: H */
    public Class mo63870H() {
        return Object.class;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo63871a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo63872b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo63873c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo63874d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo63875e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo63876f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo63877g() {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo63878i() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo63879j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo63880k() {
        return mo63866D() != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo63881m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo63882n() {
        return mo63880k() || mo63881m() || mo63879j() || mo63877g() || mo63878i() || mo63875e() || mo63876f() || mo63874d() || mo63873c();
    }

    /* JADX INFO: renamed from: o */
    public ValueInstantiator mo63883o(DeserializationContext deserializationContext, BeanDescription beanDescription) {
        return this;
    }

    /* JADX INFO: renamed from: p */
    public Object mo63884p(DeserializationContext deserializationContext, BigDecimal bigDecimal) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", bigDecimal);
    }

    /* JADX INFO: renamed from: q */
    public Object mo63885q(DeserializationContext deserializationContext, BigInteger bigInteger) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", bigInteger);
    }

    /* JADX INFO: renamed from: r */
    public Object mo63886r(DeserializationContext deserializationContext, boolean z2) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: s */
    public Object mo63887s(DeserializationContext deserializationContext, double d3) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d3));
    }

    /* JADX INFO: renamed from: t */
    public Object mo63888t(DeserializationContext deserializationContext, int i3) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: u */
    public Object mo63889u(DeserializationContext deserializationContext, long j3) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: v */
    public Object mo63890v(DeserializationContext deserializationContext, SettableBeanProperty[] settableBeanPropertyArr, PropertyValueBuffer propertyValueBuffer) {
        return mo63891w(deserializationContext, propertyValueBuffer.m64016h(settableBeanPropertyArr));
    }

    /* JADX INFO: renamed from: w */
    public Object mo63891w(DeserializationContext deserializationContext, Object[] objArr) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no creator with arguments specified", new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public Object mo63892x(DeserializationContext deserializationContext, String str) {
        return deserializationContext.m63063c0(mo63870H(), this, deserializationContext.m63059Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", str);
    }

    /* JADX INFO: renamed from: y */
    public Object mo63893y(DeserializationContext deserializationContext, Object obj) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no array delegate creator specified", new Object[0]);
    }

    /* JADX INFO: renamed from: z */
    public Object mo63894z(DeserializationContext deserializationContext) {
        return deserializationContext.m63063c0(mo63870H(), this, null, "no default no-arguments constructor found", new Object[0]);
    }
}
