package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes10.dex */
public final class ArrayBuilders {

    /* JADX INFO: renamed from: a */
    private BooleanBuilder f71496a = null;

    /* JADX INFO: renamed from: b */
    private ByteBuilder f71497b = null;

    /* JADX INFO: renamed from: c */
    private ShortBuilder f71498c = null;

    /* JADX INFO: renamed from: d */
    private IntBuilder f71499d = null;

    /* JADX INFO: renamed from: e */
    private LongBuilder f71500e = null;

    /* JADX INFO: renamed from: f */
    private FloatBuilder f71501f = null;

    /* JADX INFO: renamed from: g */
    private DoubleBuilder f71502g = null;

    public static final class BooleanBuilder extends PrimitiveArrayBuilder<boolean[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final boolean[] mo65469a(int i3) {
            return new boolean[i3];
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ByteBuilder extends PrimitiveArrayBuilder<byte[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final byte[] mo65469a(int i3) {
            return new byte[i3];
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class DoubleBuilder extends PrimitiveArrayBuilder<double[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final double[] mo65469a(int i3) {
            return new double[i3];
        }
    }

    public static final class FloatBuilder extends PrimitiveArrayBuilder<float[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final float[] mo65469a(int i3) {
            return new float[i3];
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class IntBuilder extends PrimitiveArrayBuilder<int[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int[] mo65469a(int i3) {
            return new int[i3];
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class LongBuilder extends PrimitiveArrayBuilder<long[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final long[] mo65469a(int i3) {
            return new long[i3];
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ShortBuilder extends PrimitiveArrayBuilder<short[]> {
        @Override // com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final short[] mo65469a(int i3) {
            return new short[i3];
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m65460a(final Object obj) {
        final int length = Array.getLength(obj);
        final Class<?> cls = obj.getClass();
        return new Object() { // from class: com.fasterxml.jackson.databind.util.ArrayBuilders.1
            public boolean equals(Object obj2) {
                if (obj2 == this) {
                    return true;
                }
                if (!ClassUtil.m65489H(obj2, cls) || Array.getLength(obj2) != length) {
                    return false;
                }
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj3 = Array.get(obj, i3);
                    Object obj4 = Array.get(obj2, i3);
                    if (obj3 != obj4 && obj3 != null && !obj3.equals(obj4)) {
                        return false;
                    }
                }
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: i */
    public static Object[] m65461i(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (objArr[i3] == obj) {
                if (i3 == 0) {
                    return objArr;
                }
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length);
                System.arraycopy(objArr, 0, objArr2, 1, i3);
                objArr2[0] = obj;
                int i4 = i3 + 1;
                int i5 = length - i4;
                if (i5 > 0) {
                    System.arraycopy(objArr, i4, objArr2, i4, i5);
                }
                return objArr2;
            }
        }
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length + 1);
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr3, 1, length);
        }
        objArr3[0] = obj;
        return objArr3;
    }

    /* JADX INFO: renamed from: b */
    public BooleanBuilder m65462b() {
        if (this.f71496a == null) {
            this.f71496a = new BooleanBuilder();
        }
        return this.f71496a;
    }

    /* JADX INFO: renamed from: c */
    public ByteBuilder m65463c() {
        if (this.f71497b == null) {
            this.f71497b = new ByteBuilder();
        }
        return this.f71497b;
    }

    /* JADX INFO: renamed from: d */
    public DoubleBuilder m65464d() {
        if (this.f71502g == null) {
            this.f71502g = new DoubleBuilder();
        }
        return this.f71502g;
    }

    /* JADX INFO: renamed from: e */
    public FloatBuilder m65465e() {
        if (this.f71501f == null) {
            this.f71501f = new FloatBuilder();
        }
        return this.f71501f;
    }

    /* JADX INFO: renamed from: f */
    public IntBuilder m65466f() {
        if (this.f71499d == null) {
            this.f71499d = new IntBuilder();
        }
        return this.f71499d;
    }

    /* JADX INFO: renamed from: g */
    public LongBuilder m65467g() {
        if (this.f71500e == null) {
            this.f71500e = new LongBuilder();
        }
        return this.f71500e;
    }

    /* JADX INFO: renamed from: h */
    public ShortBuilder m65468h() {
        if (this.f71498c == null) {
            this.f71498c = new ShortBuilder();
        }
        return this.f71498c;
    }
}
