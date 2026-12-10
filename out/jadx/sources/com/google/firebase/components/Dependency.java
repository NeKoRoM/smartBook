package com.google.firebase.components;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes13.dex */
public final class Dependency {

    /* JADX INFO: renamed from: a */
    private final Qualified f88959a;

    /* JADX INFO: renamed from: b */
    private final int f88960b;

    /* JADX INFO: renamed from: c */
    private final int f88961c;

    private Dependency(Qualified qualified, int i3, int i4) {
        this.f88959a = (Qualified) Preconditions.m82560c(qualified, "Null dependency anInterface.");
        this.f88960b = i3;
        this.f88961c = i4;
    }

    private Dependency(Class cls, int i3, int i4) {
        this(Qualified.m82563b(cls), i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static Dependency m82522a(Class cls) {
        return new Dependency(cls, 0, 2);
    }

    /* JADX INFO: renamed from: b */
    private static String m82523b(int i3) {
        if (i3 == 0) {
            return DevicePublicKeyStringDef.DIRECT;
        }
        if (i3 == 1) {
            return IronSourceConstants.EVENTS_PROVIDER;
        }
        if (i3 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i3);
    }

    /* JADX INFO: renamed from: h */
    public static Dependency m82524h(Class cls) {
        return new Dependency(cls, 0, 0);
    }

    /* JADX INFO: renamed from: i */
    public static Dependency m82525i(Qualified qualified) {
        return new Dependency(qualified, 0, 1);
    }

    /* JADX INFO: renamed from: j */
    public static Dependency m82526j(Class cls) {
        return new Dependency(cls, 0, 1);
    }

    /* JADX INFO: renamed from: k */
    public static Dependency m82527k(Qualified qualified) {
        return new Dependency(qualified, 1, 0);
    }

    /* JADX INFO: renamed from: l */
    public static Dependency m82528l(Class cls) {
        return new Dependency(cls, 1, 0);
    }

    /* JADX INFO: renamed from: m */
    public static Dependency m82529m(Qualified qualified) {
        return new Dependency(qualified, 1, 1);
    }

    /* JADX INFO: renamed from: n */
    public static Dependency m82530n(Class cls) {
        return new Dependency(cls, 1, 1);
    }

    /* JADX INFO: renamed from: o */
    public static Dependency m82531o(Class cls) {
        return new Dependency(cls, 2, 0);
    }

    /* JADX INFO: renamed from: c */
    public Qualified m82532c() {
        return this.f88959a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m82533d() {
        return this.f88961c == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m82534e() {
        return this.f88961c == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dependency)) {
            return false;
        }
        Dependency dependency = (Dependency) obj;
        return this.f88959a.equals(dependency.f88959a) && this.f88960b == dependency.f88960b && this.f88961c == dependency.f88961c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m82535f() {
        return this.f88960b == 1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m82536g() {
        return this.f88960b == 2;
    }

    public int hashCode() {
        return ((((this.f88959a.hashCode() ^ 1000003) * 1000003) ^ this.f88960b) * 1000003) ^ this.f88961c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f88959a);
        sb.append(", type=");
        int i3 = this.f88960b;
        if (i3 == 1) {
            str = "required";
        } else {
            str = i3 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(m82523b(this.f88961c));
        sb.append("}");
        return sb.toString();
    }
}
