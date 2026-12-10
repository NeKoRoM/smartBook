package com.json;

import android.app.Activity;
import com.json.AbstractC13506g7;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13770h;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.kursx.smartbook.p211db.model.Word;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f7 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC13469f7<Smash extends AbstractC13506g7<?>, Listener extends AdapterAdInteractionListener> extends AbstractC13543h7<Smash, Listener> implements InterfaceC13346c2 {

    /* JADX INFO: renamed from: com.ironsource.f7$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f100160a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Placement f100161b;

        a(Activity activity, Placement placement) {
            this.f100160a = activity;
            this.f100161b = placement;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13469f7.this.m94632b(this.f100160a, this.f100161b);
        }
    }

    AbstractC13469f7(InterfaceC13741me interfaceC13741me, InterfaceC13697le interfaceC13697le, C13932q0 c13932q0, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(interfaceC13741me, interfaceC13697le, c13932q0, c13709lj, ironSourceSegment);
    }

    protected AbstractC13469f7(C13932q0 c13932q0, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(c13932q0, c13709lj, ironSourceSegment);
    }

    /* JADX INFO: renamed from: a */
    private String m94626a(List<Smash> list) {
        StringBuilder sb = new StringBuilder();
        for (Smash smash : list) {
            if (smash.m95652e() != null) {
                sb.append(smash.mo94947c());
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb.append(smash.m95652e());
                sb.append(StringUtils.COMMA);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m94627a(Activity activity, AbstractC13506g7<?> abstractC13506g7, Placement placement) {
        if (this.f100502o.getLoadingData().m94774e()) {
            this.f100505r.m99039a();
        }
        abstractC13506g7.m94797a(activity, placement);
    }

    /* JADX INFO: renamed from: a */
    private void m94629a(@Nullable Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash != null && smash2 == smash) {
                smash.m94798b(true);
                return;
            }
            smash2.m94798b(false);
            IronLog.INTERNAL.verbose(m95062b(smash2.m95658k() + " - not ready to show"));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94630a(IronSourceError ironSourceError, AbstractC13506g7<?> abstractC13506g7, String str) {
        this.f100506s.f104516j.m95427a(m95080n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        this.f100504q.m95297g();
        this.f100507t.mo94357a(ironSourceError, abstractC13506g7 != null ? abstractC13506g7.m95653f() : null);
        if (this.f100502o.getLoadingData().m94774e()) {
            m95067b(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94631a(IronSourceError ironSourceError, String str) {
        m94630a(ironSourceError, (AbstractC13506g7<?>) null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public void m94632b(Activity activity, Placement placement) {
        AbstractC13506g7 abstractC13506g7;
        IronSourceError ironSourceError;
        String strM94626a;
        IronLog.INTERNAL.verbose(m95062b("state = " + this.f100503p));
        synchronized (this.f100511x) {
            try {
                this.f100496i = placement;
                this.f100506s.f104516j.m95425a(activity, m95080n());
                AbstractC13543h7.f fVar = this.f100503p;
                AbstractC13543h7.f fVar2 = AbstractC13543h7.f.SHOWING;
                abstractC13506g7 = null;
                if (fVar == fVar2) {
                    ironSourceError = new IronSourceError(C14089t1.m98321g(this.f100502o.getAdUnit()), "can't show ad while an ad is already showing");
                } else if (fVar != AbstractC13543h7.f.READY_TO_SHOW) {
                    ironSourceError = new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while no ads are available");
                } else if (placement == null) {
                    ironSourceError = new IronSourceError(C14089t1.m98316b(this.f100502o.getAdUnit()), "empty default placement");
                } else if (this.f100482E.mo94715b(ContextProvider.getInstance().getApplicationContext(), placement, this.f100502o.getAdUnit())) {
                    ironSourceError = new IronSourceError(C14089t1.m98320f(this.f100502o.getAdUnit()), "placement " + placement.getPlacementName() + " is capped");
                } else {
                    ironSourceError = null;
                }
                if (ironSourceError != null) {
                    IronLog.API.error(m95062b(ironSourceError.getErrorMessage()));
                    strM94626a = "";
                } else {
                    List listM97344b = this.f100488a.m97344b();
                    C14118tu c14118tu = new C14118tu(this.f100502o);
                    abstractC13506g7 = (AbstractC13506g7) c14118tu.m98479c(listM97344b);
                    m94629a(abstractC13506g7, (List<AbstractC13506g7>) c14118tu.m98478b(listM97344b));
                    if (abstractC13506g7 != null) {
                        m95049a(fVar2);
                        m95076i(abstractC13506g7);
                    } else {
                        ironSourceError = ErrorBuilder.buildNoAdsToShowError(this.f100502o.getAdUnit().toString());
                        strM94626a = m94626a(listM97344b);
                    }
                }
                m94631a(ironSourceError, strM94626a);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractC13506g7 != null) {
            m94627a(activity, (AbstractC13506g7<?>) abstractC13506g7, this.f100496i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94633a(Activity activity, Placement placement) {
        if (mo95068c()) {
            mo95056a(new a(activity, placement));
        } else {
            m94632b(activity, placement);
        }
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: a */
    public void mo93789a(AbstractC13506g7<?> abstractC13506g7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13506g7.m95658k()));
        if (this.f100503p == AbstractC13543h7.f.SHOWING) {
            m95049a(AbstractC13543h7.f.READY_TO_LOAD);
        }
        this.f100504q.m95296f();
        this.f100507t.mo94355a(abstractC13506g7.m95653f());
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: a */
    public void mo93790a(IronSourceError ironSourceError, AbstractC13506g7<?> abstractC13506g7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13506g7.m95658k() + " - error = " + ironSourceError));
        this.f100489b.put(abstractC13506g7.mo94947c(), C13770h.a.ISAuctionPerformanceFailedToShow);
        m95049a(AbstractC13543h7.f.READY_TO_LOAD);
        m94630a(ironSourceError, abstractC13506g7, "");
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: b */
    public void mo93791b(AbstractC13506g7<?> abstractC13506g7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13506g7.m95658k()));
        this.f100507t.mo94367g(abstractC13506g7.m95653f());
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: c */
    public void mo93792c(AbstractC13506g7<?> abstractC13506g7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13506g7.m95658k()));
        this.f100507t.mo94353a();
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: d */
    public String mo93793d() {
        StringBuilder sb = new StringBuilder();
        if (this.f100503p == AbstractC13543h7.f.READY_TO_SHOW) {
            for (AbstractC13506g7 abstractC13506g7 : this.f100488a.m97344b()) {
                if (abstractC13506g7.m95669y()) {
                    sb.append(abstractC13506g7.mo94947c());
                    sb.append(Word.TAGS_SPLITTER);
                }
            }
        }
        return sb.toString();
    }

    @Override // com.json.InterfaceC13346c2
    /* JADX INFO: renamed from: d */
    public void mo93794d(AbstractC13506g7<?> abstractC13506g7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13506g7.m95658k()));
        this.f100507t.mo94360b();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: u */
    public boolean mo94634u() {
        if (!m95085x()) {
            return false;
        }
        if (this.f100497j && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        Iterator it = this.f100488a.m97344b().iterator();
        while (it.hasNext()) {
            if (((AbstractC13506g7) it.next()).mo94796B()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: v */
    protected boolean mo94635v() {
        return false;
    }
}
