package ru.sberbank.mobile.clickstream.boundary;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsDefaultConfigurator;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsDefaultConfiguratorManager;
import ru.sberbank.mobile.clickstream.factory.DefaultNetworkFactory;
import ru.sberbank.mobile.clickstream.factory.NetworkFactory;
import ru.sberbank.mobile.clickstream.factory.SberbankAnalyticsFactory;
import ru.sberbank.mobile.clickstream.interactor.SberbankAnalyticsMediator;
import ru.sberbank.mobile.clickstream.meta.AnalyticsMetaCollector;
import ru.sberbank.mobile.clickstream.meta.AnalyticsProfileCollector;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEvent;
import ru.sberbank.mobile.clickstream.models.data.converters.ConverterToAnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public class SberbankAnalytics implements ISberbankAnalytics {

    /* JADX INFO: renamed from: a */
    private final List f187850a;

    /* JADX INFO: renamed from: b */
    private final SberbankAnalyticsMediator f187851b;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: j */
        private static final NetworkFactory f187852j = new DefaultNetworkFactory();

        /* JADX INFO: renamed from: a */
        private final Context f187853a;

        /* JADX INFO: renamed from: d */
        private SberbankAnalyticsConfigurator f187856d;

        /* JADX INFO: renamed from: e */
        private AnalyticsMetaCollector f187857e;

        /* JADX INFO: renamed from: f */
        private AnalyticsProfileCollector f187858f;

        /* JADX INFO: renamed from: g */
        private String f187859g;

        /* JADX INFO: renamed from: h */
        private boolean f187860h;

        /* JADX INFO: renamed from: i */
        private NetworkFactory f187861i = f187852j;

        /* JADX INFO: renamed from: b */
        private final List f187854b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final List f187855c = new ArrayList();

        public Builder(Context context) {
            this.f187853a = (Context) Preconditions.m165884a(context);
        }

        /* JADX INFO: renamed from: a */
        public ISberbankAnalytics m165600a() {
            if (this.f187856d == null) {
                SberbankAnalyticsDefaultConfiguratorManager sberbankAnalyticsDefaultConfiguratorManager = new SberbankAnalyticsDefaultConfiguratorManager();
                sberbankAnalyticsDefaultConfiguratorManager.m165623j(this.f187857e, this.f187858f);
                String str = this.f187859g;
                if (str != null) {
                    sberbankAnalyticsDefaultConfiguratorManager.m165628o(str);
                }
                sberbankAnalyticsDefaultConfiguratorManager.m165626m(this.f187861i.mo165752a());
                sberbankAnalyticsDefaultConfiguratorManager.m165624k(new ConverterToAnalyticsRequestBean() { // from class: ru.sberbank.mobile.clickstream.boundary.a
                });
                sberbankAnalyticsDefaultConfiguratorManager.m165625l(this.f187860h);
                sberbankAnalyticsDefaultConfiguratorManager.m165627n(this.f187855c);
                this.f187856d = new SberbankAnalyticsDefaultConfigurator(sberbankAnalyticsDefaultConfiguratorManager);
            }
            return new SberbankAnalytics(this.f187854b, new SberbankAnalyticsFactory(this.f187856d, this.f187853a).m165761d());
        }

        /* JADX INFO: renamed from: b */
        public Builder m165601b(boolean z2) {
            this.f187860h = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m165602c(AnalyticsMetaCollector analyticsMetaCollector, AnalyticsProfileCollector analyticsProfileCollector) {
            this.f187857e = (AnalyticsMetaCollector) Preconditions.m165885b(analyticsMetaCollector, "Meta getter can't be null!");
            this.f187858f = (AnalyticsProfileCollector) Preconditions.m165885b(analyticsProfileCollector, "Profile getter can't be null!");
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m165603d(String str) {
            this.f187859g = (String) Preconditions.m165885b(str, "Url can't be null!");
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m165604e(NetworkFactory networkFactory) {
            if (networkFactory == null) {
                networkFactory = f187852j;
            }
            this.f187861i = networkFactory;
            return this;
        }
    }

    private SberbankAnalytics(List list, SberbankAnalyticsMediator sberbankAnalyticsMediator) {
        ArrayList arrayList = new ArrayList();
        this.f187850a = arrayList;
        arrayList.addAll(list);
        this.f187851b = sberbankAnalyticsMediator;
    }

    @Override // ru.sberbank.mobile.clickstream.boundary.ISberbankAnalytics
    /* JADX INFO: renamed from: a */
    public void mo165598a(SberbankAnalyticsEvent sberbankAnalyticsEvent) {
        m165599b(sberbankAnalyticsEvent, null);
    }

    /* JADX INFO: renamed from: b */
    public void m165599b(SberbankAnalyticsEvent sberbankAnalyticsEvent, RequestReadyListener requestReadyListener) {
        this.f187850a.add(requestReadyListener);
        this.f187851b.mo165777a(sberbankAnalyticsEvent);
    }
}
