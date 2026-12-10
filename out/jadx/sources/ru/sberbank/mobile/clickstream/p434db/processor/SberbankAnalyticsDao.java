package ru.sberbank.mobile.clickstream.p434db.processor;

import androidx.room.Dao;
import java.util.List;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsDataDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsMetaDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsProfileDBEntity;

/* JADX INFO: loaded from: classes.dex */
@Dao
public abstract class SberbankAnalyticsDao {
    /* JADX INFO: renamed from: a */
    public abstract void mo165686a();

    /* JADX INFO: renamed from: b */
    public abstract void mo165687b();

    /* JADX INFO: renamed from: c */
    public abstract void mo165688c(String str);

    /* JADX INFO: renamed from: d */
    public abstract List mo165689d();

    /* JADX INFO: renamed from: e */
    public abstract List mo165690e();

    /* JADX INFO: renamed from: f */
    public abstract List mo165691f(List list, Integer num, Integer num2, int i3);

    /* JADX INFO: renamed from: g */
    public abstract List mo165692g(int i3);

    /* JADX INFO: renamed from: h */
    public abstract SberbankAnalyticsMetaDBEntity mo165693h();

    /* JADX INFO: renamed from: i */
    public abstract SberbankAnalyticsProfileDBEntity mo165694i();

    /* JADX INFO: renamed from: j */
    public abstract SberbankAnalyticsMetaDBEntity mo165695j(int i3);

    /* JADX INFO: renamed from: k */
    public abstract SberbankAnalyticsProfileDBEntity mo165696k(int i3);

    /* JADX INFO: renamed from: l */
    public abstract int mo165697l();

    /* JADX INFO: renamed from: m */
    public abstract long mo165698m(SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity);

    /* JADX INFO: renamed from: n */
    public abstract void mo165699n(SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity);

    /* JADX INFO: renamed from: o */
    public abstract void mo165700o(SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity);

    /* JADX INFO: renamed from: p */
    public abstract void mo165701p();

    /* JADX INFO: renamed from: q */
    public abstract void mo165702q(List list);

    /* JADX INFO: renamed from: r */
    public abstract void mo165703r(List list);

    /* JADX INFO: renamed from: s */
    public abstract void mo165704s(List list);
}
