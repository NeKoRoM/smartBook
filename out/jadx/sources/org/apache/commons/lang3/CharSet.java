package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class CharSet implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final CharSet f185303c;

    /* JADX INFO: renamed from: d */
    public static final CharSet f185304d;

    /* JADX INFO: renamed from: f */
    public static final CharSet f185305f;

    /* JADX INFO: renamed from: g */
    public static final CharSet f185306g;

    /* JADX INFO: renamed from: h */
    public static final CharSet f185307h;

    /* JADX INFO: renamed from: i */
    protected static final Map f185308i;

    /* JADX INFO: renamed from: b */
    private final Set f185309b = Collections.synchronizedSet(new HashSet());

    static {
        CharSet charSet = new CharSet(null);
        f185303c = charSet;
        CharSet charSet2 = new CharSet("a-zA-Z");
        f185304d = charSet2;
        CharSet charSet3 = new CharSet("a-z");
        f185305f = charSet3;
        CharSet charSet4 = new CharSet("A-Z");
        f185306g = charSet4;
        CharSet charSet5 = new CharSet("0-9");
        f185307h = charSet5;
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        f185308i = mapSynchronizedMap;
        mapSynchronizedMap.put(null, charSet);
        mapSynchronizedMap.put("", charSet);
        mapSynchronizedMap.put("a-zA-Z", charSet2);
        mapSynchronizedMap.put("A-Za-z", charSet2);
        mapSynchronizedMap.put("a-z", charSet3);
        mapSynchronizedMap.put("A-Z", charSet4);
        mapSynchronizedMap.put("0-9", charSet5);
    }

    protected CharSet(String... strArr) {
        for (String str : strArr) {
            m163058a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m163058a(String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int i4 = length - i3;
            if (i4 >= 4 && str.charAt(i3) == '^' && str.charAt(i3 + 2) == '-') {
                this.f185309b.add(CharRange.m163052k(str.charAt(i3 + 1), str.charAt(i3 + 3)));
                i3 += 4;
            } else if (i4 >= 3 && str.charAt(i3 + 1) == '-') {
                this.f185309b.add(CharRange.m163050f(str.charAt(i3), str.charAt(i3 + 2)));
                i3 += 3;
            } else if (i4 < 2 || str.charAt(i3) != '^') {
                this.f185309b.add(CharRange.m163049e(str.charAt(i3)));
                i3++;
            } else {
                this.f185309b.add(CharRange.m163051j(str.charAt(i3 + 1)));
                i3 += 2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CharSet) {
            return this.f185309b.equals(((CharSet) obj).f185309b);
        }
        return false;
    }

    public int hashCode() {
        return this.f185309b.hashCode() + 89;
    }

    public String toString() {
        return this.f185309b.toString();
    }
}
