package androidx.content.preferences.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
final class FieldInfo implements Comparable<FieldInfo> {

    /* JADX INFO: renamed from: b */
    private final Field f36778b;

    /* JADX INFO: renamed from: c */
    private final FieldType f36779c;

    /* JADX INFO: renamed from: d */
    private final Class f36780d;

    /* JADX INFO: renamed from: f */
    private final int f36781f;

    /* JADX INFO: renamed from: g */
    private final Field f36782g;

    /* JADX INFO: renamed from: h */
    private final int f36783h;

    /* JADX INFO: renamed from: i */
    private final boolean f36784i;

    /* JADX INFO: renamed from: j */
    private final boolean f36785j;

    /* JADX INFO: renamed from: k */
    private final OneofInfo f36786k;

    /* JADX INFO: renamed from: l */
    private final Field f36787l;

    /* JADX INFO: renamed from: m */
    private final Class f36788m;

    /* JADX INFO: renamed from: n */
    private final Object f36789n;

    /* JADX INFO: renamed from: o */
    private final Internal.EnumVerifier f36790o;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.FieldInfo$1 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C22061 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36791a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f36791a = iArr;
            try {
                iArr[FieldType.f36843q.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36791a[FieldType.f36851y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36791a[FieldType.f36807I.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36791a[FieldType.f36829e0.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class Builder {
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FieldInfo fieldInfo) {
        return this.f36781f - fieldInfo.f36781f;
    }

    /* JADX INFO: renamed from: b */
    public Field m29644b() {
        return this.f36787l;
    }

    /* JADX INFO: renamed from: c */
    public Internal.EnumVerifier m29645c() {
        return this.f36790o;
    }

    /* JADX INFO: renamed from: d */
    public Field m29646d() {
        return this.f36778b;
    }

    /* JADX INFO: renamed from: e */
    public int m29647e() {
        return this.f36781f;
    }

    /* JADX INFO: renamed from: g */
    public Object m29648g() {
        return this.f36789n;
    }

    /* JADX INFO: renamed from: h */
    public Class m29649h() {
        int i3 = C22061.f36791a[this.f36779c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            Field field = this.f36778b;
            return field != null ? field.getType() : this.f36788m;
        }
        if (i3 == 3 || i3 == 4) {
            return this.f36780d;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public OneofInfo m29650i() {
        return this.f36786k;
    }

    /* JADX INFO: renamed from: j */
    public Field m29651j() {
        return this.f36782g;
    }

    /* JADX INFO: renamed from: k */
    public int m29652k() {
        return this.f36783h;
    }

    /* JADX INFO: renamed from: l */
    public FieldType m29653l() {
        return this.f36779c;
    }

    /* JADX INFO: renamed from: m */
    public boolean m29654m() {
        return this.f36785j;
    }

    /* JADX INFO: renamed from: n */
    public boolean m29655n() {
        return this.f36784i;
    }
}
