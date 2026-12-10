package com.arkivanov.mvikotlin.extensions.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u0001*\b\b\u0003\u0010\u0005*\u00020\u0001*\b\b\u0004\u0010\u0006*\u00020\u00012\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0007\u0010\bR\u008e\u0001\u0010\u0014\u001ap\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r0\tj7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r`\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u008e\u0001\u0010\u0016\u001ap\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u000b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r0\tj7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u000b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r`\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b\u0015\u0010\b\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/ExecutorBuilder;", "", "Intent", "Action", "State", "Message", "Label", "<init>", "()V", "Ljava/util/ArrayList;", "Lkotlin/Function2;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutorScope;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/ArrayList;", "getIntentHandlers$annotations", "intentHandlers", "getActionHandlers$annotations", "actionHandlers", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ExecutorBuilder<Intent, Action, State, Message, Label> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList intentHandlers = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList actionHandlers = new ArrayList();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ArrayList getActionHandlers() {
        return this.actionHandlers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getIntentHandlers() {
        return this.intentHandlers;
    }
}
