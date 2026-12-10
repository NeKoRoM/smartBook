package com.p346my.tracker.personalize;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PersonalizePlacementsRequest extends PersonalizeRequest<List<PersonalizePlacement>> {

    /* JADX INFO: renamed from: a */
    private final Map<String, List<String>> f130362a = m119132d();
    public final Map<String, String> customParams;
    public final List<String> placements;
    public final boolean reset;
    public final String userId;

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class Builder<T extends PersonalizePlacementsRequest> {

        /* JADX INFO: renamed from: a */
        final String f130363a;

        /* JADX INFO: renamed from: b */
        List<String> f130364b;

        /* JADX INFO: renamed from: c */
        Map<String, String> f130365c;

        /* JADX INFO: renamed from: d */
        boolean f130366d = true;

        Builder(String str) {
            this.f130363a = str;
        }

        public abstract T build();

        public Builder<T> withCustomParams(Map<String, String> map) {
            if (map != null) {
                this.f130365c = new HashMap(map);
            } else {
                this.f130365c = null;
            }
            return this;
        }

        public Builder<T> withPlacements(List<String> list) {
            if (list != null) {
                this.f130364b = new ArrayList(list);
            } else {
                this.f130364b = null;
            }
            return this;
        }

        public Builder<T> withReset(boolean z2) {
            this.f130366d = z2;
            return this;
        }
    }

    PersonalizePlacementsRequest(List<String> list, String str, boolean z2, Map<String, String> map) {
        this.placements = list;
        this.userId = str;
        this.reset = z2;
        this.customParams = map;
    }

    /* JADX INFO: renamed from: d */
    private Map<String, List<String>> m119132d() {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.customParams;
        if (map2 != null && !map2.isEmpty()) {
            this.customParams.remove("custom_user_id");
            this.customParams.remove("placement_ids");
            this.customParams.remove("reset");
            this.customParams.remove("flat");
            for (Map.Entry<String, String> entry : this.customParams.entrySet()) {
                map.put(entry.getKey(), Collections.singletonList(entry.getValue()));
            }
        }
        List<String> list = this.placements;
        if (list != null && !list.isEmpty()) {
            map.put("placement_ids", this.placements);
        }
        if (!TextUtils.isEmpty(this.userId)) {
            map.put("custom_user_id", Collections.singletonList(this.userId));
        }
        map.put("reset", Collections.singletonList(this.reset ? "1" : "0"));
        map.put("flat", Collections.singletonList("1"));
        return map;
    }

    @Override // com.p346my.tracker.personalize.PersonalizeRequest
    /* JADX INFO: renamed from: b */
    final Map<String, List<String>> mo119133b() {
        return this.f130362a;
    }

    @Override // com.p346my.tracker.personalize.PersonalizeRequest
    /* JADX INFO: renamed from: c */
    final AbstractC18280b<List<PersonalizePlacement>> mo119134c() {
        return new C18282d();
    }
}
