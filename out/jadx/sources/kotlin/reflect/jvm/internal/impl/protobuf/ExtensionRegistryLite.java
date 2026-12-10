package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes12.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b */
    private static final ExtensionRegistryLite f178912b = new ExtensionRegistryLite(true);

    /* JADX INFO: renamed from: a */
    private final Map f178913a;

    private static final class ObjectIntPair {

        /* JADX INFO: renamed from: a */
        private final Object f178914a;

        /* JADX INFO: renamed from: b */
        private final int f178915b;

        ObjectIntPair(Object obj, int i3) {
            this.f178914a = obj;
            this.f178915b = i3;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ObjectIntPair)) {
                return false;
            }
            ObjectIntPair objectIntPair = (ObjectIntPair) obj;
            return this.f178914a == objectIntPair.f178914a && this.f178915b == objectIntPair.f178915b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f178914a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f178915b;
        }
    }

    ExtensionRegistryLite() {
        this.f178913a = new HashMap();
    }

    private ExtensionRegistryLite(boolean z2) {
        this.f178913a = Collections.emptyMap();
    }

    /* JADX INFO: renamed from: c */
    public static ExtensionRegistryLite m155883c() {
        return f178912b;
    }

    /* JADX INFO: renamed from: d */
    public static ExtensionRegistryLite m155884d() {
        return new ExtensionRegistryLite();
    }

    /* JADX INFO: renamed from: a */
    public final void m155885a(GeneratedMessageLite.GeneratedExtension generatedExtension) {
        this.f178913a.put(new ObjectIntPair(generatedExtension.m155941b(), generatedExtension.m155943d()), generatedExtension);
    }

    /* JADX INFO: renamed from: b */
    public GeneratedMessageLite.GeneratedExtension m155886b(MessageLite messageLite, int i3) {
        return (GeneratedMessageLite.GeneratedExtension) this.f178913a.get(new ObjectIntPair(messageLite, i3));
    }
}
