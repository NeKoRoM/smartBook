package com.arkivanov.mvikotlin.core.p039rx;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/Observer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "onComplete", "", "onNext", "value", "(Ljava/lang/Object;)V", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Observer<T> {
    void onComplete();

    void onNext(Object value);
}
