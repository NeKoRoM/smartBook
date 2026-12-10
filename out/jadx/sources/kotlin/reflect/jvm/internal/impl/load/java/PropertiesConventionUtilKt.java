package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PropertiesConventionUtilKt {
    /* JADX INFO: renamed from: a */
    public static final List m153465a(Name name) {
        Intrinsics.m151744j(name, "name");
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        if (JvmAbi.m153440c(strM155666b)) {
            return CollectionsKt.m151046r(m153466b(name));
        }
        return JvmAbi.m153441d(strM155666b) ? m153470f(name) : BuiltinSpecialProperties.f177306a.m153367b(name);
    }

    /* JADX INFO: renamed from: b */
    public static final Name m153466b(Name methodName) {
        Intrinsics.m151744j(methodName, "methodName");
        Name nameM153469e = m153469e(methodName, "get", false, null, 12, null);
        return nameM153469e == null ? m153469e(methodName, "is", false, null, 8, null) : nameM153469e;
    }

    /* JADX INFO: renamed from: c */
    public static final Name m153467c(Name methodName, boolean z2) {
        Intrinsics.m151744j(methodName, "methodName");
        return m153469e(methodName, "set", false, z2 ? "is" : null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    private static final Name m153468d(Name name, String str, boolean z2, String str2) {
        if (name.m155669h()) {
            return null;
        }
        String strM155668d = name.m155668d();
        Intrinsics.m151743i(strM155668d, "methodName.identifier");
        if (!StringsKt.m157971R(strM155668d, str, false, 2, null) || strM155668d.length() == str.length()) {
            return null;
        }
        char cCharAt = strM155668d.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Name.m155663g(str2 + StringsKt.m157984D0(strM155668d, str));
        }
        if (!z2) {
            return name;
        }
        String strM157689c = CapitalizeDecapitalizeKt.m157689c(StringsKt.m157984D0(strM155668d, str), true);
        if (Name.m155664i(strM157689c)) {
            return Name.m155663g(strM157689c);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ Name m153469e(Name name, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return m153468d(name, str, z2, str2);
    }

    /* JADX INFO: renamed from: f */
    public static final List m153470f(Name methodName) {
        Intrinsics.m151744j(methodName, "methodName");
        return CollectionsKt.m151047s(m153467c(methodName, false), m153467c(methodName, true));
    }
}
