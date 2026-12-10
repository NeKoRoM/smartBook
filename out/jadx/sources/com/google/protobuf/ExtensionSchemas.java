package com.google.protobuf;

/* JADX INFO: loaded from: classes10.dex */
@CheckReturnValue
final class ExtensionSchemas {

    /* JADX INFO: renamed from: a */
    private static final ExtensionSchema f93800a = new ExtensionSchemaLite();

    /* JADX INFO: renamed from: b */
    private static final ExtensionSchema f93801b = m88328c();

    /* JADX INFO: renamed from: a */
    static ExtensionSchema m88326a() {
        ExtensionSchema extensionSchema = f93801b;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    static ExtensionSchema m88327b() {
        return f93800a;
    }

    /* JADX INFO: renamed from: c */
    private static ExtensionSchema m88328c() {
        try {
            return (ExtensionSchema) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
