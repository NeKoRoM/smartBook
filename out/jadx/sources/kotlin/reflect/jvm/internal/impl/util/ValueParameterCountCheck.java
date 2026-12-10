package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ValueParameterCountCheck implements Check {

    /* JADX INFO: renamed from: a */
    private final String f180207a;

    /* JADX INFO: loaded from: classes.dex */
    public static final class AtLeast extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b */
        private final int f180208b;

        public AtLeast(int i3) {
            StringBuilder sb = new StringBuilder();
            sb.append("must have at least ");
            sb.append(i3);
            sb.append(" value parameter");
            sb.append(i3 > 1 ? "s" : "");
            super(sb.toString(), null);
            this.f180208b = i3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo152669h().size() >= this.f180208b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Equals extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b */
        private final int f180209b;

        public Equals(int i3) {
            super("must have exactly " + i3 + " value parameters", null);
            this.f180209b = i3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo152669h().size() == this.f180209b;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class NoValueParameters extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b */
        public static final NoValueParameters f180210b = new NoValueParameters();

        private NoValueParameters() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo152669h().isEmpty();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class SingleValueParameter extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b */
        public static final SingleValueParameter f180211b = new SingleValueParameter();

        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* JADX INFO: renamed from: b */
        public boolean mo157659b(FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo152669h().size() == 1;
        }
    }

    private ValueParameterCountCheck(String str) {
        this.f180207a = str;
    }

    public /* synthetic */ ValueParameterCountCheck(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: a */
    public String mo157658a(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m157660a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f180207a;
    }
}
