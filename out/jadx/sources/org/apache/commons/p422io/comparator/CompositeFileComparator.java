package org.apache.commons.p422io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes9.dex */
public class CompositeFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: c */
    private static final Comparator[] f184674c = new Comparator[0];

    /* JADX INFO: renamed from: b */
    private final Comparator[] f184675b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Integer m162330d(File file, File file2, Comparator comparator) {
        return Integer.valueOf(comparator.compare(file, file2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m162331e(Integer num) {
        return num.intValue() != 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compare(final File file, final File file2) {
        return ((Integer) Stream.of((Object[]) this.f184675b).map(new Function() { // from class: org.apache.commons.io.comparator.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CompositeFileComparator.m162330d(file, file2, (Comparator) obj);
            }
        }).filter(new Predicate() { // from class: org.apache.commons.io.comparator.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CompositeFileComparator.m162331e((Integer) obj);
            }
        }).findFirst().orElse(0)).intValue();
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append('{');
        for (int i3 = 0; i3 < this.f184675b.length; i3++) {
            if (i3 > 0) {
                sb.append(',');
            }
            sb.append(this.f184675b[i3]);
        }
        sb.append('}');
        return sb.toString();
    }
}
