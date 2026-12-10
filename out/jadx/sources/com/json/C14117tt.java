package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.tt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\tH\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0006\u0010\f\u001a\u00020\u0004R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/ironsource/tt;", "Lcom/ironsource/yn;", "", "trigger", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Lcom/ironsource/js$a;", "countDownStatus", "", "Lcom/ironsource/xn;", "pauseableTrigger", "c", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "adTools", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "task", "", "J", "timeout", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "pauseTriggers", "Lcom/ironsource/js;", "e", "Lcom/ironsource/js;", "taskCountdown", "<init>", "(Lcom/ironsource/k1;Ljava/lang/Runnable;JLjava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14117tt implements InterfaceC14296yn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Runnable task;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long timeout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<AbstractC14259xn> pauseTriggers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13637js taskCountdown;

    /* JADX WARN: Multi-variable type inference failed */
    public C14117tt(@NotNull C13647k1 adTools, @NotNull Runnable task, long j3, @NotNull List<? extends AbstractC14259xn> pauseTriggers) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(task, "task");
        Intrinsics.m151744j(pauseTriggers, "pauseTriggers");
        this.adTools = adTools;
        this.task = task;
        this.timeout = j3;
        this.pauseTriggers = pauseTriggers;
        this.taskCountdown = new C13637js(adTools.m97272a(), new Runnable() { // from class: com.ironsource.t00
            @Override // java.lang.Runnable
            public final void run() {
                C14117tt.m98465b(this.f103621b);
            }
        }, j3);
        for (AbstractC14259xn abstractC14259xn : pauseTriggers) {
            abstractC14259xn.m98964a(this);
            if (abstractC14259xn.getIsPaused()) {
                m98461a(abstractC14259xn.mo94040b());
            }
        }
        if (m98463a()) {
            C13637js.Status statusMo95565b = this.taskCountdown.mo95565b();
            List<AbstractC14259xn> list = this.pauseTriggers;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AbstractC14259xn) obj).getIsPaused()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                long pausedTimeStamp = ((AbstractC14259xn) next).getPausedTimeStamp();
                do {
                    Object next2 = it.next();
                    long pausedTimeStamp2 = ((AbstractC14259xn) next2).getPausedTimeStamp();
                    if (pausedTimeStamp > pausedTimeStamp2) {
                        next = next2;
                        pausedTimeStamp = pausedTimeStamp2;
                    }
                } while (it.hasNext());
            }
            m98462a(((AbstractC14259xn) next).mo94040b(), statusMo95565b);
        }
    }

    public /* synthetic */ C14117tt(C13647k1 c13647k1, Runnable runnable, long j3, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13647k1, runnable, j3, (i3 & 8) != 0 ? new ArrayList() : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98459a(C14117tt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator<T> it = this$0.pauseTriggers.iterator();
        while (it.hasNext()) {
            ((AbstractC14259xn) it.next()).m98964a((InterfaceC14296yn) null);
        }
        this$0.taskCountdown.mo95565b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98460a(C14117tt this$0, AbstractC14259xn pauseableTrigger) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(pauseableTrigger, "$pauseableTrigger");
        this$0.m98461a(pauseableTrigger.mo94040b());
        if (!this$0.m98463a() || this$0.taskCountdown.m95566e()) {
            return;
        }
        this$0.m98462a(pauseableTrigger.mo94040b(), this$0.taskCountdown.mo95565b());
    }

    /* JADX INFO: renamed from: a */
    private final void m98461a(String trigger) {
        this.adTools.getEventSender().getTroubleshoot().m98577d(trigger);
    }

    /* JADX INFO: renamed from: a */
    private final void m98462a(String trigger, C13637js.Status countDownStatus) {
        this.adTools.getEventSender().getTroubleshoot().m98568a(trigger, this.timeout, countDownStatus.m95571c(), countDownStatus.m95572d());
    }

    /* JADX INFO: renamed from: a */
    private final boolean m98463a() {
        List<AbstractC14259xn> list = this.pauseTriggers;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((AbstractC14259xn) it.next()).getIsPaused()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private final void m98464b() {
        m98475c();
        this.task.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m98465b(C14117tt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m98464b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m98466b(C14117tt this$0, AbstractC14259xn pauseableTrigger) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(pauseableTrigger, "$pauseableTrigger");
        this$0.m98467b(pauseableTrigger.mo94040b());
        if (this$0.m98463a() || !this$0.taskCountdown.m95566e()) {
            return;
        }
        this$0.m98468b(pauseableTrigger.mo94040b(), this$0.taskCountdown.mo95564a());
    }

    /* JADX INFO: renamed from: b */
    private final void m98467b(String trigger) {
        this.adTools.getEventSender().getTroubleshoot().m98578e(trigger);
    }

    /* JADX INFO: renamed from: b */
    private final void m98468b(String trigger, C13637js.Status countDownStatus) {
        this.adTools.getEventSender().getTroubleshoot().m98573b(trigger, this.timeout, countDownStatus.m95571c(), countDownStatus.m95572d());
    }

    @Override // com.json.InterfaceC14296yn
    /* JADX INFO: renamed from: a */
    public void mo98473a(@NotNull final AbstractC14259xn pauseableTrigger) {
        Intrinsics.m151744j(pauseableTrigger, "pauseableTrigger");
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.u00
            @Override // java.lang.Runnable
            public final void run() {
                C14117tt.m98460a(this.f103767b, pauseableTrigger);
            }
        });
    }

    @Override // com.json.InterfaceC14296yn
    /* JADX INFO: renamed from: b */
    public void mo98474b(@NotNull final AbstractC14259xn pauseableTrigger) {
        Intrinsics.m151744j(pauseableTrigger, "pauseableTrigger");
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.s00
            @Override // java.lang.Runnable
            public final void run() {
                C14117tt.m98466b(this.f102919b, pauseableTrigger);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m98475c() {
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.r00
            @Override // java.lang.Runnable
            public final void run() {
                C14117tt.m98459a(this.f102790b);
            }
        });
    }
}
