package androidx.content.preferences.protobuf;

import java.util.Collections;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes4.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b */
    private static boolean f36734b = true;

    /* JADX INFO: renamed from: d */
    private static volatile ExtensionRegistryLite f36736d;

    /* JADX INFO: renamed from: a */
    private final Map f36738a = Collections.emptyMap();

    /* JADX INFO: renamed from: c */
    private static final Class f36735c = m29623c();

    /* JADX INFO: renamed from: e */
    static final ExtensionRegistryLite f36737e = new ExtensionRegistryLite(true);

    /* JADX INFO: loaded from: classes14.dex */
    private static final class ObjectIntPair {

        /* JADX INFO: renamed from: a */
        private final Object f36739a;

        /* JADX INFO: renamed from: b */
        private final int f36740b;

        ObjectIntPair(Object obj, int i3) {
            this.f36739a = obj;
            this.f36740b = i3;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ObjectIntPair)) {
                return false;
            }
            ObjectIntPair objectIntPair = (ObjectIntPair) obj;
            return this.f36739a == objectIntPair.f36739a && this.f36740b == objectIntPair.f36740b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f36739a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f36740b;
        }
    }

    ExtensionRegistryLite(boolean z2) {
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionRegistryLite m29622b() {
        ExtensionRegistryLite extensionRegistryLiteM29619a = f36736d;
        if (extensionRegistryLiteM29619a == null) {
            synchronized (ExtensionRegistryLite.class) {
                try {
                    extensionRegistryLiteM29619a = f36736d;
                    if (extensionRegistryLiteM29619a == null) {
                        extensionRegistryLiteM29619a = f36734b ? ExtensionRegistryFactory.m29619a() : f36737e;
                        f36736d = extensionRegistryLiteM29619a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return extensionRegistryLiteM29619a;
    }

    /* JADX INFO: renamed from: c */
    static Class m29623c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public GeneratedMessageLite.GeneratedExtension m29624a(MessageLite messageLite, int i3) {
        return (GeneratedMessageLite.GeneratedExtension) this.f36738a.get(new ObjectIntPair(messageLite, i3));
    }
}
