package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class TypeBindings implements Serializable {

    /* JADX INFO: renamed from: g */
    private static final String[] f71445g;

    /* JADX INFO: renamed from: h */
    private static final JavaType[] f71446h;

    /* JADX INFO: renamed from: i */
    private static final TypeBindings f71447i;

    /* JADX INFO: renamed from: b */
    private final String[] f71448b;

    /* JADX INFO: renamed from: c */
    private final JavaType[] f71449c;

    /* JADX INFO: renamed from: d */
    private final String[] f71450d;

    /* JADX INFO: renamed from: f */
    private final int f71451f;

    static final class AsKey {

        /* JADX INFO: renamed from: a */
        private final Class f71452a;

        /* JADX INFO: renamed from: b */
        private final JavaType[] f71453b;

        /* JADX INFO: renamed from: c */
        private final int f71454c;

        public AsKey(Class cls, JavaType[] javaTypeArr, int i3) {
            this.f71452a = cls;
            this.f71453b = javaTypeArr;
            this.f71454c = i3;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != AsKey.class) {
                return false;
            }
            AsKey asKey = (AsKey) obj;
            if (this.f71454c == asKey.f71454c && this.f71452a == asKey.f71452a) {
                JavaType[] javaTypeArr = asKey.f71453b;
                int length = this.f71453b.length;
                if (length == javaTypeArr.length) {
                    for (int i3 = 0; i3 < length; i3++) {
                        if (!this.f71453b[i3].equals(javaTypeArr[i3])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f71454c;
        }

        public String toString() {
            return this.f71452a.getName() + "<>";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class TypeParamStash {

        /* JADX INFO: renamed from: a */
        private static final TypeVariable[] f71455a = AbstractList.class.getTypeParameters();

        /* JADX INFO: renamed from: b */
        private static final TypeVariable[] f71456b = Collection.class.getTypeParameters();

        /* JADX INFO: renamed from: c */
        private static final TypeVariable[] f71457c = Iterable.class.getTypeParameters();

        /* JADX INFO: renamed from: d */
        private static final TypeVariable[] f71458d = List.class.getTypeParameters();

        /* JADX INFO: renamed from: e */
        private static final TypeVariable[] f71459e = ArrayList.class.getTypeParameters();

        /* JADX INFO: renamed from: f */
        private static final TypeVariable[] f71460f = Map.class.getTypeParameters();

        /* JADX INFO: renamed from: g */
        private static final TypeVariable[] f71461g = HashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: h */
        private static final TypeVariable[] f71462h = LinkedHashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: a */
        public static TypeVariable[] m65407a(Class cls) {
            if (cls == Collection.class) {
                return f71456b;
            }
            if (cls == List.class) {
                return f71458d;
            }
            if (cls == ArrayList.class) {
                return f71459e;
            }
            if (cls == AbstractList.class) {
                return f71455a;
            }
            return cls == Iterable.class ? f71457c : cls.getTypeParameters();
        }

        /* JADX INFO: renamed from: b */
        public static TypeVariable[] m65408b(Class cls) {
            if (cls == Map.class) {
                return f71460f;
            }
            if (cls == HashMap.class) {
                return f71461g;
            }
            return cls == LinkedHashMap.class ? f71462h : cls.getTypeParameters();
        }
    }

    static {
        String[] strArr = new String[0];
        f71445g = strArr;
        JavaType[] javaTypeArr = new JavaType[0];
        f71446h = javaTypeArr;
        f71447i = new TypeBindings(strArr, javaTypeArr, null);
    }

    private TypeBindings(String[] strArr, JavaType[] javaTypeArr, String[] strArr2) {
        strArr = strArr == null ? f71445g : strArr;
        this.f71448b = strArr;
        javaTypeArr = javaTypeArr == null ? f71446h : javaTypeArr;
        this.f71449c = javaTypeArr;
        if (strArr.length != javaTypeArr.length) {
            throw new IllegalArgumentException("Mismatching names (" + strArr.length + "), types (" + javaTypeArr.length + ")");
        }
        int length = javaTypeArr.length;
        int iHashCode = 1;
        for (int i3 = 0; i3 < length; i3++) {
            iHashCode += this.f71449c[i3].hashCode();
        }
        this.f71450d = strArr2;
        this.f71451f = iHashCode;
    }

    /* JADX INFO: renamed from: b */
    public static TypeBindings m65390b(Class cls, JavaType javaType) {
        TypeVariable[] typeVariableArrM65407a = TypeParamStash.m65407a(cls);
        int length = typeVariableArrM65407a == null ? 0 : typeVariableArrM65407a.length;
        if (length == 1) {
            return new TypeBindings(new String[]{typeVariableArrM65407a[0].getName()}, new JavaType[]{javaType}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    /* JADX INFO: renamed from: c */
    public static TypeBindings m65391c(Class cls, JavaType javaType, JavaType javaType2) {
        TypeVariable[] typeVariableArrM65408b = TypeParamStash.m65408b(cls);
        int length = typeVariableArrM65408b == null ? 0 : typeVariableArrM65408b.length;
        if (length == 2) {
            return new TypeBindings(new String[]{typeVariableArrM65408b[0].getName(), typeVariableArrM65408b[1].getName()}, new JavaType[]{javaType, javaType2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    /* JADX INFO: renamed from: d */
    public static TypeBindings m65392d(Class cls, List list) {
        return m65393e(cls, (list == null || list.isEmpty()) ? f71446h : (JavaType[]) list.toArray(f71446h));
    }

    /* JADX INFO: renamed from: e */
    public static TypeBindings m65393e(Class cls, JavaType[] javaTypeArr) {
        String[] strArr;
        if (javaTypeArr == null) {
            javaTypeArr = f71446h;
        } else {
            int length = javaTypeArr.length;
            if (length == 1) {
                return m65390b(cls, javaTypeArr[0]);
            }
            if (length == 2) {
                return m65391c(cls, javaTypeArr[0], javaTypeArr[1]);
            }
        }
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f71445g;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i3 = 0; i3 < length2; i3++) {
                strArr[i3] = typeParameters[i3].getName();
            }
        }
        if (strArr.length == javaTypeArr.length) {
            return new TypeBindings(strArr, javaTypeArr, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot create TypeBindings for class ");
        sb.append(cls.getName());
        sb.append(" with ");
        sb.append(javaTypeArr.length);
        sb.append(" type parameter");
        sb.append(javaTypeArr.length == 1 ? "" : "s");
        sb.append(": class expects ");
        sb.append(strArr.length);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: f */
    public static TypeBindings m65394f(List list, List list2) {
        return (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) ? f71447i : new TypeBindings((String[]) list.toArray(f71445g), (JavaType[]) list2.toArray(f71446h), null);
    }

    /* JADX INFO: renamed from: g */
    public static TypeBindings m65395g(Class cls, JavaType javaType) {
        TypeVariable[] typeParameters = cls.getTypeParameters();
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 0) {
            return f71447i;
        }
        if (length == 1) {
            return new TypeBindings(new String[]{typeParameters[0].getName()}, new JavaType[]{javaType}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    /* JADX INFO: renamed from: i */
    public static TypeBindings m65396i(Class cls, JavaType[] javaTypeArr) {
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            return f71447i;
        }
        if (javaTypeArr == null) {
            javaTypeArr = f71446h;
        }
        int length = typeParameters.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = typeParameters[i3].getName();
        }
        if (length == javaTypeArr.length) {
            return new TypeBindings(strArr, javaTypeArr, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot create TypeBindings for class ");
        sb.append(cls.getName());
        sb.append(" with ");
        sb.append(javaTypeArr.length);
        sb.append(" type parameter");
        sb.append(javaTypeArr.length == 1 ? "" : "s");
        sb.append(": class expects ");
        sb.append(length);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: j */
    public static TypeBindings m65397j() {
        return f71447i;
    }

    /* JADX INFO: renamed from: a */
    public Object m65398a(Class cls) {
        return new AsKey(cls, this.f71449c, this.f71451f);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, getClass())) {
            return false;
        }
        TypeBindings typeBindings = (TypeBindings) obj;
        int length = this.f71449c.length;
        if (length != typeBindings.m65404q()) {
            return false;
        }
        JavaType[] javaTypeArr = typeBindings.f71449c;
        for (int i3 = 0; i3 < length; i3++) {
            if (!javaTypeArr[i3].equals(this.f71449c[i3])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f71451f;
    }

    /* JADX INFO: renamed from: k */
    public JavaType m65399k(String str) {
        JavaType javaTypeM65385d0;
        int length = this.f71448b.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(this.f71448b[i3])) {
                JavaType javaType = this.f71449c[i3];
                return (!(javaType instanceof ResolvedRecursiveType) || (javaTypeM65385d0 = ((ResolvedRecursiveType) javaType).m65385d0()) == null) ? javaType : javaTypeM65385d0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public JavaType m65400m(int i3) {
        if (i3 < 0) {
            return null;
        }
        JavaType[] javaTypeArr = this.f71449c;
        if (i3 >= javaTypeArr.length) {
            return null;
        }
        return javaTypeArr[i3];
    }

    /* JADX INFO: renamed from: n */
    public List m65401n() {
        JavaType[] javaTypeArr = this.f71449c;
        return javaTypeArr.length == 0 ? Collections.emptyList() : Arrays.asList(javaTypeArr);
    }

    /* JADX INFO: renamed from: o */
    public boolean m65402o(String str) {
        String[] strArr = this.f71450d;
        if (strArr == null) {
            return false;
        }
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(this.f71450d[length]));
        return true;
    }

    /* JADX INFO: renamed from: p */
    public boolean m65403p() {
        return this.f71449c.length == 0;
    }

    /* JADX INFO: renamed from: q */
    public int m65404q() {
        return this.f71449c.length;
    }

    /* JADX INFO: renamed from: r */
    protected JavaType[] m65405r() {
        return this.f71449c;
    }

    /* JADX INFO: renamed from: s */
    public TypeBindings m65406s(String str) {
        String[] strArr = this.f71450d;
        int length = strArr == null ? 0 : strArr.length;
        String[] strArr2 = length == 0 ? new String[1] : (String[]) Arrays.copyOf(strArr, length + 1);
        strArr2[length] = str;
        return new TypeBindings(this.f71448b, this.f71449c, strArr2);
    }

    public String toString() {
        if (this.f71449c.length == 0) {
            return "<>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('<');
        int length = this.f71449c.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (i3 > 0) {
                sb.append(',');
            }
            sb.append(this.f71449c[i3].m63129o());
        }
        sb.append('>');
        return sb.toString();
    }
}
