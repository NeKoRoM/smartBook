package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum Syntax implements Internal.EnumLite {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: g */
    private static final Internal.EnumLiteMap f37079g = new Internal.EnumLiteMap<Syntax>() { // from class: androidx.datastore.preferences.protobuf.Syntax.1
        @Override // androidx.datastore.preferences.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Syntax findValueByNumber(int i3) {
            return Syntax.m30051a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f37081b;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SyntaxVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f37082a = new SyntaxVerifier();

        private SyntaxVerifier() {
        }

        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return Syntax.m30051a(i3) != null;
        }
    }

    Syntax(int i3) {
        this.f37081b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static Syntax m30051a(int i3) {
        if (i3 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i3 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f37081b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
