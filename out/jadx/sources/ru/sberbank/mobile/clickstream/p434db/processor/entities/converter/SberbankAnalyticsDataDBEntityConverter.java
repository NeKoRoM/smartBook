package ru.sberbank.mobile.clickstream.p434db.processor.entities.converter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsProperty;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsDataDBEntity;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;

/* JADX INFO: loaded from: classes9.dex */
public class SberbankAnalyticsDataDBEntityConverter {
    /* JADX INFO: renamed from: a */
    public SberbankAnalyticsDataDBEntity m165749a(AnalyticsData analyticsData) {
        SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity = new SberbankAnalyticsDataDBEntity();
        sberbankAnalyticsDataDBEntity.m165709A(analyticsData.getSyntheticId());
        sberbankAnalyticsDataDBEntity.m165734u(analyticsData.getEventCategory());
        sberbankAnalyticsDataDBEntity.m165733t(analyticsData.getEventAction());
        sberbankAnalyticsDataDBEntity.m165735v(analyticsData.getEventType());
        sberbankAnalyticsDataDBEntity.m165713E(analyticsData.getValue());
        sberbankAnalyticsDataDBEntity.m165712D(analyticsData.getTimeStamp());
        sberbankAnalyticsDataDBEntity.m165736w(analyticsData.getGeoLatitude());
        sberbankAnalyticsDataDBEntity.m165737x(analyticsData.getGeoLongitude());
        sberbankAnalyticsDataDBEntity.m165731r(analyticsData.getCellularProvider());
        sberbankAnalyticsDataDBEntity.m165730q(analyticsData.getBatteryLevel());
        sberbankAnalyticsDataDBEntity.m165732s(analyticsData.getConnectionType());
        sberbankAnalyticsDataDBEntity.m165738y(analyticsData.getInternalIP());
        if (CollectionUtils.m165879c(analyticsData.getProperties())) {
            TreeMap treeMap = new TreeMap();
            for (AnalyticsProperty analyticsProperty : analyticsData.getProperties()) {
                treeMap.put(analyticsProperty.getKey(), analyticsProperty.getValue());
            }
            sberbankAnalyticsDataDBEntity.m165711C(treeMap);
        }
        return sberbankAnalyticsDataDBEntity;
    }

    /* JADX INFO: renamed from: b */
    public AnalyticsData m165750b(SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity) {
        ArrayList arrayList;
        if (CollectionUtils.m165880d(sberbankAnalyticsDataDBEntity.getPropertiesMap())) {
            SortedMap propertiesMap = sberbankAnalyticsDataDBEntity.getPropertiesMap();
            arrayList = new ArrayList();
            for (String str : propertiesMap.keySet()) {
                arrayList.add(new AnalyticsProperty(str, (String) propertiesMap.get(str)));
            }
        } else {
            arrayList = null;
        }
        AnalyticsData analyticsData = new AnalyticsData(sberbankAnalyticsDataDBEntity.getEventCategory(), sberbankAnalyticsDataDBEntity.getEventAction(), sberbankAnalyticsDataDBEntity.getEventType(), sberbankAnalyticsDataDBEntity.getValue(), sberbankAnalyticsDataDBEntity.getTimeStamp(), sberbankAnalyticsDataDBEntity.getGeoLatitude(), sberbankAnalyticsDataDBEntity.getGeoLongitude(), sberbankAnalyticsDataDBEntity.getCellularProvider(), sberbankAnalyticsDataDBEntity.getBatteryLevel(), sberbankAnalyticsDataDBEntity.getConnectionType(), sberbankAnalyticsDataDBEntity.getInternalIP(), arrayList);
        analyticsData.m165817p(sberbankAnalyticsDataDBEntity.getOwnId());
        return analyticsData;
    }

    /* JADX INFO: renamed from: c */
    public List m165751c(List list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m165750b((SberbankAnalyticsDataDBEntity) it.next()));
        }
        return arrayList;
    }
}
