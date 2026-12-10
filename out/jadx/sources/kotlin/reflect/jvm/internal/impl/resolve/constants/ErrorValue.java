package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ErrorValue extends ConstantValue<Unit> {

    /* JADX INFO: renamed from: b */
    public static final Companion f179242b = new Companion(null);

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ErrorValue m156575a(String message) {
            Intrinsics.m151744j(message, "message");
            return new ErrorValueWithMessage(message);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class ErrorValueWithMessage extends ErrorValue {

        /* JADX INFO: renamed from: c */
        private final String f179243c;

        public ErrorValueWithMessage(String message) {
            Intrinsics.m151744j(message, "message");
            this.f179243c = message;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ErrorType mo156556a(ModuleDescriptor module) {
            Intrinsics.m151744j(module, "module");
            return ErrorUtils.m157577d(ErrorTypeKind.f180047l0, this.f179243c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
        public String toString() {
            return this.f179243c;
        }
    }

    public ErrorValue() {
        super(Unit.f175455a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Unit mo156566b() {
        throw new UnsupportedOperationException();
    }
}
