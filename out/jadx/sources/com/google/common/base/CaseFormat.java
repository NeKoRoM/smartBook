package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CaseFormat {

    /* JADX INFO: renamed from: f */
    public static final CaseFormat f85923f;

    /* JADX INFO: renamed from: g */
    public static final CaseFormat f85924g;

    /* JADX INFO: renamed from: h */
    public static final CaseFormat f85925h;

    /* JADX INFO: renamed from: i */
    public static final CaseFormat f85926i;

    /* JADX INFO: renamed from: b */
    private final CharMatcher f85928b;

    /* JADX INFO: renamed from: c */
    private final String f85929c;

    /* JADX INFO: renamed from: d */
    public static final CaseFormat f85922d = new CaseFormat("LOWER_HYPHEN", 0, CharMatcher.m79189k('-'), "-") { // from class: com.google.common.base.CaseFormat.1
        @Override // com.google.common.base.CaseFormat
        /* JADX INFO: renamed from: c */
        String mo79176c(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.f85923f) {
                return str.replace('-', '_');
            }
            return caseFormat == CaseFormat.f85926i ? Ascii.m79171g(str.replace('-', '_')) : super.mo79176c(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        /* JADX INFO: renamed from: g */
        String mo79178g(String str) {
            return Ascii.m79169e(str);
        }
    };

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ CaseFormat[] f85927j = m79173a();

    /* JADX INFO: loaded from: classes3.dex */
    private static final class StringConverter extends Converter<String, String> implements Serializable {

        /* JADX INFO: renamed from: c */
        private final CaseFormat f85930c;

        /* JADX INFO: renamed from: d */
        private final CaseFormat f85931d;

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) obj;
            return this.f85930c.equals(stringConverter.f85930c) && this.f85931d.equals(stringConverter.f85931d);
        }

        public int hashCode() {
            return this.f85930c.hashCode() ^ this.f85931d.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(String str) {
            return this.f85931d.m79179i(this.f85930c, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public String mo79181e(String str) {
            return this.f85930c.m79179i(this.f85931d, str);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85930c);
            String strValueOf2 = String.valueOf(this.f85931d);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 14 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(".converterTo(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    static {
        String str = "_";
        f85923f = new CaseFormat("LOWER_UNDERSCORE", 1, CharMatcher.m79189k('_'), str) { // from class: com.google.common.base.CaseFormat.2
            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: c */
            String mo79176c(CaseFormat caseFormat, String str2) {
                if (caseFormat == CaseFormat.f85922d) {
                    return str2.replace('_', '-');
                }
                return caseFormat == CaseFormat.f85926i ? Ascii.m79171g(str2) : super.mo79176c(caseFormat, str2);
            }

            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: g */
            String mo79178g(String str2) {
                return Ascii.m79169e(str2);
            }
        };
        String str2 = "";
        f85924g = new CaseFormat("LOWER_CAMEL", 2, CharMatcher.m79188h('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.3
            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: e */
            String mo79177e(String str3) {
                return Ascii.m79169e(str3);
            }

            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: g */
            String mo79178g(String str3) {
                return CaseFormat.m79175d(str3);
            }
        };
        f85925h = new CaseFormat("UPPER_CAMEL", 3, CharMatcher.m79188h('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.4
            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: g */
            String mo79178g(String str3) {
                return CaseFormat.m79175d(str3);
            }
        };
        f85926i = new CaseFormat("UPPER_UNDERSCORE", 4, CharMatcher.m79189k('_'), str) { // from class: com.google.common.base.CaseFormat.5
            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: c */
            String mo79176c(CaseFormat caseFormat, String str3) {
                if (caseFormat == CaseFormat.f85922d) {
                    return Ascii.m79169e(str3.replace('_', '-'));
                }
                return caseFormat == CaseFormat.f85923f ? Ascii.m79169e(str3) : super.mo79176c(caseFormat, str3);
            }

            @Override // com.google.common.base.CaseFormat
            /* JADX INFO: renamed from: g */
            String mo79178g(String str3) {
                return Ascii.m79171g(str3);
            }
        };
    }

    private CaseFormat(String str, int i3, CharMatcher charMatcher, String str2) {
        super(str, i3);
        this.f85928b = charMatcher;
        this.f85929c = str2;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ CaseFormat[] m79173a() {
        return new CaseFormat[]{f85922d, f85923f, f85924g, f85925h, f85926i};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static String m79175d(String str) {
        if (str.isEmpty()) {
            return str;
        }
        char cM79170f = Ascii.m79170f(str.charAt(0));
        String strM79169e = Ascii.m79169e(str.substring(1));
        StringBuilder sb = new StringBuilder(String.valueOf(strM79169e).length() + 1);
        sb.append(cM79170f);
        sb.append(strM79169e);
        return sb.toString();
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) f85927j.clone();
    }

    /* JADX INFO: renamed from: c */
    String mo79176c(CaseFormat caseFormat, String str) {
        StringBuilder sb = null;
        int length = 0;
        int iMo79201j = -1;
        while (true) {
            iMo79201j = this.f85928b.mo79201j(str, iMo79201j + 1);
            if (iMo79201j == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(str.length() + (caseFormat.f85929c.length() * 4));
                sb.append(caseFormat.mo79177e(str.substring(length, iMo79201j)));
            } else {
                java.util.Objects.requireNonNull(sb);
                sb.append(caseFormat.mo79178g(str.substring(length, iMo79201j)));
            }
            sb.append(caseFormat.f85929c);
            length = this.f85929c.length() + iMo79201j;
        }
        if (length == 0) {
            return caseFormat.mo79177e(str);
        }
        java.util.Objects.requireNonNull(sb);
        sb.append(caseFormat.mo79178g(str.substring(length)));
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    String mo79177e(String str) {
        return mo79178g(str);
    }

    /* JADX INFO: renamed from: g */
    abstract String mo79178g(String str);

    /* JADX INFO: renamed from: i */
    public final String m79179i(CaseFormat caseFormat, String str) {
        Preconditions.m79303q(caseFormat);
        Preconditions.m79303q(str);
        return caseFormat == this ? str : mo79176c(caseFormat, str);
    }
}
