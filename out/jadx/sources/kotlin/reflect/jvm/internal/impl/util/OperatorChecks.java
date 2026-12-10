package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class OperatorChecks extends AbstractModifierChecks {

    /* JADX INFO: renamed from: a */
    public static final OperatorChecks f180141a = new OperatorChecks();

    /* JADX INFO: renamed from: b */
    private static final List f180142b;

    static {
        Name name = OperatorNameConventions.f180179k;
        MemberKindCheck.MemberOrExtension memberOrExtension = MemberKindCheck.MemberOrExtension.f180133b;
        Checks checks = new Checks(name, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks2 = new Checks(OperatorNameConventions.f180180l, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(2)}, new Function1<FunctionDescriptor, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(FunctionDescriptor $receiver) {
                Intrinsics.m151744j($receiver, "$this$$receiver");
                List valueParameters = $receiver.mo152669h();
                Intrinsics.m151743i(valueParameters, "valueParameters");
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.m151095I0(valueParameters);
                boolean z2 = false;
                if (valueParameterDescriptor != null && !DescriptorUtilsKt.m156614c(valueParameterDescriptor) && valueParameterDescriptor.mo152837z0() == null) {
                    z2 = true;
                }
                OperatorChecks operatorChecks = OperatorChecks.f180141a;
                if (z2) {
                    return null;
                }
                return "last parameter should not have a default value or be a vararg";
            }
        });
        Name name2 = OperatorNameConventions.f180170b;
        NoDefaultAndVarargsCheck noDefaultAndVarargsCheck = NoDefaultAndVarargsCheck.f180135a;
        ValueParameterCountCheck.AtLeast atLeast = new ValueParameterCountCheck.AtLeast(2);
        IsKPropertyCheck isKPropertyCheck = IsKPropertyCheck.f180129a;
        Checks checks3 = new Checks(name2, new Check[]{memberOrExtension, noDefaultAndVarargsCheck, atLeast, isKPropertyCheck}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks4 = new Checks(OperatorNameConventions.f180171c, new Check[]{memberOrExtension, noDefaultAndVarargsCheck, new ValueParameterCountCheck.AtLeast(3), isKPropertyCheck}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks5 = new Checks(OperatorNameConventions.f180172d, new Check[]{memberOrExtension, noDefaultAndVarargsCheck, new ValueParameterCountCheck.Equals(2), isKPropertyCheck}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks6 = new Checks(OperatorNameConventions.f180177i, new Check[]{memberOrExtension}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name3 = OperatorNameConventions.f180176h;
        ValueParameterCountCheck.SingleValueParameter singleValueParameter = ValueParameterCountCheck.SingleValueParameter.f180211b;
        ReturnsCheck.ReturnsBoolean returnsBoolean = ReturnsCheck.ReturnsBoolean.f180198d;
        Checks checks7 = new Checks(name3, new Check[]{memberOrExtension, singleValueParameter, noDefaultAndVarargsCheck, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name4 = OperatorNameConventions.f180178j;
        ValueParameterCountCheck.NoValueParameters noValueParameters = ValueParameterCountCheck.NoValueParameters.f180210b;
        f180142b = CollectionsKt.m151045q(checks, checks2, checks3, checks4, checks5, checks6, checks7, new Checks(name4, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180181m, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180182n, new Check[]{memberOrExtension, noValueParameters, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180154I, new Check[]{memberOrExtension, singleValueParameter, noDefaultAndVarargsCheck}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180155J, new Check[]{memberOrExtension, singleValueParameter, noDefaultAndVarargsCheck}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180173e, new Check[]{MemberKindCheck.Member.f180132b}, new Function1<FunctionDescriptor, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$2
            /* JADX INFO: renamed from: c */
            private static final boolean m157676c(DeclarationDescriptor declarationDescriptor) {
                return (declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m152386a0((ClassDescriptor) declarationDescriptor);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0052  */
            /* JADX WARN: Code duplicated, block: B:17:0x0054  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(FunctionDescriptor $receiver) {
                boolean z2;
                Intrinsics.m151744j($receiver, "$this$$receiver");
                OperatorChecks operatorChecks = OperatorChecks.f180141a;
                DeclarationDescriptor containingDeclaration = $receiver.mo152520b();
                Intrinsics.m151743i(containingDeclaration, "containingDeclaration");
                if (m157676c(containingDeclaration)) {
                    z2 = true;
                } else {
                    Collection overriddenDescriptors = $receiver.mo152667e();
                    Intrinsics.m151743i(overriddenDescriptors, "overriddenDescriptors");
                    Collection collection = overriddenDescriptors;
                    if (!collection.isEmpty()) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                DeclarationDescriptor declarationDescriptorMo152520b = ((FunctionDescriptor) it.next()).mo152520b();
                                Intrinsics.m151743i(declarationDescriptorMo152520b, "it.containingDeclaration");
                                if (m157676c(declarationDescriptorMo152520b)) {
                                }
                            } else if (DescriptorUtilKt.m152707c($receiver)) {
                                z2 = false;
                            }
                            z2 = true;
                        }
                    } else if (DescriptorUtilKt.m152707c($receiver)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                if (z2) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("must override ''equals()'' in Any");
                DeclarationDescriptor containingDeclaration2 = $receiver.mo152520b();
                Intrinsics.m151743i(containingDeclaration2, "containingDeclaration");
                if (InlineClassesUtilsKt.m156384f(containingDeclaration2)) {
                    DescriptorRenderer descriptorRenderer = DescriptorRenderer.f179055i;
                    DeclarationDescriptor declarationDescriptorMo152520b2 = $receiver.mo152520b();
                    Intrinsics.m151742h(declarationDescriptorMo152520b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    SimpleType simpleTypeMo152678r = ((ClassDescriptor) declarationDescriptorMo152520b2).mo152678r();
                    Intrinsics.m151743i(simpleTypeMo152678r, "containingDeclaration as…ssDescriptor).defaultType");
                    sb.append(" or define ''equals(other: " + descriptorRenderer.mo156052w(TypeUtilsKt.m157624y(simpleTypeMo152678r)) + "): Boolean''");
                }
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
        }), new Checks(OperatorNameConventions.f180175g, new Check[]{memberOrExtension, ReturnsCheck.ReturnsInt.f180200d, singleValueParameter, noDefaultAndVarargsCheck}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180164S, new Check[]{memberOrExtension, singleValueParameter, noDefaultAndVarargsCheck}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180163R, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(CollectionsKt.m151045q(OperatorNameConventions.f180192x, OperatorNameConventions.f180193y), new Check[]{memberOrExtension}, new Function1<FunctionDescriptor, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(FunctionDescriptor $receiver) {
                boolean zM157617r;
                Intrinsics.m151744j($receiver, "$this$$receiver");
                ReceiverParameterDescriptor receiverParameterDescriptorMo152666b0 = $receiver.mo152666b0();
                if (receiverParameterDescriptorMo152666b0 == null) {
                    receiverParameterDescriptorMo152666b0 = $receiver.mo152668e0();
                }
                OperatorChecks operatorChecks = OperatorChecks.f180141a;
                boolean z2 = false;
                if (receiverParameterDescriptorMo152666b0 != null) {
                    KotlinType returnType = $receiver.getReturnType();
                    if (returnType != null) {
                        KotlinType type = receiverParameterDescriptorMo152666b0.getType();
                        Intrinsics.m151743i(type, "receiver.type");
                        zM157617r = TypeUtilsKt.m157617r(returnType, type);
                    } else {
                        zM157617r = false;
                    }
                    if (zM157617r || operatorChecks.m157674d($receiver, receiverParameterDescriptorMo152666b0)) {
                        z2 = true;
                    }
                }
                if (z2) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
        }), new Checks(OperatorNameConventions.f180167V, new Check[]{memberOrExtension, ReturnsCheck.ReturnsUnit.f180202d, singleValueParameter, noDefaultAndVarargsCheck}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f180184p, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private OperatorChecks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final boolean m157674d(FunctionDescriptor functionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        ClassId classIdM156622k;
        KotlinType returnType;
        ReceiverValue value = receiverParameterDescriptor.getValue();
        Intrinsics.m151743i(value, "receiver.value");
        if (!(value instanceof ImplicitClassReceiver)) {
            return false;
        }
        ClassDescriptor classDescriptorMo156735k = ((ImplicitClassReceiver) value).mo156735k();
        if (!classDescriptorMo156735k.mo152531q0() || (classIdM156622k = DescriptorUtilsKt.m156622k(classDescriptorMo156735k)) == null) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorM152734b = FindClassInModuleKt.m152734b(DescriptorUtilsKt.m156627p(classDescriptorMo156735k), classIdM156622k);
        TypeAliasDescriptor typeAliasDescriptor = classifierDescriptorM152734b instanceof TypeAliasDescriptor ? (TypeAliasDescriptor) classifierDescriptorM152734b : null;
        if (typeAliasDescriptor == null || (returnType = functionDescriptor.getReturnType()) == null) {
            return false;
        }
        return TypeUtilsKt.m157617r(returnType, typeAliasDescriptor.mo152822Y());
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractModifierChecks
    /* JADX INFO: renamed from: b */
    public List mo157652b() {
        return f180142b;
    }
}
