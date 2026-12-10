package com.arkivanov.mvikotlin.core.p039rx;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "", "onComplete", "Lkotlin/Function1;", "onNext", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/mvikotlin/core/rx/Observer;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ObserverKt {
    /* JADX INFO: renamed from: a */
    public static final Observer m55215a(Function0 function0, Function1 function1) {
        return new ObserverImpl(function0, function1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Observer m55216b(Function0 function0, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = null;
        }
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        return m55215a(function0, function1);
    }
}
