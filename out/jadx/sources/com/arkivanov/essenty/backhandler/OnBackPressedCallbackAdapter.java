package com.arkivanov.essenty.backhandler;

import androidx.view.BackEventCompat;
import androidx.view.OnBackPressedCallback;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/OnBackPressedCallbackAdapter;", "Landroidx/activity/OnBackPressedCallback;", "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "dispatcher", "<init>", "(Lcom/arkivanov/essenty/backhandler/BackDispatcher;)V", "Landroidx/activity/BackEventCompat;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "o", "(Landroidx/activity/BackEventCompat;)Lcom/arkivanov/essenty/backhandler/BackEvent;", "", "g", "()V", "backEvent", "i", "(Landroidx/activity/BackEventCompat;)V", "h", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class OnBackPressedCallbackAdapter extends OnBackPressedCallback {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BackDispatcher dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBackPressedCallbackAdapter(BackDispatcher dispatcher) {
        super(dispatcher.isEnabled());
        Intrinsics.m151744j(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        dispatcher.mo55094a(new Function1<Boolean, Unit>() { // from class: com.arkivanov.essenty.backhandler.OnBackPressedCallbackAdapter.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m55111b(boolean z2) {
                OnBackPressedCallbackAdapter.this.m298m(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m55111b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private final BackEvent m55110o(BackEventCompat backEventCompat) {
        BackEvent.SwipeEdge swipeEdge;
        float progress = backEventCompat.getProgress();
        int swipeEdge2 = backEventCompat.getSwipeEdge();
        if (swipeEdge2 != 0) {
            swipeEdge = swipeEdge2 != 1 ? BackEvent.SwipeEdge.UNKNOWN : BackEvent.SwipeEdge.RIGHT;
        } else {
            swipeEdge = BackEvent.SwipeEdge.LEFT;
        }
        return new BackEvent(progress, swipeEdge, backEventCompat.getTouchX(), backEventCompat.getTouchY());
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: f */
    public void mo291f() {
        this.dispatcher.mo55098h();
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: g */
    public void mo292g() {
        this.dispatcher.mo55095c();
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: h */
    public void mo293h(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        this.dispatcher.mo55096f(m55110o(backEvent));
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: i */
    public void mo294i(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        this.dispatcher.mo55097g(m55110o(backEvent));
    }
}
