package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.json.C13293am;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.rm */
/* JADX INFO: loaded from: classes7.dex */
public class C4918rm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final String f57847h;

    /* JADX INFO: renamed from: i */
    private final List f57848i;

    /* JADX INFO: renamed from: j */
    private final C4793oe f57849j;

    /* JADX INFO: renamed from: k */
    private final Map f57850k;

    /* JADX INFO: renamed from: l */
    private final Map f57851l;

    /* JADX INFO: renamed from: m */
    private final Map f57852m;

    /* JADX INFO: renamed from: n */
    private final MaxError f57853n;

    public C4918rm(String str, List list, Map map, Map map2, MaxError maxError, C4793oe c4793oe, C5018j c5018j, boolean z2) {
        super("TaskFireMediationPostbacks", c5018j);
        this.f57847h = str + "_urls";
        this.f57848i = list;
        this.f57850k = AbstractC5325yp.m54217a(map, c5018j);
        this.f57851l = map2 == null ? new HashMap() : map2;
        this.f57853n = maxError != null ? maxError : new MaxErrorImpl(-1);
        this.f57849j = c4793oe;
        HashMap map3 = new HashMap(7);
        map3.put("AppLovin-Event-Type", str);
        if (z2 && c4793oe != null) {
            map3.put("AppLovin-Ad-Network-Name", c4793oe.m50515c());
        }
        if (c4793oe instanceof AbstractC4360fe) {
            AbstractC4360fe abstractC4360fe = (AbstractC4360fe) c4793oe;
            map3.put("AppLovin-Ad-Unit-Id", abstractC4360fe.getAdUnitId());
            map3.put("AppLovin-Ad-Format", abstractC4360fe.getFormat().getLabel());
            if (z2) {
                map3.put("AppLovin-Third-Party-Ad-Placement-Id", abstractC4360fe.m47984T());
            }
        }
        if (maxError != null) {
            map3.put("AppLovin-Error-Code", String.valueOf(maxError.getCode()));
            map3.put("AppLovin-Error-Message", maxError.getMessage());
        }
        this.f57852m = map3;
    }

    /* JADX INFO: renamed from: a */
    private String m51297a(String str, MaxError maxError) {
        int mediatedNetworkErrorCode;
        String mediatedNetworkErrorMessage;
        if (maxError instanceof MaxAdapterError) {
            MaxAdapterError maxAdapterError = (MaxAdapterError) maxError;
            mediatedNetworkErrorCode = maxAdapterError.getMediatedNetworkErrorCode();
            mediatedNetworkErrorMessage = maxAdapterError.getMediatedNetworkErrorMessage();
        } else {
            mediatedNetworkErrorCode = 0;
            mediatedNetworkErrorMessage = "";
        }
        return str.replace("{ERROR_CODE}", String.valueOf(maxError.getCode())).replace("{ERROR_MESSAGE}", StringUtils.encodeUriString(maxError.getMessage())).replace("{THIRD_PARTY_SDK_ERROR_CODE}", String.valueOf(mediatedNetworkErrorCode)).replace("{THIRD_PARTY_SDK_ERROR_MESSAGE}", StringUtils.encodeUriString(mediatedNetworkErrorMessage));
    }

    /* JADX INFO: renamed from: a */
    private void m51298a(String str, Map map) {
        m54187b().m52023W().m52322e(C5055d.m52325b().m52365d(str).m52362c(C13293am.f99295b).m52356a(this.f57852m).m52357a(false).m52363c(map).m52364c(((Boolean) this.f60696a.m52027a(AbstractC5166ue.f59592O7)).booleanValue()).m52358a());
    }

    /* JADX INFO: renamed from: b */
    private String m51299b(String str, Map map) {
        for (String str2 : map.keySet()) {
            str = str.replace(str2, StringUtils.emptyIfNull((String) map.get(str2)));
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    private Map m51300e() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) this.f60696a.m52027a(AbstractC5166ue.f59585L6)));
        } catch (JSONException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    /* JADX INFO: renamed from: f */
    private List m51301f() {
        List list = this.f57848i;
        if (list != null) {
            return list;
        }
        C4793oe c4793oe = this.f57849j;
        if (c4793oe != null) {
            return c4793oe.m50513b(this.f57847h);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        List listM51301f = m51301f();
        if (CollectionUtils.isEmpty(listM51301f)) {
            return;
        }
        Map mapM51300e = m51300e();
        Iterator it = listM51301f.iterator();
        while (it.hasNext()) {
            Uri uri = Uri.parse(m51297a(m51299b((String) it.next(), this.f57850k), this.f57853n));
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            HashMap map = new HashMap(this.f57851l);
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                if (mapM51300e.containsKey(queryParameter)) {
                    C4793oe c4793oe = this.f57849j;
                    if (c4793oe != null) {
                        map.put(str, c4793oe.m50501a((String) mapM51300e.get(queryParameter)));
                    }
                } else {
                    builderClearQuery.appendQueryParameter(str, queryParameter);
                }
            }
            map.putAll(this.f60696a.m52092x().m52151e());
            m51298a(builderClearQuery.build().toString(), map);
        }
    }
}
