package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BuiltInsLoaderImpl implements BuiltInsLoader {

    /* JADX INFO: renamed from: b */
    private final BuiltInsResourceLoader f179550b = new BuiltInsResourceLoader();

    @Override // kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader
    /* JADX INFO: renamed from: a */
    public PackageFragmentProvider mo152348a(StorageManager storageManager, ModuleDescriptor builtInsModule, Iterable classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z2) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(builtInsModule, "builtInsModule");
        Intrinsics.m151744j(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.m151744j(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m151744j(additionalClassPartsProvider, "additionalClassPartsProvider");
        return m156900b(storageManager, builtInsModule, StandardNames.f176471C, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z2, new BuiltInsLoaderImpl$createPackageFragmentProvider$1(this.f179550b));
    }

    /* JADX INFO: renamed from: b */
    public final PackageFragmentProvider m156900b(StorageManager storageManager, ModuleDescriptor module, Set packageFqNames, Iterable classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z2, Function1 loadResource) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(packageFqNames, "packageFqNames");
        Intrinsics.m151744j(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.m151744j(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m151744j(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.m151744j(loadResource, "loadResource");
        Set<FqName> set = packageFqNames;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(set, 10));
        for (FqName fqName : set) {
            String strM156899r = BuiltInSerializerProtocol.f179549r.m156899r(fqName);
            InputStream inputStream = (InputStream) loadResource.invoke(strM156899r);
            if (inputStream == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strM156899r);
            }
            arrayList.add(BuiltInsPackageFragmentImpl.f179551q.m156902a(fqName, storageManager, module, inputStream, z2));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl = new PackageFragmentProviderImpl(arrayList);
        NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager, module);
        DeserializationConfiguration.Default r3 = DeserializationConfiguration.Default.f179449a;
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(packageFragmentProviderImpl);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.f179549r;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(module, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.Default r7 = LocalClassifierTypeSettings.Default.f179477a;
        ErrorReporter DO_NOTHING = ErrorReporter.f179469a;
        Intrinsics.m151743i(DO_NOTHING, "DO_NOTHING");
        DeserializationComponents deserializationComponents = new DeserializationComponents(storageManager, module, r3, deserializedClassDataFinder, annotationAndConstantLoaderImpl, packageFragmentProviderImpl, r7, DO_NOTHING, LookupTracker.DO_NOTHING.f177248a, FlexibleTypeDeserializer.ThrowException.f179470a, classDescriptorFactories, notFoundClasses, ContractDeserializer.f179425a.m156783a(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.m156742e(), null, new SamConversionResolverImpl(storageManager, CollectionsKt.m151042n()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BuiltInsPackageFragmentImpl) it.next()).mo156826H0(deserializationComponents);
        }
        return packageFragmentProviderImpl;
    }
}
