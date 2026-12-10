package com.arkivanov.mvikotlin.core.view;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.p039rx.internal.PublishSubject;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/view/BaseMviView;", "", "Model", "Event", "Lcom/arkivanov/mvikotlin/core/view/MviView;", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "model", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "Lcom/arkivanov/mvikotlin/core/view/ViewRenderer;", "Lcom/arkivanov/mvikotlin/core/view/ViewRenderer;", "c", "()Lcom/arkivanov/mvikotlin/core/view/ViewRenderer;", "renderer", "Lcom/arkivanov/mvikotlin/core/rx/internal/PublishSubject;", "Lcom/arkivanov/mvikotlin/core/rx/internal/PublishSubject;", "subject", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class BaseMviView<Model, Event> implements MviView<Model, Event> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewRenderer renderer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PublishSubject subject;

    @Override // com.arkivanov.mvikotlin.core.view.ViewEvents
    /* JADX INFO: renamed from: a */
    public Disposable mo55274a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.subject.mo55226a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.view.ViewRenderer
    /* JADX INFO: renamed from: b */
    public void mo55256b(Object model) {
        Intrinsics.m151744j(model, "model");
        ViewRenderer renderer = getRenderer();
        if (renderer != null) {
            renderer.mo55256b(model);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected ViewRenderer getRenderer() {
        return this.renderer;
    }
}
