package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

/* JADX INFO: loaded from: classes2.dex */
public final class JavaResolverComponents {

    /* JADX INFO: renamed from: a */
    private final StorageManager f177507a;

    /* JADX INFO: renamed from: b */
    private final JavaClassFinder f177508b;

    /* JADX INFO: renamed from: c */
    private final KotlinClassFinder f177509c;

    /* JADX INFO: renamed from: d */
    private final DeserializedDescriptorResolver f177510d;

    /* JADX INFO: renamed from: e */
    private final SignaturePropagator f177511e;

    /* JADX INFO: renamed from: f */
    private final ErrorReporter f177512f;

    /* JADX INFO: renamed from: g */
    private final JavaResolverCache f177513g;

    /* JADX INFO: renamed from: h */
    private final JavaPropertyInitializerEvaluator f177514h;

    /* JADX INFO: renamed from: i */
    private final SamConversionResolver f177515i;

    /* JADX INFO: renamed from: j */
    private final JavaSourceElementFactory f177516j;

    /* JADX INFO: renamed from: k */
    private final ModuleClassResolver f177517k;

    /* JADX INFO: renamed from: l */
    private final PackagePartProvider f177518l;

    /* JADX INFO: renamed from: m */
    private final SupertypeLoopChecker f177519m;

    /* JADX INFO: renamed from: n */
    private final LookupTracker f177520n;

    /* JADX INFO: renamed from: o */
    private final ModuleDescriptor f177521o;

    /* JADX INFO: renamed from: p */
    private final ReflectionTypes f177522p;

    /* JADX INFO: renamed from: q */
    private final AnnotationTypeQualifierResolver f177523q;

    /* JADX INFO: renamed from: r */
    private final SignatureEnhancement f177524r;

    /* JADX INFO: renamed from: s */
    private final JavaClassesTracker f177525s;

    /* JADX INFO: renamed from: t */
    private final JavaResolverSettings f177526t;

    /* JADX INFO: renamed from: u */
    private final NewKotlinTypeChecker f177527u;

    /* JADX INFO: renamed from: v */
    private final JavaTypeEnhancementState f177528v;

    /* JADX INFO: renamed from: w */
    private final JavaModuleAnnotationsProvider f177529w;

    /* JADX INFO: renamed from: x */
    private final SyntheticJavaPartsProvider f177530x;

