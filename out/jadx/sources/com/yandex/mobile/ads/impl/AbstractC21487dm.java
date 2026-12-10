package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC21487dm implements vd1<Character> {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm$a */
    /* JADX INFO: loaded from: classes9.dex */
    static abstract class a extends AbstractC21487dm {
        a() {
        }

        @Override // com.yandex.mobile.ads.impl.vd1
        @Deprecated
        public final boolean apply(Character ch) {
            return mo135503a(ch.charValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm$b */
    /* JADX INFO: loaded from: classes11.dex */
    static final class b extends a {

        /* JADX INFO: renamed from: b */
        private final char f151605b;

        b(char c3) {
            this.f151605b = c3;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21487dm
        /* JADX INFO: renamed from: a */
        public final boolean mo135503a(char c3) {
            return c3 == this.f151605b;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.is('");
            char c3 = this.f151605b;
            char[] cArr = new char[6];
            cArr[0] = '\\';
            cArr[1] = 'u';
            cArr[2] = 0;
            cArr[3] = 0;
            cArr[4] = 0;
            cArr[5] = 0;
            for (int i3 = 0; i3 < 4; i3++) {
                cArr[5 - i3] = "0123456789ABCDEF".charAt(c3 & 15);
                c3 = (char) (c3 >> 4);
            }
            sb.append(String.copyValueOf(cArr));
            sb.append("')");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm$c */
    /* JADX INFO: loaded from: classes.dex */
    static abstract class c extends a {

        /* JADX INFO: renamed from: b */
        private final String f151606b = (String) ud1.m141394a("CharMatcher.none()");

        c() {
        }

        public final String toString() {
            return this.f151606b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm$d */
    /* JADX INFO: loaded from: classes10.dex */
    static final class d extends c {

        /* JADX INFO: renamed from: c */
        static final d f151607c = new d();

        private d() {
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21487dm
        /* JADX INFO: renamed from: a */
        public final int mo135502a(CharSequence charSequence, int i3) {
            ud1.m141399b(i3, charSequence.length());
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21487dm
        /* JADX INFO: renamed from: a */
        public final boolean mo135503a(char c3) {
            return false;
        }
    }

    protected AbstractC21487dm() {
    }

    /* JADX INFO: renamed from: a */
    public int mo135502a(CharSequence charSequence, int i3) {
        int length = charSequence.length();
        ud1.m141399b(i3, length);
        while (i3 < length) {
            if (mo135503a(charSequence.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo135503a(char c3);
}
