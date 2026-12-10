package com.arkivanov.mvikotlin.core.p039rx;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\fR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/ObserverImpl;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "Lkotlin/Function0;", "", "onComplete", "Lkotlin/Function1;", "onNext", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "value", "(Ljava/lang/Object;)V", "()V", "a", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ObserverImpl<T> implements Observer<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 onComplete;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onNext;

    public ObserverImpl(Function0 function0, Function1 function1) {
        this.onComplete = function0;
        this.onNext = function1;
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.Observer
    public void onComplete() {
        Function0 function0 = this.onComplete;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.Observer
    public void onNext(Object value) {
        Function1 function1 = this.onNext;
        if (function1 != null) {
            function1.invoke(value);
        }
    }
}
