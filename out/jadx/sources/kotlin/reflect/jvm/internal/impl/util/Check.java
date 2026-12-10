package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public interface Check {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static String m157660a(Check check, FunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            if (check.mo157659b(functionDescriptor)) {
                return null;
            }
            return check.getDescription();
        }
    }

    /* JADX INFO: renamed from: a */
    String mo157658a(FunctionDescriptor functionDescriptor);

    /* JADX INFO: renamed from: b */
    boolean mo157659b(FunctionDescriptor functionDescriptor);

    String getDescription();
}
