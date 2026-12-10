package com.json;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.json.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.t8 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\u0005\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004J.\u0010\u0005\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\rJ\u0018\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bJ\"\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\rR(\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\n\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/ironsource/t8;", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "settings", "", "a", "(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Ljava/lang/Boolean;", "", PglCryptUtils.KEY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "consentValue", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ironsource/mediationsdk/AbstractAdapter;", "adapters", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseWrapper;", "networkAdapters", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;", "adapter", "cmpId", C13672kq.f100972b, "<set-?>", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", C14170v8.i.f104243b0, "Lcom/ironsource/ce;", "Lcom/ironsource/ce;", "()Lcom/ironsource/ce;", "deviceInfoService", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14096t8 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private Boolean consent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13358ce deviceInfoService = C13439el.INSTANCE.m94448d().mo94422f();

    /* JADX INFO: renamed from: a */
    private final int m98365a(String message) {
        return Log.i("ironSourceSDK: GENERAL", message);
    }

    /* JADX INFO: renamed from: a */
    private final Boolean m98366a(NetworkSettings settings) {
        if (settings == null || settings.isCustomNetwork()) {
            return this.consent;
        }
        return settings.getApplicationSettings().has(C14133u8.f103886a) ? Boolean.valueOf(settings.getApplicationSettings().optBoolean(C14133u8.f103886a)) : this.consent;
    }

    /* JADX INFO: renamed from: b */
    private final void m98367b(String message) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(message)) {
                jSONObject.put("reason", message);
            }
            C13627ji.m95518i().mo94818a(new C13657kb(IronSourceConstants.TROUBLESHOOTING_CONSENT_INTERNAL_ERROR, jSONObject));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getConsent() {
        return this.consent;
    }

    /* JADX INFO: renamed from: a */
    public final void m98369a(int cmpId) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, cmpId + ';' + this.deviceInfoService.mo93910H(ContextProvider.getInstance().getApplicationContext()));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(ExceptionsKt.m150663b(e3));
        }
        C13994rp.m97779i().mo94818a(new C13657kb(42, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    public final void m98370a(int cmpId, @NotNull ConcurrentHashMap<String, NetworkSettings> providerSettings) {
        JSONObject applicationSettings;
        Intrinsics.m151744j(providerSettings, "providerSettings");
        m98365a("TCF Additional Consent: " + this.deviceInfoService.mo93910H(ContextProvider.getInstance().getApplicationContext()));
        m98365a("CMP ID: " + cmpId);
        m98365a("Network Consent Reporting:");
        m98365a("----------------------------");
        Collection<NetworkSettings> collectionValues = providerSettings.values();
        Intrinsics.m151743i(collectionValues, "providerSettings.values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if (networkSettings.getProviderDefaultInstance() != null && !Intrinsics.m151739e(networkSettings.getProviderDefaultInstance(), IronSourceConstants.SUPERSONIC_CONFIG_NAME) && (applicationSettings = networkSettings.getApplicationSettings()) != null && applicationSettings.has(C14133u8.f103886a)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<NetworkSettings> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((NetworkSettings) obj2).getProviderDefaultInstance())) {
                arrayList2.add(obj2);
            }
        }
        for (NetworkSettings networkSettings2 : arrayList2) {
            StringBuilder sb = new StringBuilder();
            sb.append(networkSettings2.getProviderDefaultInstance());
            sb.append(": ");
            JSONObject applicationSettings2 = networkSettings2.getApplicationSettings();
            sb.append(applicationSettings2 != null ? Boolean.valueOf(applicationSettings2.optBoolean(C14133u8.f103886a)) : null);
            m98365a(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98371a(@NotNull AbstractAdapter adapter, @Nullable NetworkSettings settings) {
        Intrinsics.m151744j(adapter, "adapter");
        try {
            Boolean boolM98366a = m98366a(settings);
            if (boolM98366a != null) {
                adapter.setNewConsent(boolM98366a.booleanValue());
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "error while setting consent of " + adapter.getProviderName() + ": " + th.getLocalizedMessage();
            m98367b(str);
            IronLog.INTERNAL.error(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98372a(@NotNull AdapterBaseInterface adapter, @Nullable NetworkSettings settings) {
        Intrinsics.m151744j(adapter, "adapter");
        try {
            Boolean boolM98366a = m98366a(settings);
            if (boolM98366a == null || !(adapter instanceof AdapterConsentInterface)) {
                return;
            }
            ((AdapterConsentInterface) adapter).setConsent(boolM98366a.booleanValue());
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            StringBuilder sb = new StringBuilder();
            sb.append("error while setting consent of ");
            sb.append(settings != null ? settings.getProviderName() : null);
            sb.append(": ");
            sb.append(th.getLocalizedMessage());
            String string = sb.toString();
            m98367b(string);
            IronLog.INTERNAL.error(string);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98373a(@NotNull ConcurrentHashMap<String, AbstractAdapter> adapters, @NotNull ConcurrentHashMap<String, AdapterBaseWrapper> networkAdapters) {
        Unit unit;
        Intrinsics.m151744j(adapters, "adapters");
        Intrinsics.m151744j(networkAdapters, "networkAdapters");
        for (AbstractAdapter adapter : adapters.values()) {
            Intrinsics.m151743i(adapter, "adapter");
            m98371a(adapter, (NetworkSettings) null);
        }
        for (AdapterBaseWrapper adapterBaseWrapper : networkAdapters.values()) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
            if (adapterBaseInterface != null) {
                m98372a(adapterBaseInterface, adapterBaseWrapper.getSettings());
                unit = Unit.f175455a;
            } else {
                unit = null;
            }
            if (unit == null) {
                IronLog.INTERNAL.error("adapter is null");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98374a(boolean consentValue) {
        this.consent = Boolean.valueOf(consentValue);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC13358ce getDeviceInfoService() {
        return this.deviceInfoService;
    }
}
