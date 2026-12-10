package com.arkivanov.mvikotlin.core.p039rx.internal;

import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\r\u0010\u0006R$\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00008\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BehaviorSubjectImpl;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BehaviorSubject;", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)V", "value", "e", "<set-?>", "c", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class BehaviorSubjectImpl<T> extends BaseSubject<T> implements BehaviorSubject<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private volatile Object value;

    public BehaviorSubjectImpl(Object obj) {
        this.value = obj;
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.BaseSubject
    /* JADX INFO: renamed from: d */
    protected void mo55227d(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        super.mo55227d(observer);
        observer.onNext(getValue());
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.BaseSubject
    /* JADX INFO: renamed from: e */
    protected void mo55228e(Object value) {
        super.mo55228e(value);
        this.value = value;
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.BehaviorSubject
    public Object getValue() {
        return this.value;
    }
}
