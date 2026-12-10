package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes11.dex */
public interface SignaturePropagator {

    /* JADX INFO: renamed from: a */
    public static final SignaturePropagator f177477a = new SignaturePropagator() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator.1
        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m153550c(int i3) {
            Object[] objArr = new Object[3];
            switch (i3) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i3 == 5 || i3 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        /* JADX INFO: renamed from: a */
        public PropagatedSignature mo153548a(JavaMethod javaMethod, ClassDescriptor classDescriptor, KotlinType kotlinType, KotlinType kotlinType2, List list, List list2) {
            if (javaMethod == null) {
                m153550c(0);
            }
            if (classDescriptor == null) {
                m153550c(1);
            }
            if (kotlinType == null) {
                m153550c(2);
            }
            if (list == null) {
                m153550c(3);
            }
            if (list2 == null) {
                m153550c(4);
            }
            return new PropagatedSignature(kotlinType, kotlinType2, list, list2, Collections.emptyList(), false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        /* JADX INFO: renamed from: b */
        public void mo153549b(CallableMemberDescriptor callableMemberDescriptor, List list) {
            if (callableMemberDescriptor == null) {
                m153550c(5);
            }
            if (list == null) {
                m153550c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    public static class PropagatedSignature {

        /* JADX INFO: renamed from: a */
        private final KotlinType f177478a;

        /* JADX INFO: renamed from: b */
        private final KotlinType f177479b;

        /* JADX INFO: renamed from: c */
        private final List f177480c;

        /* JADX INFO: renamed from: d */
        private final List f177481d;

        /* JADX INFO: renamed from: e */
        private final List f177482e;

        /* JADX INFO: renamed from: f */
        private final boolean f177483f;

        public PropagatedSignature(KotlinType kotlinType, KotlinType kotlinType2, List list, List list2, List list3, boolean z2) {
            if (kotlinType == null) {
                m153551a(0);
            }
            if (list == null) {
                m153551a(1);
            }
            if (list2 == null) {
                m153551a(2);
            }
            if (list3 == null) {
                m153551a(3);
            }
            this.f177478a = kotlinType;
            this.f177479b = kotlinType2;
            this.f177480c = list;
            this.f177481d = list2;
            this.f177482e = list3;
            this.f177483f = z2;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m153551a(int i3) {
            String str = (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : 3];
            switch (i3) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i3 == 4) {
                objArr[1] = "getReturnType";
            } else if (i3 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i3 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i3 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: b */
        public List m153552b() {
            List list = this.f177482e;
            if (list == null) {
                m153551a(7);
            }
            return list;
        }

        /* JADX INFO: renamed from: c */
        public KotlinType m153553c() {
            return this.f177479b;
        }

        /* JADX INFO: renamed from: d */
        public KotlinType m153554d() {
            KotlinType kotlinType = this.f177478a;
            if (kotlinType == null) {
                m153551a(4);
            }
            return kotlinType;
        }

        /* JADX INFO: renamed from: e */
        public List m153555e() {
            List list = this.f177481d;
            if (list == null) {
                m153551a(6);
            }
            return list;
        }

        /* JADX INFO: renamed from: f */
        public List m153556f() {
            List list = this.f177480c;
            if (list == null) {
                m153551a(5);
            }
            return list;
        }

        /* JADX INFO: renamed from: g */
        public boolean m153557g() {
            return this.f177483f;
        }
    }

    /* JADX INFO: renamed from: a */
    PropagatedSignature mo153548a(JavaMethod javaMethod, ClassDescriptor classDescriptor, KotlinType kotlinType, KotlinType kotlinType2, List list, List list2);

    /* JADX INFO: renamed from: b */
    void mo153549b(CallableMemberDescriptor callableMemberDescriptor, List list);
}
