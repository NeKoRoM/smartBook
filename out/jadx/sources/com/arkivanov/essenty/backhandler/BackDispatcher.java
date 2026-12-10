package com.arkivanov.essenty.backhandler;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J2\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\f¨\u0006\u0015"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isEnabled", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "(Lkotlin/jvm/functions/Function1;)V", "c", "()Z", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "backEvent", "g", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)Z", "f", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)V", "h", "()V", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface BackDispatcher extends BackHandler {
    /* JADX INFO: renamed from: a */
    void mo55094a(Function1 listener);

    /* JADX INFO: renamed from: c */
    boolean mo55095c();

    /* JADX INFO: renamed from: f */
    void mo55096f(BackEvent backEvent);

    /* JADX INFO: renamed from: g */
    boolean mo55097g(BackEvent backEvent);

    /* JADX INFO: renamed from: h */
    void mo55098h();

    boolean isEnabled();
}
