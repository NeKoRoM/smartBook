package com.arkivanov.mvikotlin.core.p039rx.internal;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.utils.internal.InternalMviKotlinApi;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@InternalMviKotlinApi
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/Subject;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "value", "", "onNext", "(Ljava/lang/Object;)V", "onComplete", "()V", "", "isActive", "()Z", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Subject<T> extends Observer<T> {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: a */
    Disposable mo55226a(Observer observer);

    boolean isActive();

    @Override // com.arkivanov.mvikotlin.core.p039rx.Observer
    void onComplete();

    @Override // com.arkivanov.mvikotlin.core.p039rx.Observer
    void onNext(Object value);
}
