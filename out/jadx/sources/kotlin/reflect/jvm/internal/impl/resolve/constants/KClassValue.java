package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class KClassValue extends ConstantValue<Value> {

    /* JADX INFO: renamed from: b */
    public static final Companion f179259b = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ConstantValue m156596a(KotlinType argumentType) {
            Intrinsics.m151744j(argumentType, "argumentType");
            if (KotlinTypeKt.m157237a(argumentType)) {
                return null;
            }
            KotlinType type = argumentType;
            int i3 = 0;
            while (KotlinBuiltIns.m152390c0(type)) {
                type = ((TypeProjection) CollectionsKt.m151111Y0(type.mo156537H0())).getType();
                Intrinsics.m151743i(type, "type.arguments.single().type");
                i3++;
            }
            ClassifierDescriptor classifierDescriptorMo152538d = type.mo156539J0().mo152538d();
            if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
                ClassId classIdM156622k = DescriptorUtilsKt.m156622k(classifierDescriptorMo152538d);
                return classIdM156622k == null ? new KClassValue(new Value.LocalClass(argumentType)) : new KClassValue(classIdM156622k, i3);
            }
            if (!(classifierDescriptorMo152538d instanceof TypeParameterDescriptor)) {
                return null;
            }
            ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176537b.m155652l());
            Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.any.toSafe())");
            return new KClassValue(classIdM155619m, 0);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class Value {

        public static final class LocalClass extends Value {

            /* JADX INFO: renamed from: a */
            private final KotlinType f179260a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocalClass(KotlinType type) {
                super(null);
                Intrinsics.m151744j(type, "type");
                this.f179260a = type;
            }

            /* JADX INFO: renamed from: a */
            public final KotlinType m156597a() {
                return this.f179260a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LocalClass) && Intrinsics.m151739e(this.f179260a, ((LocalClass) obj).f179260a);
            }

            public int hashCode() {
                return this.f179260a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f179260a + ')';
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        public static final class NormalClass extends Value {

            /* JADX INFO: renamed from: a */
            private final ClassLiteralValue f179261a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NormalClass(ClassLiteralValue value) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.f179261a = value;
            }

            /* JADX INFO: renamed from: a */
            public final int m156598a() {
                return this.f179261a.m156564c();
            }

            /* JADX INFO: renamed from: b */
            public final ClassId m156599b() {
                return this.f179261a.m156565d();
            }

            /* JADX INFO: renamed from: c */
            public final ClassLiteralValue m156600c() {
                return this.f179261a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NormalClass) && Intrinsics.m151739e(this.f179261a, ((NormalClass) obj).f179261a);
            }

            public int hashCode() {
                return this.f179261a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f179261a + ')';
            }
        }

        private Value() {
        }

        public /* synthetic */ Value(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(ClassId classId, int i3) {
        this(new ClassLiteralValue(classId, i3));
        Intrinsics.m151744j(classId, "classId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(ClassLiteralValue value) {
        this(new Value.NormalClass(value));
        Intrinsics.m151744j(value, "value");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KClassValue(Value value) {
        super(value);
        Intrinsics.m151744j(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: a */
    public KotlinType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        TypeAttributes typeAttributesM157306h = TypeAttributes.f179844c.m157306h();
        ClassDescriptor classDescriptorM152421E = module.mo152775o().m152421E();
        Intrinsics.m151743i(classDescriptorM152421E, "module.builtIns.kClass");
        return KotlinTypeFactory.m157226g(typeAttributesM157306h, classDescriptorM152421E, CollectionsKt.m151033e(new TypeProjectionImpl(m156595c(module))));
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType m156595c(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        Value value = (Value) mo156566b();
        if (value instanceof Value.LocalClass) {
            return ((Value.LocalClass) mo156566b()).m156597a();
        }
        if (!(value instanceof Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassLiteralValue classLiteralValueM156600c = ((Value.NormalClass) mo156566b()).m156600c();
        ClassId classIdM156562a = classLiteralValueM156600c.m156562a();
        int iM156563b = classLiteralValueM156600c.m156563b();
        ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(module, classIdM156562a);
        if (classDescriptorM152733a == null) {
            ErrorTypeKind errorTypeKind = ErrorTypeKind.f180042j;
            String string = classIdM156562a.toString();
            Intrinsics.m151743i(string, "classId.toString()");
            return ErrorUtils.m157577d(errorTypeKind, string, String.valueOf(iM156563b));
        }
        SimpleType simpleTypeMo152678r = classDescriptorM152733a.mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "descriptor.defaultType");
        KotlinType kotlinTypeM157624y = TypeUtilsKt.m157624y(simpleTypeMo152678r);
        for (int i3 = 0; i3 < iM156563b; i3++) {
            kotlinTypeM157624y = module.mo152775o().m152446l(Variance.INVARIANT, kotlinTypeM157624y);
            Intrinsics.m151743i(kotlinTypeM157624y, "module.builtIns.getArray…Variance.INVARIANT, type)");
        }
        return kotlinTypeM157624y;
    }
}
