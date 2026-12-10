package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class FqNamesUtilKt {

    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f178765a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f178765a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m155654a(FqName fqName, Map values) {
        Object next;
        Intrinsics.m151744j(fqName, "<this>");
        Intrinsics.m151744j(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : values.entrySet()) {
            FqName fqName2 = (FqName) entry.getKey();
            if (Intrinsics.m151739e(fqName, fqName2) || m155655b(fqName, fqName2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = m155660g((FqName) ((Map.Entry) next).getKey(), fqName).m155631b().length();
                do {
                    Object next2 = it.next();
                    int length2 = m155660g((FqName) ((Map.Entry) next2).getKey(), fqName).m155631b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m155655b(FqName fqName, FqName packageName) {
        Intrinsics.m151744j(fqName, "<this>");
        Intrinsics.m151744j(packageName, "packageName");
        return Intrinsics.m151739e(m155659f(fqName), packageName);
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m155656c(String str, String str2) {
        return StringsKt.m157971R(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m155657d(FqName fqName, FqName packageName) {
        Intrinsics.m151744j(fqName, "<this>");
        Intrinsics.m151744j(packageName, "packageName");
        if (Intrinsics.m151739e(fqName, packageName) || packageName.m155633d()) {
            return true;
        }
        String strM155631b = fqName.m155631b();
        Intrinsics.m151743i(strM155631b, "this.asString()");
        String strM155631b2 = packageName.m155631b();
        Intrinsics.m151743i(strM155631b2, "packageName.asString()");
        return m155656c(strM155631b, strM155631b2);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m155658e(String str) {
        if (str == null) {
            return false;
        }
        State state = State.BEGINNING;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            int i4 = WhenMappings.f178765a[state.ordinal()];
            if (i4 == 1 || i4 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                state = State.MIDDLE;
            } else if (i4 != 3) {
                continue;
            } else if (cCharAt == '.') {
                state = State.AFTER_DOT;
            } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                return false;
            }
        }
        return state != State.AFTER_DOT;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m155659f(FqName fqName) {
        Intrinsics.m151744j(fqName, "<this>");
        if (fqName.m155633d()) {
            return null;
        }
        return fqName.m155634e();
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m155660g(FqName fqName, FqName prefix) {
        Intrinsics.m151744j(fqName, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        if (!m155657d(fqName, prefix) || prefix.m155633d()) {
            return fqName;
        }
        if (Intrinsics.m151739e(fqName, prefix)) {
            FqName ROOT = FqName.f178755c;
            Intrinsics.m151743i(ROOT, "ROOT");
            return ROOT;
        }
        String strM155631b = fqName.m155631b();
        Intrinsics.m151743i(strM155631b, "asString()");
        String strSubstring = strM155631b.substring(prefix.m155631b().length() + 1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
        return new FqName(strSubstring);
    }
}
