package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public abstract class VersionedParcel {

    /* JADX INFO: renamed from: a */
    protected final ArrayMap f48049a;

    /* JADX INFO: renamed from: b */
    protected final ArrayMap f48050b;

    /* JADX INFO: renamed from: c */
    protected final ArrayMap f48051c;

    /* JADX INFO: renamed from: androidx.versionedparcelable.VersionedParcel$1 */
    class C34751 extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        protected Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }

    public VersionedParcel(ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        this.f48049a = arrayMap;
        this.f48050b = arrayMap2;
        this.f48051c = arrayMap3;
    }

    /* JADX INFO: renamed from: N */
    private void m41218N(VersionedParcelable versionedParcelable) {
        try {
            mo41230I(m41219c(versionedParcelable.getClass()).getName());
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException(versionedParcelable.getClass().getSimpleName() + " does not have a Parcelizer", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private Class m41219c(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.f48051c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f48051c.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: d */
    private Method m41220d(String str) throws NoSuchMethodException {
        Method method = (Method) this.f48049a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f48049a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private Method m41221e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = (Method) this.f48050b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM41219c = m41219c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM41219c.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f48050b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: A */
    protected abstract void mo41222A(byte[] bArr);

    /* JADX INFO: renamed from: B */
    public void m41223B(byte[] bArr, int i3) {
        mo41254w(i3);
        mo41222A(bArr);
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo41224C(CharSequence charSequence);

    /* JADX INFO: renamed from: D */
    public void m41225D(CharSequence charSequence, int i3) {
        mo41254w(i3);
        mo41224C(charSequence);
    }

    /* JADX INFO: renamed from: E */
    protected abstract void mo41226E(int i3);

    /* JADX INFO: renamed from: F */
    public void m41227F(int i3, int i4) {
        mo41254w(i4);
        mo41226E(i3);
    }

    /* JADX INFO: renamed from: G */
    protected abstract void mo41228G(Parcelable parcelable);

    /* JADX INFO: renamed from: H */
    public void m41229H(Parcelable parcelable, int i3) {
        mo41254w(i3);
        mo41228G(parcelable);
    }

    /* JADX INFO: renamed from: I */
    protected abstract void mo41230I(String str);

    /* JADX INFO: renamed from: J */
    public void m41231J(String str, int i3) {
        mo41254w(i3);
        mo41230I(str);
    }

    /* JADX INFO: renamed from: K */
    protected void m41232K(VersionedParcelable versionedParcelable, VersionedParcel versionedParcel) {
        try {
            m41221e(versionedParcelable.getClass()).invoke(null, versionedParcelable, versionedParcel);
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e5);
        } catch (InvocationTargetException e6) {
            if (!(e6.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e6);
            }
            throw ((RuntimeException) e6.getCause());
        }
    }

    /* JADX INFO: renamed from: L */
    protected void m41233L(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            mo41230I(null);
            return;
        }
        m41218N(versionedParcelable);
        VersionedParcel versionedParcelMo41236b = mo41236b();
        m41232K(versionedParcelable, versionedParcelMo41236b);
        versionedParcelMo41236b.mo41235a();
    }

    /* JADX INFO: renamed from: M */
    public void m41234M(VersionedParcelable versionedParcelable, int i3) {
        mo41254w(i3);
        m41233L(versionedParcelable);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo41235a();

    /* JADX INFO: renamed from: b */
    protected abstract VersionedParcel mo41236b();

    /* JADX INFO: renamed from: f */
    public boolean mo41237f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    protected abstract boolean mo41238g();

    /* JADX INFO: renamed from: h */
    public boolean m41239h(boolean z2, int i3) {
        return !mo41244m(i3) ? z2 : mo41238g();
    }

    /* JADX INFO: renamed from: i */
    protected abstract byte[] mo41240i();

    /* JADX INFO: renamed from: j */
    public byte[] m41241j(byte[] bArr, int i3) {
        return !mo41244m(i3) ? bArr : mo41240i();
    }

    /* JADX INFO: renamed from: k */
    protected abstract CharSequence mo41242k();

    /* JADX INFO: renamed from: l */
    public CharSequence m41243l(CharSequence charSequence, int i3) {
        return !mo41244m(i3) ? charSequence : mo41242k();
    }

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo41244m(int i3);

    /* JADX INFO: renamed from: n */
    protected VersionedParcelable m41245n(String str, VersionedParcel versionedParcel) {
        try {
            return (VersionedParcelable) m41220d(str).invoke(null, versionedParcel);
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e5);
        } catch (InvocationTargetException e6) {
            if (e6.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e6.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e6);
        }
    }

    /* JADX INFO: renamed from: o */
    protected abstract int mo41246o();

    /* JADX INFO: renamed from: p */
    public int m41247p(int i3, int i4) {
        return !mo41244m(i4) ? i3 : mo41246o();
    }

    /* JADX INFO: renamed from: q */
    protected abstract Parcelable mo41248q();

    /* JADX INFO: renamed from: r */
    public Parcelable m41249r(Parcelable parcelable, int i3) {
        return !mo41244m(i3) ? parcelable : mo41248q();
    }

    /* JADX INFO: renamed from: s */
    protected abstract String mo41250s();

    /* JADX INFO: renamed from: t */
    public String m41251t(String str, int i3) {
        return !mo41244m(i3) ? str : mo41250s();
    }

    /* JADX INFO: renamed from: u */
    protected VersionedParcelable m41252u() {
        String strMo41250s = mo41250s();
        if (strMo41250s == null) {
            return null;
        }
        return m41245n(strMo41250s, mo41236b());
    }

    /* JADX INFO: renamed from: v */
    public VersionedParcelable m41253v(VersionedParcelable versionedParcelable, int i3) {
        return !mo41244m(i3) ? versionedParcelable : m41252u();
    }

    /* JADX INFO: renamed from: w */
    protected abstract void mo41254w(int i3);

    /* JADX INFO: renamed from: x */
    public void mo41255x(boolean z2, boolean z3) {
    }

    /* JADX INFO: renamed from: y */
    protected abstract void mo41256y(boolean z2);

    /* JADX INFO: renamed from: z */
    public void m41257z(boolean z2, int i3) {
        mo41254w(i3);
        mo41256y(z2);
    }
}
