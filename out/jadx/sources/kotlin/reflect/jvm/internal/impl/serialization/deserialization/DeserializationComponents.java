package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class DeserializationComponents {

    /* JADX INFO: renamed from: a */
    private final StorageManager f179428a;

    /* JADX INFO: renamed from: b */
    private final ModuleDescriptor f179429b;

    /* JADX INFO: renamed from: c */
    private final DeserializationConfiguration f179430c;

    /* JADX INFO: renamed from: d */
    private final ClassDataFinder f179431d;

    /* JADX INFO: renamed from: e */
    private final AnnotationAndConstantLoader f179432e;

    /* JADX INFO: renamed from: f */
    private final PackageFragmentProvider f179433f;

    /* JADX INFO: renamed from: g */
    private final LocalClassifierTypeSettings f179434g;

    /* JADX INFO: renamed from: h */
    private final ErrorReporter f179435h;

    /* JADX INFO: renamed from: i */
    private final LookupTracker f179436i;

    /* JADX INFO: renamed from: j */
    private final FlexibleTypeDeserializer f179437j;

    /* JADX INFO: renamed from: k */
    private final Iterable f179438k;

    /* JADX INFO: renamed from: l */
    private final NotFoundClasses f179439l;

    /* JADX INFO: renamed from: m */
    private final ContractDeserializer f179440m;

    /* JADX INFO: renamed from: n */
    private final AdditionalClassPartsProvider f179441n;

    /* JADX INFO: renamed from: o */
    private final PlatformDependentDeclarationFilter f179442o;

    /* JADX INFO: renamed from: p */
    private final ExtensionRegistryLite f179443p;

    /* JADX INFO: renamed from: q */
    private final NewKotlinTypeChecker f179444q;

    /* JADX INFO: renamed from: r */
    private final SamConversionResolver f179445r;

    /* JADX INFO: renamed from: s */
    private final PlatformDependentTypeTransformer f179446s;

    /* JADX INFO: renamed from: t */
    private final List f179447t;

    /* JADX INFO: renamed from: u */
    private final ClassDeserializer f179448u;

    public DeserializationComponents(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable fictitiousClassDescriptorFactories, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite extensionRegistryLite, NewKotlinTypeChecker kotlinTypeChecker, SamConversionResolver samConversionResolver, PlatformDependentTypeTransformer platformDependentTypeTransformer, List typeAttributeTranslators) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(classDataFinder, "classDataFinder");
        Intrinsics.m151744j(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.m151744j(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m151744j(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        Intrinsics.m151744j(lookupTracker, "lookupTracker");
        Intrinsics.m151744j(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.m151744j(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        Intrinsics.m151744j(contractDeserializer, "contractDeserializer");
        Intrinsics.m151744j(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.m151744j(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m151744j(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.m151744j(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m151744j(samConversionResolver, "samConversionResolver");
        Intrinsics.m151744j(platformDependentTypeTransformer, "platformDependentTypeTransformer");
        Intrinsics.m151744j(typeAttributeTranslators, "typeAttributeTranslators");
        this.f179428a = storageManager;
        this.f179429b = moduleDescriptor;
        this.f179430c = configuration;
        this.f179431d = classDataFinder;
        this.f179432e = annotationAndConstantLoader;
        this.f179433f = packageFragmentProvider;
        this.f179434g = localClassifierTypeSettings;
        this.f179435h = errorReporter;
        this.f179436i = lookupTracker;
        this.f179437j = flexibleTypeDeserializer;
        this.f179438k = fictitiousClassDescriptorFactories;
        this.f179439l = notFoundClasses;
        this.f179440m = contractDeserializer;
        this.f179441n = additionalClassPartsProvider;
        this.f179442o = platformDependentDeclarationFilter;
        this.f179443p = extensionRegistryLite;
        this.f179444q = kotlinTypeChecker;
        this.f179445r = samConversionResolver;
        this.f179446s = platformDependentTypeTransformer;
        this.f179447t = typeAttributeTranslators;
        this.f179448u = new ClassDeserializer(this);
    }

    public /* synthetic */ DeserializationComponents(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration deserializationConfiguration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable iterable, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite extensionRegistryLite, NewKotlinTypeChecker newKotlinTypeChecker, SamConversionResolver samConversionResolver, PlatformDependentTypeTransformer platformDependentTypeTransformer, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, deserializationConfiguration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, iterable, notFoundClasses, contractDeserializer, (i3 & Segment.SIZE) != 0 ? AdditionalClassPartsProvider.None.f176923a : additionalClassPartsProvider, (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? PlatformDependentDeclarationFilter.All.f176924a : platformDependentDeclarationFilter, extensionRegistryLite, (65536 & i3) != 0 ? NewKotlinTypeChecker.f179929b.m157523a() : newKotlinTypeChecker, samConversionResolver, (262144 & i3) != 0 ? PlatformDependentTypeTransformer.None.f176927a : platformDependentTypeTransformer, (i3 & 524288) != 0 ? CollectionsKt.m151033e(DefaultTypeAttributeTranslator.f179769a) : list);
    }

    /* JADX INFO: renamed from: a */
    public final DeserializationContext m156784a(PackageFragmentDescriptor descriptor, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(versionRequirementTable, "versionRequirementTable");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        return new DeserializationContext(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, deserializedContainerSource, null, CollectionsKt.m151042n());
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m156785b(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        return ClassDeserializer.m156776e(this.f179448u, classId, null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final AdditionalClassPartsProvider m156786c() {
        return this.f179441n;
    }

    /* JADX INFO: renamed from: d */
    public final AnnotationAndConstantLoader m156787d() {
        return this.f179432e;
    }

    /* JADX INFO: renamed from: e */
    public final ClassDataFinder m156788e() {
        return this.f179431d;
    }

    /* JADX INFO: renamed from: f */
    public final ClassDeserializer m156789f() {
        return this.f179448u;
    }

    /* JADX INFO: renamed from: g */
    public final DeserializationConfiguration m156790g() {
        return this.f179430c;
    }

    /* JADX INFO: renamed from: h */
    public final ContractDeserializer m156791h() {
        return this.f179440m;
    }

    /* JADX INFO: renamed from: i */
    public final ErrorReporter m156792i() {
        return this.f179435h;
    }

    /* JADX INFO: renamed from: j */
    public final ExtensionRegistryLite m156793j() {
        return this.f179443p;
    }

    /* JADX INFO: renamed from: k */
    public final Iterable m156794k() {
        return this.f179438k;
    }

    /* JADX INFO: renamed from: l */
    public final FlexibleTypeDeserializer m156795l() {
        return this.f179437j;
    }

    /* JADX INFO: renamed from: m */
    public final NewKotlinTypeChecker m156796m() {
        return this.f179444q;
    }

    /* JADX INFO: renamed from: n */
    public final LocalClassifierTypeSettings m156797n() {
        return this.f179434g;
    }

    /* JADX INFO: renamed from: o */
    public final LookupTracker m156798o() {
        return this.f179436i;
    }

    /* JADX INFO: renamed from: p */
    public final ModuleDescriptor m156799p() {
        return this.f179429b;
    }

    /* JADX INFO: renamed from: q */
    public final NotFoundClasses m156800q() {
        return this.f179439l;
    }

    /* JADX INFO: renamed from: r */
    public final PackageFragmentProvider m156801r() {
        return this.f179433f;
    }

    /* JADX INFO: renamed from: s */
    public final PlatformDependentDeclarationFilter m156802s() {
        return this.f179442o;
    }

    /* JADX INFO: renamed from: t */
    public final PlatformDependentTypeTransformer m156803t() {
        return this.f179446s;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m156804u() {
        return this.f179428a;
    }

    /* JADX INFO: renamed from: v */
    public final List m156805v() {
        return this.f179447t;
    }
}
