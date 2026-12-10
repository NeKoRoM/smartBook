package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.DynamicType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SimpleTypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RawTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextKt;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes9.dex */
public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, TypeSystemInferenceExtensionContext {

    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: A */
        public static TypeVariance m157420A(ClassicTypeSystemContext classicTypeSystemContext, TypeArgumentMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                Variance varianceMo157264c = ((TypeProjection) receiver).mo157264c();
                Intrinsics.m151743i(varianceMo157264c, "this.projectionKind");
                return TypeSystemContextKt.m157598a(varianceMo157264c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: B */
        public static TypeVariance m157421B(ClassicTypeSystemContext classicTypeSystemContext, TypeParameterMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                Variance varianceMo152677j = ((TypeParameterDescriptor) receiver).mo152677j();
                Intrinsics.m151743i(varianceMo152677j, "this.variance");
                return TypeSystemContextKt.m157598a(varianceMo152677j);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: C */
        public static boolean m157422C(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver, FqName fqName) {
            Intrinsics.m151744j(receiver, "$receiver");
            Intrinsics.m151744j(fqName, "fqName");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).getAnnotations().mo152859X1(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: D */
        public static boolean m157423D(ClassicTypeSystemContext classicTypeSystemContext, TypeParameterMarker receiver, TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
            }
            if (typeConstructorMarker == null ? true : typeConstructorMarker instanceof TypeConstructor) {
                return TypeUtilsKt.m157612m((TypeParameterDescriptor) receiver, (TypeConstructor) typeConstructorMarker, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: E */
        public static boolean m157424E(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker a3, SimpleTypeMarker b3) {
            Intrinsics.m151744j(a3, "a");
            Intrinsics.m151744j(b3, "b");
            if (!(a3 instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a3 + ", " + Reflection.m151767b(a3.getClass())).toString());
            }
            if (b3 instanceof SimpleType) {
                return ((SimpleType) a3).mo156537H0() == ((SimpleType) b3).mo156537H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b3 + ", " + Reflection.m151767b(b3.getClass())).toString());
        }

        /* JADX INFO: renamed from: F */
        public static KotlinTypeMarker m157425F(ClassicTypeSystemContext classicTypeSystemContext, List types) {
            Intrinsics.m151744j(types, "types");
            return IntersectionTypeKt.m157491a(types);
        }

        /* JADX INFO: renamed from: G */
        public static boolean m157426G(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m152414w0((TypeConstructor) receiver, StandardNames.FqNames.f176537b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: H */
        public static boolean m157427H(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo152538d() instanceof ClassDescriptor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: I */
        public static boolean m157428I(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
                return (classDescriptor == null || !ModalityUtilsKt.m152770a(classDescriptor) || classDescriptor.getKind() == ClassKind.ENUM_ENTRY || classDescriptor.getKind() == ClassKind.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: J */
        public static boolean m157429J(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo152539e();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: K */
        public static boolean m157430K(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return KotlinTypeKt.m157237a((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: L */
        public static boolean m157431L(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
                return (classDescriptor != null ? classDescriptor.mo152522f0() : null) instanceof InlineClassRepresentation;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: M */
        public static boolean m157432M(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: N */
        public static boolean m157433N(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntersectionTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: O */
        public static boolean m157434O(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return ((SimpleType) receiver).mo153952K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: P */
        public static boolean m157435P(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            return receiver instanceof NotNullTypeParameter;
        }

        /* JADX INFO: renamed from: Q */
        public static boolean m157436Q(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m152414w0((TypeConstructor) receiver, StandardNames.FqNames.f176539c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: R */
        public static boolean m157437R(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return TypeUtils.m157397l((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: S */
        public static boolean m157438S(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            return receiver instanceof CapturedType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: T */
        public static boolean m157439T(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return KotlinBuiltIns.m152410s0((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: U */
        public static boolean m157440U(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m157510V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: V */
        public static boolean m157441V(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
            }
            if (!KotlinTypeKt.m157237a((KotlinType) receiver)) {
                SimpleType simpleType = (SimpleType) receiver;
                if (!(simpleType.mo156539J0().mo152538d() instanceof TypeAliasDescriptor) && (simpleType.mo156539J0().mo152538d() != null || (receiver instanceof CapturedType) || (receiver instanceof NewCapturedType) || (receiver instanceof DefinitelyNotNullType) || (simpleType.mo156539J0() instanceof IntegerLiteralTypeConstructor) || m157442W(classicTypeSystemContext, receiver))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: W */
        private static boolean m157442W(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker simpleTypeMarker) {
            return (simpleTypeMarker instanceof SimpleTypeWithEnhancement) && classicTypeSystemContext.mo156483c(((SimpleTypeWithEnhancement) simpleTypeMarker).mo157198S());
        }

        /* JADX INFO: renamed from: X */
        public static boolean m157443X(ClassicTypeSystemContext classicTypeSystemContext, TypeArgumentMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).mo157263b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Y */
        public static boolean m157444Y(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return TypeUtilsKt.m157615p((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Z */
        public static boolean m157445Z(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return TypeUtilsKt.m157616q((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: a */
        public static boolean m157446a(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker c3, TypeConstructorMarker c4) {
            Intrinsics.m151744j(c3, "c1");
            Intrinsics.m151744j(c4, "c2");
            if (!(c3 instanceof TypeConstructor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c3 + ", " + Reflection.m151767b(c3.getClass())).toString());
            }
            if (c4 instanceof TypeConstructor) {
                return Intrinsics.m151739e(c3, c4);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c4 + ", " + Reflection.m151767b(c4.getClass())).toString());
        }

        /* JADX INFO: renamed from: a0 */
        public static boolean m157447a0(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            return (receiver instanceof UnwrappedType) && (((UnwrappedType) receiver).mo156539J0() instanceof NewTypeVariableConstructor);
        }

        /* JADX INFO: renamed from: b */
        public static int m157448b(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).mo156537H0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: b0 */
        public static boolean m157449b0(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                return classifierDescriptorMo152538d != null && KotlinBuiltIns.m152378B0(classifierDescriptorMo152538d);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c */
        public static TypeArgumentListMarker m157450c(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return (TypeArgumentListMarker) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c0 */
        public static SimpleTypeMarker m157451c0(ClassicTypeSystemContext classicTypeSystemContext, FlexibleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof FlexibleType) {
                return ((FlexibleType) receiver).m157194R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d */
        public static CapturedTypeMarker m157452d(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                if (receiver instanceof SimpleTypeWithEnhancement) {
                    return classicTypeSystemContext.mo156481b(((SimpleTypeWithEnhancement) receiver).mo157198S());
                }
                if (receiver instanceof NewCapturedType) {
                    return (NewCapturedType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d0 */
        public static KotlinTypeMarker m157453d0(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m157509U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e */
        public static DefinitelyNotNullTypeMarker m157454e(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                if (receiver instanceof DefinitelyNotNullType) {
                    return (DefinitelyNotNullType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e0 */
        public static KotlinTypeMarker m157455e0(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof UnwrappedType) {
                return ClassicTypeSystemContextKt.m157490b((UnwrappedType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f */
        public static DynamicTypeMarker m157456f(ClassicTypeSystemContext classicTypeSystemContext, FlexibleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof FlexibleType) {
                if (receiver instanceof DynamicType) {
                    return (DynamicType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f0 */
        public static TypeCheckerState m157457f0(ClassicTypeSystemContext classicTypeSystemContext, boolean z2, boolean z3) {
            return ClassicTypeCheckerStateKt.m157419b(z2, z3, classicTypeSystemContext, null, null, 24, null);
        }

        /* JADX INFO: renamed from: g */
        public static FlexibleTypeMarker m157458g(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                UnwrappedType unwrappedTypeMo157219M0 = ((KotlinType) receiver).mo157219M0();
                if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
                    return (FlexibleType) unwrappedTypeMo157219M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: g0 */
        public static SimpleTypeMarker m157459g0(ClassicTypeSystemContext classicTypeSystemContext, DefinitelyNotNullTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof DefinitelyNotNullType) {
                return ((DefinitelyNotNullType) receiver).m157173V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h */
        public static RawTypeMarker m157460h(ClassicTypeSystemContext classicTypeSystemContext, FlexibleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof FlexibleType) {
                if (receiver instanceof RawType) {
                    return (RawType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h0 */
        public static int m157461h0(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i */
        public static SimpleTypeMarker m157462i(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                UnwrappedType unwrappedTypeMo157219M0 = ((KotlinType) receiver).mo157219M0();
                if (unwrappedTypeMo157219M0 instanceof SimpleType) {
                    return (SimpleType) unwrappedTypeMo157219M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i0 */
        public static Collection m157463i0(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            TypeConstructorMarker typeConstructorMarkerMo156487e = classicTypeSystemContext.mo156487e(receiver);
            if (typeConstructorMarkerMo156487e instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) typeConstructorMarkerMo156487e).m156586k();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: j */
        public static TypeArgumentMarker m157464j(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return TypeUtilsKt.m157600a((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: j0 */
        public static TypeArgumentMarker m157465j0(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewCapturedTypeConstructor) {
                return ((NewCapturedTypeConstructor) receiver).mo156543c();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: k */
        public static SimpleTypeMarker m157466k(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker type, CaptureStatus status) {
            Intrinsics.m151744j(type, "type");
            Intrinsics.m151744j(status, "status");
            if (type instanceof SimpleType) {
                return NewCapturedTypeKt.m157519b((SimpleType) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m151767b(type.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: k0 */
        public static TypeCheckerState.SupertypesPolicy m157467k0(final ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker type) {
            Intrinsics.m151744j(type, "type");
            if (type instanceof SimpleType) {
                final TypeSubstitutor typeSubstitutorM157353c = TypeConstructorSubstitution.f179864c.m157335a((KotlinType) type).m157353c();
                return new TypeCheckerState.SupertypesPolicy.DoCustomTransform() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext$substitutionSupertypePolicy$2
                    @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
                    /* JADX INFO: renamed from: a */
                    public SimpleTypeMarker mo157330a(TypeCheckerState state, KotlinTypeMarker type2) {
                        Intrinsics.m151744j(state, "state");
                        Intrinsics.m151744j(type2, "type");
                        ClassicTypeSystemContext classicTypeSystemContext2 = classicTypeSystemContext;
                        TypeSubstitutor typeSubstitutor = typeSubstitutorM157353c;
                        Object objMo156466N = classicTypeSystemContext2.mo156466N(type2);
                        Intrinsics.m151742h(objMo156466N, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                        KotlinType kotlinTypeM157379n = typeSubstitutor.m157379n((KotlinType) objMo156466N, Variance.INVARIANT);
                        Intrinsics.m151743i(kotlinTypeM157379n, "substitutor.safeSubstitu…VARIANT\n                )");
                        SimpleTypeMarker simpleTypeMarkerMo156479a = classicTypeSystemContext2.mo156479a(kotlinTypeM157379n);
                        Intrinsics.m151741g(simpleTypeMarkerMo156479a);
                        return simpleTypeMarkerMo156479a;
                    }
                };
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m151767b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: l */
        public static CaptureStatus m157468l(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m157507S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: l0 */
        public static Collection m157469l0(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                Collection collectionMo152897i = ((TypeConstructor) receiver).mo152897i();
                Intrinsics.m151743i(collectionMo152897i, "this.supertypes");
                return collectionMo152897i;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m */
        public static KotlinTypeMarker m157470m(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker lowerBound, SimpleTypeMarker upperBound) {
            Intrinsics.m151744j(lowerBound, "lowerBound");
            Intrinsics.m151744j(upperBound, "upperBound");
            if (!(lowerBound instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m151767b(classicTypeSystemContext.getClass())).toString());
            }
            if (upperBound instanceof SimpleType) {
                return KotlinTypeFactory.m157223d((SimpleType) lowerBound, (SimpleType) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m151767b(classicTypeSystemContext.getClass())).toString());
        }

        /* JADX INFO: renamed from: m0 */
        public static CapturedTypeConstructorMarker m157471m0(ClassicTypeSystemContext classicTypeSystemContext, CapturedTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).mo156539J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n */
        public static TypeArgumentMarker m157472n(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver, int i3) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return (TypeArgumentMarker) ((KotlinType) receiver).mo156537H0().get(i3);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n0 */
        public static TypeConstructorMarker m157473n0(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return ((SimpleType) receiver).mo156539J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o */
        public static List m157474o(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).mo156537H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o0 */
        public static SimpleTypeMarker m157475o0(ClassicTypeSystemContext classicTypeSystemContext, FlexibleTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof FlexibleType) {
                return ((FlexibleType) receiver).m157195S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p */
        public static FqNameUnsafe m157476p(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                Intrinsics.m151742h(classifierDescriptorMo152538d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return DescriptorUtilsKt.m156624m((ClassDescriptor) classifierDescriptorMo152538d);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p0 */
        public static KotlinTypeMarker m157477p0(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver, boolean z2) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleTypeMarker) {
                return classicTypeSystemContext.mo156489f((SimpleTypeMarker) receiver, z2);
            }
            if (!(receiver instanceof FlexibleTypeMarker)) {
                throw new IllegalStateException("sealed");
            }
            FlexibleTypeMarker flexibleTypeMarker = (FlexibleTypeMarker) receiver;
            return classicTypeSystemContext.mo156499k(classicTypeSystemContext.mo156489f(classicTypeSystemContext.mo156485d(flexibleTypeMarker), z2), classicTypeSystemContext.mo156489f(classicTypeSystemContext.mo156491g(flexibleTypeMarker), z2));
        }

        /* JADX INFO: renamed from: q */
        public static TypeParameterMarker m157478q(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver, int i3) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                Object obj = ((TypeConstructor) receiver).getParameters().get(i3);
                Intrinsics.m151743i(obj, "this.parameters[index]");
                return (TypeParameterMarker) obj;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: q0 */
        public static SimpleTypeMarker m157479q0(ClassicTypeSystemContext classicTypeSystemContext, SimpleTypeMarker receiver, boolean z2) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return ((SimpleType) receiver).mo153881N0(z2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: r */
        public static List m157480r(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                List parameters = ((TypeConstructor) receiver).getParameters();
                Intrinsics.m151743i(parameters, "this.parameters");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: s */
        public static PrimitiveType m157481s(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                Intrinsics.m151742h(classifierDescriptorMo152538d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m152382P((ClassDescriptor) classifierDescriptorMo152538d);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: t */
        public static PrimitiveType m157482t(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                Intrinsics.m151742h(classifierDescriptorMo152538d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m152384S((ClassDescriptor) classifierDescriptorMo152538d);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: u */
        public static KotlinTypeMarker m157483u(ClassicTypeSystemContext classicTypeSystemContext, TypeParameterMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                return TypeUtilsKt.m157609j((TypeParameterDescriptor) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: v */
        public static KotlinTypeMarker m157484v(ClassicTypeSystemContext classicTypeSystemContext, TypeArgumentMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).getType().mo157219M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: w */
        public static TypeParameterMarker m157485w(ClassicTypeSystemContext classicTypeSystemContext, TypeVariableTypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof NewTypeVariableConstructor) {
                return ((NewTypeVariableConstructor) receiver).m157527b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: x */
        public static TypeParameterMarker m157486x(ClassicTypeSystemContext classicTypeSystemContext, TypeConstructorMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((TypeConstructor) receiver).mo152538d();
                if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
                    return (TypeParameterDescriptor) classifierDescriptorMo152538d;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: y */
        public static KotlinTypeMarker m157487y(ClassicTypeSystemContext classicTypeSystemContext, KotlinTypeMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return InlineClassesUtilsKt.m156385g((KotlinType) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: z */
        public static List m157488z(ClassicTypeSystemContext classicTypeSystemContext, TypeParameterMarker receiver) {
            Intrinsics.m151744j(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                List upperBounds = ((TypeParameterDescriptor) receiver).getUpperBounds();
                Intrinsics.m151743i(upperBounds, "this.upperBounds");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m151767b(receiver.getClass())).toString());
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: a */
    SimpleTypeMarker mo156479a(KotlinTypeMarker kotlinTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: b */
    CapturedTypeMarker mo156481b(SimpleTypeMarker simpleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: c */
    boolean mo156483c(SimpleTypeMarker simpleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: d */
    SimpleTypeMarker mo156485d(FlexibleTypeMarker flexibleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: e */
    TypeConstructorMarker mo156487e(SimpleTypeMarker simpleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: f */
    SimpleTypeMarker mo156489f(SimpleTypeMarker simpleTypeMarker, boolean z2);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: g */
    SimpleTypeMarker mo156491g(FlexibleTypeMarker flexibleTypeMarker);

    /* JADX INFO: renamed from: k */
    KotlinTypeMarker mo156499k(SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2);
}
