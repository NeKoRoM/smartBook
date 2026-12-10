package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.ReadPackageFragmentKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment {

    /* JADX INFO: renamed from: q */
    public static final Companion f179551q = new Companion(null);

    /* JADX INFO: renamed from: p */
    private final boolean f179552p;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsPackageFragmentImpl m156902a(FqName fqName, StorageManager storageManager, ModuleDescriptor module, InputStream inputStream, boolean z2) {
            Intrinsics.m151744j(fqName, "fqName");
            Intrinsics.m151744j(storageManager, "storageManager");
            Intrinsics.m151744j(module, "module");
            Intrinsics.m151744j(inputStream, "inputStream");
            Pair pairM155370a = ReadPackageFragmentKt.m155370a(inputStream);
            ProtoBuf.PackageFragment packageFragment = (ProtoBuf.PackageFragment) pairM155370a.getFirst();
            BuiltInsBinaryVersion builtInsBinaryVersion = (BuiltInsBinaryVersion) pairM155370a.getSecond();
            if (packageFragment != null) {
                return new BuiltInsPackageFragmentImpl(fqName, storageManager, module, packageFragment, builtInsBinaryVersion, z2, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + BuiltInsBinaryVersion.f178555h + ", actual " + builtInsBinaryVersion + ". Please update Kotlin");
        }
    }

    private BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, ProtoBuf.PackageFragment packageFragment, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z2) {
        super(fqName, storageManager, moduleDescriptor, packageFragment, builtInsBinaryVersion, null);
        this.f179552p = z2;
    }

    public /* synthetic */ BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, ProtoBuf.PackageFragment packageFragment, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, storageManager, moduleDescriptor, packageFragment, builtInsBinaryVersion, z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        return "builtins package fragment for " + mo152790d() + " from " + DescriptorUtilsKt.m156627p(this);
    }
}
