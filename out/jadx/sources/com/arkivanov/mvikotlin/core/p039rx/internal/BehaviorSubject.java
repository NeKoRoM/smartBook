package com.arkivanov.mvikotlin.core.p039rx.internal;

import com.arkivanov.mvikotlin.core.utils.internal.InternalMviKotlinApi;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@InternalMviKotlinApi
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002R\u0012\u0010\u0003\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BehaviorSubject;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/internal/Subject;", "value", "getValue", "()Ljava/lang/Object;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface BehaviorSubject<T> extends Subject<T> {

    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    Object getValue();
}
