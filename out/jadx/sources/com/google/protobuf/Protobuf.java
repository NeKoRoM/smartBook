package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class Protobuf {

    /* JADX INFO: renamed from: c */
    private static final Protobuf f93926c = new Protobuf();

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f93928b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final SchemaFactory f93927a = new ManifestSchemaFactory();

    private Protobuf() {
    }

    /* JADX INFO: renamed from: a */
    public static Protobuf m88553a() {
        return f93926c;
    }

    /* JADX INFO: renamed from: b */
    public Schema m88554b(Class cls, Schema schema) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(schema, "schema");
        return (Schema) this.f93928b.putIfAbsent(cls, schema);
    }

    /* JADX INFO: renamed from: c */
    public Schema m88555c(Class cls) {
        Internal.checkNotNull(cls, "messageType");
        Schema schema = (Schema) this.f93928b.get(cls);
        if (schema != null) {
            return schema;
        }
        Schema schemaCreateSchema = this.f93927a.createSchema(cls);
        Schema schemaM88554b = m88554b(cls, schemaCreateSchema);
        return schemaM88554b != null ? schemaM88554b : schemaCreateSchema;
    }

    /* JADX INFO: renamed from: d */
    public Schema m88556d(Object obj) {
        return m88555c(obj.getClass());
    }

    /* JADX INFO: renamed from: e */
    public void m88557e(Object obj, Writer writer) {
        m88556d(obj).mo88537a(obj, writer);
    }
}
