package com.json.mediationsdk;

import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.C14096t8;
import com.json.NetworkDataStore;
import com.json.environment.StringUtils;
import com.json.mediationsdk.adunit.adapter.AdapterDebugInterface;
import com.json.mediationsdk.adunit.adapter.BaseAdapter;
import com.json.mediationsdk.adunit.adapter.internal.AdapterAPSDataInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.json.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.c */
/* JADX INFO: loaded from: classes2.dex */
public class C13747c {

    /* JADX INFO: renamed from: k */
    private static final String f101413k = "IronSource";

    /* JADX INFO: renamed from: l */
    private static final String f101414l = "com.ironsource.adapters";

    /* JADX INFO: renamed from: m */
    private static final String f101415m = "aps";

    /* JADX INFO: renamed from: n */
    private static final C13747c f101416n = new C13747c();

    /* JADX INFO: renamed from: o */
    private static final Object f101417o = new Object();

    /* JADX INFO: renamed from: c */
    private String f101420c;

    /* JADX INFO: renamed from: d */
    private String f101421d;

    /* JADX INFO: renamed from: e */
    private Boolean f101422e;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f101425h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    private C14096t8 f101426i = new C14096t8();

    /* JADX INFO: renamed from: j */
    private final NetworkDataStore f101427j = new NetworkDataStore();

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, AbstractAdapter> f101418a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap<String, AdapterBaseWrapper> f101419b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    private final ConcurrentHashMap<String, List<String>> f101423f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    private final ConcurrentHashMap<IronSource.AD_UNIT, JSONObject> f101424g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.c$a */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f101428a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            f101428a = iArr;
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101428a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101428a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101428a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private AbstractAdapter m96212a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.ironsource.adapters." + StringUtils.toLowerCase(str2) + "." + str2 + "Adapter");
            return (AbstractAdapter) cls.getMethod(IronSourceConstants.START_ADAPTER, String.class).invoke(cls, str);
        } catch (Exception e3) {
            String str3 = "Error while loading adapter - exception = " + e3.getLocalizedMessage();
            m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str3);
            m96220a(str3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private AdapterBaseInterface m96213a(String str, String str2, NetworkSettings networkSettings) {
        if (networkSettings.isCustomNetwork() && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            IronLog.INTERNAL.error("missing package definition for " + str);
            return null;
        }
        String str3 = (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkPackage() : f101414l) + "." + str2;
        try {
            BaseAdapter baseAdapter = (BaseAdapter) Class.forName(str3).newInstance();
            IronLog.INTERNAL.info(str3 + " was allocated (adapter version: " + baseAdapter.getAdapterVersion() + ", sdk version: " + baseAdapter.getNetworkSDKVersion() + ")");
            m96219a(baseAdapter);
            this.f101426i.m98372a(baseAdapter, networkSettings);
            this.f101419b.put(str, new AdapterBaseWrapper(baseAdapter, networkSettings));
            return baseAdapter;
        } catch (Exception unused) {
            if (networkSettings.isCustomNetwork()) {
                String str4 = "failed to load " + str3;
                IronLog.INTERNAL.error(str4);
                m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str4);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private BaseAdAdapter<?, ?> m96214a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        if (networkSettings.isCustomNetwork() && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            IronLog.INTERNAL.error("missing package definition for " + networkSettings.getProviderTypeForReflection());
            return null;
        }
        String str = (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkPackage() : f101414l) + "." + (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkAdapterName(ad_unit) : networkSettings.getProviderTypeForReflection());
        try {
            return (BaseAdAdapter) Class.forName(str).getConstructor(NetworkSettings.class).newInstance(networkSettings);
        } catch (Exception unused) {
            if (networkSettings.isCustomNetwork()) {
                String str2 = "failed to load " + str;
                IronLog.INTERNAL.error(str2);
                m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m96215a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null || TextUtils.isEmpty(ad_unit.toString())) {
            return "";
        }
        return ad_unit.toString().substring(0, 1).toUpperCase(Locale.getDefault()) + ad_unit.toString().substring(1);
    }

    /* JADX INFO: renamed from: a */
    private void m96216a(int i3, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("reason", str);
            }
            C13627ji.m95518i().mo94818a(new C13657kb(i3, jSONObject));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m96217a(AbstractAdapter abstractAdapter) {
        if (!StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals(f101415m) || this.f101424g.size() == 0) {
            return;
        }
        for (IronSource.AD_UNIT ad_unit : this.f101424g.keySet()) {
            try {
                JSONObject jSONObject = this.f101424g.get(ad_unit);
                if (jSONObject != null && jSONObject.length() > 0 && (abstractAdapter instanceof SetAPSInterface)) {
                    ((SetAPSInterface) abstractAdapter).setAPSData(ad_unit, jSONObject);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                String str = "error while setting aps data: " + e3.getLocalizedMessage();
                m96216a(IronSourceConstants.f102052xc224612d, str);
                m96228b(str);
            }
        }
        this.f101424g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m96218a(IronSource.AD_UNIT ad_unit, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            m96216a(IronSourceConstants.f102052xc224612d, "APSData is empty");
            m96220a("APSData is empty");
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            if (!this.f101418a.isEmpty()) {
                for (AbstractAdapter abstractAdapter : this.f101418a.values()) {
                    if (StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals(f101415m) && (abstractAdapter instanceof SetAPSInterface)) {
                        ((SetAPSInterface) abstractAdapter).setAPSData(ad_unit, jSONObject2);
                        return;
                    }
                }
            }
            for (AdapterBaseWrapper adapterBaseWrapper : this.f101419b.values()) {
                if (StringUtils.toLowerCase(adapterBaseWrapper.getSettings().getProviderTypeForReflection()).equals(f101415m)) {
                    AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                    if (adapterBaseInterface != null) {
                        ((AdapterAPSDataInterface) adapterBaseInterface).setAPSData(ad_unit, jSONObject2);
                        return;
                    }
                    return;
                }
            }
            synchronized (f101417o) {
                this.f101424g.put(ad_unit, jSONObject2);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            String str = "error while setting APSData: " + e3.getLocalizedMessage();
            m96216a(IronSourceConstants.f102052xc224612d, str);
            m96220a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96219a(AdapterBaseInterface adapterBaseInterface) {
        Boolean bool = this.f101422e;
        if (bool == null || !(adapterBaseInterface instanceof AdapterDebugInterface)) {
            return;
        }
        try {
            ((AdapterDebugInterface) adapterBaseInterface).setAdapterDebug(bool.booleanValue());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            String str = "error while setting adapterDebug of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e3.getLocalizedMessage();
            m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
            m96228b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96220a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 3);
    }

    /* JADX INFO: renamed from: a */
    private void m96221a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (!next.equalsIgnoreCase(ad_unit.toString())) {
                ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
                if (!next.equalsIgnoreCase(ad_unit.toString())) {
                    ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
                    if (next.equalsIgnoreCase(ad_unit.toString())) {
                    }
                }
            }
            m96218a(ad_unit, jSONObjectOptJSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96222a(JSONObject jSONObject, AbstractAdapter abstractAdapter, String str) {
        if (str.equalsIgnoreCase("IronSource") && this.f101425h.compareAndSet(false, true)) {
            m96228b("SDK5 earlyInit  <" + str + ">");
            try {
                abstractAdapter.earlyInit(this.f101420c, this.f101421d, jSONObject);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                String str2 = "error while calling early init for " + abstractAdapter.getProviderName() + ": " + e3.getLocalizedMessage();
                m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                IronLog.INTERNAL.error(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m96223a(String str, AbstractAdapter abstractAdapter) {
        return (abstractAdapter == null || abstractAdapter.getProviderNetworkKey() == null || !abstractAdapter.getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m96224a(String str, AdapterBaseWrapper adapterBaseWrapper) {
        return (adapterBaseWrapper == null || adapterBaseWrapper.getSettings().getProviderNetworkKey() == null || !adapterBaseWrapper.getSettings().getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static C13747c m96225b() {
        return f101416n;
    }

    /* JADX INFO: renamed from: b */
    private String m96226b(NetworkSettings networkSettings) {
        return networkSettings.isMultipleInstances() ? networkSettings.getProviderDefaultInstance() : networkSettings.getProviderName();
    }

    /* JADX INFO: renamed from: b */
    private void m96227b(AbstractAdapter abstractAdapter) {
        Boolean bool = this.f101422e;
        if (bool != null) {
            try {
                abstractAdapter.setAdapterDebug(bool);
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                String str = "error while setting adapterDebug of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
                m96228b(str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m96228b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 0);
    }

    /* JADX INFO: renamed from: c */
    private String m96229c(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        return ((uuid == null || ad_unit != IronSource.AD_UNIT.NATIVE_AD) ? "" : uuid.toString()) + "-" + ad_unit.toString() + "-" + networkSettings.getProviderName();
    }

    /* JADX INFO: renamed from: c */
    private void m96230c(AbstractAdapter abstractAdapter) {
        for (String str : this.f101423f.keySet()) {
            try {
                List<String> list = this.f101423f.get(str);
                IronSourceUtils.sendAutomationLog(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
                if (list != null) {
                    abstractAdapter.setMetaData(str, list);
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                String str2 = "error while setting metadata of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                m96228b(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractAdapter m96231a(NetworkSettings networkSettings) {
        return m96212a(m96226b(networkSettings), networkSettings.getProviderTypeForReflection());
    }

    /* JADX INFO: renamed from: a */
    public AbstractAdapter m96232a(NetworkSettings networkSettings, JSONObject jSONObject, boolean z2) {
        String coreSDKVersion;
        String strM96226b = m96226b(networkSettings);
        String providerTypeForReflection = z2 ? "IronSource" : networkSettings.getProviderTypeForReflection();
        synchronized (f101417o) {
            try {
                if (this.f101418a.containsKey(strM96226b)) {
                    return this.f101418a.get(strM96226b);
                }
                AbstractAdapter abstractAdapterM96212a = m96212a(strM96226b, providerTypeForReflection);
                if (abstractAdapterM96212a == null) {
                    m96220a(strM96226b + " adapter was not loaded");
                    return null;
                }
                abstractAdapterM96212a.setProviderNetworkKey(networkSettings.getProviderNetworkKey());
                try {
                    coreSDKVersion = abstractAdapterM96212a.getCoreSDKVersion();
                } catch (Throwable th) {
                    C13582i9.m95343d().m95345a(th);
                    String str = "error while retrieving coreSDKVersion " + abstractAdapterM96212a.getProviderName() + ": " + th.getLocalizedMessage();
                    m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
                    IronLog.INTERNAL.error(str);
                    coreSDKVersion = "Unknown";
                }
                m96228b(strM96226b + " was allocated (adapter version: " + abstractAdapterM96212a.getVersion() + ", sdk version: " + coreSDKVersion + ")");
                m96230c(abstractAdapterM96212a);
                this.f101427j.m94308a(abstractAdapterM96212a);
                m96217a(abstractAdapterM96212a);
                this.f101426i.m98371a(abstractAdapterM96212a, networkSettings);
                m96227b(abstractAdapterM96212a);
                m96222a(jSONObject, abstractAdapterM96212a, providerTypeForReflection);
                this.f101418a.put(strM96226b, abstractAdapterM96212a);
                return abstractAdapterM96212a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public BaseAdAdapter<?, ?> m96233a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        BaseAdAdapter<?, ?> baseAdAdapterM96214a = m96214a(networkSettings, ad_unit);
        if (baseAdAdapterM96214a != null || networkSettings.isCustomNetwork()) {
            return baseAdAdapterM96214a;
        }
        AbstractAdapter abstractAdapterM96231a = m96231a(networkSettings);
        if (abstractAdapterM96231a != null) {
            return AbstractC13743a.m96176a(abstractAdapterM96231a, networkSettings, ad_unit, uuid);
        }
        String str = "error creating ad adapter " + networkSettings.getProviderName();
        m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
        IronLog.INTERNAL.error(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, AbstractAdapter> m96234a() {
        return this.f101418a;
    }

    /* JADX INFO: renamed from: a */
    public void m96235a(@NotNull NetworkData c13794v) {
        String str;
        if (c13794v.getNetworkData().length() == 0) {
            str = "empty network data";
        } else {
            if (!TextUtils.isEmpty(c13794v.getNetworkName())) {
                this.f101427j.m94310a(c13794v);
                c13794v.m96816a(this.f101418a.values(), this.f101419b.values());
                c13794v.m96817b();
                if (StringUtils.toLowerCase(c13794v.getNetworkName()).equals(f101415m)) {
                    m96221a(c13794v.getNetworkData());
                    return;
                }
                return;
            }
            str = "empty network key";
        }
        m96216a(IronSourceConstants.f102052xc224612d, str);
        m96220a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m96236a(String str, List<String> list) {
        synchronized (f101417o) {
            try {
                this.f101423f.put(str, list);
                if (!this.f101418a.isEmpty()) {
                    IronSourceUtils.sendAutomationLog("setMetaData key = " + str + ", values = " + list);
                    for (AbstractAdapter abstractAdapter : this.f101418a.values()) {
                        try {
                            abstractAdapter.setMetaData(str, list);
                        } catch (Throwable th) {
                            C13582i9.m95343d().m95345a(th);
                            String str2 = "error while setting metadata of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                            m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                            m96228b(str2);
                        }
                    }
                }
                for (AdapterBaseWrapper adapterBaseWrapper : this.f101419b.values()) {
                    AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                    if (!adapterBaseWrapper.getSettings().isCustomNetwork() && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                        try {
                            ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
                        } catch (Exception e3) {
                            C13582i9.m95343d().m95345a(e3);
                            String str3 = "error while setting metadata of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e3.getLocalizedMessage();
                            m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str3);
                            m96228b(str3);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96237a(boolean z2) {
        synchronized (f101417o) {
            try {
                this.f101422e = Boolean.valueOf(z2);
                Iterator<AbstractAdapter> it = this.f101418a.values().iterator();
                while (it.hasNext()) {
                    m96227b(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public AdapterBaseInterface m96238b(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        JSONObject rewardedVideoSettings;
        String strM96226b = networkSettings.isCustomNetwork() ? m96226b(networkSettings) : m96229c(networkSettings, ad_unit, uuid);
        if (this.f101419b.containsKey(strM96226b)) {
            return this.f101419b.get(strM96226b).getAdapterBaseInterface();
        }
        AdapterBaseInterface adapterBaseInterfaceM96213a = m96213a(strM96226b, networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkAdapterName(null) : networkSettings.getProviderTypeForReflection(), networkSettings);
        if (adapterBaseInterfaceM96213a != null || networkSettings.isCustomNetwork()) {
            this.f101427j.m94309a(this.f101419b.put(strM96226b, new AdapterBaseWrapper(adapterBaseInterfaceM96213a, networkSettings)));
            return adapterBaseInterfaceM96213a;
        }
        int i3 = a.f101428a[ad_unit.ordinal()];
        if (i3 == 1) {
            rewardedVideoSettings = networkSettings.getRewardedVideoSettings();
        } else if (i3 == 2) {
            rewardedVideoSettings = networkSettings.getInterstitialSettings();
        } else if (i3 != 3) {
            rewardedVideoSettings = i3 != 4 ? null : networkSettings.getNativeAdSettings();
        } else {
            rewardedVideoSettings = networkSettings.getBannerSettings();
        }
        AbstractAdapter abstractAdapterM96232a = m96232a(networkSettings, rewardedVideoSettings, false);
        if (abstractAdapterM96232a != null) {
            C13792u c13792u = new C13792u(abstractAdapterM96232a);
            this.f101419b.put(strM96226b, new AdapterBaseWrapper(c13792u, networkSettings));
            return c13792u;
        }
        String str = "error creating network adapter " + networkSettings.getProviderName();
        m96216a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
        IronLog.INTERNAL.error(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m96239b(String str, String str2) {
        this.f101420c = str;
        this.f101421d = str2;
    }

    /* JADX INFO: renamed from: b */
    public void m96240b(boolean z2) {
        synchronized (f101417o) {
            this.f101426i.m98374a(z2);
            this.f101426i.m98373a(this.f101418a, this.f101419b);
        }
    }

    /* JADX INFO: renamed from: c */
    public ConcurrentHashMap<String, List<String>> m96241c() {
        return this.f101423f;
    }

    /* JADX INFO: renamed from: d */
    public ConcurrentHashMap<String, AdapterBaseWrapper> m96242d() {
        return this.f101419b;
    }

    /* JADX INFO: renamed from: e */
    public void m96243e() {
        this.f101418a.clear();
        this.f101419b.clear();
    }
}
