package com.applovin.impl.mediation;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.C4793oe;
import com.applovin.impl.C5356zj;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {

    /* JADX INFO: renamed from: a */
    private String f56309a;

    /* JADX INFO: renamed from: b */
    private Map f56310b;

    /* JADX INFO: renamed from: c */
    private Bundle f56311c;

    /* JADX INFO: renamed from: d */
    private Bundle f56312d;

    /* JADX INFO: renamed from: e */
    private Boolean f56313e;

    /* JADX INFO: renamed from: f */
    private Boolean f56314f;

    /* JADX INFO: renamed from: g */
    private String f56315g;

    /* JADX INFO: renamed from: h */
    private boolean f56316h;

    /* JADX INFO: renamed from: i */
    private String f56317i;

    /* JADX INFO: renamed from: j */
    private String f56318j;

    /* JADX INFO: renamed from: k */
    private long f56319k;

    /* JADX INFO: renamed from: l */
    private MaxAdFormat f56320l;

    private MaxAdapterParametersImpl() {
    }

    /* JADX INFO: renamed from: a */
    static MaxAdapterParametersImpl m49745a(AbstractC4360fe abstractC4360fe) {
        MaxAdapterParametersImpl maxAdapterParametersImplM49746a = m49746a((C4793oe) abstractC4360fe);
        maxAdapterParametersImplM49746a.f56317i = abstractC4360fe.m47984T();
        maxAdapterParametersImplM49746a.f56318j = abstractC4360fe.m47969D();
        maxAdapterParametersImplM49746a.f56319k = abstractC4360fe.m47968C();
        return maxAdapterParametersImplM49746a;
    }

    /* JADX INFO: renamed from: a */
    static MaxAdapterParametersImpl m49746a(C4793oe c4793oe) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.f56309a = c4793oe.getAdUnitId();
        maxAdapterParametersImpl.f56313e = c4793oe.m50533n();
        maxAdapterParametersImpl.f56314f = c4793oe.m50534o();
        maxAdapterParametersImpl.f56315g = c4793oe.m50520d();
        maxAdapterParametersImpl.f56310b = c4793oe.m50529i();
        maxAdapterParametersImpl.f56311c = c4793oe.m50531l();
        maxAdapterParametersImpl.f56312d = c4793oe.m50524f();
        maxAdapterParametersImpl.f56316h = c4793oe.m50535p();
        return maxAdapterParametersImpl;
    }

    /* JADX INFO: renamed from: a */
    static MaxAdapterParametersImpl m49747a(C5356zj c5356zj, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl maxAdapterParametersImplM49746a = m49746a(c5356zj);
        maxAdapterParametersImplM49746a.f56309a = str;
        maxAdapterParametersImplM49746a.f56320l = maxAdFormat;
        return maxAdapterParametersImplM49746a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
    public MaxAdFormat getAdFormat() {
        return this.f56320l;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getAdUnitId() {
        return this.f56309a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.f56319k;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.f56318j;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public String getConsentString() {
        return this.f56315g;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getCustomParameters() {
        return this.f56312d;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Map<String, Object> getLocalExtraParameters() {
        return this.f56310b;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getServerParameters() {
        return this.f56311c;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.f56317i;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean hasUserConsent() {
        return this.f56313e;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean isAgeRestrictedUser() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean isDoNotSell() {
        return this.f56314f;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public boolean isTesting() {
        return this.f56316h;
    }
}
