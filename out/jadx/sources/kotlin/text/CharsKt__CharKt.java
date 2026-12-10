package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", "", "g", "(C)I", "", "j", "(C)Ljava/lang/String;", "other", "", "ignoreCase", "h", "(CCZ)Z", "i", "(C)Z", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/CharsKt")
@SourceDebugExtension
public class CharsKt__CharKt extends CharsKt__CharJVMKt {
    /* JADX INFO: renamed from: g */
    public static int m157866g(char c3) {
        int iM157861b = CharsKt__CharJVMKt.m157861b(c3, 10);
        if (iM157861b >= 0) {
            return iM157861b;
        }
        throw new IllegalArgumentException("Char " + c3 + " is not a decimal digit");
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m157867h(char c3, char c4, boolean z2) {
        if (c3 == c4) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c3);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m157868i(char c3) {
        return 55296 <= c3 && c3 < 57344;
    }

    /* JADX INFO: renamed from: j */
    public static String m157869j(char c3) {
        return _OneToManyTitlecaseMappingsKt.m158101a(c3);
    }
}
