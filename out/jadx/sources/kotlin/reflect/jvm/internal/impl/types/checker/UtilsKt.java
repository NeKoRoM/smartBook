package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    private static final KotlinType m157553a(KotlinType kotlinType) {
        return (KotlinType) CapturedTypeApproximationKt.m157634a(kotlinType).m157633d();
    }

    /* JADX INFO: renamed from: b */
    private static final String m157554b(TypeConstructor typeConstructor) {
        StringBuilder sb = new StringBuilder();
        m157555c("type: " + typeConstructor, sb);
        m157555c("hashCode: " + typeConstructor.hashCode(), sb);
        m157555c("javaClass: " + typeConstructor.getClass().getCanonicalName(), sb);
        for (DeclarationDescriptor declarationDescriptorMo152538d = typeConstructor.mo152538d(); declarationDescriptorMo152538d != null; declarationDescriptorMo152538d = declarationDescriptorMo152538d.mo152520b()) {
            m157555c("fqName: " + DescriptorRenderer.f179053g.mo156047q(declarationDescriptorMo152538d), sb);
            m157555c("javaClass: " + declarationDescriptorMo152538d.getClass().getCanonicalName(), sb);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: c */
    private static final StringBuilder m157555c(String str, StringBuilder sb) {
        Intrinsics.m151744j(str, "<this>");
        sb.append(str);
        Intrinsics.m151743i(sb, "append(value)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append('\\n')");
        return sb;
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType m157556d(KotlinType subtype, KotlinType supertype, TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics.m151744j(subtype, "subtype");
        Intrinsics.m151744j(supertype, "supertype");
        Intrinsics.m151744j(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new SubtypePathNode(subtype, null));
        TypeConstructor typeConstructorMo156539J0 = supertype.mo156539J0();
        while (!arrayDeque.isEmpty()) {
            SubtypePathNode subtypePathNode = (SubtypePathNode) arrayDeque.poll();
            KotlinType kotlinTypeM157533b = subtypePathNode.m157533b();
            TypeConstructor typeConstructorMo156539J1 = kotlinTypeM157533b.mo156539J0();
            if (typeCheckingProcedureCallbacks.mo157535a(typeConstructorMo156539J1, typeConstructorMo156539J0)) {
                boolean zMo153952K0 = kotlinTypeM157533b.mo153952K0();
                for (SubtypePathNode subtypePathNodeM157532a = subtypePathNode.m157532a(); subtypePathNodeM157532a != null; subtypePathNodeM157532a = subtypePathNodeM157532a.m157532a()) {
                    KotlinType kotlinTypeM157533b2 = subtypePathNodeM157532a.m157533b();
                    List listMo156537H0 = kotlinTypeM157533b2.mo156537H0();
                    if (!(listMo156537H0 instanceof Collection) || !listMo156537H0.isEmpty()) {
                        Iterator it = listMo156537H0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                kotlinTypeM157533b = TypeConstructorSubstitution.f179864c.m157335a(kotlinTypeM157533b2).m157353c().m157379n(kotlinTypeM157533b, Variance.INVARIANT);
                                Intrinsics.m151743i(kotlinTypeM157533b, "{\n                    Ty…ARIANT)\n                }");
                                break;
                            }
                            Variance varianceMo157264c = ((TypeProjection) it.next()).mo157264c();
                            Variance variance = Variance.INVARIANT;
                            if (varianceMo157264c != variance) {
                                KotlinType kotlinTypeM157379n = CapturedTypeConstructorKt.m156553f(TypeConstructorSubstitution.f179864c.m157335a(kotlinTypeM157533b2), false, 1, null).m157353c().m157379n(kotlinTypeM157533b, variance);
                                Intrinsics.m151743i(kotlinTypeM157379n, "TypeConstructorSubstitut…uted, Variance.INVARIANT)");
                                kotlinTypeM157533b = m157553a(kotlinTypeM157379n);
                                break;
                            }
                        }
                    } else {
                        kotlinTypeM157533b = TypeConstructorSubstitution.f179864c.m157335a(kotlinTypeM157533b2).m157353c().m157379n(kotlinTypeM157533b, Variance.INVARIANT);
                        Intrinsics.m151743i(kotlinTypeM157533b, "{\n                    Ty…ARIANT)\n                }");
                        break;
                    }
                    zMo153952K0 = zMo153952K0 || kotlinTypeM157533b2.mo153952K0();
                }
                TypeConstructor typeConstructorMo156539J2 = kotlinTypeM157533b.mo156539J0();
                if (typeCheckingProcedureCallbacks.mo157535a(typeConstructorMo156539J2, typeConstructorMo156539J0)) {
                    return TypeUtils.m157401p(kotlinTypeM157533b, zMo153952K0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m157554b(typeConstructorMo156539J2) + ", \n\nsupertype: " + m157554b(typeConstructorMo156539J0) + " \n" + typeCheckingProcedureCallbacks.mo157535a(typeConstructorMo156539J2, typeConstructorMo156539J0));
            }
            for (KotlinType immediateSupertype : typeConstructorMo156539J1.mo152897i()) {
                Intrinsics.m151743i(immediateSupertype, "immediateSupertype");
                arrayDeque.add(new SubtypePathNode(immediateSupertype, subtypePathNode));
            }
        }
        return null;
    }
}
