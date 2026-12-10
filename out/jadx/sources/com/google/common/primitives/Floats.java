package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Floats extends FloatsMethodsForWeb {

    /* JADX INFO: loaded from: classes4.dex */
    @GwtCompatible
    private static class FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final float[] f88084b;

        /* JADX INFO: renamed from: c */
        final int f88085c;

        /* JADX INFO: renamed from: d */
        final int f88086d;

        FloatArrayAsList(float[] fArr, int i3, int i4) {
            this.f88084b = fArr;
            this.f88085c = i3;
            this.f88086d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(int i3) {
            Preconditions.m79301o(i3, size());
            return Float.valueOf(this.f88084b[this.f88085c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Float set(int i3, Float f3) {
            Preconditions.m79301o(i3, size());
            float[] fArr = this.f88084b;
            int i4 = this.f88085c;
            float f4 = fArr[i4 + i3];
            fArr[i4 + i3] = ((Float) Preconditions.m79303q(f3)).floatValue();
            return Float.valueOf(f4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Float) && Floats.m81667d(this.f88084b, ((Float) obj).floatValue(), this.f88085c, this.f88086d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FloatArrayAsList)) {
                return super.equals(obj);
            }
            FloatArrayAsList floatArrayAsList = (FloatArrayAsList) obj;
            int size = size();
            if (floatArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88084b[this.f88085c + i3] != floatArrayAsList.f88084b[floatArrayAsList.f88085c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81666c = 1;
            for (int i3 = this.f88085c; i3 < this.f88086d; i3++) {
                iM81666c = (iM81666c * 31) + Floats.m81666c(this.f88084b[i3]);
            }
            return iM81666c;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81667d;
            if (!(obj instanceof Float) || (iM81667d = Floats.m81667d(this.f88084b, ((Float) obj).floatValue(), this.f88085c, this.f88086d)) < 0) {
                return -1;
            }
            return iM81667d - this.f88085c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81668e;
            if (!(obj instanceof Float) || (iM81668e = Floats.m81668e(this.f88084b, ((Float) obj).floatValue(), this.f88085c, this.f88086d)) < 0) {
                return -1;
            }
            return iM81668e - this.f88085c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88086d - this.f88085c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            float[] fArr = this.f88084b;
            int i5 = this.f88085c;
            return new FloatArrayAsList(fArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f88084b[this.f88085c]);
            int i3 = this.f88085c;
            while (true) {
                i3++;
                if (i3 >= this.f88086d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f88084b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class FloatConverter extends Converter<String, Float> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final FloatConverter f88087c = new FloatConverter();

        private FloatConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(Float f3) {
            return f3.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Float mo79181e(String str) {
            return Float.valueOf(str);
        }

        public String toString() {
            return "Floats.stringConverter()";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private enum LexicographicalComparator implements Comparator<float[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(float[] fArr, float[] fArr2) {
            int iMin = Math.min(fArr.length, fArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iCompare = Float.compare(fArr[i3], fArr2[i3]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return fArr.length - fArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Floats.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81666c(float f3) {
        return Float.valueOf(f3).hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m81667d(float[] fArr, float f3, int i3, int i4) {
        while (i3 < i4) {
            if (fArr[i3] == f3) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m81668e(float[] fArr, float f3, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (fArr[i5] == f3) {
                return i5;
            }
        }
        return -1;
    }
}
