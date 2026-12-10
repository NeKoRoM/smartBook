package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes9.dex */
final class MapFieldSchemas {

    /* JADX INFO: renamed from: a */
    private static final MapFieldSchema f36970a = m29854c();

    /* JADX INFO: renamed from: b */
    private static final MapFieldSchema f36971b = new MapFieldSchemaLite();

    /* JADX INFO: renamed from: a */
    static MapFieldSchema m29852a() {
        return f36970a;
    }

    /* JADX INFO: renamed from: b */
    static MapFieldSchema m29853b() {
        return f36971b;
    }

    /* JADX INFO: renamed from: c */
    private static MapFieldSchema m29854c() {
        try {
            return (MapFieldSchema) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
