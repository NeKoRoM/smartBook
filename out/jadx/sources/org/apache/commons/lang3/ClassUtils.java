package org.apache.commons.lang3;

import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.HttpUrl;
import org.apache.commons.lang3.mutable.MutableObject;

/* JADX INFO: loaded from: classes13.dex */
public class ClassUtils {

    /* JADX INFO: renamed from: a */
    public static final String f185312a = String.valueOf('.');

    /* JADX INFO: renamed from: b */
    public static final String f185313b = String.valueOf('$');

    /* JADX INFO: renamed from: c */
    private static final Map f185314c;

    /* JADX INFO: renamed from: d */
    private static final Map f185315d;

    /* JADX INFO: renamed from: e */
    private static final Map f185316e;

    /* JADX INFO: renamed from: f */
    private static final Map f185317f;

    /* JADX INFO: renamed from: g */
    private static final Map f185318g;

    /* JADX INFO: renamed from: org.apache.commons.lang3.ClassUtils$1 */
    /* JADX INFO: loaded from: classes5.dex */
    final class C257121 implements Iterator<Class<?>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MutableObject f185319b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Class next() {
            Class cls = (Class) this.f185319b.m163337a();
            this.f185319b.m163338b(cls.getSuperclass());
            return cls;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f185319b.m163337a() != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.ClassUtils$2 */
    /* JADX INFO: loaded from: classes14.dex */
    final class C257132 implements Iterator<Class<?>> {

        /* JADX INFO: renamed from: b */
        Iterator f185320b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterator f185321c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Set f185322d;

        /* JADX INFO: renamed from: b */
        private void m163072b(Set set, Class cls) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (!this.f185322d.contains(cls2)) {
                    set.add(cls2);
                }
                m163072b(set, cls2);
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Class next() {
            if (this.f185320b.hasNext()) {
                Class cls = (Class) this.f185320b.next();
                this.f185322d.add(cls);
                return cls;
            }
            Class cls2 = (Class) this.f185321c.next();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            m163072b(linkedHashSet, cls2);
            this.f185320b = linkedHashSet.iterator();
            return cls2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f185320b.hasNext() || this.f185321c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum Interfaces {
        INCLUDE,
        EXCLUDE
    }

    static {
        HashMap map = new HashMap();
        f185314c = map;
        Class cls = Boolean.TYPE;
        map.put("boolean", cls);
        Class cls2 = Byte.TYPE;
        map.put("byte", cls2);
        Class cls3 = Character.TYPE;
        map.put("char", cls3);
        Class cls4 = Short.TYPE;
        map.put("short", cls4);
        Class cls5 = Integer.TYPE;
        map.put("int", cls5);
        Class cls6 = Long.TYPE;
        map.put("long", cls6);
        Class cls7 = Double.TYPE;
        map.put("double", cls7);
        Class cls8 = Float.TYPE;
        map.put("float", cls8);
        Class cls9 = Void.TYPE;
        map.put("void", cls9);
        HashMap map2 = new HashMap();
        f185315d = map2;
        map2.put(cls, Boolean.class);
        map2.put(cls2, Byte.class);
        map2.put(cls3, Character.class);
        map2.put(cls4, Short.class);
        map2.put(cls5, Integer.class);
        map2.put(cls6, Long.class);
        map2.put(cls7, Double.class);
        map2.put(cls8, Float.class);
        map2.put(cls9, cls9);
        f185316e = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            Class cls10 = (Class) entry.getKey();
            Class cls11 = (Class) entry.getValue();
            if (!cls10.equals(cls11)) {
                f185316e.put(cls11, cls10);
            }
        }
        HashMap map3 = new HashMap();
        map3.put("int", "I");
        map3.put("boolean", "Z");
        map3.put("float", "F");
        map3.put("long", "J");
        map3.put("short", "S");
        map3.put("byte", "B");
        map3.put("double", "D");
        map3.put("char", "C");
        HashMap map4 = new HashMap();
        for (Map.Entry entry2 : map3.entrySet()) {
            map4.put(entry2.getValue(), entry2.getKey());
        }
        f185317f = Collections.unmodifiableMap(map3);
        f185318g = Collections.unmodifiableMap(map4);
    }

