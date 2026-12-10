package com.google.android.material.carousel;

import androidx.core.math.MathUtils;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class KeylineStateList {

    /* JADX INFO: renamed from: a */
    private final KeylineState f82731a;

    /* JADX INFO: renamed from: b */
    private final List f82732b;

    /* JADX INFO: renamed from: c */
    private final List f82733c;

    /* JADX INFO: renamed from: d */
    private final float[] f82734d;

    /* JADX INFO: renamed from: e */
    private final float[] f82735e;

    /* JADX INFO: renamed from: f */
    private final float f82736f;

    /* JADX INFO: renamed from: g */
    private final float f82737g;

    private KeylineStateList(KeylineState keylineState, List list, List list2) {
        this.f82731a = keylineState;
        this.f82732b = Collections.unmodifiableList(list);
        this.f82733c = Collections.unmodifiableList(list2);
        float f3 = ((KeylineState) list.get(list.size() - 1)).m75560c().f82723a - keylineState.m75560c().f82723a;
        this.f82736f = f3;
        float f4 = keylineState.m75567j().f82723a - ((KeylineState) list2.get(list2.size() - 1)).m75567j().f82723a;
        this.f82737g = f4;
        this.f82734d = m75587m(f3, list, true);
        this.f82735e = m75587m(f4, list2, false);
    }

    /* JADX INFO: renamed from: a */
    private KeylineState m75581a(List list, float f3, float[] fArr) {
        float[] fArrM75589o = m75589o(list, f3, fArr);
        return fArrM75589o[0] >= 0.5f ? (KeylineState) list.get((int) fArrM75589o[2]) : (KeylineState) list.get((int) fArrM75589o[1]);
    }

    /* JADX INFO: renamed from: b */
    private static int m75582b(KeylineState keylineState, float f3) {
        for (int iM75566i = keylineState.m75566i(); iM75566i < keylineState.m75564g().size(); iM75566i++) {
            if (f3 == ((KeylineState.Keyline) keylineState.m75564g().get(iM75566i)).f82725c) {
                return iM75566i;
            }
        }
        return keylineState.m75564g().size() - 1;
    }

    /* JADX INFO: renamed from: c */
    private static int m75583c(KeylineState keylineState) {
        for (int i3 = 0; i3 < keylineState.m75564g().size(); i3++) {
            if (!((KeylineState.Keyline) keylineState.m75564g().get(i3)).f82727e) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private static int m75584d(KeylineState keylineState, float f3) {
        for (int iM75559b = keylineState.m75559b() - 1; iM75559b >= 0; iM75559b--) {
            if (f3 == ((KeylineState.Keyline) keylineState.m75564g().get(iM75559b)).f82725c) {
                return iM75559b;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static int m75585e(KeylineState keylineState) {
        for (int size = keylineState.m75564g().size() - 1; size >= 0; size--) {
            if (!((KeylineState.Keyline) keylineState.m75564g().get(size)).f82727e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    static KeylineStateList m75586f(Carousel carousel, KeylineState keylineState, float f3, float f4, float f5) {
        return new KeylineStateList(keylineState, m75590p(carousel, keylineState, f3, f4), m75588n(carousel, keylineState, f3, f5));
    }

    /* JADX INFO: renamed from: m */
    private static float[] m75587m(float f3, List list, boolean z2) {
        int size = list.size();
        float[] fArr = new float[size];
        int i3 = 1;
        while (i3 < size) {
            int i4 = i3 - 1;
            KeylineState keylineState = (KeylineState) list.get(i4);
            KeylineState keylineState2 = (KeylineState) list.get(i3);
            fArr[i3] = i3 == size + (-1) ? 1.0f : fArr[i4] + ((z2 ? keylineState2.m75560c().f82723a - keylineState.m75560c().f82723a : keylineState.m75567j().f82723a - keylineState2.m75567j().f82723a) / f3);
            i3++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n */
    private static List m75588n(Carousel carousel, KeylineState keylineState, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineState);
        int iM75585e = m75585e(keylineState);
        float fMo75454p = carousel.mo75453f() ? carousel.mo75454p() : carousel.mo75452b();
        if (m75592r(carousel, keylineState) || iM75585e == -1) {
            if (f4 > 0.0f) {
                arrayList.add(m75595u(keylineState, f4, fMo75454p, false, f3));
            }
            return arrayList;
        }
        int iM75566i = iM75585e - keylineState.m75566i();
        float f5 = keylineState.m75560c().f82724b - (keylineState.m75560c().f82726d / 2.0f);
        if (iM75566i <= 0 && keylineState.m75565h().f82728f > 0.0f) {
            arrayList.add(m75596v(keylineState, f5 - keylineState.m75565h().f82728f, fMo75454p));
            return arrayList;
        }
        float f6 = 0.0f;
        int i3 = 0;
        while (i3 < iM75566i) {
            KeylineState keylineState2 = (KeylineState) arrayList.get(arrayList.size() - 1);
            int i4 = iM75585e - i3;
            float f7 = f6 + ((KeylineState.Keyline) keylineState.m75564g().get(i4)).f82728f;
            int i5 = i4 + 1;
            int i6 = i3;
            KeylineState keylineStateM75594t = m75594t(keylineState2, iM75585e, i5 < keylineState.m75564g().size() ? m75584d(keylineState2, ((KeylineState.Keyline) keylineState.m75564g().get(i5)).f82725c) + 1 : 0, f5 - f7, keylineState.m75559b() + i3 + 1, keylineState.m75566i() + i3 + 1, fMo75454p);
            if (i6 == iM75566i - 1 && f4 > 0.0f) {
                keylineStateM75594t = m75595u(keylineStateM75594t, f4, fMo75454p, false, f3);
            }
            arrayList.add(keylineStateM75594t);
            i3 = i6 + 1;
            f6 = f7;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private static float[] m75589o(List list, float f3, float[] fArr) {
        int size = list.size();
        float f4 = fArr[0];
        int i3 = 1;
        while (i3 < size) {
            float f5 = fArr[i3];
            if (f3 <= f5) {
                return new float[]{AnimationUtils.m74722b(0.0f, 1.0f, f4, f5, f3), i3 - 1, i3};
            }
            i3++;
            f4 = f5;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: p */
    private static List m75590p(Carousel carousel, KeylineState keylineState, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineState);
        int iM75583c = m75583c(keylineState);
        float fMo75454p = carousel.mo75453f() ? carousel.mo75454p() : carousel.mo75452b();
        int i3 = 1;
        if (m75591q(keylineState) || iM75583c == -1) {
            if (f4 > 0.0f) {
                arrayList.add(m75595u(keylineState, f4, fMo75454p, true, f3));
            }
            return arrayList;
        }
        int iM75559b = keylineState.m75559b() - iM75583c;
        float f5 = keylineState.m75560c().f82724b - (keylineState.m75560c().f82726d / 2.0f);
        if (iM75559b <= 0 && keylineState.m75558a().f82728f > 0.0f) {
            arrayList.add(m75596v(keylineState, f5 + keylineState.m75558a().f82728f, fMo75454p));
            return arrayList;
        }
        float f6 = 0.0f;
        int i4 = 0;
        while (i4 < iM75559b) {
            KeylineState keylineState2 = (KeylineState) arrayList.get(arrayList.size() - i3);
            int i5 = iM75583c + i4;
            int size = keylineState.m75564g().size() - i3;
            float f7 = f6 + ((KeylineState.Keyline) keylineState.m75564g().get(i5)).f82728f;
            int i6 = i5 - i3;
            int iM75582b = i6 >= 0 ? m75582b(keylineState2, ((KeylineState.Keyline) keylineState.m75564g().get(i6)).f82725c) - i3 : size;
            int i7 = i4;
            KeylineState keylineStateM75594t = m75594t(keylineState2, iM75583c, iM75582b, f5 + f7, (keylineState.m75559b() - i4) - 1, (keylineState.m75566i() - i4) - 1, fMo75454p);
            if (i7 == iM75559b - 1 && f4 > 0.0f) {
                keylineStateM75594t = m75595u(keylineStateM75594t, f4, fMo75454p, true, f3);
            }
            arrayList.add(keylineStateM75594t);
            i4 = i7 + 1;
            f6 = f7;
            i3 = 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m75591q(KeylineState keylineState) {
        return keylineState.m75558a().f82724b - (keylineState.m75558a().f82726d / 2.0f) >= 0.0f && keylineState.m75558a() == keylineState.m75561d();
    }

    /* JADX INFO: renamed from: r */
    private static boolean m75592r(Carousel carousel, KeylineState keylineState) {
        int iMo75452b = carousel.mo75452b();
        if (carousel.mo75453f()) {
            iMo75452b = carousel.mo75454p();
        }
        return keylineState.m75565h().f82724b + (keylineState.m75565h().f82726d / 2.0f) <= ((float) iMo75452b) && keylineState.m75565h() == keylineState.m75568k();
    }

    /* JADX INFO: renamed from: s */
    private static KeylineState m75593s(List list, float f3, float[] fArr) {
        float[] fArrM75589o = m75589o(list, f3, fArr);
        return KeylineState.m75556m((KeylineState) list.get((int) fArrM75589o[1]), (KeylineState) list.get((int) fArrM75589o[2]), fArrM75589o[0]);
    }

    /* JADX INFO: renamed from: t */
    private static KeylineState m75594t(KeylineState keylineState, int i3, int i4, float f3, int i5, int i6, float f4) {
        ArrayList arrayList = new ArrayList(keylineState.m75564g());
        arrayList.add(i4, (KeylineState.Keyline) arrayList.remove(i3));
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.m75563f(), f4);
        int i7 = 0;
        while (i7 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i7);
            float f5 = keyline.f82726d;
            builder.m75575e(f3 + (f5 / 2.0f), keyline.f82725c, f5, i7 >= i5 && i7 <= i6, keyline.f82727e, keyline.f82728f);
            f3 += keyline.f82726d;
            i7++;
        }
        return builder.m75579i();
    }

    /* JADX INFO: renamed from: u */
    private static KeylineState m75595u(KeylineState keylineState, float f3, float f4, boolean z2, float f5) {
        ArrayList arrayList = new ArrayList(keylineState.m75564g());
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.m75563f(), f4);
        float fM75569l = f3 / keylineState.m75569l();
        float f6 = z2 ? f3 : 0.0f;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i3);
            if (keyline.f82727e) {
                builder.m75575e(keyline.f82724b, keyline.f82725c, keyline.f82726d, false, true, keyline.f82728f);
            } else {
                boolean z3 = i3 >= keylineState.m75559b() && i3 <= keylineState.m75566i();
                float f7 = keyline.f82726d - fM75569l;
                float fM75539b = CarouselStrategy.m75539b(f7, keylineState.m75563f(), f5);
                float f8 = (f7 / 2.0f) + f6;
                float f9 = f8 - keyline.f82724b;
                builder.m75576f(f8, fM75539b, f7, z3, false, keyline.f82728f, z2 ? f9 : 0.0f, z2 ? 0.0f : f9);
                f6 += f7;
            }
            i3++;
        }
        return builder.m75579i();
    }

    /* JADX INFO: renamed from: v */
    private static KeylineState m75596v(KeylineState keylineState, float f3, float f4) {
        return m75594t(keylineState, 0, 0, f3, keylineState.m75559b(), keylineState.m75566i(), f4);
    }

    /* JADX INFO: renamed from: g */
    KeylineState m75597g() {
        return this.f82731a;
    }

    /* JADX INFO: renamed from: h */
    KeylineState m75598h() {
        List list = this.f82733c;
        return (KeylineState) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: i */
    Map m75599i(int i3, int i4, int i5, boolean z2) {
        float fM75563f = this.f82731a.m75563f();
        HashMap map = new HashMap();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= i3) {
                break;
            }
            int i8 = z2 ? (i3 - i6) - 1 : i6;
            if (i8 * fM75563f * (z2 ? -1 : 1) > i5 - this.f82737g || i6 >= i3 - this.f82733c.size()) {
                Integer numValueOf = Integer.valueOf(i8);
                List list = this.f82733c;
                map.put(numValueOf, (KeylineState) list.get(MathUtils.m27402b(i7, 0, list.size() - 1)));
                i7++;
            }
            i6++;
        }
        int i9 = 0;
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            int i11 = z2 ? (i3 - i10) - 1 : i10;
            if (i11 * fM75563f * (z2 ? -1 : 1) < i4 + this.f82736f || i10 < this.f82732b.size()) {
                Integer numValueOf2 = Integer.valueOf(i11);
                List list2 = this.f82732b;
                map.put(numValueOf2, (KeylineState) list2.get(MathUtils.m27402b(i9, 0, list2.size() - 1)));
                i9++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public KeylineState m75600j(float f3, float f4, float f5) {
        return m75601k(f3, f4, f5, false);
    }

    /* JADX INFO: renamed from: k */
    KeylineState m75601k(float f3, float f4, float f5, boolean z2) {
        float fM74722b;
        List list;
        float[] fArr;
        float f6 = this.f82736f + f4;
        float f7 = f5 - this.f82737g;
        float f8 = m75602l().m75558a().f82729g;
        float f9 = m75598h().m75565h().f82730h;
        if (this.f82736f == f8) {
            f6 += f8;
        }
        if (this.f82737g == f9) {
            f7 -= f9;
        }
        if (f3 < f6) {
            fM74722b = AnimationUtils.m74722b(1.0f, 0.0f, f4, f6, f3);
            list = this.f82732b;
            fArr = this.f82734d;
        } else {
            if (f3 <= f7) {
                return this.f82731a;
            }
            fM74722b = AnimationUtils.m74722b(0.0f, 1.0f, f7, f5, f3);
            list = this.f82733c;
            fArr = this.f82735e;
        }
        return z2 ? m75581a(list, fM74722b, fArr) : m75593s(list, fM74722b, fArr);
    }

    /* JADX INFO: renamed from: l */
    KeylineState m75602l() {
        List list = this.f82732b;
        return (KeylineState) list.get(list.size() - 1);
    }
}
