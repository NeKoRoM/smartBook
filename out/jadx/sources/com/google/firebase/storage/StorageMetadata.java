package com.google.firebase.storage;

import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class StorageMetadata {

    /* JADX INFO: renamed from: a */
    private String f92418a;

    /* JADX INFO: renamed from: b */
    private FirebaseStorage f92419b;

    /* JADX INFO: renamed from: c */
    private StorageReference f92420c;

    /* JADX INFO: renamed from: d */
    private String f92421d;

    /* JADX INFO: renamed from: e */
    private String f92422e;

    /* JADX INFO: renamed from: f */
    private MetadataValue f92423f;

    /* JADX INFO: renamed from: g */
    private String f92424g;

    /* JADX INFO: renamed from: h */
    private String f92425h;

    /* JADX INFO: renamed from: i */
    private String f92426i;

    /* JADX INFO: renamed from: j */
    private long f92427j;

    /* JADX INFO: renamed from: k */
    private String f92428k;

    /* JADX INFO: renamed from: l */
    private MetadataValue f92429l;

    /* JADX INFO: renamed from: m */
    private MetadataValue f92430m;

    /* JADX INFO: renamed from: n */
    private MetadataValue f92431n;

    /* JADX INFO: renamed from: o */
    private MetadataValue f92432o;

    /* JADX INFO: renamed from: p */
    private MetadataValue f92433p;

    /* JADX INFO: loaded from: classes14.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        StorageMetadata f92434a;

        /* JADX INFO: renamed from: b */
        boolean f92435b;

        Builder(JSONObject jSONObject) throws JSONException {
            this.f92434a = new StorageMetadata();
            if (jSONObject != null) {
                m86898c(jSONObject);
                this.f92435b = true;
            }
        }

        Builder(JSONObject jSONObject, StorageReference storageReference) {
            this(jSONObject);
            this.f92434a.f92420c = storageReference;
        }

        /* JADX INFO: renamed from: b */
        private String m86897b(JSONObject jSONObject, String str) {
            if (!jSONObject.has(str) || jSONObject.isNull(str)) {
                return null;
            }
            return jSONObject.getString(str);
        }

        /* JADX INFO: renamed from: c */
        private void m86898c(JSONObject jSONObject) throws JSONException {
            this.f92434a.f92422e = jSONObject.optString("generation");
            this.f92434a.f92418a = jSONObject.optString("name");
            this.f92434a.f92421d = jSONObject.optString("bucket");
            this.f92434a.f92424g = jSONObject.optString("metageneration");
            this.f92434a.f92425h = jSONObject.optString("timeCreated");
            this.f92434a.f92426i = jSONObject.optString("updated");
            this.f92434a.f92427j = jSONObject.optLong("size");
            this.f92434a.f92428k = jSONObject.optString("md5Hash");
            if (jSONObject.has(TtmlNode.TAG_METADATA) && !jSONObject.isNull(TtmlNode.TAG_METADATA)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(TtmlNode.TAG_METADATA);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    m86905i(next, jSONObject2.getString(next));
                }
            }
            String strM86897b = m86897b(jSONObject, "contentType");
            if (strM86897b != null) {
                m86904h(strM86897b);
            }
            String strM86897b2 = m86897b(jSONObject, "cacheControl");
            if (strM86897b2 != null) {
                m86900d(strM86897b2);
            }
            String strM86897b3 = m86897b(jSONObject, "contentDisposition");
            if (strM86897b3 != null) {
                m86901e(strM86897b3);
            }
            String strM86897b4 = m86897b(jSONObject, "contentEncoding");
            if (strM86897b4 != null) {
                m86902f(strM86897b4);
            }
            String strM86897b5 = m86897b(jSONObject, "contentLanguage");
            if (strM86897b5 != null) {
                m86903g(strM86897b5);
            }
        }

        /* JADX INFO: renamed from: a */
        public StorageMetadata m86899a() {
            return new StorageMetadata(this.f92435b);
        }

        /* JADX INFO: renamed from: d */
        public Builder m86900d(String str) {
            this.f92434a.f92429l = MetadataValue.m86907d(str);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m86901e(String str) {
            this.f92434a.f92430m = MetadataValue.m86907d(str);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m86902f(String str) {
            this.f92434a.f92431n = MetadataValue.m86907d(str);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m86903g(String str) {
            this.f92434a.f92432o = MetadataValue.m86907d(str);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m86904h(String str) {
            this.f92434a.f92423f = MetadataValue.m86907d(str);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m86905i(String str, String str2) {
            if (!this.f92434a.f92433p.m86909b()) {
                this.f92434a.f92433p = MetadataValue.m86907d(new HashMap());
            }
            ((Map) this.f92434a.f92433p.m86908a()).put(str, str2);
            return this;
        }
    }

    private static class MetadataValue<T> {

        /* JADX INFO: renamed from: a */
        private final boolean f92436a;

        /* JADX INFO: renamed from: b */
        private final Object f92437b;

        MetadataValue(Object obj, boolean z2) {
            this.f92436a = z2;
            this.f92437b = obj;
        }

        /* JADX INFO: renamed from: c */
        static MetadataValue m86906c(Object obj) {
            return new MetadataValue(obj, false);
        }

        /* JADX INFO: renamed from: d */
        static MetadataValue m86907d(Object obj) {
            return new MetadataValue(obj, true);
        }

        /* JADX INFO: renamed from: a */
        Object m86908a() {
            return this.f92437b;
        }

        /* JADX INFO: renamed from: b */
        boolean m86909b() {
            return this.f92436a;
        }
    }

    public StorageMetadata() {
        this.f92418a = null;
        this.f92419b = null;
        this.f92420c = null;
        this.f92421d = null;
        this.f92422e = null;
        this.f92423f = MetadataValue.m86906c("");
        this.f92424g = null;
        this.f92425h = null;
        this.f92426i = null;
        this.f92428k = null;
        this.f92429l = MetadataValue.m86906c("");
        this.f92430m = MetadataValue.m86906c("");
        this.f92431n = MetadataValue.m86906c("");
        this.f92432o = MetadataValue.m86906c("");
        this.f92433p = MetadataValue.m86906c(Collections.emptyMap());
    }

    private StorageMetadata(StorageMetadata storageMetadata, boolean z2) {
        this.f92418a = null;
        this.f92419b = null;
        this.f92420c = null;
        this.f92421d = null;
        this.f92422e = null;
        this.f92423f = MetadataValue.m86906c("");
        this.f92424g = null;
        this.f92425h = null;
        this.f92426i = null;
        this.f92428k = null;
        this.f92429l = MetadataValue.m86906c("");
        this.f92430m = MetadataValue.m86906c("");
        this.f92431n = MetadataValue.m86906c("");
        this.f92432o = MetadataValue.m86906c("");
        this.f92433p = MetadataValue.m86906c(Collections.emptyMap());
        Preconditions.checkNotNull(storageMetadata);
        this.f92418a = storageMetadata.f92418a;
        this.f92419b = storageMetadata.f92419b;
        this.f92420c = storageMetadata.f92420c;
        this.f92421d = storageMetadata.f92421d;
        this.f92423f = storageMetadata.f92423f;
        this.f92429l = storageMetadata.f92429l;
        this.f92430m = storageMetadata.f92430m;
        this.f92431n = storageMetadata.f92431n;
        this.f92432o = storageMetadata.f92432o;
        this.f92433p = storageMetadata.f92433p;
        if (z2) {
            this.f92428k = storageMetadata.f92428k;
            this.f92427j = storageMetadata.f92427j;
            this.f92426i = storageMetadata.f92426i;
            this.f92425h = storageMetadata.f92425h;
            this.f92424g = storageMetadata.f92424g;
            this.f92422e = storageMetadata.f92422e;
        }
    }

    /* JADX INFO: renamed from: q */
    JSONObject m86891q() {
        HashMap map = new HashMap();
        if (this.f92423f.m86909b()) {
            map.put("contentType", m86896v());
        }
        if (this.f92433p.m86909b()) {
            map.put(TtmlNode.TAG_METADATA, new JSONObject((Map) this.f92433p.m86908a()));
        }
        if (this.f92429l.m86909b()) {
            map.put("cacheControl", m86892r());
        }
        if (this.f92430m.m86909b()) {
            map.put("contentDisposition", m86893s());
        }
        if (this.f92431n.m86909b()) {
            map.put("contentEncoding", m86894t());
        }
        if (this.f92432o.m86909b()) {
            map.put("contentLanguage", m86895u());
        }
        return new JSONObject(map);
    }

    /* JADX INFO: renamed from: r */
    public String m86892r() {
        return (String) this.f92429l.m86908a();
    }

    /* JADX INFO: renamed from: s */
    public String m86893s() {
        return (String) this.f92430m.m86908a();
    }

    /* JADX INFO: renamed from: t */
    public String m86894t() {
        return (String) this.f92431n.m86908a();
    }

    /* JADX INFO: renamed from: u */
    public String m86895u() {
        return (String) this.f92432o.m86908a();
    }

    /* JADX INFO: renamed from: v */
    public String m86896v() {
        return (String) this.f92423f.m86908a();
    }
}
