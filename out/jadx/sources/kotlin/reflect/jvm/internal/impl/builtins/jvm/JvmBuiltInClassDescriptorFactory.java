package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes9.dex */
public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: g */
    private static final Name f176666g;

    /* JADX INFO: renamed from: h */
    private static final ClassId f176667h;

    /* JADX INFO: renamed from: a */
    private final ModuleDescriptor f176668a;

    /* JADX INFO: renamed from: b */
    private final Function1 f176669b;

    /* JADX INFO: renamed from: c */
    private final NotNullLazyValue f176670c;

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty[] f176664e = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* JADX INFO: renamed from: d */
    public static final Companion f176663d = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final FqName f176665f = StandardNames.f176493v;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m152601a() {
            return JvmBuiltInClassDescriptorFactory.f176667h;
        }
    }

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.FqNames.f176541d;
        Name nameM155649i = fqNameUnsafe.m155649i();
        Intrinsics.m151743i(nameM155649i, "cloneable.shortName()");
        f176666g = nameM155649i;
        ClassId classIdM155619m = ClassId.m155619m(fqNameUnsafe.m155652l());
        Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.cloneable.toSafe())");
        f176667h = classIdM155619m;
    }

    public JvmBuiltInClassDescriptorFactory(final StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1 computeContainingDeclaration) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m151744j(computeContainingDeclaration, "computeContainingDeclaration");
        this.f176668a = moduleDescriptor;
        this.f176669b = computeContainingDeclaration;
        this.f176670c = storageManager.mo157058e(new Function0<ClassDescriptorImpl>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory$cloneable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptorImpl invoke() {
                ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl((DeclarationDescriptor) this.f176672g.f176669b.invoke(this.f176672g.f176668a), JvmBuiltInClassDescriptorFactory.f176666g, Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsKt.m151033e(this.f176672g.f176668a.mo152775o().m152443i()), SourceElement.f176800a, false, storageManager);
                classDescriptorImpl.m152923G0(new CloneableClassScope(storageManager, classDescriptorImpl), SetsKt.m151242e(), null);
                return classDescriptorImpl;
            }
        });
    }

    public /* synthetic */ JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, (i3 & 4) != 0 ? new Function1<ModuleDescriptor, BuiltInsPackageFragment>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BuiltInsPackageFragment invoke(ModuleDescriptor module) {
                Intrinsics.m151744j(module, "module");
                List listMo152801K = module.mo152772L(JvmBuiltInClassDescriptorFactory.f176665f).mo152801K();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo152801K) {
                    if (obj instanceof BuiltInsPackageFragment) {
                        arrayList.add(obj);
                    }
                }
                return (BuiltInsPackageFragment) CollectionsKt.m151148u0(arrayList);
            }
        } : function1);
    }

    /* JADX INFO: renamed from: i */
    private final ClassDescriptorImpl m152599i() {
        return (ClassDescriptorImpl) StorageKt.m157096a(this.f176670c, this, f176664e[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public boolean mo152501a(FqName packageFqName, Name name) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        Intrinsics.m151744j(name, "name");
        return Intrinsics.m151739e(name, f176666g) && Intrinsics.m151739e(packageFqName, f176665f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public ClassDescriptor mo152502b(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        if (Intrinsics.m151739e(classId, f176667h)) {
            return m152599i();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public Collection mo152503c(FqName packageFqName) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        return Intrinsics.m151739e(packageFqName, f176665f) ? SetsKt.m151241d(m152599i()) : SetsKt.m151242e();
    }
}
