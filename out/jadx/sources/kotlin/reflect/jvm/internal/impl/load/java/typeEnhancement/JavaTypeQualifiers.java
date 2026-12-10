package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeQualifiers {

    /* JADX INFO: renamed from: e */
    public static final Companion f177752e = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final JavaTypeQualifiers f177753f = new JavaTypeQualifiers(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a */
    private final NullabilityQualifier f177754a;

    /* JADX INFO: renamed from: b */
    private final MutabilityQualifier f177755b;

    /* JADX INFO: renamed from: c */
    private final boolean f177756c;

    /* JADX INFO: renamed from: d */
    private final boolean f177757d;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeQualifiers m153948a() {
            return JavaTypeQualifiers.f177753f;
        }
    }

    public JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z2, boolean z3) {
        this.f177754a = nullabilityQualifier;
        this.f177755b = mutabilityQualifier;
        this.f177756c = z2;
        this.f177757d = z3;
    }

    public /* synthetic */ JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z2, (i3 & 8) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m153944b() {
        return this.f177756c;
    }

    /* JADX INFO: renamed from: c */
    public final MutabilityQualifier m153945c() {
        return this.f177755b;
    }

    /* JADX INFO: renamed from: d */
    public final NullabilityQualifier m153946d() {
        return this.f177754a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m153947e() {
        return this.f177757d;
    }
}
