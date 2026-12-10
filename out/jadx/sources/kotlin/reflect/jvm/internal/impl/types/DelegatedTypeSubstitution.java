package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes7.dex */
public class DelegatedTypeSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: c */
    private final TypeSubstitution f179773c;

    public DelegatedTypeSubstitution(TypeSubstitution substitution) {
        Intrinsics.m151744j(substitution, "substitution");
        this.f179773c = substitution;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: a */
    public boolean mo157179a() {
        return this.f179773c.mo157179a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: b */
    public boolean mo156555b() {
        return this.f179773c.mo156555b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: d */
    public Annotations mo157180d(Annotations annotations) {
        Intrinsics.m151744j(annotations, "annotations");
        return this.f179773c.mo157180d(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: e */
    public TypeProjection mo153873e(KotlinType key) {
        Intrinsics.m151744j(key, "key");
        return this.f179773c.mo153873e(key);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: f */
    public boolean mo153874f() {
        return this.f179773c.mo153874f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: g */
    public KotlinType mo157181g(KotlinType topLevelType, Variance position) {
        Intrinsics.m151744j(topLevelType, "topLevelType");
        Intrinsics.m151744j(position, "position");
        return this.f179773c.mo157181g(topLevelType, position);
    }
}
