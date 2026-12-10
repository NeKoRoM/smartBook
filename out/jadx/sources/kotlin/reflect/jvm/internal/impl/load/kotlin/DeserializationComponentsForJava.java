package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.CompositePackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.SingleModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;

/* JADX INFO: loaded from: classes9.dex */
public final class DeserializationComponentsForJava {

    /* JADX INFO: renamed from: b */
    public static final Companion f177882b = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final DeserializationComponents f177883a;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Companion {

        public static final class ModuleData {

            /* JADX INFO: renamed from: a */
            private final DeserializationComponentsForJava f177884a;

            /* JADX INFO: renamed from: b */
            private final DeserializedDescriptorResolver f177885b;

            public ModuleData(DeserializationComponentsForJava deserializationComponentsForJava, DeserializedDescriptorResolver deserializedDescriptorResolver) {
                Intrinsics.m151744j(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.m151744j(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f177884a = deserializationComponentsForJava;
                this.f177885b = deserializedDescriptorResolver;
            }

            /* JADX INFO: renamed from: a */
            public final DeserializationComponentsForJava m154120a() {
                return this.f177884a;
            }

            /* JADX INFO: renamed from: b */
            public final DeserializedDescriptorResolver m154121b() {
                return this.f177885b;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ModuleData m154119a(KotlinClassFinder kotlinClassFinder, KotlinClassFinder jvmBuiltInsKotlinClassFinder, JavaClassFinder javaClassFinder, String moduleName, ErrorReporter errorReporter, JavaSourceElementFactory javaSourceElementFactory) {
            Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.m151744j(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            Intrinsics.m151744j(javaClassFinder, "javaClassFinder");
            Intrinsics.m151744j(moduleName, "moduleName");
            Intrinsics.m151744j(errorReporter, "errorReporter");
            Intrinsics.m151744j(javaSourceElementFactory, "javaSourceElementFactory");
            LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
            JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(lockBasedStorageManager, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
            Name nameM155665j = Name.m155665j('<' + moduleName + '>');
            Intrinsics.m151743i(nameM155665j, "special(\"<$moduleName>\")");
            ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(nameM155665j, lockBasedStorageManager, jvmBuiltIns, null, null, null, 56, null);
            jvmBuiltIns.m152422E0(moduleDescriptorImpl);
            jvmBuiltIns.m152607J0(moduleDescriptorImpl, true);
            DeserializedDescriptorResolver deserializedDescriptorResolver = new DeserializedDescriptorResolver();
            SingleModuleClassResolver singleModuleClassResolver = new SingleModuleClassResolver();
            NotFoundClasses notFoundClasses = new NotFoundClasses(lockBasedStorageManager, moduleDescriptorImpl);
            LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProviderM154123b = DeserializationComponentsForJavaKt.m154123b(javaClassFinder, moduleDescriptorImpl, lockBasedStorageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, javaSourceElementFactory, singleModuleClassResolver, (512 & 512) != 0 ? PackagePartProvider.Empty.f177931a : null);
            DeserializationComponentsForJava deserializationComponentsForJavaM154122a = DeserializationComponentsForJavaKt.m154122a(moduleDescriptorImpl, lockBasedStorageManager, notFoundClasses, lazyJavaPackageFragmentProviderM154123b, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, JvmMetadataVersion.f178730i);
            deserializedDescriptorResolver.m154137m(deserializationComponentsForJavaM154122a);
            JavaResolverCache EMPTY = JavaResolverCache.f177470a;
            Intrinsics.m151743i(EMPTY, "EMPTY");
            JavaDescriptorResolver javaDescriptorResolver = new JavaDescriptorResolver(lazyJavaPackageFragmentProviderM154123b, EMPTY);
            singleModuleClassResolver.m153637c(javaDescriptorResolver);
            JvmBuiltInsPackageFragmentProvider jvmBuiltInsPackageFragmentProvider = new JvmBuiltInsPackageFragmentProvider(lockBasedStorageManager, jvmBuiltInsKotlinClassFinder, moduleDescriptorImpl, notFoundClasses, jvmBuiltIns.m152606I0(), jvmBuiltIns.m152606I0(), DeserializationConfiguration.Default.f179449a, NewKotlinTypeChecker.f179929b.m157523a(), new SamConversionResolverImpl(lockBasedStorageManager, CollectionsKt.m151042n()));
            moduleDescriptorImpl.m153044U0(moduleDescriptorImpl);
            moduleDescriptorImpl.m153039O0(new CompositePackageFragmentProvider(CollectionsKt.m151045q(javaDescriptorResolver.m156653a(), jvmBuiltInsPackageFragmentProvider), "CompositeProvider@RuntimeModuleData for " + moduleDescriptorImpl));
            return new ModuleData(deserializationComponentsForJavaM154122a, deserializedDescriptorResolver);
        }
    }

    public DeserializationComponentsForJava(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, JavaClassDataFinder classDataFinder, BinaryClassAnnotationAndConstantLoaderImpl annotationAndConstantLoader, LazyJavaPackageFragmentProvider packageFragmentProvider, NotFoundClasses notFoundClasses, ErrorReporter errorReporter, LookupTracker lookupTracker, ContractDeserializer contractDeserializer, NewKotlinTypeChecker kotlinTypeChecker, TypeAttributeTranslators typeAttributeTranslators) {
        PlatformDependentDeclarationFilter platformDependentDeclarationFilterM152606I0;
        AdditionalClassPartsProvider additionalClassPartsProviderM152606I0;
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(classDataFinder, "classDataFinder");
        Intrinsics.m151744j(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.m151744j(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        Intrinsics.m151744j(lookupTracker, "lookupTracker");
        Intrinsics.m151744j(contractDeserializer, "contractDeserializer");
        Intrinsics.m151744j(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m151744j(typeAttributeTranslators, "typeAttributeTranslators");
        KotlinBuiltIns kotlinBuiltInsMo152775o = moduleDescriptor.mo152775o();
        JvmBuiltIns jvmBuiltIns = kotlinBuiltInsMo152775o instanceof JvmBuiltIns ? (JvmBuiltIns) kotlinBuiltInsMo152775o : null;
        this.f177883a = new DeserializationComponents(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, LocalClassifierTypeSettings.Default.f179477a, errorReporter, lookupTracker, JavaFlexibleTypeDeserializer.f177896a, CollectionsKt.m151042n(), notFoundClasses, contractDeserializer, (jvmBuiltIns == null || (additionalClassPartsProviderM152606I0 = jvmBuiltIns.m152606I0()) == null) ? AdditionalClassPartsProvider.None.f176923a : additionalClassPartsProviderM152606I0, (jvmBuiltIns == null || (platformDependentDeclarationFilterM152606I0 = jvmBuiltIns.m152606I0()) == null) ? PlatformDependentDeclarationFilter.NoPlatformDependent.f176925a : platformDependentDeclarationFilterM152606I0, JvmProtoBufUtil.f178743a.m155611a(), kotlinTypeChecker, new SamConversionResolverImpl(storageManager, CollectionsKt.m151042n()), null, typeAttributeTranslators.m157591a(), 262144, null);
    }

    /* JADX INFO: renamed from: a */
    public final DeserializationComponents m154118a() {
        return this.f177883a;
    }
}
