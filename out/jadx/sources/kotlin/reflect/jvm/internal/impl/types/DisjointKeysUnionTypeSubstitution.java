package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes14.dex */
public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: e */
    public static final Companion f179775e = new Companion(null);

    /* JADX INFO: renamed from: c */
    private final TypeSubstitution f179776c;

    /* JADX INFO: renamed from: d */
    private final TypeSubstitution f179777d;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TypeSubstitution m157186a(TypeSubstitution first, TypeSubstitution second) {
            Intrinsics.m151744j(first, "first");
            Intrinsics.m151744j(second, "second");
            if (first.mo153874f()) {
                return second;
            }
            return second.mo153874f() ? first : new DisjointKeysUnionTypeSubstitution(first, second, null);
        }
    }

    private DisjointKeysUnionTypeSubstitution(TypeSubstitution typeSubstitution, TypeSubstitution typeSubstitution2) {
        this.f179776c = typeSubstitution;
        this.f179777d = typeSubstitution2;
    }

    public /* synthetic */ DisjointKeysUnionTypeSubstitution(TypeSubstitution typeSubstitution, TypeSubstitution typeSubstitution2, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeSubstitution, typeSubstitution2);
    }

    /* JADX INFO: renamed from: i */
    public static final TypeSubstitution m157185i(TypeSubstitution typeSubstitution, TypeSubstitution typeSubstitution2) {
        return f179775e.m157186a(typeSubstitution, typeSubstitution2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: a */
    public boolean mo157179a() {
        return this.f179776c.mo157179a() || this.f179777d.mo157179a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: b */
    public boolean mo156555b() {
        return this.f179776c.mo156555b() || this.f179777d.mo156555b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: d */
    public Annotations mo157180d(Annotations annotations) {
        Intrinsics.m151744j(annotations, "annotations");
        return this.f179777d.mo157180d(this.f179776c.mo157180d(annotations));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: e */
    public TypeProjection mo153873e(KotlinType key) {
        Intrinsics.m151744j(key, "key");
        TypeProjection typeProjectionMo153873e = this.f179776c.mo153873e(key);
        return typeProjectionMo153873e == null ? this.f179777d.mo153873e(key) : typeProjectionMo153873e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: f */
    public boolean mo153874f() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: g */
    public KotlinType mo157181g(KotlinType topLevelType, Variance position) {
        Intrinsics.m151744j(topLevelType, "topLevelType");
        Intrinsics.m151744j(position, "position");
        return this.f179777d.mo157181g(this.f179776c.mo157181g(topLevelType, position), position);
    }
}
