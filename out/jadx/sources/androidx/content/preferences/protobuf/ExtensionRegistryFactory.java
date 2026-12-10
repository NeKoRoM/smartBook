package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes12.dex */
final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a */
    static final Class f36733a = m29621c();

    /* JADX INFO: renamed from: a */
    public static ExtensionRegistryLite m29619a() {
        if (f36733a != null) {
            try {
                return m29620b("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return ExtensionRegistryLite.f36737e;
    }

    /* JADX INFO: renamed from: b */
    private static final ExtensionRegistryLite m29620b(String str) {
        return (ExtensionRegistryLite) f36733a.getDeclaredMethod(str, null).invoke(null, null);
    }

    /* JADX INFO: renamed from: c */
    static Class m29621c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
