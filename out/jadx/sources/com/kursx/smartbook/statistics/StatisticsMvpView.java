package com.kursx.smartbook.statistics;

import com.kursx.smartbook.shared.mvp.MvpView;
import java.util.ArrayList;
import kotlin.Metadata;
import lecho.lib.hellocharts.view.LineChartView;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsMvpView;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "Lkotlin/collections/ArrayList;", "statistics", "", "O", "(Ljava/util/ArrayList;)V", "Llecho/lib/hellocharts/view/LineChartView;", "chart", "E", "(Llecho/lib/hellocharts/view/LineChartView;)V", "", "resId", "", "value", "i", "(ILjava/lang/String;)V", "x", "()I", "w", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface StatisticsMvpView extends MvpView {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: E */
    void mo109150E(LineChartView chart);

    /* JADX INFO: renamed from: O */
    void mo109153O(ArrayList statistics);

    /* JADX INFO: renamed from: i */
    void mo109161i(int resId, String value);

    /* JADX INFO: renamed from: w */
    int mo109162w();

    /* JADX INFO: renamed from: x */
    int mo109163x();
}
