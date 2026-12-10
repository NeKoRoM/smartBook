package kotlin.reflect.jvm.internal.impl.builtins.functions;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {

    /* JADX INFO: renamed from: G */
    public static final Factory f176637G = new Factory(null);

    /* JADX INFO: loaded from: classes4.dex */
    @SourceDebugExtension
    public static final class Factory {
        private Factory() {
        }

        public /* synthetic */ Factory(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final ValueParameterDescriptor m152560b(FunctionInvokeDescriptor functionInvokeDescriptor, int i3, TypeParameterDescriptor typeParameterDescriptor) {
            String lowerCase;
            String strM155666b = typeParameterDescriptor.getName().m155666b();
            Intrinsics.m151743i(strM155666b, "typeParameter.name.asString()");
            if (Intrinsics.m151739e(strM155666b, RequestConfiguration.MAX_AD_CONTENT_RATING_T)) {
                lowerCase = C13467f5.f100128o;
            } else if (Intrinsics.m151739e(strM155666b, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM155666b.toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            Annotations annotationsM152862b = Annotations.f176841A8.m152862b();
            Name nameM155663g = Name.m155663g(lowerCase);
            Intrinsics.m151743i(nameM155663g, "identifier(name)");
            SimpleType simpleTypeMo152678r = typeParameterDescriptor.mo152678r();
            Intrinsics.m151743i(simpleTypeMo152678r, "typeParameter.defaultType");
            SourceElement NO_SOURCE = SourceElement.f176800a;
            Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i3, annotationsM152862b, nameM155663g, simpleTypeMo152678r, false, false, false, null, NO_SOURCE);
        }

        /* JADX INFO: renamed from: a */
        public final FunctionInvokeDescriptor m152561a(FunctionClassDescriptor functionClass, boolean z2) {
            Intrinsics.m151744j(functionClass, "functionClass");
            List listMo152533s = functionClass.mo152533s();
            FunctionInvokeDescriptor functionInvokeDescriptor = new FunctionInvokeDescriptor(functionClass, null, CallableMemberDescriptor.Kind.DECLARATION, z2, null);
            ReceiverParameterDescriptor receiverParameterDescriptorMo152683U = functionClass.mo152683U();
            List listN = CollectionsKt.m151042n();
            List listN2 = CollectionsKt.m151042n();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo152533s) {
                if (((TypeParameterDescriptor) obj).mo152677j() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableX1 = CollectionsKt.m151155x1(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(iterableX1, 10));
            for (IndexedValue indexedValue : iterableX1) {
                arrayList2.add(FunctionInvokeDescriptor.f176637G.m152560b(functionInvokeDescriptor, indexedValue.m151181c(), (TypeParameterDescriptor) indexedValue.m151182d()));
            }
            functionInvokeDescriptor.mo152964N0(null, receiverParameterDescriptorMo152683U, listN, listN2, arrayList2, ((TypeParameterDescriptor) CollectionsKt.m151093G0(listMo152533s)).mo152678r(), Modality.ABSTRACT, DescriptorVisibilities.f176746e);
            functionInvokeDescriptor.mo152971V0(true);
            return functionInvokeDescriptor;
        }
    }

    private FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.Kind kind, boolean z2) {
        super(declarationDescriptor, functionInvokeDescriptor, Annotations.f176841A8.m152862b(), OperatorNameConventions.f180177i, kind, SourceElement.f176800a);
        m152974b1(true);
        m152976d1(z2);
        mo152970U0(false);
    }

    public /* synthetic */ FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.Kind kind, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, functionInvokeDescriptor, kind, z2);
    }

    /* JADX INFO: renamed from: l1 */
    private final FunctionDescriptor m152556l1(List list) {
        Name name;
        int size = mo152669h().size() - list.size();
        boolean z2 = true;
        if (size == 0) {
            List valueParameters = mo152669h();
            Intrinsics.m151743i(valueParameters, "valueParameters");
            List<Pair> listY1 = CollectionsKt.m151157y1(list, valueParameters);
            if (!(listY1 instanceof Collection) || !listY1.isEmpty()) {
                for (Pair pair : listY1) {
                    if (!Intrinsics.m151739e((Name) pair.getFirst(), ((ValueParameterDescriptor) pair.getSecond()).getName())) {
                    }
                }
            }
            return this;
        }
        List valueParameters2 = mo152669h();
        Intrinsics.m151743i(valueParameters2, "valueParameters");
        List<ValueParameterDescriptor> list2 = valueParameters2;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : list2) {
            Name name2 = valueParameterDescriptor.getName();
            Intrinsics.m151743i(name2, "it.name");
            int index = valueParameterDescriptor.getIndex();
            int i3 = index - size;
            if (i3 >= 0 && (name = (Name) list.get(i3)) != null) {
                name2 = name;
            }
            arrayList.add(valueParameterDescriptor.mo152833H(this, name2, index));
        }
        FunctionDescriptorImpl.CopyConfiguration copyConfigurationM152965O0 = m152965O0(TypeSubstitutor.f179884b);
        List list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z2 = false;
        } else {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((Name) it.next()) == null) {
                }
            }
            z2 = false;
        }
        FunctionDescriptorImpl.CopyConfiguration copyConfigurationMo152751i = copyConfigurationM152965O0.m152993G(z2).mo152756n(arrayList).mo152751i(mo152665a());
        Intrinsics.m151743i(copyConfigurationMo152751i, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
        FunctionDescriptor functionDescriptorMo152558I0 = super.mo152558I0(copyConfigurationMo152751i);
        Intrinsics.m151741g(functionDescriptorMo152558I0);
        return functionDescriptorMo152558I0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: H0 */
    protected FunctionDescriptorImpl mo152557H0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement source) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor) functionDescriptor, kind, isSuspend());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    protected FunctionDescriptor mo152558I0(FunctionDescriptorImpl.CopyConfiguration configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        FunctionInvokeDescriptor functionInvokeDescriptor = (FunctionInvokeDescriptor) super.mo152558I0(configuration);
        if (functionInvokeDescriptor == null) {
            return null;
        }
        List listMo152669h = functionInvokeDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "substituted.valueParameters");
        List list = listMo152669h;
        if ((list instanceof Collection) && list.isEmpty()) {
            return functionInvokeDescriptor;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinType type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.m151743i(type, "it.type");
            if (FunctionTypesKt.m152359d(type) != null) {
                List listMo152669h2 = functionInvokeDescriptor.mo152669h();
                Intrinsics.m151743i(listMo152669h2, "substituted.valueParameters");
                List list2 = listMo152669h2;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    KotlinType type2 = ((ValueParameterDescriptor) it2.next()).getType();
                    Intrinsics.m151743i(type2, "it.type");
                    arrayList.add(FunctionTypesKt.m152359d(type2));
                }
                return functionInvokeDescriptor.m152556l1(arrayList);
            }
        }
        return functionInvokeDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: x */
    public boolean mo152559x() {
        return false;
    }
}
