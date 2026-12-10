package com.applovin.impl.sdk.network;

import android.text.TextUtils;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5024l;
import com.applovin.impl.sdk.C5030n;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.network.c */
/* JADX INFO: loaded from: classes4.dex */
public class C5054c extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final C5053b f58519h;

    /* JADX INFO: renamed from: i */
    private final C5030n f58520i;

    /* JADX INFO: renamed from: j */
    private AtomicBoolean f58521j;

    /* JADX INFO: renamed from: k */
    private boolean f58522k;

    C5054c(C5053b c5053b, C5018j c5018j) {
        super("PersistentPostbackQueueSaveTask", c5018j);
        this.f58521j = new AtomicBoolean();
        this.f58522k = false;
        this.f58519h = c5053b;
        this.f58520i = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private void m52323a(List list) {
        if (!(this.f58522k && list.isEmpty()) && this.f58521j.compareAndSet(false, true)) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C5055d c5055d = (C5055d) it.next();
                try {
                    jSONArray.put(c5055d.m52341q());
                } catch (Throwable th) {
                    C5030n.m52220c("PersistentPostbackQueueSaveTask", "Unable to serialize postback to JSON: " + c5055d, th);
                    this.f60696a.m51997D().m49517a("PersistentPostbackQueueSaveTask", "serializePostback", th);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pb", jSONArray);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes(C16907C.UTF8_NAME));
                C5024l c5024lM51994A = this.f60696a.m51994A();
                if (c5024lM51994A.m52188b((InputStream) byteArrayInputStream, c5024lM51994A.m52178a("persistent_postback_cache.json", C5018j.m51984m()), true)) {
                    if (C5030n.m52216a()) {
                        this.f58520i.m52227a("PersistentPostbackQueueSaveTask", "Exported postback queue to disk.");
                    }
                } else if (C5030n.m52216a()) {
                    this.f58520i.m52230b("PersistentPostbackQueueSaveTask", "Unable to export postback queue to disk.");
                }
            } catch (Throwable th2) {
                C5030n.m52220c("PersistentPostbackQueueSaveTask", "Unable to export postbacks to disk: " + jSONArray, th2);
                this.f60696a.m51997D().m49517a("PersistentPostbackQueueSaveTask", "serializePostbackQueue", th2);
            }
            this.f58521j.set(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public List m52324a(int i3) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C5024l c5024lM51994A = this.f60696a.m51994A();
        if (!c5024lM51994A.m52189b("persistent_postback_cache.json", C5018j.m51984m())) {
            C5030n.m52223h("PersistentPostbackQueueSaveTask", "Postbacks queue file does not exist.");
            return arrayList;
        }
        File fileM52178a = c5024lM51994A.m52178a("persistent_postback_cache.json", C5018j.m51984m());
        String strM52193e = c5024lM51994A.m52193e(fileM52178a);
        if (TextUtils.isEmpty(strM52193e)) {
            C5030n.m52223h("PersistentPostbackQueueSaveTask", "Postbacks queue file has no content.");
            return arrayList;
        }
        boolean z2 = false;
        try {
            JSONArray jSONArray = new JSONObject(strM52193e).getJSONArray("pb");
            if (C5030n.m52216a()) {
                this.f58520i.m52227a("PersistentPostbackQueueSaveTask", "Deserializing " + jSONArray.length() + " postback(s)...");
            }
            arrayList.ensureCapacity(Math.max(1, jSONArray.length()));
            Integer num = (Integer) this.f60696a.m52027a(C5097sj.f58803L2);
            for (int i4 = 0; i4 < jSONArray.length() && arrayList.size() < i3; i4++) {
                try {
                    C5055d c5055d = new C5055d(jSONArray.getJSONObject(i4), this.f60696a);
                    if (c5055d.m52327c() < num.intValue()) {
                        arrayList.add(c5055d);
                    } else {
                        C5030n.m52223h("PersistentPostbackQueueSaveTask", "Skipping deserialization because maximum attempt count exceeded for postback: " + c5055d);
                    }
                } catch (Throwable th) {
                    C5030n.m52220c("PersistentPostbackQueueSaveTask", "Unable to deserialize postback from json", th);
                    this.f60696a.m51997D().m49517a("PersistentPostbackQueueSaveTask", "deserializePostback", th);
                }
            }
            if (C5030n.m52216a()) {
                this.f58520i.m52227a("PersistentPostbackQueueSaveTask", "Successfully loaded postback queue with " + arrayList.size() + " postback(s).");
            }
        } catch (Throwable th2) {
            try {
                C5030n.m52220c("PersistentPostbackQueueSaveTask", "Failed to load postback queue", th2);
                try {
                    this.f60696a.m51997D().m49517a("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", th2);
                    if (((Boolean) this.f60696a.m52027a(C5097sj.f58808M0)).booleanValue()) {
                        c5024lM51994A.m52183a(fileM52178a, "removeAfterDeserializationFail");
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z2 = true;
                    if (z2 && ((Boolean) this.f60696a.m52027a(C5097sj.f58808M0)).booleanValue()) {
                        c5024lM51994A.m52183a(fileM52178a, "removeAfterDeserializationFail");
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        this.f58522k = arrayList.isEmpty();
        return arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        m52323a(this.f58519h.m52321d());
    }
}
