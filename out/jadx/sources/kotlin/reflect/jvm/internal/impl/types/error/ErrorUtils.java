package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes12.dex */
public final class ErrorUtils {

    /* JADX INFO: renamed from: a */
    public static final ErrorUtils f180078a = new ErrorUtils();

    /* JADX INFO: renamed from: b */
    private static final ModuleDescriptor f180079b = ErrorModuleDescriptor.f179960b;

    /* JADX INFO: renamed from: c */
    private static final ErrorClassDescriptor f180080c;

    /* JADX INFO: renamed from: d */
    private static final KotlinType f180081d;

    /* JADX INFO: renamed from: e */
    private static final KotlinType f180082e;

    /* JADX INFO: renamed from: f */
    private static final PropertyDescriptor f180083f;

    /* JADX INFO: renamed from: g */
    private static final Set f180084g;

    static {
        String str = String.format(ErrorEntity.ERROR_CLASS.m157558b(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.m151743i(str, "format(this, *args)");
        Name nameM155665j = Name.m155665j(str);
        Intrinsics.m151743i(nameM155665j, "special(ErrorEntity.ERRO….format(\"unknown class\"))");
        f180080c = new ErrorClassDescriptor(nameM155665j);
        f180081d = m157577d(ErrorTypeKind.f180070x, new String[0]);
        f180082e = m157577d(ErrorTypeKind.f180065u0, new String[0]);
        ErrorPropertyDescriptor errorPropertyDescriptor = new ErrorPropertyDescriptor();
        f180083f = errorPropertyDescriptor;
        f180084g = SetsKt.m151241d(errorPropertyDescriptor);
    }

    private ErrorUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final ErrorScope m157575a(ErrorScopeKind kind, boolean z2, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        return z2 ? new ThrowingScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new ErrorScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: b */
    public static final ErrorScope m157576b(ErrorScopeKind kind, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        return m157575a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: d */
    public static final ErrorType m157577d(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        return f180078a.m157584g(kind, CollectionsKt.m151042n(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m157578m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor != null) {
            ErrorUtils errorUtils = f180078a;
            if (errorUtils.m157579n(declarationDescriptor) || errorUtils.m157579n(declarationDescriptor.mo152520b()) || declarationDescriptor == f180079b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m157579n(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor instanceof ErrorClassDescriptor;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m157580o(KotlinType kotlinType) {
        if (kotlinType == null) {
            return false;
        }
        TypeConstructor typeConstructorMo156539J0 = kotlinType.mo156539J0();
        return (typeConstructorMo156539J0 instanceof ErrorTypeConstructor) && ((ErrorTypeConstructor) typeConstructorMo156539J0).m157570f() == ErrorTypeKind.f179991A;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorType m157581c(ErrorTypeKind kind, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(typeConstructor, "typeConstructor");
        Intrinsics.m151744j(formatParams, "formatParams");
        return m157583f(kind, CollectionsKt.m151042n(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public final ErrorTypeConstructor m157582e(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        return new ErrorTypeConstructor(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public final ErrorType m157583f(ErrorTypeKind kind, List arguments, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(typeConstructor, "typeConstructor");
        Intrinsics.m151744j(formatParams, "formatParams");
        return new ErrorType(typeConstructor, m157576b(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: g */
    public final ErrorType m157584g(ErrorTypeKind kind, List arguments, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(formatParams, "formatParams");
        return m157583f(kind, arguments, m157582e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: h */
    public final ErrorClassDescriptor m157585h() {
        return f180080c;
    }

    /* JADX INFO: renamed from: i */
    public final ModuleDescriptor m157586i() {
        return f180079b;
    }

    /* JADX INFO: renamed from: j */
    public final Set m157587j() {
        return f180084g;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType m157588k() {
        return f180082e;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType m157589l() {
        return f180081d;
    }

    /* JADX INFO: renamed from: p */
    public final String m157590p(KotlinType type) {
        Intrinsics.m151744j(type, "type");
        TypeUtilsKt.m157620u(type);
        TypeConstructor typeConstructorMo156539J0 = type.mo156539J0();
        Intrinsics.m151742h(typeConstructorMo156539J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((ErrorTypeConstructor) typeConstructorMo156539J0).m157571g(0);
    }
}
