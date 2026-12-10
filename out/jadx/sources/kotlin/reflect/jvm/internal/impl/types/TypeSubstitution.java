package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TypeSubstitution {

    /* JADX INFO: renamed from: a */
    public static final Companion f179881a = new Companion(null);

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitution f179882b = new TypeSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitution$Companion$EMPTY$1
        @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ TypeProjection mo153873e(KotlinType kotlinType) {
            return (TypeProjection) m157355i(kotlinType);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
        /* JADX INFO: renamed from: f */
        public boolean mo153874f() {
            return true;
        }

        /* JADX INFO: renamed from: i */
        public Void m157355i(KotlinType key) {
            Intrinsics.m151744j(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo157179a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo156555b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final TypeSubstitutor m157353c() {
        TypeSubstitutor typeSubstitutorM157368g = TypeSubstitutor.m157368g(this);
        Intrinsics.m151743i(typeSubstitutorM157368g, "create(this)");
        return typeSubstitutorM157368g;
    }

    /* JADX INFO: renamed from: d */
    public Annotations mo157180d(Annotations annotations) {
        Intrinsics.m151744j(annotations, "annotations");
        return annotations;
    }

    /* JADX INFO: renamed from: e */
    public abstract TypeProjection mo153873e(KotlinType kotlinType);

    /* JADX INFO: renamed from: f */
    public boolean mo153874f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public KotlinType mo157181g(KotlinType topLevelType, Variance position) {
        Intrinsics.m151744j(topLevelType, "topLevelType");
        Intrinsics.m151744j(position, "position");
        return topLevelType;
    }

    /* JADX INFO: renamed from: h */
    public final TypeSubstitution m157354h() {
        return new TypeSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitution$replaceWithNonApproximating$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: a */
            public boolean mo157179a() {
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: b */
            public boolean mo156555b() {
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: d */
            public Annotations mo157180d(Annotations annotations) {
                Intrinsics.m151744j(annotations, "annotations");
                return this.f179883c.mo157180d(annotations);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: e */
            public TypeProjection mo153873e(KotlinType key) {
                Intrinsics.m151744j(key, "key");
                return this.f179883c.mo153873e(key);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: f */
            public boolean mo153874f() {
                return this.f179883c.mo153874f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* JADX INFO: renamed from: g */
            public KotlinType mo157181g(KotlinType topLevelType, Variance position) {
                Intrinsics.m151744j(topLevelType, "topLevelType");
                Intrinsics.m151744j(position, "position");
                return this.f179883c.mo157181g(topLevelType, position);
            }
        };
    }
}
