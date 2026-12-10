package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class RenderingUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m156298a(FqNameUnsafe fqNameUnsafe) {
        Intrinsics.m151744j(fqNameUnsafe, "<this>");
        List listM155648h = fqNameUnsafe.m155648h();
        Intrinsics.m151743i(listM155648h, "pathSegments()");
        return m156300c(listM155648h);
    }

    /* JADX INFO: renamed from: b */
    public static final String m156299b(Name name) {
        Intrinsics.m151744j(name, "<this>");
        if (!m156302e(name)) {
            String strM155666b = name.m155666b();
            Intrinsics.m151743i(strM155666b, "asString()");
            return strM155666b;
        }
        StringBuilder sb = new StringBuilder();
        String strM155666b2 = name.m155666b();
        Intrinsics.m151743i(strM155666b2, "asString()");
        sb.append('`' + strM155666b2);
        sb.append('`');
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m156300c(List pathSegments) {
        Intrinsics.m151744j(pathSegments, "pathSegments");
        StringBuilder sb = new StringBuilder();
        Iterator it = pathSegments.iterator();
        while (it.hasNext()) {
            Name name = (Name) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(m156299b(name));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static final String m156301d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.m151744j(lowerRendered, "lowerRendered");
        Intrinsics.m151744j(lowerPrefix, "lowerPrefix");
        Intrinsics.m151744j(upperRendered, "upperRendered");
        Intrinsics.m151744j(upperPrefix, "upperPrefix");
        Intrinsics.m151744j(foldedPrefix, "foldedPrefix");
        if (StringsKt.m157971R(lowerRendered, lowerPrefix, false, 2, null) && StringsKt.m157971R(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.m151743i(strSubstring2, "this as java.lang.String).substring(startIndex)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics.m151739e(strSubstring, strSubstring2)) {
                return str;
            }
            if (m156303f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m156302e(Name name) {
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "asString()");
        if (!KeywordStringsGenerated.f179157a.contains(strM155666b)) {
            for (int i3 = 0; i3 < strM155666b.length(); i3++) {
                char cCharAt = strM155666b.charAt(i3);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003e  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003e, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public static final boolean m156303f(String lower, String upper) {
        Intrinsics.m151744j(lower, "lower");
        Intrinsics.m151744j(upper, "upper");
        if (!Intrinsics.m151739e(lower, StringsKt.m157963J(upper, "?", "", false, 4, null))) {
            if (StringsKt.m157980z(upper, "?", false, 2, null)) {
                if (!Intrinsics.m151739e(lower + '?', upper)) {
                    if (Intrinsics.m151739e('(' + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (Intrinsics.m151739e('(' + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
