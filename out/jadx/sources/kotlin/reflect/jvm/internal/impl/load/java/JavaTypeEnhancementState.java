package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class JavaTypeEnhancementState {

    /* JADX INFO: renamed from: d */
    public static final Companion f177344d = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final JavaTypeEnhancementState f177345e = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.m153414b(null, 1, null), JavaTypeEnhancementState$Companion$DEFAULT$1.f177349b);

    /* JADX INFO: renamed from: a */
    private final Jsr305Settings f177346a;

    /* JADX INFO: renamed from: b */
    private final Function1 f177347b;

    /* JADX INFO: renamed from: c */
    private final boolean f177348c;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeEnhancementState m153430a() {
            return JavaTypeEnhancementState.f177345e;
        }
    }

    public JavaTypeEnhancementState(Jsr305Settings jsr305, Function1 getReportLevelForAnnotation) {
        Intrinsics.m151744j(jsr305, "jsr305");
        Intrinsics.m151744j(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f177346a = jsr305;
        this.f177347b = getReportLevelForAnnotation;
        this.f177348c = jsr305.m153437d() || getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettingsKt.m153417e()) == ReportLevel.IGNORE;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m153427b() {
        return this.f177348c;
    }

    /* JADX INFO: renamed from: c */
    public final Function1 m153428c() {
        return this.f177347b;
    }

    /* JADX INFO: renamed from: d */
    public final Jsr305Settings m153429d() {
        return this.f177346a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f177346a + ", getReportLevelForAnnotation=" + this.f177347b + ')';
    }
}
