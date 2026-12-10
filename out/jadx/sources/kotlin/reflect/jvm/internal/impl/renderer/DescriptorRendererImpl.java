package kotlin.reflect.jvm.internal.impl.renderer;

import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C14128u3;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {

    /* JADX INFO: renamed from: l */
    private final DescriptorRendererOptionsImpl f179070l;

    /* JADX INFO: renamed from: m */
    private final Lazy f179071m;

    /* JADX INFO: loaded from: classes5.dex */
    private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder> {

        /* JADX INFO: loaded from: classes.dex */
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f179073a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f179073a = iArr;
            }
        }

        public RenderDeclarationDescriptorVisitor() {
        }

        /* JADX INFO: renamed from: t */
        private final void m156217t(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb, String str) throws IOException {
            int i3 = WhenMappings.f179073a[DescriptorRendererImpl.this.m156197l0().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                m156221p(propertyAccessorDescriptor, sb);
                return;
            }
            DescriptorRendererImpl.this.m156108R0(propertyAccessorDescriptor, sb);
            sb.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            PropertyDescriptor propertyDescriptorMo152808g0 = propertyAccessorDescriptor.mo152808g0();
            Intrinsics.m151743i(propertyDescriptorMo152808g0, "descriptor.correspondingProperty");
            descriptorRendererImpl.m156072A1(propertyDescriptorMo152808g0, sb);
        }

        /* JADX INFO: renamed from: A */
        public void m156218A(ValueParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156111S1(descriptor, true, builder, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo152692a(ClassDescriptor classDescriptor, Object obj) throws IOException {
            m156219n(classDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Object mo152693b(PackageViewDescriptor packageViewDescriptor, Object obj) {
            m156224s(packageViewDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo152014c(PropertyDescriptor propertyDescriptor, Object obj) throws IOException {
            m156225u(propertyDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Object mo152694d(PropertySetterDescriptor propertySetterDescriptor, Object obj) throws IOException {
            m156227w(propertySetterDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo152695e(ValueParameterDescriptor valueParameterDescriptor, Object obj) {
            m156218A(valueParameterDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ Object mo152154f(ConstructorDescriptor constructorDescriptor, Object obj) throws IOException {
            m156220o(constructorDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ Object mo152696g(ReceiverParameterDescriptor receiverParameterDescriptor, Object obj) {
            m156228x(receiverParameterDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ Object mo152697h(TypeParameterDescriptor typeParameterDescriptor, Object obj) {
            m156230z(typeParameterDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Object mo152698i(TypeAliasDescriptor typeAliasDescriptor, Object obj) {
            m156229y(typeAliasDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ Object mo152699j(PropertyGetterDescriptor propertyGetterDescriptor, Object obj) throws IOException {
            m156226v(propertyGetterDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo152700k(PackageFragmentDescriptor packageFragmentDescriptor, Object obj) {
            m156223r(packageFragmentDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Object mo152015l(FunctionDescriptor functionDescriptor, Object obj) throws IOException {
            m156221p(functionDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ Object mo152701m(ModuleDescriptor moduleDescriptor, Object obj) {
            m156222q(moduleDescriptor, (StringBuilder) obj);
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: n */
        public void m156219n(ClassDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156120X0(descriptor, builder);
        }

        /* JADX INFO: renamed from: o */
        public void m156220o(ConstructorDescriptor constructorDescriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(constructorDescriptor, "constructorDescriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156127c1(constructorDescriptor, builder);
        }

        /* JADX INFO: renamed from: p */
        public void m156221p(FunctionDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156133i1(descriptor, builder);
        }

        /* JADX INFO: renamed from: q */
        public void m156222q(ModuleDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156142s1(descriptor, builder, true);
        }

        /* JADX INFO: renamed from: r */
        public void m156223r(PackageFragmentDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156146w1(descriptor, builder);
        }

        /* JADX INFO: renamed from: s */
        public void m156224s(PackageViewDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156148y1(descriptor, builder);
        }

        /* JADX INFO: renamed from: u */
        public void m156225u(PropertyDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156072A1(descriptor, builder);
        }

        /* JADX INFO: renamed from: v */
        public void m156226v(PropertyGetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            m156217t(descriptor, builder, "getter");
        }

        /* JADX INFO: renamed from: w */
        public void m156227w(PropertySetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            m156217t(descriptor, builder, "setter");
        }

        /* JADX INFO: renamed from: x */
        public void m156228x(ReceiverParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* JADX INFO: renamed from: y */
        public void m156229y(TypeAliasDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156088I1(descriptor, builder);
        }

        /* JADX INFO: renamed from: z */
        public void m156230z(TypeParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m151744j(descriptor, "descriptor");
            Intrinsics.m151744j(builder, "builder");
            DescriptorRendererImpl.this.m156100N1(descriptor, builder, true);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f179074a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f179075b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f179074a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f179075b = iArr2;
        }
    }

    public DescriptorRendererImpl(DescriptorRendererOptionsImpl options) {
        Intrinsics.m151744j(options, "options");
        this.f179070l = options;
        options.m156278k0();
        this.f179071m = LazyKt.m150666b(new Function0<DescriptorRendererImpl>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$functionTypeAnnotationsRenderer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DescriptorRendererImpl invoke() {
                DescriptorRenderer descriptorRendererM156054y = this.f179077g.m156054y(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$functionTypeAnnotationsRenderer$2.1
                    /* JADX INFO: renamed from: b */
                    public final void m156233b(DescriptorRendererOptions withOptions) {
                        Intrinsics.m151744j(withOptions, "$this$withOptions");
                        withOptions.mo156182e(SetsKt.m151249l(withOptions.mo156178c(), CollectionsKt.m151045q(StandardNames.FqNames.f176502C, StandardNames.FqNames.f176504D)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m156233b((DescriptorRendererOptions) obj);
                        return Unit.f175455a;
                    }
                });
                Intrinsics.m151742h(descriptorRendererM156054y, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
                return (DescriptorRendererImpl) descriptorRendererM156054y;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public final void m156072A1(PropertyDescriptor propertyDescriptor, StringBuilder sb) throws IOException {
        if (!m156215y0()) {
            if (!m156214x0()) {
                m156074B1(propertyDescriptor, sb);
                List listMo152663A0 = propertyDescriptor.mo152663A0();
                Intrinsics.m151743i(listMo152663A0, "property.contextReceiverParameters");
                m156128d1(listMo152663A0, sb);
                DescriptorVisibility visibility = propertyDescriptor.getVisibility();
                Intrinsics.m151743i(visibility, "property.visibility");
                m156117V1(visibility, sb);
                boolean z2 = false;
                m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.CONST) && propertyDescriptor.isConst(), "const");
                m156138n1(propertyDescriptor, sb);
                m156140q1(propertyDescriptor, sb);
                m156145v1(propertyDescriptor, sb);
                if (m156183e0().contains(DescriptorRendererModifier.LATEINIT) && propertyDescriptor.mo152839B0()) {
                    z2 = true;
                }
                m156141r1(sb, z2, "lateinit");
                m156137m1(propertyDescriptor, sb);
            }
            m156109R1(this, propertyDescriptor, sb, false, 4, null);
            List typeParameters = propertyDescriptor.getTypeParameters();
            Intrinsics.m151743i(typeParameters, "property.typeParameters");
            m156105P1(typeParameters, sb, true);
            m156076C1(propertyDescriptor, sb);
        }
        m156142s1(propertyDescriptor, sb, true);
        sb.append(": ");
        KotlinType type = propertyDescriptor.getType();
        Intrinsics.m151743i(type, "property.type");
        sb.append(mo156052w(type));
        m156078D1(propertyDescriptor, sb);
        m156135k1(propertyDescriptor, sb);
        List typeParameters2 = propertyDescriptor.getTypeParameters();
        Intrinsics.m151743i(typeParameters2, "property.typeParameters");
        m156119W1(typeParameters2, sb);
    }

    /* JADX INFO: renamed from: B1 */
    private final void m156074B1(PropertyDescriptor propertyDescriptor, StringBuilder sb) {
        if (m156183e0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            m156116V0(this, sb, propertyDescriptor, null, 2, null);
            FieldDescriptor fieldDescriptorMo152810N = propertyDescriptor.mo152810N();
            if (fieldDescriptorMo152810N != null) {
                m156114U0(sb, fieldDescriptorMo152810N, AnnotationUseSiteTarget.FIELD);
            }
            FieldDescriptor fieldDescriptorMo152809C = propertyDescriptor.mo152809C();
            if (fieldDescriptorMo152809C != null) {
                m156114U0(sb, fieldDescriptorMo152809C, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (m156197l0() == PropertyAccessorRenderingPolicy.NONE) {
                PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
                if (getter != null) {
                    m156114U0(sb, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                PropertySetterDescriptor setter = propertyDescriptor.getSetter();
                if (setter != null) {
                    m156114U0(sb, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    List listMo152669h = setter.mo152669h();
                    Intrinsics.m151743i(listMo152669h, "setter.valueParameters");
                    ValueParameterDescriptor it = (ValueParameterDescriptor) CollectionsKt.m151111Y0(listMo152669h);
                    Intrinsics.m151743i(it, "it");
                    m156114U0(sb, it, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    private final void m156076C1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = callableDescriptor.mo152668e0();
        if (receiverParameterDescriptorMo152668e0 != null) {
            m156114U0(sb, receiverParameterDescriptorMo152668e0, AnnotationUseSiteTarget.RECEIVER);
            KotlinType type = receiverParameterDescriptorMo152668e0.getType();
            Intrinsics.m151743i(type, "receiver.type");
            sb.append(m156131g1(type));
            sb.append(".");
        }
    }

    /* JADX INFO: renamed from: D1 */
    private final void m156078D1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0;
        if (m156199m0() && (receiverParameterDescriptorMo152668e0 = callableDescriptor.mo152668e0()) != null) {
            sb.append(" on ");
            KotlinType type = receiverParameterDescriptorMo152668e0.getType();
            Intrinsics.m151743i(type, "receiver.type");
            sb.append(mo156052w(type));
        }
    }

    /* JADX INFO: renamed from: E1 */
    private final void m156080E1(StringBuilder sb, SimpleType simpleType) {
        if (Intrinsics.m151739e(simpleType, TypeUtils.f179895b) || TypeUtils.m157396k(simpleType)) {
            sb.append("???");
            return;
        }
        if (ErrorUtils.m157580o(simpleType)) {
            if (!m156152B0()) {
                sb.append("???");
                return;
            }
            TypeConstructor typeConstructorMo156539J0 = simpleType.mo156539J0();
            Intrinsics.m151742h(typeConstructorMo156539J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(m156130f1(((ErrorTypeConstructor) typeConstructorMo156539J0).m157571g(0)));
            return;
        }
        if (KotlinTypeKt.m157237a(simpleType)) {
            m156129e1(sb, simpleType);
        } else if (m156121X1(simpleType)) {
            m156134j1(sb, simpleType);
        } else {
            m156129e1(sb, simpleType);
        }
    }

    /* JADX INFO: renamed from: F1 */
    private final void m156082F1(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    /* JADX INFO: renamed from: G1 */
    private final void m156084G1(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        if (m156159I0() || KotlinBuiltIns.m152403n0(classDescriptor.mo152678r())) {
            return;
        }
        Collection collectionMo152897i = classDescriptor.mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "klass.typeConstructor.supertypes");
        if (collectionMo152897i.isEmpty()) {
            return;
        }
        if (collectionMo152897i.size() == 1 && KotlinBuiltIns.m152388b0((KotlinType) collectionMo152897i.iterator().next())) {
            return;
        }
        m156082F1(sb);
        sb.append(": ");
        CollectionsKt___CollectionsKt.m151088B0(collectionMo152897i, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : new Function1<KotlinType, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderSuperTypes$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(KotlinType it) {
                DescriptorRendererImpl descriptorRendererImpl = this.f179081g;
                Intrinsics.m151743i(it, "it");
                return descriptorRendererImpl.mo156052w(it);
            }
        });
    }

    /* JADX INFO: renamed from: H1 */
    private final void m156086H1(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        m156141r1(sb, functionDescriptor.isSuspend(), "suspend");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I1 */
    public final void m156088I1(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
        m156116V0(this, sb, typeAliasDescriptor, null, 2, null);
        DescriptorVisibility visibility = typeAliasDescriptor.getVisibility();
        Intrinsics.m151743i(visibility, "typeAlias.visibility");
        m156117V1(visibility, sb);
        m156138n1(typeAliasDescriptor, sb);
        sb.append(m156136l1("typealias"));
        sb.append(" ");
        m156142s1(typeAliasDescriptor, sb, true);
        List listMo152533s = typeAliasDescriptor.mo152533s();
        Intrinsics.m151743i(listMo152533s, "typeAlias.declaredTypeParameters");
        m156105P1(listMo152533s, sb, false);
        m156118W0(typeAliasDescriptor, sb);
        sb.append(" = ");
        sb.append(mo156052w(typeAliasDescriptor.mo152824y0()));
    }

    /* JADX INFO: renamed from: K0 */
    private final String m156091K0() {
        return m156101O(">");
    }

    /* JADX INFO: renamed from: L */
    private final void m156092L(StringBuilder sb, DeclarationDescriptor declarationDescriptor) {
        DeclarationDescriptor declarationDescriptorMo152520b;
        String name;
        if ((declarationDescriptor instanceof PackageFragmentDescriptor) || (declarationDescriptor instanceof PackageViewDescriptor) || (declarationDescriptorMo152520b = declarationDescriptor.mo152520b()) == null || (declarationDescriptorMo152520b instanceof ModuleDescriptor)) {
            return;
        }
        sb.append(" ");
        sb.append(m156204o1("defined in"));
        sb.append(" ");
        FqNameUnsafe fqNameUnsafeM156365m = DescriptorUtils.m156365m(declarationDescriptorMo152520b);
        Intrinsics.m151743i(fqNameUnsafeM156365m, "getFqName(containingDeclaration)");
        sb.append(fqNameUnsafeM156365m.m155645e() ? "root package" : mo156050u(fqNameUnsafeM156365m));
        if (m156157G0() && (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource) && (name = ((DeclarationDescriptorWithSource) declarationDescriptor).mo152521f().mo152819b().getName()) != null) {
            sb.append(" ");
            sb.append(m156204o1("in file"));
            sb.append(" ");
            sb.append(name);
        }
    }

    /* JADX INFO: renamed from: L0 */
    private final boolean m156093L0(KotlinType kotlinType) {
        return FunctionTypesKt.m152372q(kotlinType) || !kotlinType.getAnnotations().isEmpty();
    }

    /* JADX INFO: renamed from: L1 */
    private final void m156094L1(StringBuilder sb, KotlinType kotlinType, TypeConstructor typeConstructor) {
        PossiblyInnerType possiblyInnerTypeM152825a = TypeParameterUtilsKt.m152825a(kotlinType);
        if (possiblyInnerTypeM152825a != null) {
            m156150z1(sb, possiblyInnerTypeM152825a);
        } else {
            sb.append(m156162K1(typeConstructor));
            sb.append(m156161J1(kotlinType.mo156537H0()));
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m156095M(StringBuilder sb, List list) throws IOException {
        CollectionsKt___CollectionsKt.m151088B0(list, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : new Function1<TypeProjection, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$appendTypeProjections$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(TypeProjection it) {
                Intrinsics.m151744j(it, "it");
                if (it.mo157263b()) {
                    return "*";
                }
                DescriptorRendererImpl descriptorRendererImpl = this.f179076g;
                KotlinType type = it.getType();
                Intrinsics.m151743i(type, "it.type");
                String strMo156052w = descriptorRendererImpl.mo156052w(type);
                if (it.mo157264c() == Variance.INVARIANT) {
                    return strMo156052w;
                }
                return it.mo157264c() + ' ' + strMo156052w;
            }
        });
    }

    /* JADX INFO: renamed from: M0 */
    private final Modality m156096M0(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = memberDescriptor.mo152520b();
        ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
        if (classDescriptor != null && (memberDescriptor instanceof CallableMemberDescriptor)) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
            Collection collectionMo152667e = callableMemberDescriptor.mo152667e();
            Intrinsics.m151743i(collectionMo152667e, "this.overriddenDescriptors");
            if (!collectionMo152667e.isEmpty() && classDescriptor.mo152525i() != Modality.FINAL) {
                return Modality.OPEN;
            }
            if (classDescriptor.getKind() != ClassKind.INTERFACE || Intrinsics.m151739e(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f176742a)) {
                return Modality.FINAL;
            }
            Modality modalityMo152525i = callableMemberDescriptor.mo152525i();
            Modality modality = Modality.ABSTRACT;
            return modalityMo152525i == modality ? modality : Modality.OPEN;
        }
        return Modality.FINAL;
    }

    /* JADX INFO: renamed from: M1 */
    static /* synthetic */ void m156097M1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, KotlinType kotlinType, TypeConstructor typeConstructor, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typeConstructor = kotlinType.mo156539J0();
        }
        descriptorRendererImpl.m156094L1(sb, kotlinType, typeConstructor);
    }

    /* JADX INFO: renamed from: N */
    private final String m156098N() {
        int i3 = WhenMappings.f179074a[m156216z0().ordinal()];
        if (i3 == 1) {
            return m156101O("->");
        }
        if (i3 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N0 */
    private final boolean m156099N0(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics.m151739e(annotationDescriptor.mo152850d(), StandardNames.FqNames.f176506E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public final void m156100N1(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb, boolean z2) {
        if (z2) {
            sb.append(m156102O0());
        }
        if (m156155E0()) {
            sb.append("/*");
            sb.append(typeParameterDescriptor.getIndex());
            sb.append("*/ ");
        }
        m156141r1(sb, typeParameterDescriptor.mo152679v(), "reified");
        String strM157417c = typeParameterDescriptor.mo152677j().m157417c();
        boolean z3 = true;
        m156141r1(sb, strM157417c.length() > 0, strM157417c);
        m156116V0(this, sb, typeParameterDescriptor, null, 2, null);
        m156142s1(typeParameterDescriptor, sb, z2);
        int size = typeParameterDescriptor.getUpperBounds().size();
        if ((size > 1 && !z2) || size == 1) {
            KotlinType upperBound = (KotlinType) typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.m152399j0(upperBound)) {
                sb.append(" : ");
                Intrinsics.m151743i(upperBound, "upperBound");
                sb.append(mo156052w(upperBound));
            }
        } else if (z2) {
            for (KotlinType upperBound2 : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.m152399j0(upperBound2)) {
                    if (z3) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    Intrinsics.m151743i(upperBound2, "upperBound");
                    sb.append(mo156052w(upperBound2));
                    z3 = false;
                }
            }
        }
        if (z2) {
            sb.append(m156091K0());
        }
    }

    /* JADX INFO: renamed from: O */
    private final String m156101O(String str) {
        return m156216z0().mo156297b(str);
    }

    /* JADX INFO: renamed from: O0 */
    private final String m156102O0() {
        return m156101O("<");
    }

    /* JADX INFO: renamed from: O1 */
    private final void m156103O1(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m156100N1((TypeParameterDescriptor) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m156104P0(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.mo152667e().isEmpty();
    }

    /* JADX INFO: renamed from: P1 */
    private final void m156105P1(List list, StringBuilder sb, boolean z2) {
        if (m156160J0() || list.isEmpty()) {
            return;
        }
        sb.append(m156102O0());
        m156103O1(sb, list);
        sb.append(m156091K0());
        if (z2) {
            sb.append(" ");
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private final void m156106Q0(StringBuilder sb, AbbreviatedType abbreviatedType) {
        RenderingFormat renderingFormatM156216z0 = m156216z0();
        RenderingFormat renderingFormat = RenderingFormat.HTML;
        if (renderingFormatM156216z0 == renderingFormat) {
            sb.append("<font color=\"808080\"><i>");
        }
        sb.append(" /* = ");
        m156144u1(sb, abbreviatedType.m157102Y());
        sb.append(" */");
        if (m156216z0() == renderingFormat) {
            sb.append("</i></font>");
        }
    }

    /* JADX INFO: renamed from: Q1 */
    private final void m156107Q1(VariableDescriptor variableDescriptor, StringBuilder sb, boolean z2) {
        if (z2 || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            sb.append(m156136l1(variableDescriptor.mo152838B() ? "var" : "val"));
            sb.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public final void m156108R0(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb) {
        m156138n1(propertyAccessorDescriptor, sb);
    }

    /* JADX INFO: renamed from: R1 */
    static /* synthetic */ void m156109R1(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder sb, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        descriptorRendererImpl.m156107Q1(variableDescriptor, sb, z2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: S0 */
    private final void m156110S0(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        boolean z2;
        boolean z3 = false;
        if (functionDescriptor.isOperator()) {
            Collection collectionMo152667e = functionDescriptor.mo152667e();
            Intrinsics.m151743i(collectionMo152667e, "functionDescriptor.overriddenDescriptors");
            Collection collection = collectionMo152667e;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isOperator()) {
                            if (!m156164Q()) {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (functionDescriptor.isInfix()) {
            Collection collectionMo152667e2 = functionDescriptor.mo152667e();
            Intrinsics.m151743i(collectionMo152667e2, "functionDescriptor.overriddenDescriptors");
            Collection collection2 = collectionMo152667e2;
            if (collection2.isEmpty()) {
                z3 = true;
            } else {
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (((FunctionDescriptor) it2.next()).isInfix()) {
                        if (m156164Q()) {
                            break;
                        }
                    }
                }
                z3 = true;
            }
        }
        m156141r1(sb, functionDescriptor.mo152559x(), "tailrec");
        m156086H1(functionDescriptor, sb);
        m156141r1(sb, functionDescriptor.isInline(), MRAIDCommunicatorUtil.PLACEMENT_INLINE);
        m156141r1(sb, z3, "infix");
        m156141r1(sb, z2, "operator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX INFO: renamed from: S1 */
    public final void m156111S1(ValueParameterDescriptor valueParameterDescriptor, boolean z2, StringBuilder sb, boolean z3) {
        boolean z4;
        if (z3) {
            sb.append(m156136l1("value-parameter"));
            sb.append(" ");
        }
        if (m156155E0()) {
            sb.append("/*");
            sb.append(valueParameterDescriptor.getIndex());
            sb.append("*/ ");
        }
        m156116V0(this, sb, valueParameterDescriptor, null, 2, null);
        m156141r1(sb, valueParameterDescriptor.mo152836w0(), "crossinline");
        m156141r1(sb, valueParameterDescriptor.mo152835u0(), "noinline");
        boolean z5 = false;
        if (m156210t0()) {
            CallableDescriptor callableDescriptorMo152520b = valueParameterDescriptor.mo152520b();
            ClassConstructorDescriptor classConstructorDescriptor = callableDescriptorMo152520b instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) callableDescriptorMo152520b : null;
            if (classConstructorDescriptor == null || !classConstructorDescriptor.mo152691l0()) {
                z4 = false;
            } else {
                z4 = true;
            }
        } else {
            z4 = false;
        }
        if (z4) {
            m156141r1(sb, m156163P(), "actual");
        }
        m156115U1(valueParameterDescriptor, z2, sb, z3, z4);
        if (m156169V() != null) {
            if (getDebugMode() ? valueParameterDescriptor.mo152834P() : DescriptorUtilsKt.m156614c(valueParameterDescriptor)) {
                z5 = true;
            }
        }
        if (z5) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" = ");
            Function1 function1M156169V = m156169V();
            Intrinsics.m151741g(function1M156169V);
            sb2.append((String) function1M156169V.invoke(valueParameterDescriptor));
            sb.append(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: T0 */
    private final List m156112T0(AnnotationDescriptor annotationDescriptor) {
        ClassConstructorDescriptor classConstructorDescriptorMo152537y;
        List listMo152669h;
        Map mapMo152849a = annotationDescriptor.mo152849a();
        List listN = null;
        ClassDescriptor classDescriptorM156620i = m156207q0() ? DescriptorUtilsKt.m156620i(annotationDescriptor) : null;
        if (classDescriptorM156620i != null && (classConstructorDescriptorMo152537y = classDescriptorM156620i.mo152537y()) != null && (listMo152669h = classConstructorDescriptorMo152537y.mo152669h()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo152669h) {
                if (((ValueParameterDescriptor) obj).mo152834P()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ValueParameterDescriptor) it.next()).getName());
            }
            listN = arrayList2;
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listN) {
            Name it2 = (Name) obj2;
            Intrinsics.m151743i(it2, "it");
            if (!mapMo152849a.containsKey(it2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Name) it3.next()).m155666b() + " = ...");
        }
        Set<Map.Entry> setEntrySet = mapMo152849a.entrySet();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            Name name = (Name) entry.getKey();
            ConstantValue constantValue = (ConstantValue) entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(name.m155666b());
            sb.append(" = ");
            sb.append(!listN.contains(name) ? m156126b1(constantValue) : "...");
            arrayList5.add(sb.toString());
        }
        return CollectionsKt.m151115c1(CollectionsKt.m151106T0(arrayList4, arrayList5));
    }

    /* JADX INFO: renamed from: T1 */
    private final void m156113T1(Collection collection, boolean z2, StringBuilder sb) {
        boolean zM156124Y1 = m156124Y1(z2);
        int size = collection.size();
        m156154D0().mo156067a(size, sb);
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) it.next();
            m156154D0().mo156069c(valueParameterDescriptor, i3, size, sb);
            m156111S1(valueParameterDescriptor, zM156124Y1, sb, false);
            m156154D0().mo156070d(valueParameterDescriptor, i3, size, sb);
            i3++;
        }
        m156154D0().mo156068b(size, sb);
    }

    /* JADX INFO: renamed from: U0 */
    private final void m156114U0(StringBuilder sb, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (m156183e0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            Set setMo156178c = annotated instanceof KotlinType ? mo156178c() : m156171X();
            Function1 function1M156165R = m156165R();
            for (AnnotationDescriptor annotationDescriptor : annotated.getAnnotations()) {
                if (!CollectionsKt.m151126j0(setMo156178c, annotationDescriptor.mo152850d()) && !m156099N0(annotationDescriptor) && (function1M156165R == null || ((Boolean) function1M156165R.invoke(annotationDescriptor)).booleanValue())) {
                    sb.append(mo156048r(annotationDescriptor, annotationUseSiteTarget));
                    if (m156170W()) {
                        sb.append('\n');
                        Intrinsics.m151743i(sb, "append('\\n')");
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: U1 */
    private final void m156115U1(VariableDescriptor variableDescriptor, boolean z2, StringBuilder sb, boolean z3, boolean z4) {
        KotlinType type = variableDescriptor.getType();
        Intrinsics.m151743i(type, "variable.type");
        ValueParameterDescriptor valueParameterDescriptor = variableDescriptor instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) variableDescriptor : null;
        KotlinType kotlinTypeMo152837z0 = valueParameterDescriptor != null ? valueParameterDescriptor.mo152837z0() : null;
        KotlinType kotlinType = kotlinTypeMo152837z0 == null ? type : kotlinTypeMo152837z0;
        m156141r1(sb, kotlinTypeMo152837z0 != null, "vararg");
        if (z4 || (z3 && !m156215y0())) {
            m156107Q1(variableDescriptor, sb, z4);
        }
        if (z2) {
            m156142s1(variableDescriptor, sb, z3);
            sb.append(": ");
        }
        sb.append(mo156052w(kotlinType));
        m156135k1(variableDescriptor, sb);
        if (!m156155E0() || kotlinTypeMo152837z0 == null) {
            return;
        }
        sb.append(" /*");
        sb.append(mo156052w(type));
        sb.append("*/");
    }

    /* JADX INFO: renamed from: V0 */
    static /* synthetic */ void m156116V0(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.m156114U0(sb, annotated, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: V1 */
    private final boolean m156117V1(DescriptorVisibility descriptorVisibility, StringBuilder sb) {
        if (!m156183e0().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (m156185f0()) {
            descriptorVisibility = descriptorVisibility.mo152704f();
        }
        if (!m156209s0() && Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176753l)) {
            return false;
        }
        sb.append(m156136l1(descriptorVisibility.mo152703c()));
        sb.append(" ");
        return true;
    }

    /* JADX INFO: renamed from: W0 */
    private final void m156118W0(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder sb) {
        List listMo152533s = classifierDescriptorWithTypeParameters.mo152533s();
        Intrinsics.m151743i(listMo152533s, "classifier.declaredTypeParameters");
        List parameters = classifierDescriptorWithTypeParameters.mo152527m().getParameters();
        Intrinsics.m151743i(parameters, "classifier.typeConstructor.parameters");
        if (m156155E0() && classifierDescriptorWithTypeParameters.mo152536w() && parameters.size() > listMo152533s.size()) {
            sb.append(" /*captured type parameters: ");
            m156103O1(sb, parameters.subList(listMo152533s.size(), parameters.size()));
            sb.append("*/");
        }
    }

    /* JADX INFO: renamed from: W1 */
    private final void m156119W1(List list, StringBuilder sb) throws IOException {
        if (m156160J0()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it.next();
            List upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.m151743i(upperBounds, "typeParameter.upperBounds");
            for (KotlinType it2 : CollectionsKt.m151132m0(upperBounds, 1)) {
                StringBuilder sb2 = new StringBuilder();
                Name name = typeParameterDescriptor.getName();
                Intrinsics.m151743i(name, "typeParameter.name");
                sb2.append(mo156051v(name, false));
                sb2.append(" : ");
                Intrinsics.m151743i(it2, "it");
                sb2.append(mo156052w(it2));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(m156136l1("where"));
        sb.append(" ");
        CollectionsKt___CollectionsKt.m151088B0(arrayList, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public final void m156120X0(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        ClassConstructorDescriptor classConstructorDescriptorMo152537y;
        boolean z2 = classDescriptor.getKind() == ClassKind.ENUM_ENTRY;
        if (!m156215y0()) {
            m156116V0(this, sb, classDescriptor, null, 2, null);
            List listMo152684i0 = classDescriptor.mo152684i0();
            Intrinsics.m151743i(listMo152684i0, "klass.contextReceivers");
            m156128d1(listMo152684i0, sb);
            if (!z2) {
                DescriptorVisibility visibility = classDescriptor.getVisibility();
                Intrinsics.m151743i(visibility, "klass.visibility");
                m156117V1(visibility, sb);
            }
            if ((classDescriptor.getKind() != ClassKind.INTERFACE || classDescriptor.mo152525i() != Modality.ABSTRACT) && (!classDescriptor.getKind().m152687b() || classDescriptor.mo152525i() != Modality.FINAL)) {
                Modality modalityMo152525i = classDescriptor.mo152525i();
                Intrinsics.m151743i(modalityMo152525i, "klass.modality");
                m156139p1(modalityMo152525i, sb, m156096M0(classDescriptor));
            }
            m156138n1(classDescriptor, sb);
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.INNER) && classDescriptor.mo152536w(), "inner");
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.DATA) && classDescriptor.mo152510F0(), "data");
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.INLINE) && classDescriptor.isInline(), MRAIDCommunicatorUtil.PLACEMENT_INLINE);
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.VALUE) && classDescriptor.mo152535t(), "value");
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.FUN) && classDescriptor.mo152528m0(), "fun");
            m156123Y0(classDescriptor, sb);
        }
        if (DescriptorUtils.m156376x(classDescriptor)) {
            m156125a1(classDescriptor, sb);
        } else {
            if (!m156215y0()) {
                m156082F1(sb);
            }
            m156142s1(classDescriptor, sb, true);
        }
        if (z2) {
            return;
        }
        List listMo152533s = classDescriptor.mo152533s();
        Intrinsics.m151743i(listMo152533s, "klass.declaredTypeParameters");
        m156105P1(listMo152533s, sb, false);
        m156118W0(classDescriptor, sb);
        if (!classDescriptor.getKind().m152687b() && m156167T() && (classConstructorDescriptorMo152537y = classDescriptor.mo152537y()) != null) {
            sb.append(" ");
            m156116V0(this, sb, classConstructorDescriptorMo152537y, null, 2, null);
            DescriptorVisibility visibility2 = classConstructorDescriptorMo152537y.getVisibility();
            Intrinsics.m151743i(visibility2, "primaryConstructor.visibility");
            m156117V1(visibility2, sb);
            sb.append(m156136l1("constructor"));
            List listMo152669h = classConstructorDescriptorMo152537y.mo152669h();
            Intrinsics.m151743i(listMo152669h, "primaryConstructor.valueParameters");
            m156113T1(listMo152669h, classConstructorDescriptorMo152537y.mo152670n0(), sb);
        }
        m156084G1(classDescriptor, sb);
        m156119W1(listMo152533s, sb);
    }

    /* JADX INFO: renamed from: X1 */
    private final boolean m156121X1(KotlinType kotlinType) {
        if (FunctionTypesKt.m152370o(kotlinType)) {
            List listMo156537H0 = kotlinType.mo156537H0();
            if (!(listMo156537H0 instanceof Collection) || !listMo156537H0.isEmpty()) {
                Iterator it = listMo156537H0.iterator();
                while (it.hasNext()) {
                    if (((TypeProjection) it.next()).mo157263b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    private final DescriptorRendererImpl m156122Y() {
        return (DescriptorRendererImpl) this.f179071m.getValue();
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m156123Y0(ClassDescriptor classDescriptor, StringBuilder sb) {
        sb.append(m156136l1(DescriptorRenderer.f179047a.m156055a(classDescriptor)));
    }

    /* JADX INFO: renamed from: Y1 */
    private final boolean m156124Y1(boolean z2) {
        int i3 = WhenMappings.f179075b[m156191i0().ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a1 */
    private final void m156125a1(DeclarationDescriptor declarationDescriptor, StringBuilder sb) {
        if (m156201n0()) {
            if (m156215y0()) {
                sb.append("companion object");
            }
            m156082F1(sb);
            DeclarationDescriptor declarationDescriptorMo152520b = declarationDescriptor.mo152520b();
            if (declarationDescriptorMo152520b != null) {
                sb.append("of ");
                Name name = declarationDescriptorMo152520b.getName();
                Intrinsics.m151743i(name, "containingDeclaration.name");
                sb.append(mo156051v(name, false));
            }
        }
        if (m156155E0() || !Intrinsics.m151739e(declarationDescriptor.getName(), SpecialNames.f178773d)) {
            if (!m156215y0()) {
                m156082F1(sb);
            }
            Name name2 = declarationDescriptor.getName();
            Intrinsics.m151743i(name2, "descriptor.name");
            sb.append(mo156051v(name2, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public final String m156126b1(ConstantValue constantValue) {
        if (constantValue instanceof ArrayValue) {
            return CollectionsKt.m151091E0((Iterable) ((ArrayValue) constantValue).mo156566b(), ", ", "{", "}", 0, null, new Function1<ConstantValue<?>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderConstant$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(ConstantValue it) {
                    Intrinsics.m151744j(it, "it");
                    return this.f179079g.m156126b1(it);
                }
            }, 24, null);
        }
        if (constantValue instanceof AnnotationValue) {
            return StringsKt.m157984D0(DescriptorRenderer.m156046s(this, (AnnotationDescriptor) ((AnnotationValue) constantValue).mo156566b(), null, 2, null), "@");
        }
        if (!(constantValue instanceof KClassValue)) {
            return constantValue.toString();
        }
        KClassValue.Value value = (KClassValue.Value) ((KClassValue) constantValue).mo156566b();
        if (value instanceof KClassValue.Value.LocalClass) {
            return ((KClassValue.Value.LocalClass) value).m156597a() + "::class";
        }
        if (!(value instanceof KClassValue.Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        KClassValue.Value.NormalClass normalClass = (KClassValue.Value.NormalClass) value;
        String strM155631b = normalClass.m156599b().m155620b().m155631b();
        Intrinsics.m151743i(strM155631b, "classValue.classId.asSingleFqName().asString()");
        for (int i3 = 0; i3 < normalClass.m156598a(); i3++) {
            strM155631b = "kotlin.Array<" + strM155631b + '>';
        }
        return strM155631b + "::class";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    /* JADX INFO: renamed from: c1 */
    public final void m156127c1(ConstructorDescriptor constructorDescriptor, StringBuilder sb) throws IOException {
        boolean z2;
        ClassConstructorDescriptor classConstructorDescriptorMo152537y;
        m156116V0(this, sb, constructorDescriptor, null, 2, null);
        if (this.f179070l.m156260S() || constructorDescriptor.mo152690I().mo152525i() != Modality.SEALED) {
            DescriptorVisibility visibility = constructorDescriptor.getVisibility();
            Intrinsics.m151743i(visibility, "constructor.visibility");
            if (m156117V1(visibility, sb)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        m156137m1(constructorDescriptor, sb);
        boolean z3 = m156206p0() || !constructorDescriptor.mo152691l0() || z2;
        if (z3) {
            sb.append(m156136l1("constructor"));
        }
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo152520b = constructorDescriptor.mo152520b();
        Intrinsics.m151743i(classifierDescriptorWithTypeParametersMo152520b, "constructor.containingDeclaration");
        if (m156213w0()) {
            if (z3) {
                sb.append(" ");
            }
            m156142s1(classifierDescriptorWithTypeParametersMo152520b, sb, true);
            List typeParameters = constructorDescriptor.getTypeParameters();
            Intrinsics.m151743i(typeParameters, "constructor.typeParameters");
            m156105P1(typeParameters, sb, false);
        }
        List listMo152669h = constructorDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "constructor.valueParameters");
        m156113T1(listMo152669h, constructorDescriptor.mo152670n0(), sb);
        if (m156203o0() && !constructorDescriptor.mo152691l0() && (classifierDescriptorWithTypeParametersMo152520b instanceof ClassDescriptor) && (classConstructorDescriptorMo152537y = ((ClassDescriptor) classifierDescriptorWithTypeParametersMo152520b).mo152537y()) != null) {
            List listMo152669h2 = classConstructorDescriptorMo152537y.mo152669h();
            Intrinsics.m151743i(listMo152669h2, "primaryConstructor.valueParameters");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo152669h2) {
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) obj;
                if (!valueParameterDescriptor.mo152834P() && valueParameterDescriptor.mo152837z0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(m156136l1("this"));
                sb.append(CollectionsKt.m151091E0(arrayList, ", ", "(", ")", 0, null, new Function1<ValueParameterDescriptor, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderConstructor$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor2) {
                        return "";
                    }
                }, 24, null));
            }
        }
        if (m156213w0()) {
            List typeParameters2 = constructorDescriptor.getTypeParameters();
            Intrinsics.m151743i(typeParameters2, "constructor.typeParameters");
            m156119W1(typeParameters2, sb);
        }
    }

    /* JADX INFO: renamed from: d1 */
    private final void m156128d1(List list, StringBuilder sb) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) it.next();
            m156114U0(sb, receiverParameterDescriptor, AnnotationUseSiteTarget.RECEIVER);
            KotlinType type = receiverParameterDescriptor.getType();
            Intrinsics.m151743i(type, "contextReceiver.type");
            sb.append(m156131g1(type));
            if (i3 == CollectionsKt.m151044p(list)) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: e1 */
    private final void m156129e1(StringBuilder sb, KotlinType kotlinType) {
        m156116V0(this, sb, kotlinType, null, 2, null);
        DefinitelyNotNullType definitelyNotNullType = kotlinType instanceof DefinitelyNotNullType ? (DefinitelyNotNullType) kotlinType : null;
        SimpleType simpleTypeM157173V0 = definitelyNotNullType != null ? definitelyNotNullType.m157173V0() : null;
        if (KotlinTypeKt.m157237a(kotlinType)) {
            if (TypeUtilsKt.m157620u(kotlinType) && m156195k0()) {
                sb.append(m156130f1(ErrorUtils.f180078a.m157590p(kotlinType)));
            } else {
                if (!(kotlinType instanceof ErrorType) || m156181d0()) {
                    sb.append(kotlinType.mo156539J0().toString());
                } else {
                    sb.append(((ErrorType) kotlinType).m157566S0());
                }
                sb.append(m156161J1(kotlinType.mo156537H0()));
            }
        } else if (kotlinType instanceof StubTypeForBuilderInference) {
            sb.append(((StubTypeForBuilderInference) kotlinType).m157114S0().toString());
        } else if (simpleTypeM157173V0 instanceof StubTypeForBuilderInference) {
            sb.append(((StubTypeForBuilderInference) simpleTypeM157173V0).m157114S0().toString());
        } else {
            m156097M1(this, sb, kotlinType, null, 2, null);
        }
        if (kotlinType.mo153952K0()) {
            sb.append("?");
        }
        if (SpecialTypesKt.m157253c(kotlinType)) {
            sb.append(" & Any");
        }
    }

    /* JADX INFO: renamed from: f1 */
    private final String m156130f1(String str) {
        int i3 = WhenMappings.f179074a[m156216z0().ordinal()];
        if (i3 == 1) {
            return str;
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    /* JADX INFO: renamed from: g1 */
    private final String m156131g1(KotlinType kotlinType) {
        String strMo156052w = mo156052w(kotlinType);
        if ((!m156121X1(kotlinType) || TypeUtils.m157397l(kotlinType)) && !(kotlinType instanceof DefinitelyNotNullType)) {
            return strMo156052w;
        }
        return '(' + strMo156052w + ')';
    }

    /* JADX INFO: renamed from: h1 */
    private final String m156132h1(List list) {
        return m156101O(RenderingUtilsKt.m156300c(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public final void m156133i1(FunctionDescriptor functionDescriptor, StringBuilder sb) throws IOException {
        if (!m156215y0()) {
            if (!m156214x0()) {
                m156116V0(this, sb, functionDescriptor, null, 2, null);
                List listMo152663A0 = functionDescriptor.mo152663A0();
                Intrinsics.m151743i(listMo152663A0, "function.contextReceiverParameters");
                m156128d1(listMo152663A0, sb);
                DescriptorVisibility visibility = functionDescriptor.getVisibility();
                Intrinsics.m151743i(visibility, "function.visibility");
                m156117V1(visibility, sb);
                m156140q1(functionDescriptor, sb);
                if (m156172Z()) {
                    m156138n1(functionDescriptor, sb);
                }
                m156145v1(functionDescriptor, sb);
                if (m156172Z()) {
                    m156110S0(functionDescriptor, sb);
                } else {
                    m156086H1(functionDescriptor, sb);
                }
                m156137m1(functionDescriptor, sb);
                if (m156155E0()) {
                    if (functionDescriptor.mo152739D0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor.mo152740R()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(m156136l1("fun"));
            sb.append(" ");
            List typeParameters = functionDescriptor.getTypeParameters();
            Intrinsics.m151743i(typeParameters, "function.typeParameters");
            m156105P1(typeParameters, sb, true);
            m156076C1(functionDescriptor, sb);
        }
        m156142s1(functionDescriptor, sb, true);
        List listMo152669h = functionDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "function.valueParameters");
        m156113T1(listMo152669h, functionDescriptor.mo152670n0(), sb);
        m156078D1(functionDescriptor, sb);
        KotlinType returnType = functionDescriptor.getReturnType();
        if (!m156158H0() && (m156153C0() || returnType == null || !KotlinBuiltIns.m152379C0(returnType))) {
            sb.append(": ");
            sb.append(returnType == null ? "[NULL]" : mo156052w(returnType));
        }
        List typeParameters2 = functionDescriptor.getTypeParameters();
        Intrinsics.m151743i(typeParameters2, "function.typeParameters");
        m156119W1(typeParameters2, sb);
    }

    /* JADX INFO: renamed from: j1 */
    private final void m156134j1(StringBuilder sb, KotlinType kotlinType) {
        Name nameM152359d;
        int length = sb.length();
        m156116V0(m156122Y(), sb, kotlinType, null, 2, null);
        boolean z2 = sb.length() != length;
        KotlinType kotlinTypeM152365j = FunctionTypesKt.m152365j(kotlinType);
        List listM152360e = FunctionTypesKt.m152360e(kotlinType);
        if (!listM152360e.isEmpty()) {
            sb.append("context(");
            Iterator it = listM152360e.subList(0, CollectionsKt.m151044p(listM152360e)).iterator();
            while (it.hasNext()) {
                m156143t1(sb, (KotlinType) it.next());
                sb.append(", ");
            }
            m156143t1(sb, (KotlinType) CollectionsKt.m151093G0(listM152360e));
            sb.append(") ");
        }
        boolean zM152372q = FunctionTypesKt.m152372q(kotlinType);
        boolean zMo153952K0 = kotlinType.mo153952K0();
        boolean z3 = zMo153952K0 || (z2 && kotlinTypeM152365j != null);
        if (z3) {
            if (zM152372q) {
                sb.insert(length, '(');
            } else {
                if (z2) {
                    CharsKt.m157862c(StringsKt.m158065A1(sb));
                    if (sb.charAt(StringsKt.m158023e0(sb) - 1) != ')') {
                        sb.insert(StringsKt.m158023e0(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        m156141r1(sb, zM152372q, "suspend");
        if (kotlinTypeM152365j != null) {
            boolean z4 = (m156121X1(kotlinTypeM152365j) && !kotlinTypeM152365j.mo153952K0()) || m156093L0(kotlinTypeM152365j) || (kotlinTypeM152365j instanceof DefinitelyNotNullType);
            if (z4) {
                sb.append("(");
            }
            m156143t1(sb, kotlinTypeM152365j);
            if (z4) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!FunctionTypesKt.m152368m(kotlinType) || kotlinType.mo156537H0().size() > 1) {
            int i3 = 0;
            for (TypeProjection typeProjection : FunctionTypesKt.m152367l(kotlinType)) {
                int i4 = i3 + 1;
                if (i3 > 0) {
                    sb.append(", ");
                }
                if (m156193j0()) {
                    KotlinType type = typeProjection.getType();
                    Intrinsics.m151743i(type, "typeProjection.type");
                    nameM152359d = FunctionTypesKt.m152359d(type);
                } else {
                    nameM152359d = null;
                }
                if (nameM152359d != null) {
                    sb.append(mo156051v(nameM152359d, false));
                    sb.append(": ");
                }
                sb.append(mo156053x(typeProjection));
                i3 = i4;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        sb.append(m156098N());
        sb.append(" ");
        m156143t1(sb, FunctionTypesKt.m152366k(kotlinType));
        if (z3) {
            sb.append(")");
        }
        if (zMo153952K0) {
            sb.append("?");
        }
    }

    /* JADX INFO: renamed from: k1 */
    private final void m156135k1(VariableDescriptor variableDescriptor, StringBuilder sb) {
        ConstantValue constantValueMo152840t0;
        if (!m156179c0() || (constantValueMo152840t0 = variableDescriptor.mo152840t0()) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(m156101O(m156126b1(constantValueMo152840t0)));
    }

    /* JADX INFO: renamed from: l1 */
    private final String m156136l1(String str) {
        int i3 = WhenMappings.f179074a[m156216z0().ordinal()];
        if (i3 == 1) {
            return str;
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (m156166S()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    /* JADX INFO: renamed from: m1 */
    private final void m156137m1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m156183e0().contains(DescriptorRendererModifier.MEMBER_KIND) && m156155E0() && callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb.append("/*");
            sb.append(CapitalizeDecapitalizeKt.m157692f(callableMemberDescriptor.getKind().name()));
            sb.append("*/ ");
        }
    }

    /* JADX INFO: renamed from: n1 */
    private final void m156138n1(MemberDescriptor memberDescriptor, StringBuilder sb) {
        m156141r1(sb, memberDescriptor.isExternal(), C14128u3.f103862e);
        boolean z2 = false;
        m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.EXPECT) && memberDescriptor.mo152531q0(), "expect");
        if (m156183e0().contains(DescriptorRendererModifier.ACTUAL) && memberDescriptor.mo152524h0()) {
            z2 = true;
        }
        m156141r1(sb, z2, "actual");
    }

    /* JADX INFO: renamed from: p1 */
    private final void m156139p1(Modality modality, StringBuilder sb, Modality modality2) {
        if (m156208r0() || modality != modality2) {
            m156141r1(sb, m156183e0().contains(DescriptorRendererModifier.MODALITY), CapitalizeDecapitalizeKt.m157692f(modality.name()));
        }
    }

    /* JADX INFO: renamed from: q1 */
    private final void m156140q1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (DescriptorUtils.m156349J(callableMemberDescriptor) && callableMemberDescriptor.mo152525i() == Modality.FINAL) {
            return;
        }
        if (m156189h0() == OverrideRenderingPolicy.RENDER_OVERRIDE && callableMemberDescriptor.mo152525i() == Modality.OPEN && m156104P0(callableMemberDescriptor)) {
            return;
        }
        Modality modalityMo152525i = callableMemberDescriptor.mo152525i();
        Intrinsics.m151743i(modalityMo152525i, "callable.modality");
        m156139p1(modalityMo152525i, sb, m156096M0(callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: r1 */
    private final void m156141r1(StringBuilder sb, boolean z2, String str) {
        if (z2) {
            sb.append(m156136l1(str));
            sb.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public final void m156142s1(DeclarationDescriptor declarationDescriptor, StringBuilder sb, boolean z2) {
        Name name = declarationDescriptor.getName();
        Intrinsics.m151743i(name, "descriptor.name");
        sb.append(mo156051v(name, z2));
    }

    /* JADX INFO: renamed from: t1 */
    private final void m156143t1(StringBuilder sb, KotlinType kotlinType) {
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        AbbreviatedType abbreviatedType = unwrappedTypeMo157219M0 instanceof AbbreviatedType ? (AbbreviatedType) unwrappedTypeMo157219M0 : null;
        if (abbreviatedType == null) {
            m156144u1(sb, kotlinType);
            return;
        }
        if (m156211u0()) {
            m156144u1(sb, abbreviatedType.m157102Y());
            return;
        }
        m156144u1(sb, abbreviatedType.m157099V0());
        if (m156212v0()) {
            m156106Q0(sb, abbreviatedType);
        }
    }

    /* JADX INFO: renamed from: u1 */
    private final void m156144u1(StringBuilder sb, KotlinType kotlinType) {
        if ((kotlinType instanceof WrappedType) && getDebugMode() && !((WrappedType) kotlinType).mo157241O0()) {
            sb.append("<Not computed yet>");
            return;
        }
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            sb.append(((FlexibleType) unwrappedTypeMo157219M0).mo153885T0(this, this));
        } else if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            m156080E1(sb, (SimpleType) unwrappedTypeMo157219M0);
        }
    }

    /* JADX INFO: renamed from: v1 */
    private final void m156145v1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m156183e0().contains(DescriptorRendererModifier.OVERRIDE) && m156104P0(callableMemberDescriptor) && m156189h0() != OverrideRenderingPolicy.RENDER_OPEN) {
            m156141r1(sb, true, "override");
            if (m156155E0()) {
                sb.append("/*");
                sb.append(callableMemberDescriptor.mo152667e().size());
                sb.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public final void m156146w1(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
        m156147x1(packageFragmentDescriptor.mo152790d(), "package-fragment", sb);
        if (getDebugMode()) {
            sb.append(" in ");
            m156142s1(packageFragmentDescriptor.mo152520b(), sb, false);
        }
    }

    /* JADX INFO: renamed from: x1 */
    private final void m156147x1(FqName fqName, String str, StringBuilder sb) {
        sb.append(m156136l1(str));
        FqNameUnsafe fqNameUnsafeM155639j = fqName.m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "fqName.toUnsafe()");
        String strMo156050u = mo156050u(fqNameUnsafeM155639j);
        if (strMo156050u.length() > 0) {
            sb.append(" ");
            sb.append(strMo156050u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public final void m156148y1(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
        m156147x1(packageViewDescriptor.mo152802d(), "package", sb);
        if (getDebugMode()) {
            sb.append(" in context of ");
            m156142s1(packageViewDescriptor.mo152800C0(), sb, false);
        }
    }

    /* JADX INFO: renamed from: z1 */
    private final void m156150z1(StringBuilder sb, PossiblyInnerType possiblyInnerType) {
        PossiblyInnerType possiblyInnerTypeM152806c = possiblyInnerType.m152806c();
        if (possiblyInnerTypeM152806c != null) {
            m156150z1(sb, possiblyInnerTypeM152806c);
            sb.append('.');
            Name name = possiblyInnerType.m152805b().getName();
            Intrinsics.m151743i(name, "possiblyInnerType.classifierDescriptor.name");
            sb.append(mo156051v(name, false));
        } else {
            TypeConstructor typeConstructorMo152527m = possiblyInnerType.m152805b().mo152527m();
            Intrinsics.m151743i(typeConstructorMo152527m, "possiblyInnerType.classi…escriptor.typeConstructor");
            sb.append(m156162K1(typeConstructorMo152527m));
        }
        sb.append(m156161J1(possiblyInnerType.m152804a()));
    }

    /* JADX INFO: renamed from: A0 */
    public Function1 m156151A0() {
        return this.f179070l.m156268a0();
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m156152B0() {
        return this.f179070l.m156269b0();
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m156153C0() {
        return this.f179070l.m156270c0();
    }

    /* JADX INFO: renamed from: D0 */
    public DescriptorRenderer.ValueParametersHandler m156154D0() {
        return this.f179070l.m156271d0();
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m156155E0() {
        return this.f179070l.m156272e0();
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m156156F0() {
        return this.f179070l.m156273f0();
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m156157G0() {
        return this.f179070l.m156274g0();
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m156158H0() {
        return this.f179070l.m156275h0();
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m156159I0() {
        return this.f179070l.m156276i0();
    }

    /* JADX INFO: renamed from: J0 */
    public boolean m156160J0() {
        return this.f179070l.m156277j0();
    }

    /* JADX INFO: renamed from: J1 */
    public String m156161J1(List typeArguments) throws IOException {
        Intrinsics.m151744j(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m156102O0());
        m156095M(sb, typeArguments);
        sb.append(m156091K0());
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: K1 */
    public String m156162K1(TypeConstructor typeConstructor) {
        Intrinsics.m151744j(typeConstructor, "typeConstructor");
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructor.mo152538d();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor ? true : classifierDescriptorMo152538d instanceof ClassDescriptor ? true : classifierDescriptorMo152538d instanceof TypeAliasDescriptor) {
            return m156173Z0(classifierDescriptorMo152538d);
        }
        if (classifierDescriptorMo152538d == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).m157212j(new Function1<KotlinType, Object>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderTypeConstructor$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object invoke(KotlinType it) {
                    Intrinsics.m151744j(it, "it");
                    return it instanceof StubTypeForBuilderInference ? ((StubTypeForBuilderInference) it).m157114S0() : it;
                }
            }) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + classifierDescriptorMo152538d.getClass()).toString());
    }

    /* JADX INFO: renamed from: P */
    public boolean m156163P() {
        return this.f179070l.m156281r();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m156164Q() {
        return this.f179070l.m156282s();
    }

    /* JADX INFO: renamed from: R */
    public Function1 m156165R() {
        return this.f179070l.m156283t();
    }

    /* JADX INFO: renamed from: S */
    public boolean m156166S() {
        return this.f179070l.m156284u();
    }

    /* JADX INFO: renamed from: T */
    public boolean m156167T() {
        return this.f179070l.m156285v();
    }

    /* JADX INFO: renamed from: U */
    public ClassifierNamePolicy m156168U() {
        return this.f179070l.m156286w();
    }

    /* JADX INFO: renamed from: V */
    public Function1 m156169V() {
        return this.f179070l.m156287x();
    }

    /* JADX INFO: renamed from: W */
    public boolean m156170W() {
        return this.f179070l.m156288y();
    }

    /* JADX INFO: renamed from: X */
    public Set m156171X() {
        return this.f179070l.m156289z();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m156172Z() {
        return this.f179070l.m156242A();
    }

    /* JADX INFO: renamed from: Z0 */
    public String m156173Z0(ClassifierDescriptor klass) {
        Intrinsics.m151744j(klass, "klass");
        return ErrorUtils.m157578m(klass) ? klass.mo152527m().toString() : m156168U().mo156043a(klass, this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: a */
    public void mo156174a(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.m151744j(parameterNameRenderingPolicy, "<set-?>");
        this.f179070l.mo156174a(parameterNameRenderingPolicy);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m156175a0() {
        return this.f179070l.m156243B();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: b */
    public boolean mo156176b() {
        return this.f179070l.mo156176b();
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m156177b0() {
        return this.f179070l.m156244C();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: c */
    public Set mo156178c() {
        return this.f179070l.mo156178c();
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m156179c0() {
        return this.f179070l.m156245D();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: d */
    public AnnotationArgumentsRenderingPolicy mo156180d() {
        return this.f179070l.mo156180d();
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m156181d0() {
        return this.f179070l.m156246E();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: e */
    public void mo156182e(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.f179070l.mo156182e(set);
    }

    /* JADX INFO: renamed from: e0 */
    public Set m156183e0() {
        return this.f179070l.m156247F();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: f */
    public void mo156184f(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.f179070l.mo156184f(set);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m156185f0() {
        return this.f179070l.m156248G();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: g */
    public void mo156186g(boolean z2) {
        this.f179070l.mo156186g(z2);
    }

    /* JADX INFO: renamed from: g0 */
    public final DescriptorRendererOptionsImpl m156187g0() {
        return this.f179070l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean getDebugMode() {
        return this.f179070l.getDebugMode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: h */
    public void mo156188h(boolean z2) {
        this.f179070l.mo156188h(z2);
    }

    /* JADX INFO: renamed from: h0 */
    public OverrideRenderingPolicy m156189h0() {
        return this.f179070l.m156249H();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: i */
    public void mo156190i(boolean z2) {
        this.f179070l.mo156190i(z2);
    }

    /* JADX INFO: renamed from: i0 */
    public ParameterNameRenderingPolicy m156191i0() {
        return this.f179070l.m156250I();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: j */
    public void mo156192j(boolean z2) {
        this.f179070l.mo156192j(z2);
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m156193j0() {
        return this.f179070l.m156251J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: k */
    public void mo156194k(boolean z2) {
        this.f179070l.mo156194k(z2);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m156195k0() {
        return this.f179070l.m156252K();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: l */
    public void mo156196l(boolean z2) {
        this.f179070l.mo156196l(z2);
    }

    /* JADX INFO: renamed from: l0 */
    public PropertyAccessorRenderingPolicy m156197l0() {
        return this.f179070l.m156253L();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: m */
    public void mo156198m(RenderingFormat renderingFormat) {
        Intrinsics.m151744j(renderingFormat, "<set-?>");
        this.f179070l.mo156198m(renderingFormat);
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m156199m0() {
        return this.f179070l.m156254M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: n */
    public void mo156200n(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.m151744j(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f179070l.mo156200n(annotationArgumentsRenderingPolicy);
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m156201n0() {
        return this.f179070l.m156255N();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: o */
    public void mo156202o(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.m151744j(classifierNamePolicy, "<set-?>");
        this.f179070l.mo156202o(classifierNamePolicy);
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m156203o0() {
        return this.f179070l.m156256O();
    }

    /* JADX INFO: renamed from: o1 */
    public String m156204o1(String message) {
        Intrinsics.m151744j(message, "message");
        int i3 = WhenMappings.f179074a[m156216z0().ordinal()];
        if (i3 == 1) {
            return message;
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: p */
    public void mo156205p(boolean z2) {
        this.f179070l.mo156205p(z2);
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m156206p0() {
        return this.f179070l.m156257P();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: q */
    public String mo156047q(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        declarationDescriptor.mo152675V(new RenderDeclarationDescriptorVisitor(), sb);
        if (m156156F0()) {
            m156092L(sb, declarationDescriptor);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m156207q0() {
        return this.f179070l.m156258Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: r */
    public String mo156048r(AnnotationDescriptor annotation, AnnotationUseSiteTarget annotationUseSiteTarget) throws IOException {
        Intrinsics.m151744j(annotation, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (annotationUseSiteTarget != null) {
            sb.append(annotationUseSiteTarget.m152855b() + ':');
        }
        KotlinType type = annotation.getType();
        sb.append(mo156052w(type));
        if (m156175a0()) {
            List listM156112T0 = m156112T0(annotation);
            if (m156177b0() || !listM156112T0.isEmpty()) {
                CollectionsKt___CollectionsKt.m151088B0(listM156112T0, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : "(", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? ")" : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null);
            }
        }
        if (m156155E0() && (KotlinTypeKt.m157237a(type) || (type.mo156539J0().mo152538d() instanceof NotFoundClasses.MockClassDescriptor))) {
            sb.append(" /* annotation class not found */");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m156208r0() {
        return this.f179070l.m156259R();
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m156209s0() {
        return this.f179070l.m156260S();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void setDebugMode(boolean z2) {
        this.f179070l.setDebugMode(z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: t */
    public String mo156049t(String lowerRendered, String upperRendered, KotlinBuiltIns builtIns) {
        Intrinsics.m151744j(lowerRendered, "lowerRendered");
        Intrinsics.m151744j(upperRendered, "upperRendered");
        Intrinsics.m151744j(builtIns, "builtIns");
        if (RenderingUtilsKt.m156303f(lowerRendered, upperRendered)) {
            if (!StringsKt.m157971R(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        ClassifierNamePolicy classifierNamePolicyM156168U = m156168U();
        ClassDescriptor classDescriptorM152455w = builtIns.m152455w();
        Intrinsics.m151743i(classDescriptorM152455w, "builtIns.collection");
        String strI1 = StringsKt.m158032i1(classifierNamePolicyM156168U.mo156043a(classDescriptorM152455w, this), "Collection", null, 2, null);
        String strM156301d = RenderingUtilsKt.m156301d(lowerRendered, strI1 + "Mutable", upperRendered, strI1, strI1 + "(Mutable)");
        if (strM156301d != null) {
            return strM156301d;
        }
        String strM156301d2 = RenderingUtilsKt.m156301d(lowerRendered, strI1 + "MutableMap.MutableEntry", upperRendered, strI1 + "Map.Entry", strI1 + "(Mutable)Map.(Mutable)Entry");
        if (strM156301d2 != null) {
            return strM156301d2;
        }
        ClassifierNamePolicy classifierNamePolicyM156168U2 = m156168U();
        ClassDescriptor classDescriptorM152444j = builtIns.m152444j();
        Intrinsics.m151743i(classDescriptorM152444j, "builtIns.array");
        String strI2 = StringsKt.m158032i1(classifierNamePolicyM156168U2.mo156043a(classDescriptorM152444j, this), "Array", null, 2, null);
        String strM156301d3 = RenderingUtilsKt.m156301d(lowerRendered, strI2 + m156101O("Array<"), upperRendered, strI2 + m156101O("Array<out "), strI2 + m156101O("Array<(out) "));
        if (strM156301d3 != null) {
            return strM156301d3;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m156210t0() {
        return this.f179070l.m156261T();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: u */
    public String mo156050u(FqNameUnsafe fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        List listM155648h = fqName.m155648h();
        Intrinsics.m151743i(listM155648h, "fqName.pathSegments()");
        return m156132h1(listM155648h);
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m156211u0() {
        return this.f179070l.m156262U();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: v */
    public String mo156051v(Name name, boolean z2) {
        Intrinsics.m151744j(name, "name");
        String strM156101O = m156101O(RenderingUtilsKt.m156299b(name));
        if (!m156166S() || m156216z0() != RenderingFormat.HTML || !z2) {
            return strM156101O;
        }
        return "<b>" + strM156101O + "</b>";
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m156212v0() {
        return this.f179070l.m156263V();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: w */
    public String mo156052w(KotlinType type) {
        Intrinsics.m151744j(type, "type");
        StringBuilder sb = new StringBuilder();
        m156143t1(sb, (KotlinType) m156151A0().invoke(type));
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m156213w0() {
        return this.f179070l.m156264W();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    /* JADX INFO: renamed from: x */
    public String mo156053x(TypeProjection typeProjection) throws IOException {
        Intrinsics.m151744j(typeProjection, "typeProjection");
        StringBuilder sb = new StringBuilder();
        m156095M(sb, CollectionsKt.m151033e(typeProjection));
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m156214x0() {
        return this.f179070l.m156265X();
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m156215y0() {
        return this.f179070l.m156266Y();
    }

    /* JADX INFO: renamed from: z0 */
    public RenderingFormat m156216z0() {
        return this.f179070l.m156267Z();
    }
}
