package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MemberKindCheck implements Check {

    /* JADX INFO: renamed from: a */
    private final String f180131a;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Member extends MemberKindCheck {

        /* JADX INFO: renamed from: b */
        public static final Member f180132b = new Member();

        private Member() {
            super("must be a member function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo152666b0() != null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class MemberOrExtension extends MemberKindCheck {

        /* JADX INFO: renamed from: b */
        public static final MemberOrExtension f180133b = new MemberOrExtension();

        private MemberOrExtension() {
            super("must be a member or an extension function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo152666b0() == null && functionDescriptor.mo152668e0() == null) ? false : true;
        }
    }

    private MemberKindCheck(String str) {
        this.f180131a = str;
    }

    public /* synthetic */ MemberKindCheck(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: a */
    public String mo157658a(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m157660a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f180131a;
    }
}
