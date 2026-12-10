package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.k4 */
/* JADX INFO: loaded from: classes3.dex */
public class C13650k4 {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f100903a;

    public C13650k4(C14237x1 c14237x1) {
        this.f100903a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    public void m95615a() {
        this.f100903a.m98883a(EnumC14126u1.AUCTION_REQUEST, null);
    }

    /* JADX INFO: renamed from: a */
    public void m95616a(int i3, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f100903a.m98883a(EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95617a(long j3, int i3, String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put("errorCode", Integer.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.f100903a.m98883a(EnumC14126u1.AUCTION_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95618a(long j3, String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        map.put(IronSourceConstants.EVENTS_EXT1, str);
        this.f100903a.m98883a(EnumC14126u1.AUCTION_SUCCESS, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95619a(String str) {
        HashMap map = new HashMap();
        map.put("auctionId", str);
        this.f100903a.m98883a(EnumC14126u1.AD_FORMAT_CAPPED, map);
    }

    /* JADX INFO: renamed from: b */
    public void m95620b(String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_EXT1, str);
        this.f100903a.m98883a(EnumC14126u1.AUCTION_REQUEST_WATERFALL, map);
    }

    /* JADX INFO: renamed from: c */
    public void m95621c(String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_EXT1, str);
        this.f100903a.m98883a(EnumC14126u1.AUCTION_RESULT_WATERFALL, map);
    }
}
