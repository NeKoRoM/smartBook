package com.kursx.smartbook.shared.mvp;

import com.kursx.smartbook.shared.mvp.MvpView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "", "mvpView", "", "l", "(Lcom/kursx/smartbook/shared/mvp/MvpView;)V", "s", "()Lcom/kursx/smartbook/shared/mvp/MvpView;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface MvpPresenter<V extends MvpView> {
    /* JADX INFO: renamed from: l */
    void mo108886l(MvpView mvpView);

    /* JADX INFO: renamed from: s */
    MvpView mo108887s();
}
