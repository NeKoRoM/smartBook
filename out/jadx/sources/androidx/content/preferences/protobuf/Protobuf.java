package androidx.content.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
final class Protobuf {

    /* JADX INFO: renamed from: c */
    private static final Protobuf f37014c = new Protobuf();

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f37016b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final SchemaFactory f37015a = new ManifestSchemaFactory();

    private Protobuf() {
    }

    /* JADX INFO: renamed from: a */
    public static Protobuf m29937a() {
        return f37014c;
    }

    /* JADX INFO: renamed from: b */
    public void m29938b(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        m29941e(obj).mo29920b(obj, reader, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: c */
    public Schema m29939c(Class cls, Schema schema) {
        Internal.m29748b(cls, "messageType");
        Internal.m29748b(schema, "schema");
        return (Schema) this.f37016b.putIfAbsent(cls, schema);
    }

    /* JADX INFO: renamed from: d */
    public Schema m29940d(Class cls) {
        Internal.m29748b(cls, "messageType");
        Schema schema = (Schema) this.f37016b.get(cls);
        if (schema != null) {
            return schema;
        }
        Schema schemaCreateSchema = this.f37015a.createSchema(cls);
        Schema schemaM29939c = m29939c(cls, schemaCreateSchema);
        return schemaM29939c != null ? schemaM29939c : schemaCreateSchema;
    }

    /* JADX INFO: renamed from: e */
    public Schema m29941e(Object obj) {
        return m29940d(obj.getClass());
    }

    /* JADX INFO: renamed from: f */
    public void m29942f(Object obj, Writer writer) {
        m29941e(obj).mo29919a(obj, writer);
    }
}
