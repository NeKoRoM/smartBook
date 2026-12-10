package com.applovin.impl.sdk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4577la;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.InterfaceC4437hh;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.c */
/* JADX INFO: loaded from: classes13.dex */
public class C4997c {

    /* JADX INFO: renamed from: b */
    private static final File f58204b = new File(C5018j.m51984m().getFilesDir(), "al/persisted-ads");

    /* JADX INFO: renamed from: a */
    private final C5018j f58205a;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.c$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class a implements InterfaceC4437hh {

        /* JADX INFO: renamed from: a */
        private final String f58206a;

        /* JADX INFO: renamed from: b */
        private final AppLovinAdType f58207b;

        /* JADX INFO: renamed from: c */
        private final boolean f58208c;

        /* JADX INFO: renamed from: d */
        private final long f58209d;

        public a(String str, AppLovinAdType appLovinAdType, boolean z2, long j3) {
            this.f58206a = str;
            this.f58207b = appLovinAdType;
            this.f58208c = z2;
            this.f58209d = j3;
        }

        /* JADX INFO: renamed from: a */
        public static a m51830a(AbstractC4963b abstractC4963b) {
            return m51831a(abstractC4963b, 0L);
        }

        /* JADX INFO: renamed from: a */
        public static a m51831a(AbstractC4963b abstractC4963b, long j3) {
            if (abstractC4963b == null) {
                return null;
            }
            return new a(StringUtils.isValidString(abstractC4963b.m51704I()) ? abstractC4963b.m51704I() : UUID.randomUUID().toString(), abstractC4963b.getType(), abstractC4963b instanceof C4961a, SystemClock.elapsedRealtime() + j3);
        }

        /* JADX INFO: renamed from: a */
        public static a m51832a(JSONObject jSONObject, C5018j c5018j) {
            String string = JsonUtils.getString(jSONObject, "id", "");
            String string2 = JsonUtils.getString(jSONObject, "type", "");
            Boolean bool = JsonUtils.getBoolean(jSONObject, "is_ad_server_ad", null);
            long j3 = JsonUtils.getLong(jSONObject, "expiry_time_millis", 0L);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || bool == null) {
                return null;
            }
            return new a(string, AppLovinAdType.fromString(string2), bool.booleanValue(), j3);
        }

        @Override // com.applovin.impl.InterfaceC4437hh
        /* JADX INFO: renamed from: a */
        public JSONObject mo46259a() {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "id", this.f58206a);
            JsonUtils.putString(jSONObject, "type", this.f58207b.toString());
            JsonUtils.putBoolean(jSONObject, "is_ad_server_ad", this.f58208c);
            JsonUtils.putLong(jSONObject, "expiry_time_millis", this.f58209d);
            return jSONObject;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m51833a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public long m51834b() {
            return this.f58209d;
        }

        /* JADX INFO: renamed from: c */
        public String m51835c() {
            return this.f58206a + "_" + this.f58207b;
        }

        /* JADX INFO: renamed from: d */
        public String m51836d() {
            return this.f58206a;
        }

