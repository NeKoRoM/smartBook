package com.google.protobuf;

/* JADX INFO: loaded from: classes14.dex */
final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a */
    static final Class f93795a = m88314e();

    /* JADX INFO: renamed from: a */
    public static ExtensionRegistryLite m88310a() {
        ExtensionRegistryLite extensionRegistryLiteM88312c = m88312c("newInstance");
        return extensionRegistryLiteM88312c != null ? extensionRegistryLiteM88312c : new ExtensionRegistryLite();
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionRegistryLite m88311b() {
        ExtensionRegistryLite extensionRegistryLiteM88312c = m88312c("getEmptyRegistry");
        return extensionRegistryLiteM88312c != null ? extensionRegistryLiteM88312c : ExtensionRegistryLite.EMPTY_REGISTRY_LITE;
    }

    /* JADX INFO: renamed from: c */
    private static final ExtensionRegistryLite m88312c(String str) {
        Class cls = f93795a;
        if (cls == null) {
            return null;
        }
        try {
            return (ExtensionRegistryLite) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    static boolean m88313d(ExtensionRegistryLite extensionRegistryLite) {
        Class cls = f93795a;
        return cls != null && cls.isAssignableFrom(extensionRegistryLite.getClass());
    }

    /* JADX INFO: renamed from: e */
    static Class m88314e() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
