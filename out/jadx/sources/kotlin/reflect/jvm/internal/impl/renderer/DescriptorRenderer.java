package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DescriptorRenderer {

    /* JADX INFO: renamed from: a */
    public static final Companion f179047a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorRenderer f179048b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorRenderer f179049c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorRenderer f179050d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorRenderer f179051e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorRenderer f179052f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorRenderer f179053g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorRenderer f179054h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorRenderer f179055i;

    /* JADX INFO: renamed from: j */
    public static final DescriptorRenderer f179056j;

    /* JADX INFO: renamed from: k */
    public static final DescriptorRenderer f179057k;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Companion {

        /* JADX INFO: loaded from: classes5.dex */
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f179068a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f179068a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m156055a(ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.m151744j(classifier, "classifier");
            if (classifier instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (!(classifier instanceof ClassDescriptor)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifier;
            if (classDescriptor.mo152526k0()) {
                return "companion object";
            }
            switch (WhenMappings.f179068a[classDescriptor.getKind().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: b */
        public final DescriptorRenderer m156056b(Function1 changeOptions) {
            Intrinsics.m151744j(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.m156279l0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface ValueParametersHandler {

        /* JADX INFO: loaded from: classes12.dex */
        public static final class DEFAULT implements ValueParametersHandler {

            /* JADX INFO: renamed from: a */
            public static final DEFAULT f179069a = new DEFAULT();

            private DEFAULT() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* JADX INFO: renamed from: a */
            public void mo156067a(int i3, StringBuilder builder) {
                Intrinsics.m151744j(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* JADX INFO: renamed from: b */
            public void mo156068b(int i3, StringBuilder builder) {
                Intrinsics.m151744j(builder, "builder");
                builder.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* JADX INFO: renamed from: c */
            public void mo156069c(ValueParameterDescriptor parameter, int i3, int i4, StringBuilder builder) {
                Intrinsics.m151744j(parameter, "parameter");
                Intrinsics.m151744j(builder, "builder");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* JADX INFO: renamed from: d */
            public void mo156070d(ValueParameterDescriptor parameter, int i3, int i4, StringBuilder builder) {
                Intrinsics.m151744j(parameter, "parameter");
                Intrinsics.m151744j(builder, "builder");
                if (i3 != i4 - 1) {
                    builder.append(", ");
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void mo156067a(int i3, StringBuilder sb);

        /* JADX INFO: renamed from: b */
        void mo156068b(int i3, StringBuilder sb);

        /* JADX INFO: renamed from: c */
        void mo156069c(ValueParameterDescriptor valueParameterDescriptor, int i3, int i4, StringBuilder sb);

        /* JADX INFO: renamed from: d */
        void mo156070d(ValueParameterDescriptor valueParameterDescriptor, int i3, int i4, StringBuilder sb);
    }

    static {
        Companion companion = new Companion(null);
        f179047a = companion;
        f179048b = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITH_MODIFIERS$1
            /* JADX INFO: renamed from: b */
            public final void m156059b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156192j(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156059b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179049c = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT$1
            /* JADX INFO: renamed from: b */
            public final void m156057b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156192j(false);
                withOptions.mo156184f(SetsKt.m151242e());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156057b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179050d = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITHOUT_SUPERTYPES$1
            /* JADX INFO: renamed from: b */
            public final void m156058b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156192j(false);
                withOptions.mo156184f(SetsKt.m151242e());
                withOptions.mo156194k(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156058b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179051e = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITH_SHORT_TYPES$1
            /* JADX INFO: renamed from: b */
            public final void m156060b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156184f(SetsKt.m151242e());
                withOptions.mo156202o(ClassifierNamePolicy.SHORT.f179045a);
                withOptions.mo156174a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156060b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179052f = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1
            /* JADX INFO: renamed from: b */
            public final void m156065b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156192j(false);
                withOptions.mo156184f(SetsKt.m151242e());
                withOptions.mo156202o(ClassifierNamePolicy.SHORT.f179045a);
                withOptions.mo156188h(true);
                withOptions.mo156174a(ParameterNameRenderingPolicy.NONE);
                withOptions.mo156196l(true);
                withOptions.mo156205p(true);
                withOptions.mo156194k(true);
                withOptions.mo156190i(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156065b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179053g = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES$1
            /* JADX INFO: renamed from: b */
            public final void m156062b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156184f(DescriptorRendererModifier.f179084d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156062b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179054h = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$1
            /* JADX INFO: renamed from: b */
            public final void m156063b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156184f(DescriptorRendererModifier.f179085f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156063b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179055i = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$SHORT_NAMES_IN_TYPES$1
            /* JADX INFO: renamed from: b */
            public final void m156066b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156202o(ClassifierNamePolicy.SHORT.f179045a);
                withOptions.mo156174a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156066b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179056j = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$DEBUG_TEXT$1
            /* JADX INFO: renamed from: b */
            public final void m156061b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.setDebugMode(true);
                withOptions.mo156202o(ClassifierNamePolicy.FULLY_QUALIFIED.f179044a);
                withOptions.mo156184f(DescriptorRendererModifier.f179085f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156061b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
        f179057k = companion.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$HTML$1
            /* JADX INFO: renamed from: b */
            public final void m156064b(DescriptorRendererOptions withOptions) {
                Intrinsics.m151744j(withOptions, "$this$withOptions");
                withOptions.mo156198m(RenderingFormat.HTML);
                withOptions.mo156184f(DescriptorRendererModifier.f179085f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m156064b((DescriptorRendererOptions) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m156046s(DescriptorRenderer descriptorRenderer, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i3 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer.mo156048r(annotationDescriptor, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo156047q(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: r */
    public abstract String mo156048r(AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    /* JADX INFO: renamed from: t */
    public abstract String mo156049t(String str, String str2, KotlinBuiltIns kotlinBuiltIns);

    /* JADX INFO: renamed from: u */
    public abstract String mo156050u(FqNameUnsafe fqNameUnsafe);

    /* JADX INFO: renamed from: v */
    public abstract String mo156051v(Name name, boolean z2);

    /* JADX INFO: renamed from: w */
    public abstract String mo156052w(KotlinType kotlinType);

    /* JADX INFO: renamed from: x */
    public abstract String mo156053x(TypeProjection typeProjection);

    /* JADX INFO: renamed from: y */
    public final DescriptorRenderer m156054y(Function1 changeOptions) {
        Intrinsics.m151744j(changeOptions, "changeOptions");
        Intrinsics.m151742h(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplM156280q = ((DescriptorRendererImpl) this).m156187g0().m156280q();
        changeOptions.invoke(descriptorRendererOptionsImplM156280q);
        descriptorRendererOptionsImplM156280q.m156279l0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplM156280q);
    }
}
