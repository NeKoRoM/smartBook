package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;
import org.apache.commons.lang3.ArraySorter;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes14.dex */
public class ReflectionToStringBuilder extends ToStringBuilder {

    /* JADX INFO: renamed from: g */
    private boolean f185573g;

    /* JADX INFO: renamed from: h */
    private boolean f185574h;

    /* JADX INFO: renamed from: i */
    private boolean f185575i;

    /* JADX INFO: renamed from: j */
    protected String[] f185576j;

    /* JADX INFO: renamed from: k */
    private Class f185577k;

    public ReflectionToStringBuilder(Object obj, ToStringStyle toStringStyle, StringBuffer stringBuffer, Class cls, boolean z2, boolean z3) {
        super(m163203j(obj), toStringStyle, stringBuffer);
        m163215r(cls);
        m163214q(z2);
        m163213p(z3);
    }

    /* JADX INFO: renamed from: j */
    private static Object m163203j(Object obj) {
        return Validate.m163128p(obj, "obj", new Object[0]);
    }

    /* JADX INFO: renamed from: s */
    public static String m163204s(Object obj, ToStringStyle toStringStyle) {
        return m163205t(obj, toStringStyle, false, false, null);
    }

    /* JADX INFO: renamed from: t */
    public static String m163205t(Object obj, ToStringStyle toStringStyle, boolean z2, boolean z3, Class cls) {
        return new ReflectionToStringBuilder(obj, toStringStyle, null, cls, z2, z3).toString();
    }

    /* JADX INFO: renamed from: h */
    protected boolean m163206h(Field field) {
        if (field.getName().indexOf(36) != -1) {
            return false;
        }
        if (Modifier.isTransient(field.getModifiers()) && !m163211n()) {
            return false;
        }
        if (Modifier.isStatic(field.getModifiers()) && !m163210m()) {
            return false;
        }
        String[] strArr = this.f185576j;
        if (strArr == null || Arrays.binarySearch(strArr, field.getName()) < 0) {
            return !field.isAnnotationPresent(ToStringExclude.class);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    protected void m163207i(Class cls) {
        if (cls.isArray()) {
            m163212o(m163222e());
            return;
        }
        Field[] fieldArr = (Field[]) ArraySorter.m163009c(cls.getDeclaredFields(), Comparator.comparing(new Function() { // from class: org.apache.commons.lang3.builder.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Field) obj).getName();
            }
        }));
        AccessibleObject.setAccessible(fieldArr, true);
        for (Field field : fieldArr) {
            String name = field.getName();
            if (m163206h(field)) {
                try {
                    Object objM163209l = m163209l(field);
                    if (!this.f185575i || objM163209l != null) {
                        m163220b(name, objM163209l, !field.isAnnotationPresent(ToStringSummary.class));
                    }
                } catch (IllegalAccessException e3) {
                    throw new InternalError("Unexpected IllegalAccessException: " + e3.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public Class m163208k() {
        return this.f185577k;
    }

    /* JADX INFO: renamed from: l */
    protected Object m163209l(Field field) {
        return field.get(m163222e());
    }

    /* JADX INFO: renamed from: m */
    public boolean m163210m() {
        return this.f185573g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m163211n() {
        return this.f185574h;
    }

    /* JADX INFO: renamed from: o */
    public ReflectionToStringBuilder m163212o(Object obj) {
        m163224g().mo163193f0(m163223f(), null, obj);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public void m163213p(boolean z2) {
        this.f185573g = z2;
    }

    /* JADX INFO: renamed from: q */
    public void m163214q(boolean z2) {
        this.f185574h = z2;
    }

    /* JADX INFO: renamed from: r */
    public void m163215r(Class cls) {
        Object objM163222e;
        if (cls != null && (objM163222e = m163222e()) != null && !cls.isInstance(objM163222e)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        this.f185577k = cls;
    }

    @Override // org.apache.commons.lang3.builder.ToStringBuilder
    public String toString() {
        if (m163222e() == null) {
            return m163224g().mo163216Z();
        }
        Class<?> superclass = m163222e().getClass();
        m163207i(superclass);
        while (superclass.getSuperclass() != null && superclass != m163208k()) {
            superclass = superclass.getSuperclass();
            m163207i(superclass);
        }
        return super.toString();
    }
}
