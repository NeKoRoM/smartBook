package io.ktor.util.pipeline;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001J3\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JQ\u0010\u001b\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a0\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010\u001d\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a0\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJY\u0010!\u001a\u00020\u00192H\u0010 \u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a0\u0016H\u0002¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u00020\u00192\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0002¢\u0006\u0004\b$\u0010%J[\u0010'\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2B\u0010&\u001a>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001aH\u0002¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b.\u0010-JS\u00100\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b29\u0010&\u001a5\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017¢\u0006\u0002\b/ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u0010\u001fR\u001a\u00106\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00108R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010:R^\u0010>\u001aL\u0012H\u0012F\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a\u0018\u00010\u00160<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010=R\u0016\u0010?\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0018\u0010A\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010@R¬\u0001\u0010E\u001aF\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a\u0018\u00010\u00162J\u0010B\u001aF\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001a\u0018\u00010\u00168B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006F"}, m150671d2 = {"Lio/ktor/util/pipeline/Pipeline;", "", "TSubject", "TContext", "context", "subject", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/util/pipeline/PipelineContext;", "c", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "Lio/ktor/util/pipeline/PhaseContent;", "e", "(Lio/ktor/util/pipeline/PipelinePhase;)Lio/ktor/util/pipeline/PhaseContent;", "", "f", "(Lio/ktor/util/pipeline/PipelinePhase;)I", "", "i", "(Lio/ktor/util/pipeline/PipelinePhase;)Z", "", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/util/pipeline/PipelineInterceptorFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "()V", "list", "m", "(Ljava/util/List;)V", "phaseContent", TtmlNode.TAG_P, "(Lio/ktor/util/pipeline/PhaseContent;)V", "block", "r", "(Lio/ktor/util/pipeline/PipelinePhase;Lkotlin/jvm/functions/Function3;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reference", "j", "(Lio/ktor/util/pipeline/PipelinePhase;Lio/ktor/util/pipeline/PipelinePhase;)V", CampaignEx.JSON_KEY_AD_K, "Lkotlin/ExtensionFunctionType;", "l", "(Lio/ktor/util/pipeline/PipelinePhase;Lkotlin/jvm/functions/Function3;)V", "a", "Z", "g", "()Z", "developmentMode", "", "Ljava/util/List;", "phasesRaw", "I", "interceptorsQuantity", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/atomicfu/AtomicRef;", "_interceptors", "interceptorsListShared", "Lio/ktor/util/pipeline/PipelinePhase;", "interceptorsListSharedPhase", "value", "h", "o", "interceptors", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class Pipeline<TSubject, TContext> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean developmentMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List phasesRaw;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int interceptorsQuantity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicRef _interceptors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean interceptorsListShared;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Phase interceptorsListSharedPhase;

    /* JADX INFO: renamed from: b */
    private final List m148244b() {
        int iP;
        int i3 = this.interceptorsQuantity;
        if (i3 == 0) {
            m148250m(CollectionsKt.m151042n());
            return CollectionsKt.m151042n();
        }
        List list = this.phasesRaw;
        int i4 = 0;
        if (i3 == 1 && (iP = CollectionsKt.m151044p(list)) >= 0) {
            int i5 = 0;
            while (true) {
                Object obj = list.get(i5);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && !phaseContent.m148242h()) {
                    List listM148243i = phaseContent.m148243i();
                    m148253p(phaseContent);
                    return listM148243i;
                }
                if (i5 == iP) {
                    break;
                }
                i5++;
            }
        }
        ArrayList arrayList = new ArrayList();
        int iP2 = CollectionsKt.m151044p(list);
        if (iP2 >= 0) {
            while (true) {
                Object obj2 = list.get(i4);
                PhaseContent phaseContent2 = obj2 instanceof PhaseContent ? (PhaseContent) obj2 : null;
                if (phaseContent2 != null) {
                    phaseContent2.m148237b(arrayList);
                }
                if (i4 == iP2) {
                    break;
                }
                i4++;
            }
        }
        m148250m(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final PipelineContext m148245c(Object context, Object subject, CoroutineContext coroutineContext) {
        return PipelineContextKt.m148262a(context, m148254q(), subject, coroutineContext, getDevelopmentMode());
    }

    /* JADX INFO: renamed from: e */
    private final PhaseContent m148246e(Phase phase) {
        List list = this.phasesRaw;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj == phase) {
                PhaseContent phaseContent = new PhaseContent(phase, PipelinePhaseRelation.Last.f169393a);
                list.set(i3, phaseContent);
                return phaseContent;
            }
            if (obj instanceof PhaseContent) {
                PhaseContent phaseContent2 = (PhaseContent) obj;
                if (phaseContent2.getPhase() == phase) {
                    return phaseContent2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private final int m148247f(Phase phase) {
        List list = this.phasesRaw;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj == phase || ((obj instanceof PhaseContent) && ((PhaseContent) obj).getPhase() == phase)) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private final List m148248h() {
        return (List) this._interceptors.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m148249i(Phase phase) {
        List list = this.phasesRaw;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj == phase) {
                return true;
            }
            if ((obj instanceof PhaseContent) && ((PhaseContent) obj).getPhase() == phase) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private final void m148250m(List list) {
        m148252o(list);
        this.interceptorsListShared = false;
        this.interceptorsListSharedPhase = null;
    }

    /* JADX INFO: renamed from: n */
    private final void m148251n() {
        m148252o(null);
        this.interceptorsListShared = false;
        this.interceptorsListSharedPhase = null;
    }

    /* JADX INFO: renamed from: o */
    private final void m148252o(List list) {
        this._interceptors.m158240d(list);
    }

    /* JADX INFO: renamed from: p */
    private final void m148253p(PhaseContent phaseContent) {
        m148252o(phaseContent.m148243i());
        this.interceptorsListShared = false;
        this.interceptorsListSharedPhase = phaseContent.getPhase();
    }

    /* JADX INFO: renamed from: q */
    private final List m148254q() {
        if (m148248h() == null) {
            m148244b();
        }
        this.interceptorsListShared = true;
        List listM148248h = m148248h();
        Intrinsics.m151741g(listM148248h);
        return listM148248h;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m148255r(Phase phase, Function3 block) {
        List listM148248h = m148248h();
        if (this.phasesRaw.isEmpty() || listM148248h == null || this.interceptorsListShared || !TypeIntrinsics.m151810n(listM148248h)) {
            return false;
        }
        if (Intrinsics.m151739e(this.interceptorsListSharedPhase, phase)) {
            listM148248h.add(block);
            return true;
        }
        if (!Intrinsics.m151739e(phase, CollectionsKt.m151093G0(this.phasesRaw)) && m148247f(phase) != CollectionsKt.m151044p(this.phasesRaw)) {
            return false;
        }
        PhaseContent phaseContentM148246e = m148246e(phase);
        Intrinsics.m151741g(phaseContentM148246e);
        phaseContentM148246e.m148236a(block);
        listM148248h.add(block);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m148256a() {
    }

    /* JADX INFO: renamed from: d */
    public final Object m148257d(Object obj, Object obj2, Continuation continuation) {
        return m148245c(obj, obj2, continuation.getContext()).mo148229a(obj2, continuation);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getDevelopmentMode() {
        return this.developmentMode;
    }

    /* JADX INFO: renamed from: j */
    public final void m148258j(Phase reference, Phase phase) throws InvalidPhaseException {
        PipelinePhaseRelation pipelinePhaseRelationM148240f;
        Phase relativeTo;
        Intrinsics.m151744j(reference, "reference");
        Intrinsics.m151744j(phase, "phase");
        if (m148249i(phase)) {
            return;
        }
        int iM148247f = m148247f(reference);
        if (iM148247f == -1) {
            throw new InvalidPhaseException("Phase " + reference + " was not registered for this pipeline");
        }
        int i3 = iM148247f + 1;
        int iP = CollectionsKt.m151044p(this.phasesRaw);
        if (i3 <= iP) {
            while (true) {
                Object obj = this.phasesRaw.get(i3);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && (pipelinePhaseRelationM148240f = phaseContent.getRelation()) != null) {
                    PipelinePhaseRelation.After after = pipelinePhaseRelationM148240f instanceof PipelinePhaseRelation.After ? (PipelinePhaseRelation.After) pipelinePhaseRelationM148240f : null;
                    if (after != null && (relativeTo = after.getRelativeTo()) != null && Intrinsics.m151739e(relativeTo, reference)) {
                        iM148247f = i3;
                    }
                    if (i3 == iP) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    break;
                }
            }
        }
        this.phasesRaw.add(iM148247f + 1, new PhaseContent(phase, new PipelinePhaseRelation.After(reference)));
    }

    /* JADX INFO: renamed from: k */
    public final void m148259k(Phase reference, Phase phase) throws InvalidPhaseException {
        Intrinsics.m151744j(reference, "reference");
        Intrinsics.m151744j(phase, "phase");
        if (m148249i(phase)) {
            return;
        }
        int iM148247f = m148247f(reference);
        if (iM148247f != -1) {
            this.phasesRaw.add(iM148247f, new PhaseContent(phase, new PipelinePhaseRelation.Before(reference)));
            return;
        }
        throw new InvalidPhaseException("Phase " + reference + " was not registered for this pipeline");
    }

    /* JADX INFO: renamed from: l */
    public final void m148260l(Phase phase, Function3 block) {
        Intrinsics.m151744j(phase, "phase");
        Intrinsics.m151744j(block, "block");
        PhaseContent phaseContentM148246e = m148246e(phase);
        if (phaseContentM148246e == null) {
            throw new InvalidPhaseException("Phase " + phase + " was not registered for this pipeline");
        }
        if (m148255r(phase, block)) {
            this.interceptorsQuantity++;
            return;
        }
        phaseContentM148246e.m148236a(block);
        this.interceptorsQuantity++;
        m148251n();
        m148256a();
    }
}
