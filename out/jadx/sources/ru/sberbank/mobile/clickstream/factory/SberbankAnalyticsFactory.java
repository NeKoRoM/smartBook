package ru.sberbank.mobile.clickstream.factory;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.room.Room;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.YandexMetrica;
import ru.sberbank.mobile.clickstream.AppMetricaDataSender;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsInputHandlerGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsMetaAndProfileGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsNetworkGateway;
import ru.sberbank.mobile.clickstream.handler.ITimerHandler;
import ru.sberbank.mobile.clickstream.handler.TimerHandler;
import ru.sberbank.mobile.clickstream.inputhandler.SberbankAnalyticsInputHandlerGatewayImpl;
import ru.sberbank.mobile.clickstream.inputhandler.processor.SberbankAnalyticsTextInputEntitiesFactory;
import ru.sberbank.mobile.clickstream.interactor.SberbankAnalyticsMediator;
import ru.sberbank.mobile.clickstream.interactor.SberbankAnalyticsMediatorImpl;
import ru.sberbank.mobile.clickstream.meta.SberbankAnalyticsMetaAndProfileGatewayImpl;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEntity;
import ru.sberbank.mobile.clickstream.network.SberbankAnalyticsNetworkGatewayImpl;
import ru.sberbank.mobile.clickstream.p434db.SberbankAnalyticsDBGatewayImpl;
import ru.sberbank.mobile.clickstream.p434db.StubSberbankAnalyticsDBGatewayImpl;
import ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDB;
import ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractorImpl;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class SberbankAnalyticsFactory {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsConfigurator f187918a;

    /* JADX INFO: renamed from: b */
    private final Context f187919b;

    public SberbankAnalyticsFactory(SberbankAnalyticsConfigurator sberbankAnalyticsConfigurator, Context context) {
        this.f187918a = (SberbankAnalyticsConfigurator) Preconditions.m165884a(sberbankAnalyticsConfigurator);
        this.f187919b = (Context) Preconditions.m165884a(context);
    }

    /* JADX INFO: renamed from: a */
    private SberbankAnalyticsDBGateway m165754a() {
        if (!this.f187918a.mo165611g()) {
            return new StubSberbankAnalyticsDBGatewayImpl();
        }
        return new SberbankAnalyticsDBGatewayImpl(new SberbankAnalyticsDBInteractorImpl(((SberbankAnalyticsDB) Room.m40506a(this.f187919b, SberbankAnalyticsDB.class, "sberbank_analytics.db").m40544e().m40543d()).mo165661F()), new AppMetricaDataSender(m165760h()));
    }

    /* JADX INFO: renamed from: b */
    private SberbankAnalyticsEntity m165755b() {
        return new SberbankAnalyticsEntity(this.f187918a.mo165613i());
    }

    /* JADX INFO: renamed from: c */
    private SberbankAnalyticsInputHandlerGateway m165756c() {
        return new SberbankAnalyticsInputHandlerGatewayImpl(SberbankAnalyticsTextInputEntitiesFactory.m165773a());
    }

    /* JADX INFO: renamed from: e */
    private SberbankAnalyticsMetaAndProfileGateway m165757e() {
        return new SberbankAnalyticsMetaAndProfileGatewayImpl(this.f187918a.mo165609e(), this.f187918a.mo165607c());
    }

    /* JADX INFO: renamed from: f */
    private SberbankAnalyticsNetworkGateway m165758f() {
        return new SberbankAnalyticsNetworkGatewayImpl(this.f187918a);
    }

    /* JADX INFO: renamed from: g */
    private ITimerHandler m165759g(final SberbankAnalyticsEntity sberbankAnalyticsEntity) {
        HandlerThread handlerThread = new HandlerThread("Timer thread");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        sberbankAnalyticsEntity.getClass();
        return new TimerHandler(looper, new Runnable() { // from class: i2.a
            @Override // java.lang.Runnable
            public final void run() {
                sberbankAnalyticsEntity.m165833k();
            }
        }, this.f187918a.mo165608d());
    }

    /* JADX INFO: renamed from: h */
    private IReporter m165760h() {
        YandexMetrica.activateReporter(this.f187919b, ReporterConfig.newConfigBuilder("7a601a33-bd3d-436a-a6f7-5c9e2b07c912").build());
        return YandexMetrica.getReporter(this.f187919b, "7a601a33-bd3d-436a-a6f7-5c9e2b07c912");
    }

    /* JADX INFO: renamed from: d */
    public SberbankAnalyticsMediator m165761d() {
        SberbankAnalyticsEntity sberbankAnalyticsEntityM165755b = m165755b();
        return new SberbankAnalyticsMediatorImpl(m165758f(), m165754a(), m165757e(), m165756c(), sberbankAnalyticsEntityM165755b, this.f187918a, m165759g(sberbankAnalyticsEntityM165755b));
    }
}
