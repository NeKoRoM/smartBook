package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ReturnsCheck implements Check {

    /* JADX INFO: renamed from: a */
    private final String f180195a;

    /* JADX INFO: renamed from: b */
    private final Function1 f180196b;

    /* JADX INFO: renamed from: c */
    private final String f180197c;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class ReturnsBoolean extends ReturnsCheck {

        /* JADX INFO: renamed from: d */
        public static final ReturnsBoolean f180198d = new ReturnsBoolean();

        private ReturnsBoolean() {
            super("Boolean", new Function1<KotlinBuiltIns, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsBoolean.1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(KotlinBuiltIns kotlinBuiltIns) {
                    Intrinsics.m151744j(kotlinBuiltIns, "$this$null");
                    SimpleType booleanType = kotlinBuiltIns.m152448n();
                    Intrinsics.m151743i(booleanType, "booleanType");
                    return booleanType;
                }
            }, null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ReturnsInt extends ReturnsCheck {

        /* JADX INFO: renamed from: d */
        public static final ReturnsInt f180200d = new ReturnsInt();

        private ReturnsInt() {
            super("Int", new Function1<KotlinBuiltIns, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsInt.1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(KotlinBuiltIns kotlinBuiltIns) {
                    Intrinsics.m151744j(kotlinBuiltIns, "$this$null");
                    SimpleType intType = kotlinBuiltIns.m152420D();
                    Intrinsics.m151743i(intType, "intType");
                    return intType;
                }
            }, null);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class ReturnsUnit extends ReturnsCheck {

        /* JADX INFO: renamed from: d */
        public static final ReturnsUnit f180202d = new ReturnsUnit();

        private ReturnsUnit() {
            super("Unit", new Function1<KotlinBuiltIns, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsUnit.1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(KotlinBuiltIns kotlinBuiltIns) {
                    Intrinsics.m151744j(kotlinBuiltIns, "$this$null");
                    SimpleType unitType = kotlinBuiltIns.m152439Z();
                    Intrinsics.m151743i(unitType, "unitType");
                    return unitType;
                }
            }, null);
        }
    }

    private ReturnsCheck(String str, Function1 function1) {
        this.f180195a = str;
        this.f180196b = function1;
        this.f180197c = "must return " + str;
    }

    public /* synthetic */ ReturnsCheck(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: a */
    public String mo157658a(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m157660a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: b */
    public boolean mo157659b(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        return Intrinsics.m151739e(functionDescriptor.getReturnType(), this.f180196b.invoke(DescriptorUtilsKt.m156621j(functionDescriptor)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f180197c;
    }
}
