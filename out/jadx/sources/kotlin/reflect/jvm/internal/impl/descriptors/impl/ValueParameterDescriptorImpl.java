package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {

    /* JADX INFO: renamed from: n */
    public static final Companion f177152n = new Companion(null);

    /* JADX INFO: renamed from: h */
    private final int f177153h;

    /* JADX INFO: renamed from: i */
    private final boolean f177154i;

    /* JADX INFO: renamed from: j */
    private final boolean f177155j;

    /* JADX INFO: renamed from: k */
    private final boolean f177156k;

    /* JADX INFO: renamed from: l */
    private final KotlinType f177157l;

    /* JADX INFO: renamed from: m */
    private final ValueParameterDescriptor f177158m;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ValueParameterDescriptorImpl m153147a(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i3, Annotations annotations, Name name, KotlinType outType, boolean z2, boolean z3, boolean z4, KotlinType kotlinType, SourceElement source, Function0 function0) {
            Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
            Intrinsics.m151744j(annotations, "annotations");
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(outType, "outType");
            Intrinsics.m151744j(source, "source");
            return function0 == null ? new ValueParameterDescriptorImpl(containingDeclaration, valueParameterDescriptor, i3, annotations, name, outType, z2, z3, z4, kotlinType, source) : new WithDestructuringDeclaration(containingDeclaration, valueParameterDescriptor, i3, annotations, name, outType, z2, z3, z4, kotlinType, source, function0);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl {

        /* JADX INFO: renamed from: o */
        private final Lazy f177159o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithDestructuringDeclaration(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i3, Annotations annotations, Name name, KotlinType outType, boolean z2, boolean z3, boolean z4, KotlinType kotlinType, SourceElement source, Function0 destructuringVariables) {
            super(containingDeclaration, valueParameterDescriptor, i3, annotations, name, outType, z2, z3, z4, kotlinType, source);
            Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
            Intrinsics.m151744j(annotations, "annotations");
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(outType, "outType");
            Intrinsics.m151744j(source, "source");
            Intrinsics.m151744j(destructuringVariables, "destructuringVariables");
            this.f177159o = LazyKt.m150666b(destructuringVariables);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
        /* JADX INFO: renamed from: H */
        public ValueParameterDescriptor mo152833H(CallableDescriptor newOwner, Name newName, int i3) {
            Intrinsics.m151744j(newOwner, "newOwner");
            Intrinsics.m151744j(newName, "newName");
            Annotations annotations = getAnnotations();
            Intrinsics.m151743i(annotations, "annotations");
            KotlinType type = getType();
            Intrinsics.m151743i(type, "type");
            boolean zMo152834P = mo152834P();
            boolean zMo152836w0 = mo152836w0();
            boolean zMo152835u0 = mo152835u0();
            KotlinType kotlinTypeMo152837z0 = mo152837z0();
            SourceElement NO_SOURCE = SourceElement.f176800a;
            Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
            return new WithDestructuringDeclaration(newOwner, null, i3, annotations, newName, type, zMo152834P, zMo152836w0, zMo152835u0, kotlinTypeMo152837z0, NO_SOURCE, new Function0<List<? extends VariableDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl$WithDestructuringDeclaration$copy$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return this.f177160g.m153148K0();
                }
            });
        }

        /* JADX INFO: renamed from: K0 */
        public final List m153148K0() {
            return (List) this.f177159o.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueParameterDescriptorImpl(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i3, Annotations annotations, Name name, KotlinType outType, boolean z2, boolean z3, boolean z4, KotlinType kotlinType, SourceElement source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(outType, "outType");
        Intrinsics.m151744j(source, "source");
        this.f177153h = i3;
        this.f177154i = z2;
        this.f177155j = z3;
        this.f177156k = z4;
        this.f177157l = kotlinType;
        this.f177158m = valueParameterDescriptor == null ? this : valueParameterDescriptor;
    }

    /* JADX INFO: renamed from: H0 */
    public static final ValueParameterDescriptorImpl m153144H0(CallableDescriptor callableDescriptor, ValueParameterDescriptor valueParameterDescriptor, int i3, Annotations annotations, Name name, KotlinType kotlinType, boolean z2, boolean z3, boolean z4, KotlinType kotlinType2, SourceElement sourceElement, Function0 function0) {
        return f177152n.m153147a(callableDescriptor, valueParameterDescriptor, i3, annotations, name, kotlinType, z2, z3, z4, kotlinType2, sourceElement, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo152838B() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* JADX INFO: renamed from: H */
    public ValueParameterDescriptor mo152833H(CallableDescriptor newOwner, Name newName, int i3) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(newName, "newName");
        Annotations annotations = getAnnotations();
        Intrinsics.m151743i(annotations, "annotations");
        KotlinType type = getType();
        Intrinsics.m151743i(type, "type");
        boolean zMo152834P = mo152834P();
        boolean zMo152836w0 = mo152836w0();
        boolean zMo152835u0 = mo152835u0();
        KotlinType kotlinTypeMo152837z0 = mo152837z0();
        SourceElement NO_SOURCE = SourceElement.f176800a;
        Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, null, i3, annotations, newName, type, zMo152834P, zMo152836w0, zMo152835u0, kotlinTypeMo152837z0, NO_SOURCE);
    }

    /* JADX INFO: renamed from: I0 */
    public Void m153145I0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ValueParameterDescriptor mo152680c(TypeSubstitutor substitutor) {
        Intrinsics.m151744j(substitutor, "substitutor");
        if (substitutor.m157377k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* JADX INFO: renamed from: P */
    public boolean mo152834P() {
        if (this.f177154i) {
            CallableDescriptor callableDescriptorMo152520b = mo152520b();
            Intrinsics.m151742h(callableDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            if (((CallableMemberDescriptor) callableDescriptorMo152520b).getKind().m152673a()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.m151744j(visitor, "visitor");
        return visitor.mo152695e(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public ValueParameterDescriptor mo152665a() {
        ValueParameterDescriptor valueParameterDescriptor = this.f177158m;
        return valueParameterDescriptor == this ? this : valueParameterDescriptor.mo152665a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public CallableDescriptor mo152520b() {
        DeclarationDescriptor declarationDescriptorMo152520b = super.mo152520b();
        Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (CallableDescriptor) declarationDescriptorMo152520b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection mo152667e() {
        Collection collectionMo152667e = mo152520b().mo152667e();
        Intrinsics.m151743i(collectionMo152667e, "containingDeclaration.overriddenDescriptors");
        Collection collection = collectionMo152667e;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((ValueParameterDescriptor) ((CallableDescriptor) it.next()).mo152669h().get(getIndex()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    public int getIndex() {
        return this.f177153h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility LOCAL = DescriptorVisibilities.f176747f;
        Intrinsics.m151743i(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* JADX INFO: renamed from: t0 */
    public /* bridge */ /* synthetic */ ConstantValue mo152840t0() {
        return (ConstantValue) m153145I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* JADX INFO: renamed from: u0 */
    public boolean mo152835u0() {
        return this.f177156k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* JADX INFO: renamed from: w0 */
    public boolean mo152836w0() {
        return this.f177155j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* JADX INFO: renamed from: z0 */
    public KotlinType mo152837z0() {
        return this.f177157l;
    }
}
