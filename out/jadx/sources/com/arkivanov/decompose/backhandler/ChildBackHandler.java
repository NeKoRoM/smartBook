package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackHandler;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u001c\u0010\u0007\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "", "start", "()V", "stop", "", "isEnabled", "()Z", "setEnabled", "(Z)V", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ChildBackHandler extends BackHandler {
    void setEnabled(boolean z2);

    void start();

    void stop();
}
