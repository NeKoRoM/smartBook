package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class DateUtils {

    /* JADX INFO: renamed from: a */
    private static final int[][] f185803a = {new int[]{14}, new int[]{13}, new int[]{12}, new int[]{11, 10}, new int[]{5, 5, 9}, new int[]{2, 1001}, new int[]{1}, new int[]{0}};

    /* JADX INFO: loaded from: classes14.dex */
    static class DateIterator implements Iterator<Calendar> {

        /* JADX INFO: renamed from: b */
        private final Calendar f185804b;

        /* JADX INFO: renamed from: c */
        private final Calendar f185805c;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Calendar next() {
            if (this.f185805c.equals(this.f185804b)) {
                throw new NoSuchElementException();
            }
            this.f185805c.add(5, 1);
            return (Calendar) this.f185805c.clone();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f185805c.before(this.f185804b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private enum ModifyType {
        TRUNCATE,
        ROUND,
        CEILING
    }
}
