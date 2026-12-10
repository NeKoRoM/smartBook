package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
final class SignatureParts extends AbstractSignatureParts<AnnotationDescriptor> {

    /* JADX INFO: renamed from: a */
    private final Annotated f177821a;

    /* JADX INFO: renamed from: b */
    private final boolean f177822b;

    /* JADX INFO: renamed from: c */
    private final LazyJavaResolverContext f177823c;

    /* JADX INFO: renamed from: d */
    private final AnnotationQualifierApplicabilityType f177824d;

    /* JADX INFO: renamed from: e */
    private final boolean f177825e;

    public SignatureParts(Annotated annotated, boolean z2, LazyJavaResolverContext containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z3) {
        Intrinsics.m151744j(containerContext, "containerContext");
        Intrinsics.m151744j(containerApplicabilityType, "containerApplicabilityType");
        this.f177821a = annotated;
        this.f177822b = z2;
        this.f177823c = containerContext;
        this.f177824d = containerApplicabilityType;
        this.f177825e = z3;
    }

    public /* synthetic */ SignatureParts(Annotated annotated, boolean z2, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotated, z2, lazyJavaResolverContext, annotationQualifierApplicabilityType, (i3 & 16) != 0 ? false : z3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: A */
    public boolean mo153906A(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return ((KotlinType) kotlinTypeMarker).mo157219M0() instanceof NotNullTypeParameterImpl;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo153908h(AnnotationDescriptor annotationDescriptor, KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        return ((annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor) && ((PossiblyExternalAnnotationDescriptor) annotationDescriptor).mo153526j()) || ((annotationDescriptor instanceof LazyJavaAnnotationDescriptor) && !mo153915p() && (((LazyJavaAnnotationDescriptor) annotationDescriptor).m153667l() || mo153912m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) || (kotlinTypeMarker != null && KotlinBuiltIns.m152408q0((KotlinType) kotlinTypeMarker) && mo153909i().m153338m(annotationDescriptor) && !this.f177823c.m153622a().m153602q().mo153613d());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AnnotationTypeQualifierResolver mo153909i() {
        return this.f177823c.m153622a().m153586a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public KotlinType mo153916q(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return TypeWithEnhancementKt.m157411a((KotlinType) kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public TypeSystemInferenceExtensionContext mo153920v() {
        return SimpleClassicTypeSystemContext.f179937a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: j */
    public Iterable mo153910j(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return ((KotlinType) kotlinTypeMarker).getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: l */
    public Iterable mo153911l() {
        Annotations annotations;
        Annotated annotated = this.f177821a;
        return (annotated == null || (annotations = annotated.getAnnotations()) == null) ? CollectionsKt.m151042n() : annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: m */
    public AnnotationQualifierApplicabilityType mo153912m() {
        return this.f177824d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: n */
    public JavaTypeQualifiersByElementType mo153913n() {
        return this.f177823c.m153623b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: o */
    public boolean mo153914o() {
        Annotated annotated = this.f177821a;
        return (annotated instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) annotated).mo152837z0() != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: p */
    public boolean mo153915p() {
        return this.f177823c.m153622a().m153602q().mo153612c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: s */
    public FqNameUnsafe mo153918s(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        ClassDescriptor classDescriptorM157391f = TypeUtils.m157391f((KotlinType) kotlinTypeMarker);
        if (classDescriptorM157391f != null) {
            return DescriptorUtils.m156365m(classDescriptorM157391f);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: u */
    public boolean mo153919u() {
        return this.f177825e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: w */
    public boolean mo153921w(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return KotlinBuiltIns.m152394e0((KotlinType) kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: x */
    public boolean mo153922x() {
        return this.f177822b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: y */
    public boolean mo153923y(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker other) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        Intrinsics.m151744j(other, "other");
        return this.f177823c.m153622a().m153596k().mo157492a((KotlinType) kotlinTypeMarker, (KotlinType) other);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* JADX INFO: renamed from: z */
    public boolean mo153924z(TypeParameterMarker typeParameterMarker) {
        Intrinsics.m151744j(typeParameterMarker, "<this>");
        return typeParameterMarker instanceof LazyJavaTypeParameterDescriptor;
    }
}
