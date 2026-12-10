package com.yandex.varioqub.appmetricaadapter;

import android.content.Context;
import com.json.C13672kq;
import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import com.yandex.varioqub.analyticadapter.VarioqubConfigAdapter;
import com.yandex.varioqub.analyticadapter.data.ConfigData;
import com.yandex.varioqub.appmetricaadapter.impl.AbstractC22942e;
import com.yandex.varioqub.appmetricaadapter.impl.C22948k;
import com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d;
import com.yandex.varioqub.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000  2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m150671d2 = {"Lcom/yandex/varioqub/appmetricaadapter/AppMetricaAdapter;", "Lcom/yandex/varioqub/analyticadapter/VarioqubConfigAdapter;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/yandex/varioqub/analyticadapter/AdapterIdentifiersCallback;", "callback", "", "requestDeviceId", "(Lcom/yandex/varioqub/analyticadapter/AdapterIdentifiersCallback;)V", "requestUserId", "", C13672kq.f100974d, "setExperiments", "(Ljava/lang/String;)V", "", "", "triggeredTestIds", "setTriggeredTestIds", "(Ljava/util/Set;)V", "Lcom/yandex/varioqub/analyticadapter/data/ConfigData;", "configData", "reportConfigChanged", "(Lcom/yandex/varioqub/analyticadapter/data/ConfigData;)V", "apiKey", "a", "e", "Ljava/lang/String;", "getAdapterName", "()Ljava/lang/String;", "adapterName", "f", "Companion", "appmetrica-adapter_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class AppMetricaAdapter implements VarioqubConfigAdapter {

    /* JADX INFO: renamed from: a */
    private final Context f162251a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22941d f162252b = AbstractC22942e.m143673a();

    /* JADX INFO: renamed from: c */
    private String f162253c = "";

    /* JADX INFO: renamed from: d */
    private Set f162254d = SetsKt.m151242e();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String adapterName = "AppMetricaAdapter";

    public AppMetricaAdapter(Context context) {
        this.f162251a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m143667a(String apiKey) {
        this.f162252b.mo143669a(this.f162251a, apiKey);
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigAdapter
    public String getAdapterName() {
        return this.adapterName;
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigReporter
    public void reportConfigChanged(ConfigData configData) {
        InterfaceC22941d interfaceC22941d = this.f162252b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("old_config", configData.getOldConfigVersion());
        linkedHashMap.put("new_config", configData.getNewConfigVersion());
        linkedHashMap.put("timestamp", Long.valueOf(configData.getConfigLoadTimestamp()));
        interfaceC22941d.mo143671b(linkedHashMap);
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigClientIdentifiersProvider
    public void requestDeviceId(AdapterIdentifiersCallback callback) {
        this.f162252b.mo143672c(this.f162251a, callback);
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigClientIdentifiersProvider
    public void requestUserId(AdapterIdentifiersCallback callback) {
        this.f162252b.mo143668a(this.f162251a, callback);
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigReporter
    public void setExperiments(String experiments) {
        this.f162253c = experiments;
        Objects.toString(this.f162254d);
        InterfaceC22941d interfaceC22941d = this.f162252b;
        C22948k c22948k = new C22948k();
        c22948k.f162261a = this.f162253c;
        c22948k.f162262b = CollectionsKt.m151139p1(this.f162254d);
        interfaceC22941d.mo143670a(MessageNano.toByteArray(c22948k));
    }

    @Override // com.yandex.varioqub.analyticadapter.VarioqubConfigReporter
    public void setTriggeredTestIds(Set triggeredTestIds) {
        Objects.toString(triggeredTestIds);
        Set setT1 = CollectionsKt.m151147t1(triggeredTestIds);
        this.f162254d = setT1;
        Objects.toString(setT1);
        InterfaceC22941d interfaceC22941d = this.f162252b;
        C22948k c22948k = new C22948k();
        c22948k.f162261a = this.f162253c;
        c22948k.f162262b = CollectionsKt.m151139p1(this.f162254d);
        interfaceC22941d.mo143670a(MessageNano.toByteArray(c22948k));
    }
}
