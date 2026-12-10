package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes10.dex */
public interface PackageViewDescriptorFactory {

    /* JADX INFO: renamed from: a */
    public static final Companion f177088a = Companion.f177089a;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f177089a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final ModuleCapability f177090b = new ModuleCapability("PackageViewDescriptorFactory");

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ModuleCapability m153054a() {
            return f177090b;
        }
    }

    public static final class Default implements PackageViewDescriptorFactory {

        /* JADX INFO: renamed from: b */
        public static final Default f177091b = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageViewDescriptorFactory
        /* JADX INFO: renamed from: a */
        public PackageViewDescriptor mo153053a(ModuleDescriptorImpl module, FqName fqName, StorageManager storageManager) {
            Intrinsics.m151744j(module, "module");
            Intrinsics.m151744j(fqName, "fqName");
            Intrinsics.m151744j(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    /* JADX INFO: renamed from: a */
    PackageViewDescriptor mo153053a(ModuleDescriptorImpl moduleDescriptorImpl, FqName fqName, StorageManager storageManager);
}
