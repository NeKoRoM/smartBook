package com.google.protobuf;

/* JADX INFO: loaded from: classes12.dex */
@CheckReturnValue
final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a */
    private static final NewInstanceSchema f93917a = m88547c();

    /* JADX INFO: renamed from: b */
    private static final NewInstanceSchema f93918b = new NewInstanceSchemaLite();

    /* JADX INFO: renamed from: a */
    static NewInstanceSchema m88545a() {
        return f93917a;
    }

    /* JADX INFO: renamed from: b */
    static NewInstanceSchema m88546b() {
        return f93918b;
    }

    /* JADX INFO: renamed from: c */
    private static NewInstanceSchema m88547c() {
        try {
            return (NewInstanceSchema) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
