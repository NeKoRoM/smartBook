package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes10.dex */
final class ExtensionSchemas {

    /* JADX INFO: renamed from: a */
    private static final ExtensionSchema f36742a = new ExtensionSchemaLite();

    /* JADX INFO: renamed from: b */
    private static final ExtensionSchema f36743b = m29637c();

    /* JADX INFO: renamed from: a */
    static ExtensionSchema m29635a() {
        ExtensionSchema extensionSchema = f36743b;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    static ExtensionSchema m29636b() {
        return f36742a;
    }

    /* JADX INFO: renamed from: c */
    private static ExtensionSchema m29637c() {
        try {
            return (ExtensionSchema) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
