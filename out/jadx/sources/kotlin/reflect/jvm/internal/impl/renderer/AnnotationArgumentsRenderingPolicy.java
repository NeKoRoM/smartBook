package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
public enum AnnotationArgumentsRenderingPolicy {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: b */
    private final boolean f179042b;

    /* JADX INFO: renamed from: c */
    private final boolean f179043c;

    AnnotationArgumentsRenderingPolicy(boolean z2, boolean z3) {
        this.f179042b = z2;
        this.f179043c = z3;
    }

    /* synthetic */ AnnotationArgumentsRenderingPolicy(boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m156041b() {
        return this.f179042b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m156042c() {
        return this.f179043c;
    }
}
