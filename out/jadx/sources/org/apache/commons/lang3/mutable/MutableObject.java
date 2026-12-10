package org.apache.commons.lang3.mutable;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class MutableObject<T> implements Mutable<T>, Serializable {

    /* JADX INFO: renamed from: b */
    private Object f185692b;

    /* JADX INFO: renamed from: a */
    public Object m163337a() {
        return this.f185692b;
    }

    /* JADX INFO: renamed from: b */
    public void m163338b(Object obj) {
        this.f185692b = obj;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return this.f185692b.equals(((MutableObject) obj).f185692b);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f185692b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj = this.f185692b;
        return obj == null ? "null" : obj.toString();
    }
}
