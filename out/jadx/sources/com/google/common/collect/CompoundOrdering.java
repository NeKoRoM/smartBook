package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class CompoundOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Comparator[] f86534b;

    CompoundOrdering(Comparator comparator, Comparator comparator2) {
        this.f86534b = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i3 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f86534b;
            if (i3 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i3].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i3++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.f86534b, ((CompoundOrdering) obj).f86534b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f86534b);
    }

    public String toString() {
        String string = Arrays.toString(this.f86534b);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 19);
        sb.append("Ordering.compound(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
