package com.arkivanov.mvikotlin.core.view;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/view/ViewEvents;", "", "Event", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ViewEvents<Event> {
    /* JADX INFO: renamed from: a */
    Disposable mo55274a(Observer observer);
}
