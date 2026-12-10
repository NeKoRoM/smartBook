package com.yandex.div;

/* JADX INFO: loaded from: classes7.dex */
public class DivDataTag {

    /* JADX INFO: renamed from: b */
    public static final DivDataTag f131593b = new DivDataTag("");

    /* JADX INFO: renamed from: a */
    private final String f131594a;

    public DivDataTag(String str) {
        this.f131594a = str;
    }

    /* JADX INFO: renamed from: a */
    public String m119933a() {
        return this.f131594a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f131594a.equals(((DivDataTag) obj).f131594a);
    }

    public int hashCode() {
        return this.f131594a.hashCode();
    }
}
