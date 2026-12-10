package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.sk */
/* JADX INFO: loaded from: classes12.dex */
public class C14071sk {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f103575a;

    public C14071sk(C14237x1 c14237x1) {
        this.f103575a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    public void m98245a() {
        this.f103575a.m98883a(EnumC14126u1.RELOAD_AD, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m98246a(int i3) {
        HashMap map = new HashMap();
        map.put("sessionDepth", Integer.valueOf(i3));
        this.f103575a.m98883a(EnumC14126u1.DESTROY_AD, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98247a(long j3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        this.f103575a.m98883a(EnumC14126u1.RELOAD_AD_SUCCESS, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98248a(long j3, int i3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        this.f103575a.m98883a(EnumC14126u1.LOAD_AD_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98249a(long j3, int i3, String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f103575a.m98883a(EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98250a(long j3, boolean z2) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        if (z2) {
            map.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        this.f103575a.m98883a(EnumC14126u1.LOAD_AD_SUCCESS, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98251a(Boolean bool, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f103575a.m98883a(bool.booleanValue() ? EnumC14126u1.AD_READY_TRUE : EnumC14126u1.AD_READY_FALSE, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98252a(boolean z2) {
        HashMap map = new HashMap();
        if (z2) {
            map.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        this.f103575a.m98883a(EnumC14126u1.LOAD_AD, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98253a(boolean z2, long j3, boolean z3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        if (z3) {
            map.put("errorCode", Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS));
            map.put("reason", "loaded ads are expired");
        }
        this.f103575a.m98883a(z2 ? EnumC14126u1.AD_AVAILABILITY_CHANGED_TRUE : EnumC14126u1.AD_AVAILABILITY_CHANGED_FALSE, map);
    }

    /* JADX INFO: renamed from: b */
    public void m98254b(int i3) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        this.f103575a.m98883a(EnumC14126u1.SKIP_RELOAD_AD, map);
    }

    /* JADX INFO: renamed from: b */
    public void m98255b(long j3, int i3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        this.f103575a.m98883a(EnumC14126u1.LOAD_AD_NO_FILL, map);
    }

    /* JADX INFO: renamed from: b */
    public void m98256b(long j3, int i3, String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f103575a.m98883a(EnumC14126u1.RELOAD_AD_FAILED_WITH_REASON, map);
    }

    /* JADX INFO: renamed from: c */
    public void m98257c(long j3, int i3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        this.f103575a.m98883a(EnumC14126u1.RELOAD_AD_NO_FILL, map);
    }
}
