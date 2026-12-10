package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wl */
/* JADX INFO: loaded from: classes11.dex */
public class C20414Wl {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f146665a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f146666b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final b f146667c;

    /* JADX INFO: renamed from: d */
    public final int f146668d;

    /* JADX INFO: renamed from: e */
    public final boolean f146669e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final c f146670f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final a f146671g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wl$a */
    /* JADX INFO: loaded from: classes3.dex */
    enum a {
        LIST("LIST"),
        LABEL("LABEL"),
        BUTTON("BUTTON"),
        CONTAINER("CONTAINER"),
        TOOLBAR("TOOLBAR"),
        INPUT("INPUT"),
        IMAGE("IMAGE"),
        WEBVIEW("WEBVIEW"),
        OTHER("OTHER");


        /* JADX INFO: renamed from: a */
        @NonNull
        private final String f146682a;

        a(String str) {
            this.f146682a = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wl$b */
    /* JADX INFO: loaded from: classes6.dex */
    enum b {
        TEXT_TOO_LONG("TEXT_TOO_LONG"),
        REGEXP_NOT_MATCHED("REGEXP_NOT_MATCHED"),
        IRRELEVANT_CLASS("IRRELEVANT_CLASS"),
        BAD_REGEXP_MATCHED("BAD_REGEXP_MATCHED"),
        EQUALS("EQUALS"),
        CONTAINS("CONTAINS");


        /* JADX INFO: renamed from: a */
        @NonNull
        private final String f146690a;

        b(String str) {
            this.f146690a = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wl$c */
    enum c {
        VIEW_CONTAINER("VIEW_CONTAINER"),
        VIEW("VIEW");


        /* JADX INFO: renamed from: a */
        @NonNull
        private final String f146694a;

        c(String str) {
            this.f146694a = str;
        }
    }

    C20414Wl(@NonNull String str, @NonNull String str2, @Nullable b bVar, int i3, boolean z2, @NonNull c cVar, @NonNull a aVar) {
        this.f146665a = str;
        this.f146666b = str2;
        this.f146667c = bVar;
        this.f146668d = i3;
        this.f146669e = z2;
        this.f146670f = cVar;
        this.f146671g = aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    b mo130222a(@NonNull C20542bl c20542bl) {
        return this.f146667c;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    JSONArray mo130223a(@NonNull C20115Kl c20115Kl) {
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject m131573a(@NonNull C20115Kl c20115Kl, @Nullable b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f146670f.f146694a);
            if (bVar == null) {
                jSONObject.put("cnt", mo130223a(c20115Kl));
            }
            if (c20115Kl.f145554e) {
                JSONObject jSONObjectPut = new JSONObject().put("ct", this.f146671g.f146682a).put("cn", this.f146665a).put("rid", this.f146666b).put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, this.f146668d).put("lc", this.f146669e).put("if", bVar != null);
                if (bVar != null) {
                    jSONObjectPut.put("fr", bVar.f146690a);
                }
                jSONObject.put("i", jSONObjectPut);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    boolean mo130224a() {
        return false;
    }

    public String toString() {
        return "UiElement{mClassName='" + this.f146665a + "', mId='" + this.f146666b + "', mParseFilterReason=" + this.f146667c + ", mDepth=" + this.f146668d + ", mListItem=" + this.f146669e + ", mViewType=" + this.f146670f + ", mClassType=" + this.f146671g + '}';
    }
}