    public JavaResolverComponents(StorageManager storageManager, JavaClassFinder finder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory sourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor module, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, SignatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, JavaResolverSettings settings, NewKotlinTypeChecker kotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleResolver, SyntheticJavaPartsProvider syntheticPartsProvider) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(finder, "finder");
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m151744j(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.m151744j(signaturePropagator, "signaturePropagator");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        Intrinsics.m151744j(javaResolverCache, "javaResolverCache");
        Intrinsics.m151744j(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics.m151744j(samConversionResolver, "samConversionResolver");
        Intrinsics.m151744j(sourceElementFactory, "sourceElementFactory");
        Intrinsics.m151744j(moduleClassResolver, "moduleClassResolver");
        Intrinsics.m151744j(packagePartProvider, "packagePartProvider");
        Intrinsics.m151744j(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics.m151744j(lookupTracker, "lookupTracker");
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(reflectionTypes, "reflectionTypes");
        Intrinsics.m151744j(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.m151744j(signatureEnhancement, "signatureEnhancement");
        Intrinsics.m151744j(javaClassesTracker, "javaClassesTracker");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m151744j(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.m151744j(javaModuleResolver, "javaModuleResolver");
        Intrinsics.m151744j(syntheticPartsProvider, "syntheticPartsProvider");
        this.f177507a = storageManager;
        this.f177508b = finder;
        this.f177509c = kotlinClassFinder;
        this.f177510d = deserializedDescriptorResolver;
        this.f177511e = signaturePropagator;
        this.f177512f = errorReporter;
        this.f177513g = javaResolverCache;
        this.f177514h = javaPropertyInitializerEvaluator;
        this.f177515i = samConversionResolver;
        this.f177516j = sourceElementFactory;
        this.f177517k = moduleClassResolver;
        this.f177518l = packagePartProvider;
        this.f177519m = supertypeLoopChecker;
        this.f177520n = lookupTracker;
        this.f177521o = module;
        this.f177522p = reflectionTypes;
        this.f177523q = annotationTypeQualifierResolver;
        this.f177524r = signatureEnhancement;
        this.f177525s = javaClassesTracker;
        this.f177526t = settings;
        this.f177527u = kotlinTypeChecker;
        this.f177528v = javaTypeEnhancementState;
        this.f177529w = javaModuleResolver;
        this.f177530x = syntheticPartsProvider;
    }

    public /* synthetic */ JavaResolverComponents(StorageManager storageManager, JavaClassFinder javaClassFinder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory javaSourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor moduleDescriptor, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, SignatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, JavaResolverSettings javaResolverSettings, NewKotlinTypeChecker newKotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleAnnotationsProvider, SyntheticJavaPartsProvider syntheticJavaPartsProvider, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, javaPropertyInitializerEvaluator, samConversionResolver, javaSourceElementFactory, moduleClassResolver, packagePartProvider, supertypeLoopChecker, lookupTracker, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, signatureEnhancement, javaClassesTracker, javaResolverSettings, newKotlinTypeChecker, javaTypeEnhancementState, javaModuleAnnotationsProvider, (i3 & 8388608) != 0 ? SyntheticJavaPartsProvider.f179298a.m156669a() : syntheticJavaPartsProvider);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationTypeQualifierResolver m153586a() {
        return this.f177523q;
    }

    /* JADX INFO: renamed from: b */
    public final DeserializedDescriptorResolver m153587b() {
        return this.f177510d;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorReporter m153588c() {
        return this.f177512f;
    }

    /* JADX INFO: renamed from: d */
    public final JavaClassFinder m153589d() {
        return this.f177508b;
    }

    /* JADX INFO: renamed from: e */
    public final JavaClassesTracker m153590e() {
        return this.f177525s;
    }

    /* JADX INFO: renamed from: f */
    public final JavaModuleAnnotationsProvider m153591f() {
        return this.f177529w;
    }

    /* JADX INFO: renamed from: g */
    public final JavaPropertyInitializerEvaluator m153592g() {
        return this.f177514h;
    }

    /* JADX INFO: renamed from: h */
    public final JavaResolverCache m153593h() {
        return this.f177513g;
    }

    /* JADX INFO: renamed from: i */
    public final JavaTypeEnhancementState m153594i() {
        return this.f177528v;
    }

    /* JADX INFO: renamed from: j */
    public final KotlinClassFinder m153595j() {
        return this.f177509c;
    }

    /* JADX INFO: renamed from: k */
    public final NewKotlinTypeChecker m153596k() {
        return this.f177527u;
    }

    /* JADX INFO: renamed from: l */
    public final LookupTracker m153597l() {
        return this.f177520n;
    }

    /* JADX INFO: renamed from: m */
    public final ModuleDescriptor m153598m() {
        return this.f177521o;
    }

    /* JADX INFO: renamed from: n */
    public final ModuleClassResolver m153599n() {
        return this.f177517k;
    }

    /* JADX INFO: renamed from: o */
    public final PackagePartProvider m153600o() {
        return this.f177518l;
    }

    /* JADX INFO: renamed from: p */
    public final ReflectionTypes m153601p() {
        return this.f177522p;
    }

    /* JADX INFO: renamed from: q */
    public final JavaResolverSettings m153602q() {
        return this.f177526t;
    }

    /* JADX INFO: renamed from: r */
    public final SignatureEnhancement m153603r() {
        return this.f177524r;
    }

    /* JADX INFO: renamed from: s */
    public final SignaturePropagator m153604s() {
        return this.f177511e;
    }

    /* JADX INFO: renamed from: t */
    public final JavaSourceElementFactory m153605t() {
        return this.f177516j;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m153606u() {
        return this.f177507a;
    }

    /* JADX INFO: renamed from: v */
    public final SupertypeLoopChecker m153607v() {
        return this.f177519m;
    }

    /* JADX INFO: renamed from: w */
    public final SyntheticJavaPartsProvider m153608w() {
        return this.f177530x;
    }

    /* JADX INFO: renamed from: x */
    public final JavaResolverComponents m153609x(JavaResolverCache javaResolverCache) {
        Intrinsics.m151744j(javaResolverCache, "javaResolverCache");
        return new JavaResolverComponents(this.f177507a, this.f177508b, this.f177509c, this.f177510d, this.f177511e, this.f177512f, javaResolverCache, this.f177514h, this.f177515i, this.f177516j, this.f177517k, this.f177518l, this.f177519m, this.f177520n, this.f177521o, this.f177522p, this.f177523q, this.f177524r, this.f177525s, this.f177526t, this.f177527u, this.f177528v, this.f177529w, null, 8388608, null);
    }
}
