package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Visibility {

    /* JADX INFO: renamed from: a */
    private final String f176818a;

    /* JADX INFO: renamed from: b */
    private final boolean f176819b;

    protected Visibility(String name, boolean z2) {
        Intrinsics.m151744j(name, "name");
        this.f176818a = name;
        this.f176819b = z2;
    }

    /* JADX INFO: renamed from: a */
    public Integer mo152845a(Visibility visibility) {
        Intrinsics.m151744j(visibility, "visibility");
        return Visibilities.f176806a.m152842a(this, visibility);
    }

    /* JADX INFO: renamed from: b */
    public String mo152844b() {
        return this.f176818a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m152846c() {
        return this.f176819b;
    }

    /* JADX INFO: renamed from: d */
    public Visibility mo152847d() {
        return this;
    }

    public final String toString() {
        return mo152844b();
    }
}
