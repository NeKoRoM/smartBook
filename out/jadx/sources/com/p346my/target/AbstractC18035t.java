package com.p346my.target;

import android.content.Context;
import com.json.C12918ad;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.MyTargetConfig;
import com.p346my.target.common.MyTargetManager;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.MyTargetVersion;
import com.p346my.target.mediation.AdNetworkConfig;
import com.p346my.target.mediation.AdNetworkLoader;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.t */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18035t {

    /* JADX INFO: renamed from: com.my.target.t$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a extends AbstractC18035t {

        /* JADX INFO: renamed from: a */
        public RunnableC17957o5 f129150a;

        /* JADX INFO: renamed from: a */
        public int mo117944a(C17853j c17853j, Context context) {
            return AbstractC17795f9.m116791a();
        }

        /* JADX INFO: renamed from: a */
        public Map mo116976a(C17853j c17853j, C18024s5 c18024s5, Context context) {
            String str;
            HashMap map = new HashMap();
            map.put("formats", c17853j.getFormat());
            map.put("adman_ver", MyTargetVersion.VERSION);
            map.put("sdk_ver_int", MyTargetVersion.VERSION_INT);
            MyTargetPrivacy myTargetPrivacyCurrentPrivacy = MyTargetPrivacy.currentPrivacy();
            Boolean bool = myTargetPrivacyCurrentPrivacy.userConsent;
            if (bool != null) {
                map.put("user_consent", bool.booleanValue() ? "1" : "0");
            }
            Boolean bool2 = myTargetPrivacyCurrentPrivacy.ccpaUserConsent;
            if (bool2 != null) {
                map.put("ccpa_user_consent", bool2.booleanValue() ? "1" : "0");
            }
            Boolean bool3 = myTargetPrivacyCurrentPrivacy.iabUserConsent;
            if (bool3 != null) {
                map.put("iab_user_consent", bool3.booleanValue() ? "1" : "0");
            }
            if (myTargetPrivacyCurrentPrivacy.userAgeRestricted) {
                map.put("user_age_restricted", "1");
            }
            if (c17853j.getCachePolicy() == 0 || c17853j.getCachePolicy() == 2) {
                map.put("preloadvideo", "1");
            }
            int bannersCount = c17853j.getBannersCount();
            if (bannersCount > 0) {
                map.put("count", Integer.toString(bannersCount));
            }
            String bidId = c17853j.getBidId();
            if (bidId != null) {
                map.put("bid_id", bidId);
            }
            CustomParams customParams = c17853j.getCustomParams();
            if (myTargetPrivacyCurrentPrivacy.isConsent()) {
                customParams.putDataTo(map);
            } else {
                customParams.putCustomDataToMap(map);
            }
            MyTargetConfig sdkConfig = MyTargetManager.getSdkConfig();
            try {
                map.putAll(C18003r1.m117713b().m117718a(sdkConfig, myTargetPrivacyCurrentPrivacy, c18024s5, context));
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("AdServiceBuilder: Error collecting data - " + th);
            }
            String lang = customParams.getLang();
            if (lang != null) {
                map.put(C12918ad.f95477p, lang);
            }
            int iMo117944a = mo117944a(c17853j, context);
            if (iMo117944a >= 0) {
                map.put("sdk_flags", String.valueOf(iMo117944a));
            }
            String[] strArr = sdkConfig.testDevices;
            String str2 = map.get("instance_id");
            if (str2 == null) {
                return map;
            }
            if (strArr == null || !AbstractC17716b0.m116476a(strArr, str2)) {
                str = "AdServiceBuilder: Device instanceId is " + str2 + ". Use this value in adInstance.withTestDevices() to enable test mode on this device.";
            } else {
                map.put("test_mode", "1");
                str = "DefaultAdServiceBuilder: Test mode is enabled on current device";
            }
            AbstractC17864ja.m117087a(str);
            return map;
        }

        @Override // com.p346my.target.AbstractC18035t
        /* JADX INFO: renamed from: a */
        public void mo117943a(final String str, final C17853j c17853j, final C18024s5 c18024s5, final Context context, final b bVar) {
            int cachePolicy = c17853j.getCachePolicy();
            AbstractC17795f9.m116793a(cachePolicy == 0 || cachePolicy == 1);
            AbstractC17795f9.m116795b(cachePolicy == 0 || cachePolicy == 2);
            ArrayList arrayList = new ArrayList();
            Iterator<AdNetworkConfig> it = c17853j.getAdNetworkConfigs().iterator();
            while (it.hasNext()) {
                AdNetworkLoader loader = it.next().getLoader();
                if (loader != null) {
                    arrayList.add(loader);
                }
            }
            if (arrayList.isEmpty()) {
                AbstractC17864ja.m117087a("DefaultAdServiceBuilder: no AdNetworkLoaders, direct call result");
                m117946a(str, c17853j, new HashMap(), c18024s5, context, bVar);
            } else {
                AbstractC17864ja.m117087a("DefaultAdServiceBuilder: loading mediation params");
                RunnableC17957o5 runnableC17957o5 = new RunnableC17957o5(c17853j.getFormat(), arrayList, context, new RunnableC17957o5.a() { // from class: com.my.target.pe
                    @Override // com.p346my.target.RunnableC17957o5.a
                    /* JADX INFO: renamed from: a */
                    public final void mo117529a(Map map) {
                        this.f128833a.m117945a(str, c17853j, c18024s5, context, bVar, map);
                    }
                });
                this.f129150a = runnableC17957o5;
                runnableC17957o5.m117528b();
            }
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m117945a(final String str, final C17853j c17853j, final C18024s5 c18024s5, final Context context, final b bVar, final Map map) {
            AbstractC17733c0.m116546a(new Runnable() { // from class: com.my.target.qe
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128992b.m117947b(str, c17853j, map, c18024s5, context, bVar);
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public final void m117946a(String str, C17853j c17853j, Map map, C18024s5 c18024s5, Context context, b bVar) {
            this.f129150a = null;
            map.putAll(mo116976a(c17853j, c18024s5, context));
            bVar.mo117611a(C18018s.m117794a(str + c17853j.getSlotId() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, AbstractC17923n1.m117364a(map)), null);
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m117947b(String str, C17853j c17853j, Map map, C18024s5 c18024s5, Context context, b bVar) {
            AbstractC17864ja.m117087a("DefaultAdServiceBuilder: mediation params is loaded");
            m117946a(str, c17853j, map, c18024s5, context, bVar);
        }
    }

    /* JADX INFO: renamed from: com.my.target.t$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo117611a(C18018s c18018s, String str);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC18035t m117941a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public final C18018s m117942a(String str, C17853j c17853j, String str2) {
        return C18018s.m117794a(str + c17853j.getSlotId() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, str2);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo117943a(String str, C17853j c17853j, C18024s5 c18024s5, Context context, b bVar);
}
