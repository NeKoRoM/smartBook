package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FunctionClassDescriptor extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: o */
    public static final Companion f176612o = new Companion(null);

    /* JADX INFO: renamed from: p */
    private static final ClassId f176613p = new ClassId(StandardNames.f176493v, Name.m155663g("Function"));

    /* JADX INFO: renamed from: q */
    private static final ClassId f176614q = new ClassId(StandardNames.f176490s, Name.m155663g("KFunction"));

    /* JADX INFO: renamed from: h */
    private final StorageManager f176615h;

    /* JADX INFO: renamed from: i */
    private final PackageFragmentDescriptor f176616i;

    /* JADX INFO: renamed from: j */
    private final FunctionClassKind f176617j;

    /* JADX INFO: renamed from: k */
    private final int f176618k;

    /* JADX INFO: renamed from: l */
    private final FunctionTypeConstructor f176619l;

    /* JADX INFO: renamed from: m */
    private final FunctionClassScope f176620m;

    /* JADX INFO: renamed from: n */
    private final List f176621n;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    private final class FunctionTypeConstructor extends AbstractClassTypeConstructor {

        /* JADX INFO: loaded from: classes11.dex */
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f176623a;

            static {
                int[] iArr = new int[FunctionClassKind.values().length];
                try {
                    iArr[FunctionClassKind.f176625h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FunctionClassKind.f176627j.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FunctionClassKind.f176626i.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FunctionClassKind.f176628k.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f176623a = iArr;
            }
        }

        public FunctionTypeConstructor() {
            super(FunctionClassDescriptor.this.f176615h);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo152539e() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return FunctionClassDescriptor.this.f176621n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        protected Collection mo152540l() {
            List listE;
            int i3 = WhenMappings.f176623a[FunctionClassDescriptor.this.m152515Q0().ordinal()];
            if (i3 == 1) {
                listE = CollectionsKt.m151033e(FunctionClassDescriptor.f176613p);
            } else if (i3 == 2) {
                listE = CollectionsKt.m151045q(FunctionClassDescriptor.f176614q, new ClassId(StandardNames.f176493v, FunctionClassKind.f176625h.m152547d(FunctionClassDescriptor.this.m152511M0())));
            } else if (i3 == 3) {
                listE = CollectionsKt.m151033e(FunctionClassDescriptor.f176613p);
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                listE = CollectionsKt.m151045q(FunctionClassDescriptor.f176614q, new ClassId(StandardNames.f176485n, FunctionClassKind.f176626i.m152547d(FunctionClassDescriptor.this.m152511M0())));
            }
            ModuleDescriptor moduleDescriptorMo152520b = FunctionClassDescriptor.this.f176616i.mo152520b();
            List<ClassId> list = listE;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ClassId classId : list) {
                ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(moduleDescriptorMo152520b, classId);
                if (classDescriptorM152733a == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listG1 = CollectionsKt.m151121g1(getParameters(), classDescriptorM152733a.mo152527m().getParameters().size());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listG1, 10));
                Iterator it = listG1.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).mo152678r()));
                }
                arrayList.add(KotlinTypeFactory.m157226g(TypeAttributes.f179844c.m157306h(), classDescriptorM152733a, arrayList2));
            }
            return CollectionsKt.m151137o1(arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: q */
        protected SupertypeLoopChecker mo152541q() {
            return SupertypeLoopChecker.EMPTY.f176802a;
        }

        public String toString() {
            return mo152538d().toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public FunctionClassDescriptor mo152538d() {
            return FunctionClassDescriptor.this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(StorageManager storageManager, PackageFragmentDescriptor containingDeclaration, FunctionClassKind functionKind, int i3) {
        super(storageManager, functionKind.m152547d(i3));
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(functionKind, "functionKind");
        this.f176615h = storageManager;
        this.f176616i = containingDeclaration;
        this.f176617j = functionKind;
        this.f176618k = i3;
        this.f176619l = new FunctionTypeConstructor();
        this.f176620m = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i3);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb = new StringBuilder();
            sb.append('P');
            sb.append(iMo2657a);
            m152504G0(arrayList, this, variance, sb.toString());
            arrayList2.add(Unit.f175455a);
        }
        m152504G0(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.f176621n = CollectionsKt.m151137o1(arrayList);
    }

    /* JADX INFO: renamed from: G0 */
    private static final void m152504G0(ArrayList arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.m153137N0(functionClassDescriptor, Annotations.f176841A8.m152862b(), false, variance, Name.m155663g(str), arrayList.size(), functionClassDescriptor.f176615h));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public boolean mo152510F0() {
        return false;
    }

    /* JADX INFO: renamed from: M0 */
    public final int m152511M0() {
        return this.f176618k;
    }

    /* JADX INFO: renamed from: N0 */
    public Void m152512N0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public List mo152523g() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public PackageFragmentDescriptor mo152520b() {
        return this.f176616i;
    }

    /* JADX INFO: renamed from: Q0 */
    public final FunctionClassKind m152515Q0() {
        return this.f176617j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public List mo152529n() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public MemberScope.Empty mo152532r0() {
        return MemberScope.Empty.f179350b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public FunctionClassScope mo152530o0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f176620m;
    }

    /* JADX INFO: renamed from: U0 */
    public Void m152519U0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        SourceElement NO_SOURCE = SourceElement.f176800a;
        Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: f0 */
    public ValueClassRepresentation mo152522f0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return Annotations.f176841A8.m152862b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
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
        return Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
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

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        return this.f176619l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: m0 */
    public boolean mo152528m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: s */
    public List mo152533s() {
        return this.f176621n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public /* bridge */ /* synthetic */ ClassDescriptor mo152534s0() {
        return (ClassDescriptor) m152512N0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: t */
    public boolean mo152535t() {
        return false;
    }

    public String toString() {
        String strM155666b = getName().m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        return strM155666b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: w */
    public boolean mo152536w() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor mo152537y() {
        return (ClassConstructorDescriptor) m152519U0();
    }
}
