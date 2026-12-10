package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class ArrayUtils {

    /* JADX INFO: renamed from: a */
    public static final boolean[] f185272a = new boolean[0];

    /* JADX INFO: renamed from: b */
    public static final Boolean[] f185273b = new Boolean[0];

    /* JADX INFO: renamed from: c */
    public static final byte[] f185274c = new byte[0];

    /* JADX INFO: renamed from: d */
    public static final Byte[] f185275d = new Byte[0];

    /* JADX INFO: renamed from: e */
    public static final char[] f185276e = new char[0];

    /* JADX INFO: renamed from: f */
    public static final Character[] f185277f = new Character[0];

    /* JADX INFO: renamed from: g */
    public static final Class[] f185278g = new Class[0];

    /* JADX INFO: renamed from: h */
    public static final double[] f185279h = new double[0];

    /* JADX INFO: renamed from: i */
    public static final Double[] f185280i = new Double[0];

    /* JADX INFO: renamed from: j */
    public static final Field[] f185281j = new Field[0];

    /* JADX INFO: renamed from: k */
    public static final float[] f185282k = new float[0];

    /* JADX INFO: renamed from: l */
    public static final Float[] f185283l = new Float[0];

    /* JADX INFO: renamed from: m */
    public static final int[] f185284m = new int[0];

    /* JADX INFO: renamed from: n */
    public static final Integer[] f185285n = new Integer[0];

    /* JADX INFO: renamed from: o */
    public static final long[] f185286o = new long[0];

    /* JADX INFO: renamed from: p */
    public static final Long[] f185287p = new Long[0];

    /* JADX INFO: renamed from: q */
    public static final Method[] f185288q = new Method[0];

    /* JADX INFO: renamed from: r */
    public static final Object[] f185289r = new Object[0];

    /* JADX INFO: renamed from: s */
    public static final short[] f185290s = new short[0];

    /* JADX INFO: renamed from: t */
    public static final Short[] f185291t = new Short[0];

    /* JADX INFO: renamed from: u */
    public static final String[] f185292u = new String[0];

    /* JADX INFO: renamed from: v */
    public static final Throwable[] f185293v = new Throwable[0];

    /* JADX INFO: renamed from: w */
    public static final Type[] f185294w = new Type[0];

    /* JADX INFO: renamed from: A */
    public static Object m163010A(Object obj) {
        if (obj == null) {
            return null;
        }
        Class clsM163070l = ClassUtils.m163070l(obj.getClass().getComponentType());
        if (Boolean.TYPE.equals(clsM163070l)) {
            return m163018I((Boolean[]) obj);
        }
        if (Character.TYPE.equals(clsM163070l)) {
            return m163012C((Character[]) obj);
        }
        if (Byte.TYPE.equals(clsM163070l)) {
            return m163011B((Byte[]) obj);
        }
        if (Integer.TYPE.equals(clsM163070l)) {
            return m163015F((Integer[]) obj);
        }
        if (Long.TYPE.equals(clsM163070l)) {
            return m163016G((Long[]) obj);
        }
        if (Short.TYPE.equals(clsM163070l)) {
            return m163017H((Short[]) obj);
        }
        if (Double.TYPE.equals(clsM163070l)) {
            return m163013D((Double[]) obj);
        }
        return Float.TYPE.equals(clsM163070l) ? m163014E((Float[]) obj) : obj;
    }

    /* JADX INFO: renamed from: B */
    public static byte[] m163011B(Byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f185274c;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[i3].byteValue();
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: C */
    public static char[] m163012C(Character[] chArr) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return f185276e;
        }
        char[] cArr = new char[chArr.length];
        for (int i3 = 0; i3 < chArr.length; i3++) {
            cArr[i3] = chArr[i3].charValue();
        }
        return cArr;
    }

    /* JADX INFO: renamed from: D */
    public static double[] m163013D(Double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f185279h;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            dArr2[i3] = dArr[i3].doubleValue();
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: E */
    public static float[] m163014E(Float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f185282k;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr2[i3] = fArr[i3].floatValue();
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: F */
    public static int[] m163015F(Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return f185284m;
        }
        int[] iArr = new int[numArr.length];
        for (int i3 = 0; i3 < numArr.length; i3++) {
            iArr[i3] = numArr[i3].intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: G */
    public static long[] m163016G(Long[] lArr) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return f185286o;
        }
        long[] jArr = new long[lArr.length];
        for (int i3 = 0; i3 < lArr.length; i3++) {
            jArr[i3] = lArr[i3].longValue();
        }
        return jArr;
    }

    /* JADX INFO: renamed from: H */
    public static short[] m163017H(Short[] shArr) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return f185290s;
        }
        short[] sArr = new short[shArr.length];
        for (int i3 = 0; i3 < shArr.length; i3++) {
            sArr[i3] = shArr[i3].shortValue();
        }
        return sArr;
    }

    /* JADX INFO: renamed from: I */
    public static boolean[] m163018I(Boolean[] boolArr) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return f185272a;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i3 = 0; i3 < boolArr.length; i3++) {
            zArr[i3] = boolArr[i3].booleanValue();
        }
        return zArr;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m163019a(int[] iArr, int i3) {
        int[] iArr2 = (int[]) m163024f(iArr, Integer.TYPE);
        iArr2[iArr2.length - 1] = i3;
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m163020b(Object[] objArr, Object obj) {
        Class<?> componentType;
        if (objArr != null) {
            componentType = objArr.getClass().getComponentType();
        } else {
            if (obj == null) {
                throw new IllegalArgumentException("Arguments cannot both be null");
            }
            componentType = obj.getClass();
        }
        Object[] objArr2 = (Object[]) m163024f(objArr, componentType);
        objArr2[objArr2.length - 1] = obj;
        return objArr2;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m163021c(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    /* JADX INFO: renamed from: d */
    public static Object[] m163022d(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        return (Object[]) objArr.clone();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m163023e(Object[] objArr, Object obj) {
        return m163026h(objArr, obj) != -1;
    }

    /* JADX INFO: renamed from: f */
    private static Object m163024f(Object obj, Class cls) {
        if (obj == null) {
            return Array.newInstance((Class<?>) cls, 1);
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: g */
    public static int m163025g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    /* JADX INFO: renamed from: h */
    public static int m163026h(Object[] objArr, Object obj) {
        return m163027i(objArr, obj, 0);
    }

    /* JADX INFO: renamed from: i */
    public static int m163027i(Object[] objArr, Object obj, int i3) {
        if (objArr == null) {
            return -1;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (obj == null) {
            while (i3 < objArr.length) {
                if (objArr[i3] == null) {
                    return i3;
                }
                i3++;
            }
        } else {
            while (i3 < objArr.length) {
                if (obj.equals(objArr[i3])) {
                    return i3;
                }
                i3++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m163028j(char[] cArr) {
        return m163025g(cArr) == 0;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m163029k(int[] iArr) {
        return m163025g(iArr) == 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m163030l(Object[] objArr) {
        return m163025g(objArr) == 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m163031m(int[] iArr) {
        return !m163029k(iArr);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m163032n(Object[] objArr, Object[] objArr2) {
        return m163025g(objArr) == m163025g(objArr2);
    }

    /* JADX INFO: renamed from: o */
    public static Class[] m163033o(Class[] clsArr) {
        return m163030l(clsArr) ? f185278g : clsArr;
    }

    /* JADX INFO: renamed from: p */
    public static Object[] m163034p(Object[] objArr) {
        return m163030l(objArr) ? f185289r : objArr;
    }

    /* JADX INFO: renamed from: q */
    static Object m163035q(Object obj, int... iArr) {
        int i3;
        int iM163025g = m163025g(obj);
        int[] iArrM163008b = ArraySorter.m163008b(m163021c(iArr));
        if (m163031m(iArrM163008b)) {
            int length = iArrM163008b.length;
            int i4 = iM163025g;
            i3 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                int i5 = iArrM163008b[length];
                if (i5 < 0 || i5 >= iM163025g) {
                    throw new IndexOutOfBoundsException("Index: " + i5 + ", Length: " + iM163025g);
                }
                if (i5 < i4) {
                    i3++;
                    i4 = i5;
                }
            }
        } else {
            i3 = 0;
        }
        int i6 = iM163025g - i3;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i6);
        if (i3 < iM163025g) {
            int length2 = iArrM163008b.length - 1;
            while (length2 >= 0) {
                int i7 = iArrM163008b[length2];
                int i8 = iM163025g - i7;
                if (i8 > 1) {
                    int i9 = i8 - 1;
                    i6 -= i9;
                    System.arraycopy(obj, i7 + 1, objNewInstance, i6, i9);
                }
                length2--;
                iM163025g = i7;
            }
            if (iM163025g > 0) {
                System.arraycopy(obj, 0, objNewInstance, 0, iM163025g);
            }
        }
        return objNewInstance;
    }

    /* JADX INFO: renamed from: r */
    public static Object[] m163036r(Object[] objArr, int... iArr) {
        return (Object[]) m163035q(objArr, iArr);
    }

    /* JADX INFO: renamed from: s */
    public static Boolean[] m163037s(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        if (zArr.length == 0) {
            return f185273b;
        }
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i3 = 0; i3 < zArr.length; i3++) {
            boolArr[i3] = zArr[i3] ? Boolean.TRUE : Boolean.FALSE;
        }
        return boolArr;
    }

    /* JADX INFO: renamed from: t */
    public static Byte[] m163038t(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f185275d;
        }
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = Byte.valueOf(bArr[i3]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: u */
    public static Character[] m163039u(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return f185277f;
        }
        Character[] chArr = new Character[cArr.length];
        for (int i3 = 0; i3 < cArr.length; i3++) {
            chArr[i3] = Character.valueOf(cArr[i3]);
        }
        return chArr;
    }

    /* JADX INFO: renamed from: v */
    public static Double[] m163040v(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f185280i;
        }
        Double[] dArr2 = new Double[dArr.length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            dArr2[i3] = Double.valueOf(dArr[i3]);
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: w */
    public static Float[] m163041w(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f185283l;
        }
        Float[] fArr2 = new Float[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr2[i3] = Float.valueOf(fArr[i3]);
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: x */
    public static Integer[] m163042x(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return f185285n;
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            numArr[i3] = Integer.valueOf(iArr[i3]);
        }
        return numArr;
    }

    /* JADX INFO: renamed from: y */
    public static Long[] m163043y(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return f185287p;
        }
        Long[] lArr = new Long[jArr.length];
        for (int i3 = 0; i3 < jArr.length; i3++) {
            lArr[i3] = Long.valueOf(jArr[i3]);
        }
        return lArr;
    }

    /* JADX INFO: renamed from: z */
    public static Short[] m163044z(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return f185291t;
        }
        Short[] shArr = new Short[sArr.length];
        for (int i3 = 0; i3 < sArr.length; i3++) {
            shArr[i3] = Short.valueOf(sArr[i3]);
        }
        return shArr;
    }
}
