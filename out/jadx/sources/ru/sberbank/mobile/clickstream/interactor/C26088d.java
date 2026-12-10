package ru.sberbank.mobile.clickstream.interactor;

import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;

/* JADX INFO: renamed from: ru.sberbank.mobile.clickstream.interactor.d */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class C26088d implements CollectionUtils.TransformFunction {
    @Override // ru.sberbank.mobile.clickstream.utils.CollectionUtils.TransformFunction
    public final Object apply(Object obj) {
        return Long.valueOf(((AnalyticsData) obj).getSyntheticId());
    }
}
