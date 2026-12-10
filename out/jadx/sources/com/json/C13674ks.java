package com.json;

import android.text.TextUtils;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ks */
/* JADX INFO: loaded from: classes10.dex */
public class C13674ks {

    /* JADX INFO: renamed from: a */
    private static final Map<IronSource.AD_UNIT, C13728m1> f100989a = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.ks$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f100990a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f100991b;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            f100991b = iArr;
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100991b[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f100991b[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f100991b[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[IronSource.AD_UNIT.values().length];
            f100990a = iArr2;
            try {
                iArr2[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f100990a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f100990a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f100990a[IronSource.AD_UNIT.BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ks$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final IronSource.AD_UNIT f100992a;

        public b(IronSource.AD_UNIT ad_unit) {
            this.f100992a = ad_unit;
        }

        /* JADX INFO: renamed from: b */
        private String m95749b() {
            IronSource.AD_UNIT ad_unit = this.f100992a;
            return ad_unit != null ? ad_unit.name() : "";
        }

        /* JADX INFO: renamed from: a */
        public String m95750a() {
            return m95751a(null);
        }

        /* JADX INFO: renamed from: a */
        public String m95751a(String str) {
            return m95752a(str, null);
        }

        /* JADX INFO: renamed from: a */
        public String m95752a(String str, String str2) {
            String str3;
            StringBuilder sb = new StringBuilder();
            sb.append(m95749b());
            if (TextUtils.isEmpty(str2)) {
                str3 = "";
            } else {
                str3 = " - " + str2;
            }
            sb.append(str3);
            String string = sb.toString();
            if (TextUtils.isEmpty(str)) {
                return string;
            }
            return string + " - " + str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C13648k2 m95740a(AbstractC14007s1 abstractC14007s1, int i3) {
        return m95742a(abstractC14007s1).m95999a(abstractC14007s1.getAdProperties().getAdUnitId(), abstractC14007s1.m97804n(), i3);
    }

    /* JADX INFO: renamed from: a */
    public static b m95741a(IronSource.AD_UNIT ad_unit) {
        return new b(ad_unit);
    }

    /* JADX INFO: renamed from: a */
    private static C13728m1 m95742a(AbstractC14007s1 abstractC14007s1) {
        Map<IronSource.AD_UNIT, C13728m1> map = f100989a;
        if (map.containsKey(abstractC14007s1.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) {
            return map.get(abstractC14007s1.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String());
        }
        C13728m1 c13728m1 = new C13728m1();
        map.put(abstractC14007s1.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), c13728m1);
        return c13728m1;
    }

    /* JADX INFO: renamed from: a */
    public static IronSourceSegment m95743a() {
        return C13784p.m96581m().m96664t();
    }

    /* JADX INFO: renamed from: a */
    public static String m95744a(LevelPlay.AdFormat adFormat) {
        int i3 = a.f100991b[adFormat.ordinal()];
        if (i3 == 1) {
            return "rewarded";
        }
        if (i3 == 2) {
            return "interstitial";
        }
        if (i3 != 3) {
            return i3 != 4 ? "" : C13672kq.f100979i;
        }
        return "banner";
    }

    /* JADX INFO: renamed from: a */
    public static void m95745a(int i3, JSONObject jSONObject) {
        C13994rp.m97779i().mo94818a(new C13657kb(i3, C13555hj.m95199a(IronSourceUtils.getMediationAdditionalData(false), jSONObject)));
    }

    /* JADX INFO: renamed from: a */
    public static void m95746a(Throwable th) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "SafeRunnable", th);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", th.getMessage());
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        m95745a(IronSourceConstants.TROUBLESHOOTING_SDK_INTERNAL_ERROR, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m95747a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m95748b(IronSource.AD_UNIT ad_unit) {
        AbstractC13734m7.e eVar;
        int i3 = a.f100990a[ad_unit.ordinal()];
        if (i3 == 1) {
            eVar = AbstractC13734m7.e.REWARDED_VIDEO;
        } else if (i3 == 2) {
            eVar = AbstractC13734m7.e.INTERSTITIAL;
        } else if (i3 != 3) {
            eVar = i3 != 4 ? AbstractC13734m7.e.NOT_SUPPORTED : AbstractC13734m7.e.BANNER;
        } else {
            eVar = AbstractC13734m7.e.NATIVE_AD;
        }
        return eVar.m96109a();
    }
}
