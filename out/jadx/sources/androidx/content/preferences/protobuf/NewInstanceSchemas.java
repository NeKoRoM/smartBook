package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes11.dex */
final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a */
    private static final NewInstanceSchema f36998a = m29930c();

    /* JADX INFO: renamed from: b */
    private static final NewInstanceSchema f36999b = new NewInstanceSchemaLite();

    /* JADX INFO: renamed from: a */
    static NewInstanceSchema m29928a() {
        return f36998a;
    }

    /* JADX INFO: renamed from: b */
    static NewInstanceSchema m29929b() {
        return f36999b;
    }

    /* JADX INFO: renamed from: c */
    private static NewInstanceSchema m29930c() {
        try {
            return (NewInstanceSchema) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
