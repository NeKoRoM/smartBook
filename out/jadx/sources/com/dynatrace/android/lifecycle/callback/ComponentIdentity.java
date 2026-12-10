package com.dynatrace.android.lifecycle.callback;

/* JADX INFO: loaded from: classes13.dex */
public class ComponentIdentity {

    /* JADX INFO: renamed from: a */
    private final String f69083a;

    /* JADX INFO: renamed from: b */
    private final int f69084b;

    public ComponentIdentity(String str, int i3) {
        this.f69083a = str;
        this.f69084b = i3;
    }

    /* JADX INFO: renamed from: a */
    public String m61617a() {
        return this.f69083a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ComponentIdentity componentIdentity = (ComponentIdentity) obj;
        if (this.f69084b != componentIdentity.f69084b) {
            return false;
        }
        String str = this.f69083a;
        String str2 = componentIdentity.f69083a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.f69083a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f69084b;
    }

    public String toString() {
        return "ComponentIdentity{componentName='" + this.f69083a + "', uniqueId=" + this.f69084b + '}';
    }
}
