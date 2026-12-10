package dagger.internal;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {

    /* JADX INFO: renamed from: a */
    private final Map f162382a;

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class Builder<K, V, V2> {

        /* JADX INFO: renamed from: a */
        final LinkedHashMap f162383a;

        Builder(int i3) {
            this.f162383a = DaggerCollections.m143794c(i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        Builder m143791a(Object obj, Provider provider) {
            this.f162383a.put(Preconditions.m143818c(obj, C14170v8.h.f104159W), Preconditions.m143818c(provider, IronSourceConstants.EVENTS_PROVIDER));
            return this;
        }
    }

    AbstractMapFactory(Map map) {
        this.f162382a = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    final Map m143790a() {
        return this.f162382a;
    }
}
