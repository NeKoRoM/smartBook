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
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Doubles extends DoublesMethodsForWeb {

    /* JADX INFO: renamed from: a */
    static final Pattern f88077a = m81654c();

    /* JADX INFO: loaded from: classes5.dex */
    @GwtCompatible
    private static class DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final double[] f88078b;

        /* JADX INFO: renamed from: c */
        final int f88079c;

        /* JADX INFO: renamed from: d */
        final int f88080d;

        DoubleArrayAsList(double[] dArr, int i3, int i4) {
            this.f88078b = dArr;
            this.f88079c = i3;
            this.f88080d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double get(int i3) {
            Preconditions.m79301o(i3, size());
            return Double.valueOf(this.f88078b[this.f88079c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double set(int i3, Double d3) {
            Preconditions.m79301o(i3, size());
            double[] dArr = this.f88078b;
            int i4 = this.f88079c;
            double d4 = dArr[i4 + i3];
            dArr[i4 + i3] = ((Double) Preconditions.m79303q(d3)).doubleValue();
            return Double.valueOf(d4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Double) && Doubles.m81656e(this.f88078b, ((Double) obj).doubleValue(), this.f88079c, this.f88080d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DoubleArrayAsList)) {
                return super.equals(obj);
            }
            DoubleArrayAsList doubleArrayAsList = (DoubleArrayAsList) obj;
            int size = size();
            if (doubleArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88078b[this.f88079c + i3] != doubleArrayAsList.f88078b[doubleArrayAsList.f88079c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81655d = 1;
            for (int i3 = this.f88079c; i3 < this.f88080d; i3++) {
                iM81655d = (iM81655d * 31) + Doubles.m81655d(this.f88078b[i3]);
            }
            return iM81655d;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81656e;
            if (!(obj instanceof Double) || (iM81656e = Doubles.m81656e(this.f88078b, ((Double) obj).doubleValue(), this.f88079c, this.f88080d)) < 0) {
                return -1;
            }
            return iM81656e - this.f88079c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81657f;
            if (!(obj instanceof Double) || (iM81657f = Doubles.m81657f(this.f88078b, ((Double) obj).doubleValue(), this.f88079c, this.f88080d)) < 0) {
                return -1;
            }
            return iM81657f - this.f88079c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88080d - this.f88079c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            double[] dArr = this.f88078b;
            int i5 = this.f88079c;
            return new DoubleArrayAsList(dArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f88078b[this.f88079c]);
            int i3 = this.f88079c;
            while (true) {
                i3++;
                if (i3 >= this.f88080d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f88078b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class DoubleConverter extends Converter<String, Double> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final DoubleConverter f88081c = new DoubleConverter();

        private DoubleConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(Double d3) {
            return d3.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Double mo79181e(String str) {
            return Double.valueOf(str);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private enum LexicographicalComparator implements Comparator<double[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(double[] dArr, double[] dArr2) {
            int iMin = Math.min(dArr.length, dArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iCompare = Double.compare(dArr[i3], dArr2[i3]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return dArr.length - dArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Doubles.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: c */
    private static Pattern m81654c() {
        String strConcat = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)".concat("(?:[eE][+-]?\\d+#)?[fFdD]?");
        StringBuilder sb = new StringBuilder("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)".length() + 25);
        sb.append("0[xX]");
        sb.append("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)");
        sb.append("[pP][+-]?\\d+#[fFdD]?");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strConcat).length() + 23 + String.valueOf(string).length());
        sb2.append("[+-]?(?:NaN|Infinity|");
        sb2.append(strConcat);
        sb2.append("|");
        sb2.append(string);
        sb2.append(")");
        return Pattern.compile(sb2.toString().replace("#", "+"));
    }

    /* JADX INFO: renamed from: d */
    public static int m81655d(double d3) {
        return Double.valueOf(d3).hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m81656e(double[] dArr, double d3, int i3, int i4) {
        while (i3 < i4) {
            if (dArr[i3] == d3) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m81657f(double[] dArr, double d3, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (dArr[i5] == d3) {
                return i5;
            }
        }
        return -1;
    }
}
