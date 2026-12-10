package com.google.android.material.carousel;

import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class KeylineState {

    /* JADX INFO: renamed from: a */
    private final float f82710a;

    /* JADX INFO: renamed from: b */
    private final List f82711b;

    /* JADX INFO: renamed from: c */
    private final int f82712c;

    /* JADX INFO: renamed from: d */
    private final int f82713d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class Builder {

        /* JADX INFO: renamed from: a */
        private final float f82714a;

        /* JADX INFO: renamed from: b */
        private final float f82715b;

        /* JADX INFO: renamed from: d */
        private Keyline f82717d;

        /* JADX INFO: renamed from: e */
        private Keyline f82718e;

        /* JADX INFO: renamed from: c */
        private final List f82716c = new ArrayList();

        /* JADX INFO: renamed from: f */
        private int f82719f = -1;

        /* JADX INFO: renamed from: g */
        private int f82720g = -1;

        /* JADX INFO: renamed from: h */
        private float f82721h = 0.0f;

        /* JADX INFO: renamed from: i */
        private int f82722i = -1;

        Builder(float f3, float f4) {
            this.f82714a = f3;
            this.f82715b = f4;
        }

        /* JADX INFO: renamed from: j */
        private static float m75570j(float f3, float f4, int i3, int i4) {
            return (f3 - (i3 * f4)) + (i4 * f4);
        }

        /* JADX INFO: renamed from: a */
        Builder m75571a(float f3, float f4, float f5) {
            return m75574d(f3, f4, f5, false, true);
        }

        /* JADX INFO: renamed from: b */
        Builder m75572b(float f3, float f4, float f5) {
            return m75573c(f3, f4, f5, false);
        }

        /* JADX INFO: renamed from: c */
        Builder m75573c(float f3, float f4, float f5, boolean z2) {
            return m75574d(f3, f4, f5, z2, false);
        }

        /* JADX INFO: renamed from: d */
        Builder m75574d(float f3, float f4, float f5, boolean z2, boolean z3) {
            float f6;
            float fAbs;
            float f7 = f5 / 2.0f;
            float f8 = f3 - f7;
            float f9 = f7 + f3;
            float f10 = this.f82715b;
            if (f9 <= f10) {
                if (f8 < 0.0f) {
                    fAbs = Math.abs(f8 - Math.min(f8 + f5, 0.0f));
                } else {
                    f6 = 0.0f;
                }
                return m75575e(f3, f4, f5, z2, z3, f6);
            }
            fAbs = Math.abs(f9 - Math.max(f9 - f5, f10));
            f6 = fAbs;
            return m75575e(f3, f4, f5, z2, z3, f6);
        }

        /* JADX INFO: renamed from: e */
        Builder m75575e(float f3, float f4, float f5, boolean z2, boolean z3, float f6) {
            return m75576f(f3, f4, f5, z2, z3, f6, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: f */
        Builder m75576f(float f3, float f4, float f5, boolean z2, boolean z3, float f6, float f7, float f8) {
            if (f5 <= 0.0f) {
                return this;
            }
            if (z3) {
                if (z2) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i3 = this.f82722i;
                if (i3 != -1 && i3 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f82722i = this.f82716c.size();
            }
            Keyline keyline = new Keyline(Float.MIN_VALUE, f3, f4, f5, z3, f6, f7, f8);
            if (z2) {
                if (this.f82717d == null) {
                    this.f82717d = keyline;
                    this.f82719f = this.f82716c.size();
                }
                if (this.f82720g != -1 && this.f82716c.size() - this.f82720g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f5 != this.f82717d.f82726d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f82718e = keyline;
                this.f82720g = this.f82716c.size();
            } else {
                if (this.f82717d == null && keyline.f82726d < this.f82721h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f82718e != null && keyline.f82726d > this.f82721h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f82721h = keyline.f82726d;
            this.f82716c.add(keyline);
            return this;
        }

        /* JADX INFO: renamed from: g */
        Builder m75577g(float f3, float f4, float f5, int i3) {
            return m75578h(f3, f4, f5, i3, false);
        }

        /* JADX INFO: renamed from: h */
        Builder m75578h(float f3, float f4, float f5, int i3, boolean z2) {
            if (i3 > 0 && f5 > 0.0f) {
                for (int i4 = 0; i4 < i3; i4++) {
                    m75573c((i4 * f5) + f3, f4, f5, z2);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        KeylineState m75579i() {
            if (this.f82717d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < this.f82716c.size(); i3++) {
                Keyline keyline = (Keyline) this.f82716c.get(i3);
                arrayList.add(new Keyline(m75570j(this.f82717d.f82724b, this.f82714a, this.f82719f, i3), keyline.f82724b, keyline.f82725c, keyline.f82726d, keyline.f82727e, keyline.f82728f, keyline.f82729g, keyline.f82730h));
            }
            return new KeylineState(this.f82714a, arrayList, this.f82719f, this.f82720g);
        }
    }

    static final class Keyline {

        /* JADX INFO: renamed from: a */
        final float f82723a;

        /* JADX INFO: renamed from: b */
        final float f82724b;

        /* JADX INFO: renamed from: c */
        final float f82725c;

        /* JADX INFO: renamed from: d */
        final float f82726d;

        /* JADX INFO: renamed from: e */
        final boolean f82727e;

        /* JADX INFO: renamed from: f */
        final float f82728f;

        /* JADX INFO: renamed from: g */
        final float f82729g;

        /* JADX INFO: renamed from: h */
        final float f82730h;

        Keyline(float f3, float f4, float f5, float f6) {
            this(f3, f4, f5, f6, false, 0.0f, 0.0f, 0.0f);
        }

        Keyline(float f3, float f4, float f5, float f6, boolean z2, float f7, float f8, float f9) {
            this.f82723a = f3;
            this.f82724b = f4;
            this.f82725c = f5;
            this.f82726d = f6;
            this.f82727e = z2;
            this.f82728f = f7;
            this.f82729g = f8;
            this.f82730h = f9;
        }

        /* JADX INFO: renamed from: a */
        static Keyline m75580a(Keyline keyline, Keyline keyline2, float f3) {
            return new Keyline(AnimationUtils.m74721a(keyline.f82723a, keyline2.f82723a, f3), AnimationUtils.m74721a(keyline.f82724b, keyline2.f82724b, f3), AnimationUtils.m74721a(keyline.f82725c, keyline2.f82725c, f3), AnimationUtils.m74721a(keyline.f82726d, keyline2.f82726d, f3));
        }
    }

    private KeylineState(float f3, List list, int i3, int i4) {
        this.f82710a = f3;
        this.f82711b = Collections.unmodifiableList(list);
        this.f82712c = i3;
        this.f82713d = i4;
    }

    /* JADX INFO: renamed from: m */
    static KeylineState m75556m(KeylineState keylineState, KeylineState keylineState2, float f3) {
        if (keylineState.m75563f() != keylineState2.m75563f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listM75564g = keylineState.m75564g();
        List listM75564g2 = keylineState2.m75564g();
        if (listM75564g.size() != listM75564g2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < keylineState.m75564g().size(); i3++) {
            arrayList.add(Keyline.m75580a((Keyline) listM75564g.get(i3), (Keyline) listM75564g2.get(i3), f3));
        }
        return new KeylineState(keylineState.m75563f(), arrayList, AnimationUtils.m74723c(keylineState.m75559b(), keylineState2.m75559b(), f3), AnimationUtils.m74723c(keylineState.m75566i(), keylineState2.m75566i(), f3));
    }

    /* JADX INFO: renamed from: n */
    static KeylineState m75557n(KeylineState keylineState, float f3) {
        Builder builder = new Builder(keylineState.m75563f(), f3);
        float f4 = (f3 - keylineState.m75567j().f82724b) - (keylineState.m75567j().f82726d / 2.0f);
        int size = keylineState.m75564g().size() - 1;
        while (size >= 0) {
            Keyline keyline = (Keyline) keylineState.m75564g().get(size);
            builder.m75574d(f4 + (keyline.f82726d / 2.0f), keyline.f82725c, keyline.f82726d, size >= keylineState.m75559b() && size <= keylineState.m75566i(), keyline.f82727e);
            f4 += keyline.f82726d;
            size--;
        }
        return builder.m75579i();
    }

    /* JADX INFO: renamed from: a */
    Keyline m75558a() {
        return (Keyline) this.f82711b.get(this.f82712c);
    }

    /* JADX INFO: renamed from: b */
    int m75559b() {
        return this.f82712c;
    }

    /* JADX INFO: renamed from: c */
    Keyline m75560c() {
        return (Keyline) this.f82711b.get(0);
    }

    /* JADX INFO: renamed from: d */
    Keyline m75561d() {
        for (int i3 = 0; i3 < this.f82711b.size(); i3++) {
            Keyline keyline = (Keyline) this.f82711b.get(i3);
            if (!keyline.f82727e) {
                return keyline;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    List m75562e() {
        return this.f82711b.subList(this.f82712c, this.f82713d + 1);
    }

    /* JADX INFO: renamed from: f */
    float m75563f() {
        return this.f82710a;
    }

    /* JADX INFO: renamed from: g */
    List m75564g() {
        return this.f82711b;
    }

    /* JADX INFO: renamed from: h */
    Keyline m75565h() {
        return (Keyline) this.f82711b.get(this.f82713d);
    }

    /* JADX INFO: renamed from: i */
    int m75566i() {
        return this.f82713d;
    }

    /* JADX INFO: renamed from: j */
    Keyline m75567j() {
        List list = this.f82711b;
        return (Keyline) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: k */
    Keyline m75568k() {
        for (int size = this.f82711b.size() - 1; size >= 0; size--) {
            Keyline keyline = (Keyline) this.f82711b.get(size);
            if (!keyline.f82727e) {
                return keyline;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    int m75569l() {
        Iterator it = this.f82711b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((Keyline) it.next()).f82727e) {
                i3++;
            }
        }
        return this.f82711b.size() - i3;
    }
}