    /* JADX INFO: renamed from: a */
    public static List m163059a(Class cls) {
        if (cls == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m163060b(cls, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    /* JADX INFO: renamed from: b */
    private static void m163060b(Class cls, HashSet hashSet) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (hashSet.add(cls2)) {
                    m163060b(cls2, hashSet);
                }
            }
            cls = cls.getSuperclass();
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m163061c(Class cls) {
        if (cls == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static String m163062d(Class cls) {
        return cls == null ? "" : m163063e(cls.getName());
    }

    /* JADX INFO: renamed from: e */
    public static String m163063e(String str) {
        if (StringUtils.m163097g(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str.startsWith(C14170v8.i.f104246d)) {
            while (str.charAt(0) == '[') {
                str = str.substring(1);
                sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            }
            if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
                str = str.substring(1, str.length() - 1);
            }
            Map map = f185318g;
            if (map.containsKey(str)) {
                str = (String) map.get(str);
            }
        }
        int iLastIndexOf = str.lastIndexOf(46);
        int iIndexOf = str.indexOf(36, iLastIndexOf != -1 ? iLastIndexOf + 1 : 0);
        String strSubstring = str.substring(iLastIndexOf + 1);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.replace('$', '.');
        }
        return strSubstring + ((Object) sb);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m163064f(Class cls, Class cls2) {
        return m163065g(cls, cls2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static boolean m163065g(Class cls, Class cls2, boolean z2) {
        if (cls2 == 0) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (z2) {
            if (cls.isPrimitive() && !cls2.isPrimitive() && (cls = m163068j(cls)) == null) {
                return false;
            }
            if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = m163070l(cls)) == null) {
                return false;
            }
        }
        if (cls.equals(cls2)) {
            return true;
        }
        if (!cls.isPrimitive()) {
            return cls2.isAssignableFrom(cls);
        }
        if (!cls2.isPrimitive()) {
            return false;
        }
        Class cls3 = Integer.TYPE;
        if (cls3.equals(cls)) {
            return Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        Class cls4 = Long.TYPE;
        if (cls4.equals(cls)) {
            return Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Boolean.TYPE.equals(cls)) {
            return false;
        }
        Class cls5 = Double.TYPE;
        if (cls5.equals(cls)) {
            return false;
        }
        Class cls6 = Float.TYPE;
        if (cls6.equals(cls)) {
            return cls5.equals(cls2);
        }
        if (Character.TYPE.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        Class cls7 = Short.TYPE;
        if (cls7.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        if (Byte.TYPE.equals(cls)) {
            return cls7.equals(cls2) || cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m163066h(Class[] clsArr, Class[] clsArr2, boolean z2) {
        if (!ArrayUtils.m163032n(clsArr, clsArr2)) {
            return false;
        }
        if (clsArr == null) {
            clsArr = ArrayUtils.f185278g;
        }
        if (clsArr2 == null) {
            clsArr2 = ArrayUtils.f185278g;
        }
        for (int i3 = 0; i3 < clsArr.length; i3++) {
            if (!m163065g(clsArr[i3], clsArr2[i3], z2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m163067i(Class cls) {
        return f185316e.containsKey(cls);
    }

    /* JADX INFO: renamed from: j */
    public static Class m163068j(Class cls) {
        return (cls == null || !cls.isPrimitive()) ? cls : (Class) f185315d.get(cls);
    }

    /* JADX INFO: renamed from: k */
    public static Class[] m163069k(Object... objArr) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return ArrayUtils.f185278g;
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            clsArr[i3] = obj == null ? null : obj.getClass();
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: l */
    public static Class m163070l(Class cls) {
        return (Class) f185316e.get(cls);
    }
}
