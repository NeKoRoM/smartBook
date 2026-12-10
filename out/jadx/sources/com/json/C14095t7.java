package com.json;

import com.json.environment.thread.IronSourceThreadManager;
import com.json.environment.workerthread.WorkerManager;
import com.json.environment.workerthread.WorkerResult;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.t7 */
/* JADX INFO: loaded from: classes3.dex */
public class C14095t7 {

    /* JADX INFO: renamed from: com.ironsource.t7$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements WorkerManager.WorkEndedListener<C14132u7> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f103648a;

        a(b bVar) {
            this.f103648a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkCompleted(List<WorkerResult<C14132u7>> list, long j3) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (WorkerResult<C14132u7> workerResult : list) {
                if (workerResult instanceof WorkerResult.Completed) {
                    arrayList2.add((C14132u7) ((WorkerResult.Completed) workerResult).data);
                } else if (workerResult instanceof WorkerResult.Canceled) {
                    arrayList.add(((CallableC13939q7) ((WorkerResult.Canceled) workerResult).callable).m97589c());
                } else if (workerResult instanceof WorkerResult.Failed) {
                    WorkerResult.Failed failed = (WorkerResult.Failed) workerResult;
                    CallableC13939q7 callableC13939q7 = (CallableC13939q7) failed.callable;
                    arrayList2.add(new C14132u7(callableC13939q7.m97590d(), callableC13939q7.m97589c(), null, 0L, failed.exception.getMessage()));
                }
            }
            C14095t7.this.m98363a(arrayList2, arrayList, j3);
            this.f103648a.mo95088a(arrayList2, j3, arrayList);
        }

        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkFailed(String str) {
            String str2 = "failed to collect bidding data, error= " + str;
            IronLog.INTERNAL.verbose(str2);
            this.f103648a.onFailure(str2);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t7$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo95088a(@NotNull List<C14132u7> list, long j3, @NotNull List<String> list2);

        void onFailure(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m98363a(List<C14132u7> list, List<String> list2, long j3) {
        IronLog ironLog;
        StringBuilder sb;
        String strM98503b;
        IronLog.INTERNAL.verbose("tokens received=" + list.size() + ", reached timeout=" + list2.size() + ", total duration=" + j3 + " millis");
        for (C14132u7 c14132u7 : list) {
            if (c14132u7.m98502a() != null) {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(c14132u7.m98504c());
                sb.append(" - success (");
                sb.append(c14132u7.m98506e());
                strM98503b = " millis)";
            } else {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(c14132u7.m98504c());
                sb.append(" - failed (");
                sb.append(c14132u7.m98506e());
                sb.append(" millis) error: ");
                strM98503b = c14132u7.m98503b();
            }
            sb.append(strM98503b);
            ironLog.verbose(sb.toString());
        }
        for (String str : list2) {
            IronLog.INTERNAL.verbose(str + " reached timeout");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98364a(@NotNull List<CallableC13939q7> list, @NotNull b bVar, long j3, @NotNull TimeUnit timeUnit) {
        try {
            if (list.isEmpty()) {
                IronLog.INTERNAL.verbose("BiddingDataCallable list is empty");
                return;
            }
            WorkerManager workerManager = new WorkerManager(IronSourceThreadManager.INSTANCE.getThreadPoolExecutor());
            Iterator<CallableC13939q7> it = list.iterator();
            while (it.hasNext()) {
                workerManager.addCallable(it.next());
            }
            IronLog.INTERNAL.verbose("instances=" + list.size() + ", timeout=" + j3 + " millis");
            workerManager.startWork(new a(bVar), j3, timeUnit);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "Exception - failed to collect bidding data, error= " + th.getMessage();
            IronLog.INTERNAL.error(str);
            bVar.onFailure(str);
        }
    }
}
