package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes12.dex */
final class CharRange implements Iterable<Character>, Serializable {

    /* JADX INFO: renamed from: g */
    static final CharRange[] f185295g = new CharRange[0];

    /* JADX INFO: renamed from: b */
    private final char f185296b;

    /* JADX INFO: renamed from: c */
    private final char f185297c;

    /* JADX INFO: renamed from: d */
    private final boolean f185298d;

    /* JADX INFO: renamed from: f */
    private transient String f185299f;

    /* JADX INFO: loaded from: classes11.dex */
    private static class CharacterIterator implements Iterator<Character> {

        /* JADX INFO: renamed from: b */
        private char f185300b;

        /* JADX INFO: renamed from: c */
        private final CharRange f185301c;

        /* JADX INFO: renamed from: d */
        private boolean f185302d;

        private CharacterIterator(CharRange charRange) {
            this.f185301c = charRange;
            this.f185302d = true;
            if (!charRange.f185298d) {
                this.f185300b = charRange.f185296b;
                return;
            }
            if (charRange.f185296b != 0) {
                this.f185300b = (char) 0;
            } else if (charRange.f185297c == 65535) {
                this.f185302d = false;
            } else {
                this.f185300b = (char) (charRange.f185297c + 1);
            }
        }

        /* JADX INFO: renamed from: b */
        private void m163054b() {
            if (!this.f185301c.f185298d) {
                if (this.f185300b < this.f185301c.f185297c) {
                    this.f185300b = (char) (this.f185300b + 1);
                    return;
                } else {
                    this.f185302d = false;
                    return;
                }
            }
            char c3 = this.f185300b;
            if (c3 == 65535) {
                this.f185302d = false;
                return;
            }
            if (c3 + 1 != this.f185301c.f185296b) {
                this.f185300b = (char) (this.f185300b + 1);
            } else if (this.f185301c.f185297c == 65535) {
                this.f185302d = false;
            } else {
                this.f185300b = (char) (this.f185301c.f185297c + 1);
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character next() {
            if (!this.f185302d) {
                throw new NoSuchElementException();
            }
            char c3 = this.f185300b;
            m163054b();
            return Character.valueOf(c3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f185302d;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private CharRange(char c3, char c4, boolean z2) {
        if (c3 > c4) {
            c4 = c3;
            c3 = c4;
        }
        this.f185296b = c3;
        this.f185297c = c4;
        this.f185298d = z2;
    }

    /* JADX INFO: renamed from: e */
    public static CharRange m163049e(char c3) {
        return new CharRange(c3, c3, false);
    }

    /* JADX INFO: renamed from: f */
    public static CharRange m163050f(char c3, char c4) {
        return new CharRange(c3, c4, false);
    }

    /* JADX INFO: renamed from: j */
    public static CharRange m163051j(char c3) {
        return new CharRange(c3, c3, true);
    }

    /* JADX INFO: renamed from: k */
    public static CharRange m163052k(char c3, char c4) {
        return new CharRange(c3, c4, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CharRange)) {
            return false;
        }
        CharRange charRange = (CharRange) obj;
        return this.f185296b == charRange.f185296b && this.f185297c == charRange.f185297c && this.f185298d == charRange.f185298d;
    }

    /* JADX INFO: renamed from: g */
    public boolean m163053g() {
        return this.f185298d;
    }

    public int hashCode() {
        return this.f185296b + 'S' + (this.f185297c * 7) + (this.f185298d ? 1 : 0);
    }

    @Override // java.lang.Iterable
    public Iterator<Character> iterator() {
        return new CharacterIterator();
    }

    public String toString() {
        if (this.f185299f == null) {
            StringBuilder sb = new StringBuilder(4);
            if (m163053g()) {
                sb.append('^');
            }
            sb.append(this.f185296b);
            if (this.f185296b != this.f185297c) {
                sb.append('-');
                sb.append(this.f185297c);
            }
            this.f185299f = sb.toString();
        }
        return this.f185299f;
    }
}
