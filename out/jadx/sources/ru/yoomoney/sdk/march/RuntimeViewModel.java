package ru.yoomoney.sdk.march;

import androidx.p504lifecycle.LiveData;
import androidx.p504lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u00020\u0005B?\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lru/yoomoney/sdk/march/RuntimeViewModel;", "", "STATE", "ACTION", "EFFECT", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LiveData;", "states", "Lkotlinx/coroutines/channels/ReceiveChannel;", "effects", "", "exceptions", "Lkotlinx/coroutines/channels/SendChannel;", "actions", "<init>", "(Landroidx/lifecycle/LiveData;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;)V", "action", "", "j", "(Ljava/lang/Object;)V", "c", "Landroidx/lifecycle/LiveData;", "i", "()Landroidx/lifecycle/LiveData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/channels/ReceiveChannel;", "g", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "f", "h", "Lkotlinx/coroutines/channels/SendChannel;", "getActions", "()Lkotlinx/coroutines/channels/SendChannel;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RuntimeViewModel<STATE, ACTION, EFFECT> extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LiveData states;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReceiveChannel effects;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReceiveChannel exceptions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SendChannel actions;

    public RuntimeViewModel(LiveData states, ReceiveChannel effects, ReceiveChannel exceptions, SendChannel actions) {
        Intrinsics.m151744j(states, "states");
        Intrinsics.m151744j(effects, "effects");
        Intrinsics.m151744j(exceptions, "exceptions");
        Intrinsics.m151744j(actions, "actions");
        this.states = states;
        this.effects = effects;
        this.exceptions = exceptions;
        this.actions = actions;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ReceiveChannel getEffects() {
        return this.effects;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ReceiveChannel getExceptions() {
        return this.exceptions;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LiveData getStates() {
        return this.states;
    }

    /* JADX INFO: renamed from: j */
    public final void m167267j(Object action) {
        Intrinsics.m151744j(action, "action");
        this.actions.mo147629A(action);
    }
}
