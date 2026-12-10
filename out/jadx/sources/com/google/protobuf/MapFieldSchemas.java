package com.google.protobuf;

/* JADX INFO: loaded from: classes14.dex */
@CheckReturnValue
final class MapFieldSchemas {

    /* JADX INFO: renamed from: a */
    private static final MapFieldSchema f93888a = m88460c();

    /* JADX INFO: renamed from: b */
    private static final MapFieldSchema f93889b = new MapFieldSchemaLite();

    /* JADX INFO: renamed from: a */
    static MapFieldSchema m88458a() {
        return f93888a;
    }

    /* JADX INFO: renamed from: b */
    static MapFieldSchema m88459b() {
        return f93889b;
    }

    /* JADX INFO: renamed from: c */
    private static MapFieldSchema m88460c() {
        try {
            return (MapFieldSchema) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
