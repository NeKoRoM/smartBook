package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

/* JADX INFO: loaded from: classes10.dex */
final class TypeArgument {

    /* JADX INFO: renamed from: a */
    private final TypeParameterDescriptor f180105a;

    /* JADX INFO: renamed from: b */
    private final KotlinType f180106b;

    /* JADX INFO: renamed from: c */
    private final KotlinType f180107c;

    public TypeArgument(TypeParameterDescriptor typeParameter, KotlinType inProjection, KotlinType outProjection) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        Intrinsics.m151744j(inProjection, "inProjection");
        Intrinsics.m151744j(outProjection, "outProjection");
        this.f180105a = typeParameter;
        this.f180106b = inProjection;
        this.f180107c = outProjection;
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType m157645a() {
        return this.f180106b;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType m157646b() {
        return this.f180107c;
    }

    /* JADX INFO: renamed from: c */
    public final TypeParameterDescriptor m157647c() {
        return this.f180105a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m157648d() {
        return KotlinTypeChecker.f179909a.mo157493d(this.f180106b, this.f180107c);
    }
}
