package com.airbnb.lottie.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class KeyPath {

    /* JADX INFO: renamed from: c */
    public static final KeyPath f51384c = new KeyPath("COMPOSITION");

    /* JADX INFO: renamed from: a */
    private final List f51385a;

    /* JADX INFO: renamed from: b */
    private KeyPathElement f51386b;

    private KeyPath(KeyPath keyPath) {
        this.f51385a = new ArrayList(keyPath.f51385a);
        this.f51386b = keyPath.f51386b;
    }

    public KeyPath(String... strArr) {
        this.f51385a = Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: b */
    private boolean m43928b() {
        List list = this.f51385a;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    /* JADX INFO: renamed from: f */
    private boolean m43929f(String str) {
        return "__container".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public KeyPath m43930a(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f51385a.add(str);
        return keyPath;
    }

    /* JADX INFO: renamed from: c */
    public boolean m43931c(String str, int i3) {
        if (i3 >= this.f51385a.size()) {
            return false;
        }
        boolean z2 = i3 == this.f51385a.size() - 1;
        String str2 = (String) this.f51385a.get(i3);
        if (!str2.equals("**")) {
            return (z2 || (i3 == this.f51385a.size() + (-2) && m43928b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z2 && ((String) this.f51385a.get(i3 + 1)).equals(str)) {
            return i3 == this.f51385a.size() + (-2) || (i3 == this.f51385a.size() + (-3) && m43928b());
        }
        if (z2) {
            return true;
        }
        int i4 = i3 + 1;
        if (i4 < this.f51385a.size() - 1) {
            return false;
        }
        return ((String) this.f51385a.get(i4)).equals(str);
    }

    /* JADX INFO: renamed from: d */
    public KeyPathElement m43932d() {
        return this.f51386b;
    }

    /* JADX INFO: renamed from: e */
    public int m43933e(String str, int i3) {
        if (m43929f(str)) {
            return 0;
        }
        if (((String) this.f51385a.get(i3)).equals("**")) {
            return (i3 != this.f51385a.size() - 1 && ((String) this.f51385a.get(i3 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        KeyPath keyPath = (KeyPath) obj;
        if (!this.f51385a.equals(keyPath.f51385a)) {
            return false;
        }
        KeyPathElement keyPathElement = this.f51386b;
        KeyPathElement keyPathElement2 = keyPath.f51386b;
        if (keyPathElement != null) {
            return keyPathElement.equals(keyPathElement2);
        }
        return keyPathElement2 == null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m43934g(String str, int i3) {
        if (m43929f(str)) {
            return true;
        }
        if (i3 >= this.f51385a.size()) {
            return false;
        }
        return ((String) this.f51385a.get(i3)).equals(str) || ((String) this.f51385a.get(i3)).equals("**") || ((String) this.f51385a.get(i3)).equals("*");
    }

    /* JADX INFO: renamed from: h */
    public boolean m43935h(String str, int i3) {
        return "__container".equals(str) || i3 < this.f51385a.size() - 1 || ((String) this.f51385a.get(i3)).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f51385a.hashCode() * 31;
        KeyPathElement keyPathElement = this.f51386b;
        return iHashCode + (keyPathElement != null ? keyPathElement.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public KeyPath m43936i(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f51386b = keyPathElement;
        return keyPath;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f51385a);
        sb.append(",resolved=");
        sb.append(this.f51386b != null);
        sb.append('}');
        return sb.toString();
    }
}
