package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.type.ResolvedType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JavaType extends ResolvedType implements Serializable, Type {

    /* JADX INFO: renamed from: b */
    protected final Class f70046b;

    /* JADX INFO: renamed from: c */
    protected final int f70047c;

    /* JADX INFO: renamed from: d */
    protected final Object f70048d;

    /* JADX INFO: renamed from: f */
    protected final Object f70049f;

    /* JADX INFO: renamed from: g */
    protected final boolean f70050g;

    protected JavaType(Class cls, int i3, Object obj, Object obj2, boolean z2) {
        this.f70046b = cls;
        this.f70047c = cls.getName().hashCode() + i3;
        this.f70048d = obj;
        this.f70049f = obj2;
        this.f70050g = z2;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m63096A(Class cls) {
        return this.f70046b == cls;
    }

    /* JADX INFO: renamed from: B */
    public boolean mo63097B() {
        return Modifier.isAbstract(this.f70046b.getModifiers());
    }

    /* JADX INFO: renamed from: C */
    public boolean mo63098C() {
        return false;
    }

    /* JADX INFO: renamed from: D */
    public boolean mo63099D() {
        return false;
    }

    /* JADX INFO: renamed from: E */
    public boolean mo63100E() {
        if ((this.f70046b.getModifiers() & 1536) == 0) {
            return true;
        }
        return this.f70046b.isPrimitive();
    }

    /* JADX INFO: renamed from: F */
    public abstract boolean mo63101F();

    /* JADX INFO: renamed from: G */
    public final boolean m63102G() {
        return ClassUtil.m65493L(this.f70046b) && this.f70046b != Enum.class;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m63103H() {
        return ClassUtil.m65493L(this.f70046b);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m63104I() {
        return Modifier.isFinal(this.f70046b.getModifiers());
    }

    /* JADX INFO: renamed from: J */
    public final boolean m63105J() {
        return this.f70046b.isInterface();
    }

    /* JADX INFO: renamed from: K */
    public final boolean m63106K() {
        return this.f70046b == Object.class;
    }

    /* JADX INFO: renamed from: L */
    public boolean mo63107L() {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m63108M() {
        return this.f70046b.isPrimitive();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m63109N() {
        return ClassUtil.m65501T(this.f70046b);
    }

    /* JADX INFO: renamed from: O */
    public boolean m63110O() {
        return Throwable.class.isAssignableFrom(this.f70046b);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m63111P(Class cls) {
        Class cls2 = this.f70046b;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m63112Q(Class cls) {
        Class cls2 = this.f70046b;
        return cls2 == cls || cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: R */
    public abstract JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr);

    /* JADX INFO: renamed from: S */
    public final boolean m63114S() {
        return this.f70050g;
    }

    /* JADX INFO: renamed from: T */
    public abstract JavaType mo63115T(JavaType javaType);

    /* JADX INFO: renamed from: U */
    public abstract JavaType mo63116U(Object obj);

    /* JADX INFO: renamed from: V */
    public abstract JavaType mo63117V(Object obj);

    /* JADX INFO: renamed from: W */
    public JavaType mo63118W(JavaType javaType) {
        Object objM63136v = javaType.m63136v();
        JavaType javaTypeMo63120Y = objM63136v != this.f70049f ? mo63120Y(objM63136v) : this;
        Object objM63137w = javaType.m63137w();
        return objM63137w != this.f70048d ? javaTypeMo63120Y.mo63121Z(objM63137w) : javaTypeMo63120Y;
    }

    /* JADX INFO: renamed from: X */
    public abstract JavaType mo63119X();

    /* JADX INFO: renamed from: Y */
    public abstract JavaType mo63120Y(Object obj);

    /* JADX INFO: renamed from: Z */
    public abstract JavaType mo63121Z(Object obj);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract JavaType mo63122f(int i3);

    /* JADX INFO: renamed from: g */
    public abstract int mo63123g();

    public final int hashCode() {
        return this.f70047c;
    }

    /* JADX INFO: renamed from: i */
    public JavaType m63124i(int i3) {
        JavaType javaTypeMo63122f = mo63122f(i3);
        return javaTypeMo63122f == null ? TypeFactory.m65410R() : javaTypeMo63122f;
    }

    /* JADX INFO: renamed from: j */
    public abstract JavaType mo63125j(Class cls);

    /* JADX INFO: renamed from: k */
    public abstract TypeBindings mo63126k();

    /* JADX INFO: renamed from: m */
    public JavaType mo63127m() {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public abstract StringBuilder mo63128n(StringBuilder sb);

    /* JADX INFO: renamed from: o */
    public String m63129o() {
        StringBuilder sb = new StringBuilder(40);
        mo63130p(sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public abstract StringBuilder mo63130p(StringBuilder sb);

    /* JADX INFO: renamed from: q */
    public abstract List mo63131q();

    /* JADX INFO: renamed from: r */
    public JavaType mo63132r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final Class m63133s() {
        return this.f70046b;
    }

    @Override // com.fasterxml.jackson.core.type.ResolvedType
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public JavaType mo62771b() {
        return null;
    }

    public abstract String toString();

    /* JADX INFO: renamed from: u */
    public abstract JavaType mo63135u();

    /* JADX INFO: renamed from: v */
    public Object m63136v() {
        return this.f70049f;
    }

    /* JADX INFO: renamed from: w */
    public Object m63137w() {
        return this.f70048d;
    }

    /* JADX INFO: renamed from: x */
    public boolean mo63138x() {
        return true;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo63139y() {
        return mo63123g() > 0;
    }

    /* JADX INFO: renamed from: z */
    public boolean mo63140z() {
        return (this.f70049f == null && this.f70048d == null) ? false : true;
    }
}
