package com.kursx.smartbook.statistics;

import com.kursx.smartbook.shared.mvp.MvpPresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.view.DropDown;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "Lcom/kursx/smartbook/shared/view/DropDown;", "spinner", "", "m", "(Lcom/kursx/smartbook/shared/view/DropDown;)V", "onCreate", "()V", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface StatisticsMvpPresenter<V extends MvpView> extends MvpPresenter<V> {
    /* JADX INFO: renamed from: m */
    void mo109190m(DropDown spinner);

    void onCreate();
}
