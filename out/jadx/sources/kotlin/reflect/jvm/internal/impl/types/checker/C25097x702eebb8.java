package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1 */
/* JADX INFO: loaded from: classes11.dex */
/* synthetic */ class C25097x702eebb8 extends FunctionReference implements Function2<KotlinType, KotlinType, Boolean> {
    C25097x702eebb8(Object obj) {
        super(2, obj);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(KotlinType p2, KotlinType p3) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        return Boolean.valueOf(((TypeIntersector) this.receiver).m157542e(p2, p3));
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "isStrictSupertype";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.m151767b(TypeIntersector.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }
}
