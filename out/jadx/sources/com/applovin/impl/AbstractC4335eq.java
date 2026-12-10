package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.eq */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4335eq {

    /* JADX INFO: renamed from: f */
    private static final List f54286f = Arrays.asList(MimeTypes.VIDEO_MP4, "video/webm", MimeTypes.VIDEO_H263, "video/x-matroska");

    /* JADX INFO: renamed from: a */
    private final C5018j f54287a;

    /* JADX INFO: renamed from: c */
    private final JSONObject f54289c;

    /* JADX INFO: renamed from: d */
    private final JSONObject f54290d;

    /* JADX INFO: renamed from: b */
    protected List f54288b = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final long f54291e = System.currentTimeMillis();

    public AbstractC4335eq(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        this.f54287a = c5018j;
        this.f54289c = jSONObject;
        this.f54290d = jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public List m47687a() {
        return this.f54288b;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m47688b() {
        return this.f54289c;
    }

    /* JADX INFO: renamed from: c */
    public long m47689c() {
        return this.f54291e;
    }

    /* JADX INFO: renamed from: d */
    public int m47690d() {
        return this.f54288b.size();
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m47691e() {
        return this.f54290d;
    }

    /* JADX INFO: renamed from: f */
    public List m47692f() {
        List<String> listExplode = CollectionUtils.explode(JsonUtils.getString(this.f54289c, "vast_preferred_video_types", null));
        return !listExplode.isEmpty() ? listExplode : f54286f;
    }

    /* JADX INFO: renamed from: g */
    public int m47693g() {
        return AbstractC5325yp.m54193a(JsonUtils.getInt(this.f54289c, "video_completion_percent", -1));
    }
}
