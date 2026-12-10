package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes4.dex */
public final class NotFoundClasses {

    /* JADX INFO: renamed from: a */
    private final StorageManager f176774a;

    /* JADX INFO: renamed from: b */
    private final ModuleDescriptor f176775b;

    /* JADX INFO: renamed from: c */
    private final MemoizedFunctionToNotNull f176776c;

    /* JADX INFO: renamed from: d */
    private final MemoizedFunctionToNotNull f176777d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    static final class ClassRequest {

        /* JADX INFO: renamed from: a */
        private final ClassId f176778a;

        /* JADX INFO: renamed from: b */
        private final List f176779b;

        public ClassRequest(ClassId classId, List typeParametersCount) {
            Intrinsics.m151744j(classId, "classId");
            Intrinsics.m151744j(typeParametersCount, "typeParametersCount");
            this.f176778a = classId;
            this.f176779b = typeParametersCount;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m152783a() {
            return this.f176778a;
        }

        /* JADX INFO: renamed from: b */
        public final List m152784b() {
            return this.f176779b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClassRequest)) {
                return false;
            }
            ClassRequest classRequest = (ClassRequest) obj;
            return Intrinsics.m151739e(this.f176778a, classRequest.f176778a) && Intrinsics.m151739e(this.f176779b, classRequest.f176779b);
        }

        public int hashCode() {
            return (this.f176778a.hashCode() * 31) + this.f176779b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f176778a + ", typeParametersCount=" + this.f176779b + ')';
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @SourceDebugExtension
    public static final class MockClassDescriptor extends ClassDescriptorBase {

        /* JADX INFO: renamed from: k */
        private final boolean f176780k;

        /* JADX INFO: renamed from: l */
        private final List f176781l;

        /* JADX INFO: renamed from: m */
        private final ClassTypeConstructorImpl f176782m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MockClassDescriptor(StorageManager storageManager, DeclarationDescriptor container, Name name, boolean z2, int i3) {
            super(storageManager, container, name, SourceElement.f176800a, false);
            Intrinsics.m151744j(storageManager, "storageManager");
            Intrinsics.m151744j(container, "container");
            Intrinsics.m151744j(name, "name");
            this.f176780k = z2;
            IntRange intRangeU = RangesKt.m151920u(0, i3);
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
            Iterator<Integer> it = intRangeU.iterator();
            while (it.hasNext()) {
                int iMo2657a = ((IntIterator) it).mo2657a();
                Annotations annotationsM152862b = Annotations.f176841A8.m152862b();
                Variance variance = Variance.INVARIANT;
                StringBuilder sb = new StringBuilder();
                sb.append('T');
                sb.append(iMo2657a);
                arrayList.add(TypeParameterDescriptorImpl.m153137N0(this, annotationsM152862b, false, variance, Name.m155663g(sb.toString()), iMo2657a, storageManager));
            }
            this.f176781l = arrayList;
            this.f176782m = new ClassTypeConstructorImpl(this, TypeParameterUtilsKt.m152828d(this), SetsKt.m151241d(DescriptorUtilsKt.m156627p(this).mo152775o().m152443i()), storageManager);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: F0 */
        public boolean mo152510F0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty mo152532r0() {
            return MemberScope.Empty.f179350b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public ClassTypeConstructorImpl mo152527m() {
            return this.f176782m;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty mo152530o0(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope.Empty.f179350b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: f0 */
        public ValueClassRepresentation mo152522f0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: g */
        public Collection mo152523g() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
        public Annotations getAnnotations() {
            return Annotations.f176841A8.m152862b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public ClassKind getKind() {
            return ClassKind.CLASS;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public DescriptorVisibility getVisibility() {
            DescriptorVisibility PUBLIC = DescriptorVisibilities.f176746e;
            Intrinsics.m151743i(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        /* JADX INFO: renamed from: h0 */
        public boolean mo152524h0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        /* JADX INFO: renamed from: i */
        public Modality mo152525i() {
            return Modality.FINAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public boolean isExternal() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean isInline() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: k0 */
        public boolean mo152526k0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: m0 */
        public boolean mo152528m0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: n */
        public Collection mo152529n() {
            return CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        /* JADX INFO: renamed from: q0 */
        public boolean mo152531q0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: s */
        public List mo152533s() {
            return this.f176781l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: s0 */
        public ClassDescriptor mo152534s0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: t */
        public boolean mo152535t() {
            return false;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: w */
        public boolean mo152536w() {
            return this.f176780k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: y */
        public ClassConstructorDescriptor mo152537y() {
            return null;
        }
    }

    public NotFoundClasses(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(module, "module");
        this.f176774a = storageManager;
        this.f176775b = module;
        this.f176776c = storageManager.mo157062i(new Function1<FqName, PackageFragmentDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$packageFragments$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PackageFragmentDescriptor invoke(FqName fqName) {
                Intrinsics.m151744j(fqName, "fqName");
                return new EmptyPackageFragmentDescriptor(this.f176784g.f176775b, fqName);
            }
        });
        this.f176777d = storageManager.mo157062i(new Function1<ClassRequest, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$classes$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(NotFoundClasses.ClassRequest classRequest) {
                DeclarationDescriptor declarationDescriptorM152782d;
                Intrinsics.m151744j(classRequest, "<name for destructuring parameter 0>");
                ClassId classIdM152783a = classRequest.m152783a();
                List listM152784b = classRequest.m152784b();
                if (classIdM152783a.m155627k()) {
                    throw new UnsupportedOperationException("Unresolved local class: " + classIdM152783a);
                }
                ClassId classIdM155623g = classIdM152783a.m155623g();
                if (classIdM155623g == null || (declarationDescriptorM152782d = this.f176783g.m152782d(classIdM155623g, CollectionsKt.m151132m0(listM152784b, 1))) == null) {
                    MemoizedFunctionToNotNull memoizedFunctionToNotNull = this.f176783g.f176776c;
                    FqName fqNameM155624h = classIdM152783a.m155624h();
                    Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
                    declarationDescriptorM152782d = (ClassOrPackageFragmentDescriptor) memoizedFunctionToNotNull.invoke(fqNameM155624h);
                }
                DeclarationDescriptor declarationDescriptor = declarationDescriptorM152782d;
                boolean zM155628l = classIdM152783a.m155628l();
                StorageManager storageManager2 = this.f176783g.f176774a;
                Name nameM155626j = classIdM152783a.m155626j();
                Intrinsics.m151743i(nameM155626j, "classId.shortClassName");
                Integer num = (Integer) CollectionsKt.m151152w0(listM152784b);
                return new NotFoundClasses.MockClassDescriptor(storageManager2, declarationDescriptor, nameM155626j, zM155628l, num != null ? num.intValue() : 0);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m152782d(ClassId classId, List typeParametersCount) {
        Intrinsics.m151744j(classId, "classId");
        Intrinsics.m151744j(typeParametersCount, "typeParametersCount");
        return (ClassDescriptor) this.f176777d.invoke(new ClassRequest(classId, typeParametersCount));
    }
}
