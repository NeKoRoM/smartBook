package kotlin.reflect.jvm.internal.impl.renderer;

import java.lang.reflect.Field;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions {

    /* JADX INFO: renamed from: X */
    static final /* synthetic */ KProperty[] f179102X = {Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.m151771f(new MutablePropertyReference1Impl(Reflection.m151767b(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* JADX INFO: renamed from: A */
    private final ReadWriteProperty f179103A;

    /* JADX INFO: renamed from: B */
    private final ReadWriteProperty f179104B;

    /* JADX INFO: renamed from: C */
    private final ReadWriteProperty f179105C;

    /* JADX INFO: renamed from: D */
    private final ReadWriteProperty f179106D;

    /* JADX INFO: renamed from: E */
    private final ReadWriteProperty f179107E;

    /* JADX INFO: renamed from: F */
    private final ReadWriteProperty f179108F;

    /* JADX INFO: renamed from: G */
    private final ReadWriteProperty f179109G;

    /* JADX INFO: renamed from: H */
    private final ReadWriteProperty f179110H;

    /* JADX INFO: renamed from: I */
    private final ReadWriteProperty f179111I;

    /* JADX INFO: renamed from: J */
    private final ReadWriteProperty f179112J;

    /* JADX INFO: renamed from: K */
    private final ReadWriteProperty f179113K;

    /* JADX INFO: renamed from: L */
    private final ReadWriteProperty f179114L;

    /* JADX INFO: renamed from: M */
    private final ReadWriteProperty f179115M;

    /* JADX INFO: renamed from: N */
    private final ReadWriteProperty f179116N;

    /* JADX INFO: renamed from: O */
    private final ReadWriteProperty f179117O;

    /* JADX INFO: renamed from: P */
    private final ReadWriteProperty f179118P;

    /* JADX INFO: renamed from: Q */
    private final ReadWriteProperty f179119Q;

    /* JADX INFO: renamed from: R */
    private final ReadWriteProperty f179120R;

    /* JADX INFO: renamed from: S */
    private final ReadWriteProperty f179121S;

    /* JADX INFO: renamed from: T */
    private final ReadWriteProperty f179122T;

    /* JADX INFO: renamed from: U */
    private final ReadWriteProperty f179123U;

    /* JADX INFO: renamed from: V */
    private final ReadWriteProperty f179124V;

    /* JADX INFO: renamed from: W */
    private final ReadWriteProperty f179125W;

    /* JADX INFO: renamed from: a */
    private boolean f179126a;

    /* JADX INFO: renamed from: b */
    private final ReadWriteProperty f179127b = m156241m0(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.f179046a);

    /* JADX INFO: renamed from: c */
    private final ReadWriteProperty f179128c;

    /* JADX INFO: renamed from: d */
    private final ReadWriteProperty f179129d;

    /* JADX INFO: renamed from: e */
    private final ReadWriteProperty f179130e;

    /* JADX INFO: renamed from: f */
    private final ReadWriteProperty f179131f;

    /* JADX INFO: renamed from: g */
    private final ReadWriteProperty f179132g;

    /* JADX INFO: renamed from: h */
    private final ReadWriteProperty f179133h;

    /* JADX INFO: renamed from: i */
    private final ReadWriteProperty f179134i;

    /* JADX INFO: renamed from: j */
    private final ReadWriteProperty f179135j;

    /* JADX INFO: renamed from: k */
    private final ReadWriteProperty f179136k;

    /* JADX INFO: renamed from: l */
    private final ReadWriteProperty f179137l;

    /* JADX INFO: renamed from: m */
    private final ReadWriteProperty f179138m;

    /* JADX INFO: renamed from: n */
    private final ReadWriteProperty f179139n;

    /* JADX INFO: renamed from: o */
    private final ReadWriteProperty f179140o;

    /* JADX INFO: renamed from: p */
    private final ReadWriteProperty f179141p;

    /* JADX INFO: renamed from: q */
    private final ReadWriteProperty f179142q;

    /* JADX INFO: renamed from: r */
    private final ReadWriteProperty f179143r;

    /* JADX INFO: renamed from: s */
    private final ReadWriteProperty f179144s;

    /* JADX INFO: renamed from: t */
    private final ReadWriteProperty f179145t;

    /* JADX INFO: renamed from: u */
    private final ReadWriteProperty f179146u;

    /* JADX INFO: renamed from: v */
    private final ReadWriteProperty f179147v;

    /* JADX INFO: renamed from: w */
    private final ReadWriteProperty f179148w;

    /* JADX INFO: renamed from: x */
    private final ReadWriteProperty f179149x;

    /* JADX INFO: renamed from: y */
    private final ReadWriteProperty f179150y;

    /* JADX INFO: renamed from: z */
    private final ReadWriteProperty f179151z;

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f179128c = m156241m0(bool);
        this.f179129d = m156241m0(bool);
        this.f179130e = m156241m0(DescriptorRendererModifier.f179084d);
        Boolean bool2 = Boolean.FALSE;
        this.f179131f = m156241m0(bool2);
        this.f179132g = m156241m0(bool2);
        this.f179133h = m156241m0(bool2);
        this.f179134i = m156241m0(bool2);
        this.f179135j = m156241m0(bool2);
        this.f179136k = m156241m0(bool);
        this.f179137l = m156241m0(bool2);
        this.f179138m = m156241m0(bool2);
        this.f179139n = m156241m0(bool2);
        this.f179140o = m156241m0(bool);
        this.f179141p = m156241m0(bool);
        this.f179142q = m156241m0(bool2);
        this.f179143r = m156241m0(bool2);
        this.f179144s = m156241m0(bool2);
        this.f179145t = m156241m0(bool2);
        this.f179146u = m156241m0(bool2);
        this.f179147v = m156241m0(bool2);
        this.f179148w = m156241m0(bool2);
        this.f179149x = m156241m0(new Function1<KotlinType, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$typeNormalizer$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke(KotlinType it) {
                Intrinsics.m151744j(it, "it");
                return it;
            }
        });
        this.f179150y = m156241m0(new Function1<ValueParameterDescriptor, String>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$defaultParameterValueRenderer$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(ValueParameterDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return "...";
            }
        });
        this.f179151z = m156241m0(bool);
        this.f179103A = m156241m0(OverrideRenderingPolicy.RENDER_OPEN);
        this.f179104B = m156241m0(DescriptorRenderer.ValueParametersHandler.DEFAULT.f179069a);
        this.f179105C = m156241m0(RenderingFormat.PLAIN);
        this.f179106D = m156241m0(ParameterNameRenderingPolicy.ALL);
        this.f179107E = m156241m0(bool2);
        this.f179108F = m156241m0(bool2);
        this.f179109G = m156241m0(PropertyAccessorRenderingPolicy.DEBUG);
        this.f179110H = m156241m0(bool2);
        this.f179111I = m156241m0(bool2);
        this.f179112J = m156241m0(SetsKt.m151242e());
        this.f179113K = m156241m0(ExcludedTypeAnnotations.f179155a.m156292a());
        this.f179114L = m156241m0(null);
        this.f179115M = m156241m0(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
        this.f179116N = m156241m0(bool2);
        this.f179117O = m156241m0(bool);
        this.f179118P = m156241m0(bool);
        this.f179119Q = m156241m0(bool2);
        this.f179120R = m156241m0(bool);
        this.f179121S = m156241m0(bool);
        this.f179122T = m156241m0(bool2);
        this.f179123U = m156241m0(bool2);
        this.f179124V = m156241m0(bool2);
        this.f179125W = m156241m0(bool);
    }

    /* JADX INFO: renamed from: m0 */
    private final ReadWriteProperty m156241m0(final Object obj) {
        Delegates delegates = Delegates.f175996a;
        return new ObservableProperty<Object>(obj) { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$property$$inlined$vetoable$1
            @Override // kotlin.properties.ObservableProperty
            protected boolean beforeChange(KProperty property, Object obj2, Object obj3) {
                Intrinsics.m151744j(property, "property");
                if (this.m156278k0()) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: A */
    public boolean m156242A() {
        return ((Boolean) this.f179120R.getValue(this, f179102X[42])).booleanValue();
    }

    /* JADX INFO: renamed from: B */
    public boolean m156243B() {
        return DescriptorRendererOptions.DefaultImpls.m156239a(this);
    }

    /* JADX INFO: renamed from: C */
    public boolean m156244C() {
        return DescriptorRendererOptions.DefaultImpls.m156240b(this);
    }

    /* JADX INFO: renamed from: D */
    public boolean m156245D() {
        return ((Boolean) this.f179146u.getValue(this, f179102X[19])).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public boolean m156246E() {
        return ((Boolean) this.f179125W.getValue(this, f179102X[47])).booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public Set m156247F() {
        return (Set) this.f179130e.getValue(this, f179102X[3]);
    }

    /* JADX INFO: renamed from: G */
    public boolean m156248G() {
        return ((Boolean) this.f179139n.getValue(this, f179102X[12])).booleanValue();
    }

    /* JADX INFO: renamed from: H */
    public OverrideRenderingPolicy m156249H() {
        return (OverrideRenderingPolicy) this.f179103A.getValue(this, f179102X[25]);
    }

    /* JADX INFO: renamed from: I */
    public ParameterNameRenderingPolicy m156250I() {
        return (ParameterNameRenderingPolicy) this.f179106D.getValue(this, f179102X[28]);
    }

    /* JADX INFO: renamed from: J */
    public boolean m156251J() {
        return ((Boolean) this.f179121S.getValue(this, f179102X[43])).booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public boolean m156252K() {
        return ((Boolean) this.f179123U.getValue(this, f179102X[45])).booleanValue();
    }

    /* JADX INFO: renamed from: L */
    public PropertyAccessorRenderingPolicy m156253L() {
        return (PropertyAccessorRenderingPolicy) this.f179109G.getValue(this, f179102X[31]);
    }

    /* JADX INFO: renamed from: M */
    public boolean m156254M() {
        return ((Boolean) this.f179107E.getValue(this, f179102X[29])).booleanValue();
    }

    /* JADX INFO: renamed from: N */
    public boolean m156255N() {
        return ((Boolean) this.f179108F.getValue(this, f179102X[30])).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public boolean m156256O() {
        return ((Boolean) this.f179142q.getValue(this, f179102X[15])).booleanValue();
    }

    /* JADX INFO: renamed from: P */
    public boolean m156257P() {
        return ((Boolean) this.f179117O.getValue(this, f179102X[39])).booleanValue();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m156258Q() {
        return ((Boolean) this.f179110H.getValue(this, f179102X[32])).booleanValue();
    }

    /* JADX INFO: renamed from: R */
    public boolean m156259R() {
        return ((Boolean) this.f179141p.getValue(this, f179102X[14])).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public boolean m156260S() {
        return ((Boolean) this.f179140o.getValue(this, f179102X[13])).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    public boolean m156261T() {
        return ((Boolean) this.f179143r.getValue(this, f179102X[16])).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public boolean m156262U() {
        return ((Boolean) this.f179119Q.getValue(this, f179102X[41])).booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public boolean m156263V() {
        return ((Boolean) this.f179118P.getValue(this, f179102X[40])).booleanValue();
    }

    /* JADX INFO: renamed from: W */
    public boolean m156264W() {
        return ((Boolean) this.f179151z.getValue(this, f179102X[24])).booleanValue();
    }

    /* JADX INFO: renamed from: X */
    public boolean m156265X() {
        return ((Boolean) this.f179132g.getValue(this, f179102X[5])).booleanValue();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m156266Y() {
        return ((Boolean) this.f179131f.getValue(this, f179102X[4])).booleanValue();
    }

    /* JADX INFO: renamed from: Z */
    public RenderingFormat m156267Z() {
        return (RenderingFormat) this.f179105C.getValue(this, f179102X[27]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: a */
    public void mo156174a(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.m151744j(parameterNameRenderingPolicy, "<set-?>");
        this.f179106D.setValue(this, f179102X[28], parameterNameRenderingPolicy);
    }

    /* JADX INFO: renamed from: a0 */
    public Function1 m156268a0() {
        return (Function1) this.f179149x.getValue(this, f179102X[22]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: b */
    public boolean mo156176b() {
        return ((Boolean) this.f179138m.getValue(this, f179102X[11])).booleanValue();
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m156269b0() {
        return ((Boolean) this.f179145t.getValue(this, f179102X[18])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: c */
    public Set mo156178c() {
        return (Set) this.f179113K.getValue(this, f179102X[35]);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m156270c0() {
        return ((Boolean) this.f179136k.getValue(this, f179102X[9])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: d */
    public AnnotationArgumentsRenderingPolicy mo156180d() {
        return (AnnotationArgumentsRenderingPolicy) this.f179115M.getValue(this, f179102X[37]);
    }

    /* JADX INFO: renamed from: d0 */
    public DescriptorRenderer.ValueParametersHandler m156271d0() {
        return (DescriptorRenderer.ValueParametersHandler) this.f179104B.getValue(this, f179102X[26]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: e */
    public void mo156182e(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.f179113K.setValue(this, f179102X[35], set);
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m156272e0() {
        return ((Boolean) this.f179135j.getValue(this, f179102X[8])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: f */
    public void mo156184f(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.f179130e.setValue(this, f179102X[3], set);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m156273f0() {
        return ((Boolean) this.f179128c.getValue(this, f179102X[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: g */
    public void mo156186g(boolean z2) {
        this.f179135j.setValue(this, f179102X[8], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m156274g0() {
        return ((Boolean) this.f179129d.getValue(this, f179102X[2])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean getDebugMode() {
        return ((Boolean) this.f179133h.getValue(this, f179102X[6])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: h */
    public void mo156188h(boolean z2) {
        this.f179147v.setValue(this, f179102X[20], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m156275h0() {
        return ((Boolean) this.f179137l.getValue(this, f179102X[10])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: i */
    public void mo156190i(boolean z2) {
        this.f179131f.setValue(this, f179102X[4], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m156276i0() {
        return ((Boolean) this.f179148w.getValue(this, f179102X[21])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: j */
    public void mo156192j(boolean z2) {
        this.f179128c.setValue(this, f179102X[1], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m156277j0() {
        return ((Boolean) this.f179147v.getValue(this, f179102X[20])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: k */
    public void mo156194k(boolean z2) {
        this.f179148w.setValue(this, f179102X[21], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m156278k0() {
        return this.f179126a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: l */
    public void mo156196l(boolean z2) {
        this.f179107E.setValue(this, f179102X[29], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: l0 */
    public final void m156279l0() {
        this.f179126a = true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: m */
    public void mo156198m(RenderingFormat renderingFormat) {
        Intrinsics.m151744j(renderingFormat, "<set-?>");
        this.f179105C.setValue(this, f179102X[27], renderingFormat);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: n */
    public void mo156200n(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.m151744j(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f179115M.setValue(this, f179102X[37], annotationArgumentsRenderingPolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: o */
    public void mo156202o(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.m151744j(classifierNamePolicy, "<set-?>");
        this.f179127b.setValue(this, f179102X[0], classifierNamePolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* JADX INFO: renamed from: p */
    public void mo156205p(boolean z2) {
        this.f179108F.setValue(this, f179102X[30], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: q */
    public final DescriptorRendererOptionsImpl m156280q() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Field[] declaredFields = DescriptorRendererOptionsImpl.class.getDeclaredFields();
        Intrinsics.m151743i(declaredFields, "this::class.java.declaredFields");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    Intrinsics.m151743i(name, "field.name");
                    StringsKt.m157971R(name, "is", false, 2, null);
                    KClass kClassM151767b = Reflection.m151767b(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb = new StringBuilder();
                    sb.append("get");
                    String name3 = field.getName();
                    Intrinsics.m151743i(name3, "field.name");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                        name3 = upperCase + strSubstring;
                    }
                    sb.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.m156241m0(observableProperty.getValue(this, new PropertyReference1Impl(kClassM151767b, name2, sb.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    /* JADX INFO: renamed from: r */
    public boolean m156281r() {
        return ((Boolean) this.f179144s.getValue(this, f179102X[17])).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public boolean m156282s() {
        return ((Boolean) this.f179116N.getValue(this, f179102X[38])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void setDebugMode(boolean z2) {
        this.f179133h.setValue(this, f179102X[6], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: t */
    public Function1 m156283t() {
        return (Function1) this.f179114L.getValue(this, f179102X[36]);
    }

    /* JADX INFO: renamed from: u */
    public boolean m156284u() {
        return ((Boolean) this.f179124V.getValue(this, f179102X[46])).booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public boolean m156285v() {
        return ((Boolean) this.f179134i.getValue(this, f179102X[7])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public ClassifierNamePolicy m156286w() {
        return (ClassifierNamePolicy) this.f179127b.getValue(this, f179102X[0]);
    }

    /* JADX INFO: renamed from: x */
    public Function1 m156287x() {
        return (Function1) this.f179150y.getValue(this, f179102X[23]);
    }

    /* JADX INFO: renamed from: y */
    public boolean m156288y() {
        return ((Boolean) this.f179111I.getValue(this, f179102X[33])).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public Set m156289z() {
        return (Set) this.f179112J.getValue(this, f179102X[34]);
    }
}
