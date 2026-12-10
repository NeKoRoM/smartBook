package com.kursx.smartbook.shared.mvp;

import com.kursx.smartbook.shared.mvp.MvpView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "<init>", "()V", "mvpView", "", "l", "(Lcom/kursx/smartbook/shared/mvp/MvpView;)V", "s", "()Lcom/kursx/smartbook/shared/mvp/MvpView;", "a", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "mMvpView", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class BasePresenter<V extends MvpView> implements MvpPresenter<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MvpView mMvpView;

    @Override // com.kursx.smartbook.shared.mvp.MvpPresenter
    /* JADX INFO: renamed from: l */
    public void mo108886l(MvpView mvpView) {
        Intrinsics.m151744j(mvpView, "mvpView");
        this.mMvpView = mvpView;
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpPresenter
    /* JADX INFO: renamed from: s */
    public MvpView mo108887s() {
        MvpView mvpView = this.mMvpView;
        Intrinsics.m151741g(mvpView);
        return mvpView;
    }
}
