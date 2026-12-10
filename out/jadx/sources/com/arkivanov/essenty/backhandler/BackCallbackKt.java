package com.arkivanov.essenty.backhandler;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", "isEnabled", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "Lkotlin/Function1;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "", "onBackStarted", "onBackProgressed", "Lkotlin/Function0;", "onBackCancelled", "onBack", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "a", "(ZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/arkivanov/essenty/backhandler/BackCallback;", "back-handler_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BackCallbackKt {
    /* JADX INFO: renamed from: a */
    public static final BackCallback m55092a(final boolean z2, final int i3, final Function1 function1, final Function1 function2, final Function0 function0, final Function0 onBack) {
        Intrinsics.m151744j(onBack, "onBack");
        return new BackCallback(z2, i3) { // from class: com.arkivanov.essenty.backhandler.BackCallbackKt$BackCallback$1
            @Override // com.arkivanov.essenty.backhandler.BackCallback
            /* JADX INFO: renamed from: e */
            public void mo54850e() {
                onBack.invoke();
            }

            @Override // com.arkivanov.essenty.backhandler.BackCallback
            /* JADX INFO: renamed from: f */
            public void mo54851f() {
                Function0 function3 = function0;
                if (function3 != null) {
                    function3.invoke();
                }
            }

            @Override // com.arkivanov.essenty.backhandler.BackCallback
            /* JADX INFO: renamed from: g */
            public void mo54852g(BackEvent backEvent) {
                Intrinsics.m151744j(backEvent, "backEvent");
                Function1 function3 = function2;
                if (function3 != null) {
                    function3.invoke(backEvent);
                }
            }

            @Override // com.arkivanov.essenty.backhandler.BackCallback
            /* JADX INFO: renamed from: h */
            public void mo54853h(BackEvent backEvent) {
                Intrinsics.m151744j(backEvent, "backEvent");
                Function1 function3 = function1;
                if (function3 != null) {
                    function3.invoke(backEvent);
                }
            }
        };
    }
}
