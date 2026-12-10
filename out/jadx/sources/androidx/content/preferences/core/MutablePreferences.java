package androidx.content.preferences.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u001c\u001a\u00020\n2\u001a\u0010\u001b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\"\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u001e\u0010\u0011J\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\fJ\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R*\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b*\u0010\u0014R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,¨\u0006."}, m150671d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "Landroidx/datastore/preferences/core/Preferences;", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "preferencesMap", "", "startFrozen", "<init>", "(Ljava/util/Map;Z)V", "", "e", "()V", "g", RequestConfiguration.MAX_AD_CONTENT_RATING_T, C14170v8.h.f104159W, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/datastore/preferences/core/Preferences$Key;)Ljava/lang/Object;", "", "a", "()Ljava/util/Map;", "value", "j", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)V", CampaignEx.JSON_KEY_AD_K, "", "Landroidx/datastore/preferences/core/Preferences$Pair;", "pairs", "h", "([Landroidx/datastore/preferences/core/Preferences$Pair;)V", "i", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getPreferencesMap$datastore_preferences_core", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frozen", "datastore-preferences-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class MutablePreferences extends Preferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map preferencesMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicBoolean frozen;

    public MutablePreferences(Map preferencesMap, boolean z2) {
        Intrinsics.m151744j(preferencesMap, "preferencesMap");
        this.preferencesMap = preferencesMap;
        this.frozen = new AtomicBoolean(z2);
    }

    public /* synthetic */ MutablePreferences(Map map, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new LinkedHashMap() : map, (i3 & 2) != 0 ? true : z2);
    }

    @Override // androidx.content.preferences.core.Preferences
    /* JADX INFO: renamed from: a */
    public Map mo29080a() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.preferencesMap);
        Intrinsics.m151743i(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
        return mapUnmodifiableMap;
    }

    @Override // androidx.content.preferences.core.Preferences
    /* JADX INFO: renamed from: b */
    public Object mo29081b(Preferences.Key key) {
        Intrinsics.m151744j(key, "key");
        return this.preferencesMap.get(key);
    }

    /* JADX INFO: renamed from: e */
    public final void m29082e() {
        if (this.frozen.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public boolean equals(Object other) {
        if (other instanceof MutablePreferences) {
            return Intrinsics.m151739e(this.preferencesMap, ((MutablePreferences) other).preferencesMap);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m29083f() {
        m29082e();
        this.preferencesMap.clear();
    }

    /* JADX INFO: renamed from: g */
    public final void m29084g() {
        this.frozen.set(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m29085h(Preferences.Pair... pairs) {
        Intrinsics.m151744j(pairs, "pairs");
        m29082e();
        for (Preferences.Pair pair : pairs) {
            m29088k(pair.getCom.ironsource.v8.h.W java.lang.String(), pair.getValue());
        }
    }

    public int hashCode() {
        return this.preferencesMap.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final Object m29086i(Preferences.Key key) {
        Intrinsics.m151744j(key, "key");
        m29082e();
        return this.preferencesMap.remove(key);
    }

    /* JADX INFO: renamed from: j */
    public final void m29087j(Preferences.Key key, Object value) {
        Intrinsics.m151744j(key, "key");
        m29088k(key, value);
    }

    /* JADX INFO: renamed from: k */
    public final void m29088k(Preferences.Key key, Object value) {
        Intrinsics.m151744j(key, "key");
        m29082e();
        if (value == null) {
            m29086i(key);
            return;
        }
        if (!(value instanceof Set)) {
            this.preferencesMap.put(key, value);
            return;
        }
        Map map = this.preferencesMap;
        Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.m151147t1((Iterable) value));
        Intrinsics.m151743i(setUnmodifiableSet, "unmodifiableSet(value.toSet())");
        map.put(key, setUnmodifiableSet);
    }

    public String toString() {
        return CollectionsKt.m151091E0(this.preferencesMap.entrySet(), ",\n", "{\n", "\n}", 0, null, new Function1<Map.Entry<Preferences.Key<?>, Object>, CharSequence>() { // from class: androidx.datastore.preferences.core.MutablePreferences.toString.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Map.Entry entry) {
                Intrinsics.m151744j(entry, "entry");
                return "  " + ((Preferences.Key) entry.getKey()).getName() + " = " + entry.getValue();
            }
        }, 24, null);
    }
}
