package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sk */
/* JADX INFO: loaded from: classes13.dex */
public final class C23785Sk implements NetworkResponseHandler {

    /* JADX INFO: renamed from: a */
    public final C23953Zk f163846a;

    /* JADX INFO: renamed from: b */
    public final C24280m3 f163847b;

    public C23785Sk() {
        this(new C23953Zk(), new C24280m3());
    }

    public C23785Sk(C23953Zk c23953Zk, C24280m3 c24280m3) {
        this.f163846a = c23953Zk;
        this.f163847b = c24280m3;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24085el handle(@NonNull ResponseDataHolder responseDataHolder) {
        String strOptString;
        String strOptString2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            List list = responseHeaders != null ? (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, "Content-Encoding") : null;
            if (!AbstractC24168hn.m145266a((Collection) list) && "encrypted".equals(list.get(0))) {
                responseData = this.f163847b.m145450a(responseDataHolder.getResponseData());
            }
            if (responseData != null) {
                C23953Zk c23953Zk = this.f163846a;
                c23953Zk.getClass();
                C24085el c24085el = new C24085el();
                try {
                    c23953Zk.f164322i.getClass();
                    C23968ab c23968ab = new C23968ab(new String(responseData, C16907C.UTF8_NAME));
                    JSONObject jSONObjectOptJSONObject = c23968ab.optJSONObject("device_id");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("hash");
                        strOptString2 = jSONObjectOptJSONObject.optString("value");
                    } else {
                        strOptString = "";
                        strOptString2 = "";
                    }
                    c24085el.f164734h = strOptString2;
                    c24085el.f164735i = strOptString;
                    c23953Zk.m144846a(c24085el, c23968ab);
                    c24085el.f164727a = 2;
                } catch (Throwable unused) {
                    c24085el = new C24085el();
                    c24085el.f164727a = 1;
                }
                if (2 == c24085el.f164727a) {
                    return c24085el;
                }
            }
        }
        return null;
    }
}
