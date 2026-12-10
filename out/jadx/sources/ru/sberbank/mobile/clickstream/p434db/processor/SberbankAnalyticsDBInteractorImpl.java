package ru.sberbank.mobile.clickstream.p434db.processor;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsDataDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsMetaDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsProfileDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.converter.SberbankAnalyticsDataDBEntityConverter;
import ru.sberbank.mobile.clickstream.utils.AnalyticsTimeFormatUtils;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;
import ru.sberbank.mobile.clickstream.utils.StringUtils;

/* JADX INFO: loaded from: classes14.dex */
public final class SberbankAnalyticsDBInteractorImpl implements SberbankAnalyticsDBInteractor {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsDao f187876a;

    /* JADX INFO: renamed from: b */
    private final SberbankAnalyticsDataDBEntityConverter f187877b = new SberbankAnalyticsDataDBEntityConverter();

    public SberbankAnalyticsDBInteractorImpl(SberbankAnalyticsDao sberbankAnalyticsDao) {
        this.f187876a = (SberbankAnalyticsDao) Preconditions.m165884a(sberbankAnalyticsDao);
    }

    /* JADX INFO: renamed from: l */
    private SortedMap m165673l(int i3) {
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntityMo165695j = this.f187876a.mo165695j(i3);
        if (sberbankAnalyticsMetaDBEntityMo165695j != null) {
            return sberbankAnalyticsMetaDBEntityMo165695j.getMetaMap();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private SortedMap m165674m(int i3) {
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntityMo165696k = this.f187876a.mo165696k(i3);
        if (sberbankAnalyticsProfileDBEntityMo165696k != null) {
            return sberbankAnalyticsProfileDBEntityMo165696k.getProfileMap();
        }
        return null;
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: a */
    public void mo165662a(List list) {
        this.f187876a.mo165702q(list);
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: b */
    public void mo165663b(Date date) {
        this.f187876a.mo165701p();
        this.f187876a.mo165688c(AnalyticsTimeFormatUtils.m165876a(date));
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: c */
    public void mo165664c(List list) {
        this.f187876a.mo165703r(list);
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: d */
    public List mo165665d(List list, int i3) {
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntityMo165693h = this.f187876a.mo165693h();
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntityMo165694i = this.f187876a.mo165694i();
        if (sberbankAnalyticsMetaDBEntityMo165693h.getMetaMap() != null && sberbankAnalyticsProfileDBEntityMo165694i.getProfileMap() != null) {
            List listMo165691f = this.f187876a.mo165691f(list, Integer.valueOf(sberbankAnalyticsMetaDBEntityMo165693h.getOwnId()), Integer.valueOf(sberbankAnalyticsProfileDBEntityMo165694i.getOwnId()), i3);
            if (CollectionUtils.m165879c(listMo165691f)) {
                return this.f187877b.m165751c(listMo165691f);
            }
        }
        return null;
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: e */
    public void mo165666e(Map map) {
        this.f187876a.mo165686a();
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity = new SberbankAnalyticsMetaDBEntity();
        sberbankAnalyticsMetaDBEntity.m165742c(new TreeMap(map));
        this.f187876a.mo165699n(sberbankAnalyticsMetaDBEntity);
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: f */
    public AnalyticsRequestBean mo165667f(int i3) {
        List listMo165692g = this.f187876a.mo165692g(i3);
        if (CollectionUtils.m165877a(listMo165692g)) {
            return null;
        }
        SortedMap sortedMapM165673l = m165673l(((SberbankAnalyticsDataDBEntity) listMo165692g.get(0)).getMetaId());
        SortedMap sortedMapM165674m = m165674m(((SberbankAnalyticsDataDBEntity) listMo165692g.get(0)).getProfileId());
        if (sortedMapM165673l == null || sortedMapM165674m == null) {
            return null;
        }
        return new AnalyticsRequestBean(sortedMapM165673l, sortedMapM165674m, this.f187877b.m165751c(listMo165692g));
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: g */
    public Map mo165668g(List list) {
        HashMap map = new HashMap();
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntityMo165694i = this.f187876a.mo165694i();
        if (sberbankAnalyticsProfileDBEntityMo165694i != null && !CollectionUtils.m165878b(sberbankAnalyticsProfileDBEntityMo165694i.getProfileMap())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String str2 = (String) sberbankAnalyticsProfileDBEntityMo165694i.getProfileMap().get(str);
                if (StringUtils.m165888c(str2)) {
                    map.put(str, str2);
                }
            }
        }
        return map;
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: h */
    public void mo165669h(Map map) {
        this.f187876a.mo165687b();
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity = new SberbankAnalyticsProfileDBEntity();
        sberbankAnalyticsProfileDBEntity.m165745c(new TreeMap(map));
        this.f187876a.mo165700o(sberbankAnalyticsProfileDBEntity);
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: i */
    public void mo165670i(List list) {
        this.f187876a.mo165704s(list);
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: j */
    public int mo165671j() {
        return this.f187876a.mo165697l();
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor
    /* JADX INFO: renamed from: k */
    public long mo165672k(AnalyticsData analyticsData) {
        SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntityM165749a = this.f187877b.m165749a(analyticsData);
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity = (SberbankAnalyticsMetaDBEntity) CollectionUtils.m165881e(this.f187876a.mo165689d());
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity = (SberbankAnalyticsProfileDBEntity) CollectionUtils.m165881e(this.f187876a.mo165690e());
        if (sberbankAnalyticsMetaDBEntity == null || sberbankAnalyticsProfileDBEntity == null) {
            return 0L;
        }
        sberbankAnalyticsDataDBEntityM165749a.m165739z(sberbankAnalyticsMetaDBEntity.getOwnId());
        sberbankAnalyticsDataDBEntityM165749a.m165710B(sberbankAnalyticsProfileDBEntity.getOwnId());
        return this.f187876a.mo165698m(sberbankAnalyticsDataDBEntityM165749a);
    }
}