        /* JADX INFO: renamed from: e */
        public AppLovinAdType m51837e() {
            return this.f58207b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m51833a(this)) {
                return false;
            }
            String strM51836d = m51836d();
            String strM51836d2 = aVar.m51836d();
            if (strM51836d != null ? !strM51836d.equals(strM51836d2) : strM51836d2 != null) {
                return false;
            }
            AppLovinAdType appLovinAdTypeM51837e = m51837e();
            AppLovinAdType appLovinAdTypeM51837e2 = aVar.m51837e();
            return appLovinAdTypeM51837e != null ? appLovinAdTypeM51837e.equals(appLovinAdTypeM51837e2) : appLovinAdTypeM51837e2 == null;
        }

        /* JADX INFO: renamed from: f */
        public boolean m51838f() {
            return this.f58208c;
        }

        public int hashCode() {
            String strM51836d = m51836d();
            int iHashCode = strM51836d == null ? 43 : strM51836d.hashCode();
            AppLovinAdType appLovinAdTypeM51837e = m51837e();
            return ((iHashCode + 59) * 59) + (appLovinAdTypeM51837e != null ? appLovinAdTypeM51837e.hashCode() : 43);
        }

        public String toString() {
            return "AdPersistenceFileService.PersistedAdFilePath(id=" + m51836d() + ", type=" + m51837e() + ", isAdServerAd=" + m51838f() + ", expiryTimeMillis=" + m51834b() + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.c$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo51839a(a aVar);
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.c$c */
    /* JADX INFO: loaded from: classes3.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo51840a(AbstractC4963b abstractC4963b, String str);
    }

    public C4997c(C5018j c5018j) {
        this.f58205a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private File m51817a(a aVar) {
        if (aVar == null) {
            return null;
        }
        return new File(f58204b.getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + aVar.m51835c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51818a(AbstractC4963b abstractC4963b, b bVar) {
        a aVarM51831a = a.m51831a(abstractC4963b, ((Long) this.f58205a.m52027a(C5097sj.f58906a1)).longValue());
        File fileM51817a = m51817a(aVarM51831a);
        if (fileM51817a == null) {
            m51822a("Could not persist incompatible ad", abstractC4963b, bVar);
            return;
        }
        try {
            JSONObject jSONObjectMo46259a = abstractC4963b.mo46259a();
            if (jSONObjectMo46259a == null) {
                m51822a("Could not serialize ad for persistence", abstractC4963b, bVar);
                return;
            }
            if (this.f58205a.m51994A().m52188b((InputStream) new ByteArrayInputStream(jSONObjectMo46259a.toString().getBytes(C16907C.UTF8_NAME)), fileM51817a, true)) {
                m51819a(aVarM51831a, abstractC4963b, bVar);
            } else {
                m51822a("Failed to write persisted ad to disk", abstractC4963b, bVar);
            }
        } catch (Throwable th) {
            m51822a("Ad could not be persisted", abstractC4963b, bVar);
            this.f58205a.m51997D().m49520a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Ad could not be persisted"));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51819a(a aVar, AbstractC4963b abstractC4963b, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f58205a.m52003I();
        if (C5030n.m52216a()) {
            this.f58205a.m52003I().m52227a("AdPersistenceFileService", "Ad was persisted successfully");
        }
        bVar.mo51839a(aVar);
        this.f58205a.m51997D().m49505a(C4540ka.f55777q, abstractC4963b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51821a(File file, c cVar, a aVar) throws Throwable {
        String strM52193e = this.f58205a.m51994A().m52193e(file);
        if (strM52193e == null) {
            cVar.mo51840a(null, "Persisted ad could not be retrieved: Read failed");
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(strM52193e, new JSONObject());
            JsonUtils.putBoolean(JsonUtils.getJSONObject(jSONObjectJsonObjectFromJsonString, "full_response", new JSONObject()), "is_persisted_ad", true);
            AbstractC4963b abstractC4963bM51613a = aVar.m51838f() ? C4961a.m51613a(jSONObjectJsonObjectFromJsonString, this.f58205a) : C4186aq.m46239a(jSONObjectJsonObjectFromJsonString, this.f58205a);
            if (abstractC4963bM51613a == null) {
                cVar.mo51840a(null, "Persisted ad could not be retrieved: Deserialization failed");
            } else {
                cVar.mo51840a(abstractC4963bM51613a, null);
            }
        } catch (Throwable th) {
            cVar.mo51840a(null, "Persisted ad could not be retrieved: Deserialization failed");
            this.f58205a.m51997D().m49520a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Persisted ad could not be retrieved: Deserialization failed"));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51822a(String str, AbstractC4963b abstractC4963b, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f58205a.m52003I();
        if (C5030n.m52216a()) {
            this.f58205a.m52003I().m52227a("AdPersistenceFileService", str);
        }
        bVar.mo51839a(null);
        Map mapM49483a = C4577la.m49483a(abstractC4963b);
        CollectionUtils.putStringIfValid("error_message", str, mapM49483a);
        this.f58205a.m51997D().m49512a(C4540ka.f55778r, mapM49483a);
    }

    /* JADX INFO: renamed from: b */
    private boolean m51824b() {
        File file = f58204b;
        if (file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    /* JADX INFO: renamed from: a */
    public void m51825a() {
        File[] fileArrListFiles;
        File file = f58204b;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51826a(final a aVar, final c cVar) {
        final File fileM51817a = m51817a(aVar);
        if (fileM51817a == null || !fileM51817a.exists()) {
            cVar.mo51840a(null, "Persisted ad could not be retrieved: Retrieval failed");
        } else {
            this.f58205a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58205a, "retrievePersistedAd", new Runnable() { // from class: com.applovin.impl.sdk.c0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f58210b.m51821a(fileM51817a, cVar, aVar);
                }
            }), C5137tm.b.OTHER);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51827a(List list) {
        File[] fileArrListFiles = f58204b.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        boolean z2 = false;
        for (File file : fileArrListFiles) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((a) it.next()).m51835c().equals(file.getName())) {
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51828b(final AbstractC4963b abstractC4963b, final b bVar) {
        if (m51824b()) {
            this.f58205a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58205a, "persistAd", new Runnable() { // from class: com.applovin.impl.sdk.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58201b.m51818a(abstractC4963b, bVar);
                }
            }), C5137tm.b.CACHING);
        } else {
            m51822a("Ad Persistence directory could not be created", abstractC4963b, bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51829b(a aVar) {
        File fileM51817a = m51817a(aVar);
        if (fileM51817a != null) {
            fileM51817a.delete();
        }
    }
}
