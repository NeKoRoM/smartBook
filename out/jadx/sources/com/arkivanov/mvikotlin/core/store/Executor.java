package com.arkivanov.mvikotlin.core.store;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\n\b\u0002\u0010\u0004 \u0000*\u00020\u0001*\n\b\u0003\u0010\u0005 \u0001*\u00020\u0001*\n\b\u0004\u0010\u0006 \u0001*\u00020\u00012\u00020\u0001:\u0001\u0013J/\u0010\n\u001a\u00020\t2\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0001H'¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/Executor;", "", "Intent", "Action", "State", "Message", "Label", "Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;", "callbacks", "", "a", "(Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;)V", "intent", "c", "(Ljava/lang/Object;)V", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "dispose", "()V", "Callbacks", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Executor<Intent, Action, State, Message, Label> {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u0000*\u0006\b\u0005\u0010\u0001 \u0001*\u0006\b\u0006\u0010\u0002 \u0000*\u0006\b\u0007\u0010\u0003 \u0000*\u0006\b\b\u0010\u0004 \u00002\u00020\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\bH'¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00028\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;", "State", "Message", "Action", "Label", "", PglCryptUtils.KEY_MESSAGE, "", "a", "(Ljava/lang/Object;)V", "label", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getState", "()Ljava/lang/Object;", "state", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public interface Callbacks<State, Message, Action, Label> {
        /* JADX INFO: renamed from: a */
        void mo55242a(Object message);

        /* JADX INFO: renamed from: b */
        void mo55243b(Object label);

        Object getState();
    }

    /* JADX INFO: renamed from: a */
    void mo55238a(Callbacks callbacks);

    /* JADX INFO: renamed from: b */
    void mo55239b(Object action);

    /* JADX INFO: renamed from: c */
    void mo55240c(Object intent);

    void dispose();
}
