package ru.sberbank.mobile.clickstream;

import com.yandex.metrica.IReporter;
import java.util.HashMap;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class AppMetricaDataSender {

    /* JADX INFO: renamed from: a */
    private final IReporter f187849a;

    public AppMetricaDataSender(IReporter iReporter) {
        this.f187849a = (IReporter) Preconditions.m165884a(iReporter);
    }

    /* JADX INFO: renamed from: a */
    public void m165597a(boolean z2, int i3, int i4) {
        HashMap map = new HashMap();
        map.put("Осталось в БД", Integer.valueOf(i4));
        if (!z2) {
            this.f187849a.reportEvent("FromSberAnalyticsToAppMetrica: Событие не отправлено", map);
        } else {
            map.put("Отправлено событий", Integer.valueOf(i3));
            this.f187849a.reportEvent("FromSberAnalyticsToAppMetrica: Событие отправлено успешно", map);
        }
    }
}
