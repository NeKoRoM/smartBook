package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CheckResult {

    /* JADX INFO: renamed from: a */
    private final boolean f180116a;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class IllegalFunctionName extends CheckResult {

        /* JADX INFO: renamed from: b */
        public static final IllegalFunctionName f180117b = new IllegalFunctionName();

        private IllegalFunctionName() {
            super(false, null);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class IllegalSignature extends CheckResult {

        /* JADX INFO: renamed from: b */
        private final String f180118b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IllegalSignature(String error) {
            super(false, null);
            Intrinsics.m151744j(error, "error");
            this.f180118b = error;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class SuccessCheck extends CheckResult {

        /* JADX INFO: renamed from: b */
        public static final SuccessCheck f180119b = new SuccessCheck();

        private SuccessCheck() {
            super(true, null);
        }
    }

    private CheckResult(boolean z2) {
        this.f180116a = z2;
    }

    public /* synthetic */ CheckResult(boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m157661a() {
        return this.f180116a;
    }
}
