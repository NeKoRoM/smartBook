package com.fasterxml.jackson.databind.jsontype;

import com.json.C14170v8;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public final class NamedType implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final Class f71043b;

    /* JADX INFO: renamed from: c */
    protected final int f71044c;

    /* JADX INFO: renamed from: d */
    protected String f71045d;

    public NamedType(Class cls) {
        this(cls, null);
    }

    public NamedType(Class cls, String str) {
        this.f71043b = cls;
        this.f71044c = cls.getName().hashCode() + (str == null ? 0 : str.hashCode());
        m64772c(str);
    }

    /* JADX INFO: renamed from: a */
    public Class m64770a() {
        return this.f71043b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m64771b() {
        return this.f71045d != null;
    }

    /* JADX INFO: renamed from: c */
    public void m64772c(String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this.f71045d = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != NamedType.class) {
            return false;
        }
        NamedType namedType = (NamedType) obj;
        return this.f71043b == namedType.f71043b && Objects.equals(this.f71045d, namedType.f71045d);
    }

    public String getName() {
        return this.f71045d;
    }

    public int hashCode() {
        return this.f71044c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("[NamedType, class ");
        sb.append(this.f71043b.getName());
        sb.append(", name: ");
        if (this.f71045d == null) {
            str = "null";
        } else {
            str = "'" + this.f71045d + "'";
        }
        sb.append(str);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
