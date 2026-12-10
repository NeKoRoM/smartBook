package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.pt */
/* JADX INFO: loaded from: classes7.dex */
public class C13924pt {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f102569a;

    public C13924pt(C14237x1 c14237x1) {
        this.f102569a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    public void m97536a() {
        this.f102569a.m98883a(EnumC14126u1.COLLECT_TOKEN, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m97537a(long j3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        this.f102569a.m98883a(EnumC14126u1.COLLECT_TOKENS_COMPLETED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m97538a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f102569a.m98883a(EnumC14126u1.COLLECT_TOKENS_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m97539a(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f102569a.m98883a(EnumC14126u1.INSTANCE_COLLECT_TOKEN, map2);
    }

    /* JADX INFO: renamed from: a */
    public void m97540a(Map<String, Object> map, long j3) {
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f102569a.m98883a(EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, map2);
    }

    /* JADX INFO: renamed from: a */
    public void m97541a(Map<String, Object> map, long j3, String str) {
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        if (!TextUtils.isEmpty(str)) {
            map2.put("reason", str);
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f102569a.m98883a(EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, map2);
    }

    /* JADX INFO: renamed from: b */
    public void m97542b(Map<String, Object> map, long j3) {
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f102569a.m98883a(EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT, map2);
    }
}
