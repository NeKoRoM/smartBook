package kotlin.reflect.jvm.internal.impl.name;

/* JADX INFO: loaded from: classes13.dex */
public final class Name implements Comparable<Name> {

    /* JADX INFO: renamed from: b */
    private final String f178766b;

    /* JADX INFO: renamed from: c */
    private final boolean f178767c;

    private Name(String str, boolean z2) {
        if (str == null) {
            m155661a(0);
        }
        this.f178766b = str;
        this.f178767c = z2;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m155661a(int i3) {
        String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? 2 : 3];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i3 == 1) {
            objArr[1] = "asString";
        } else if (i3 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i3 == 3 || i3 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "special";
                break;
            case 8:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: e */
    public static Name m155662e(String str) {
        if (str == null) {
            m155661a(8);
        }
        return str.startsWith("<") ? m155665j(str) : m155663g(str);
    }

    /* JADX INFO: renamed from: g */
    public static Name m155663g(String str) {
        if (str == null) {
            m155661a(5);
        }
        return new Name(str, false);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m155664i(String str) {
        if (str == null) {
            m155661a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static Name m155665j(String str) {
        if (str == null) {
            m155661a(7);
        }
        if (str.startsWith("<")) {
            return new Name(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    /* JADX INFO: renamed from: b */
    public String m155666b() {
        String str = this.f178766b;
        if (str == null) {
            m155661a(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(Name name) {
        return this.f178766b.compareTo(name.f178766b);
    }

    /* JADX INFO: renamed from: d */
    public String m155668d() {
        if (this.f178767c) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM155666b = m155666b();
        if (strM155666b == null) {
            m155661a(2);
        }
        return strM155666b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name)) {
            return false;
        }
        Name name = (Name) obj;
        return this.f178767c == name.f178767c && this.f178766b.equals(name.f178766b);
    }

    /* JADX INFO: renamed from: h */
    public boolean m155669h() {
        return this.f178767c;
    }

    public int hashCode() {
        return (this.f178766b.hashCode() * 31) + (this.f178767c ? 1 : 0);
    }

    public String toString() {
        return this.f178766b;
    }
}
