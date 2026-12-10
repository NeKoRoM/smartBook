package com.yandex.div.core.view2.logging.bind;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.animations.AbstractC18923a;
import com.yandex.div.core.view2.animations.DivComparatorReporter;
import com.yandex.div.core.view2.reuse.ComplexRebindReporter;
import com.yandex.div.core.view2.reuse.RebindTask;
import kotlin.Metadata;
import p487v1.AbstractC28133a;
import p487v1.AbstractC28134b;
import p490w1.AbstractC28154a;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b`\u0018\u0000 \t2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\nJ\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter;", "Lcom/yandex/div/core/view2/animations/DivComparatorReporter;", "Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;", "Lcom/yandex/div/core/view2/logging/bind/SimpleRebindReporter;", "Lcom/yandex/div/core/view2/logging/bind/ForceRebindReporter;", "", "x", "()V", "g", "a", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface BindingEventReporter extends DivComparatorReporter, ComplexRebindReporter, SimpleRebindReporter, ForceRebindReporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f134126a;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter;", "a", "()Lcom/yandex/div/core/view2/logging/bind/BindingEventReporter;", "STUB", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f134126a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final BindingEventReporter STUB = new BindingEventReporter() { // from class: com.yandex.div.core.view2.logging.bind.BindingEventReporter$Companion$STUB$1
            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void mo122487a() {
                AbstractC28154a.m168072e(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: b */
            public /* synthetic */ void mo122488b() {
                AbstractC28133a.m168061a(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: c */
            public /* synthetic */ void mo121221c() {
                AbstractC18923a.m121304i(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: d */
            public /* synthetic */ void mo122489d() {
                AbstractC28134b.m168065b(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: e */
            public /* synthetic */ void mo121222e() {
                AbstractC18923a.m121299d(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: f */
            public /* synthetic */ void mo121223f() {
                AbstractC18923a.m121297b(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.BindingEventReporter
            /* JADX INFO: renamed from: g */
            public void mo122484g() {
            }

            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: h */
            public /* synthetic */ void mo122490h() {
                AbstractC28133a.m168062b(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: i */
            public /* synthetic */ void mo121224i() {
                AbstractC18923a.m121302g(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: j */
            public /* synthetic */ void mo122491j() {
                AbstractC28134b.m168066c(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: k */
            public /* synthetic */ void mo121225k() {
                AbstractC18923a.m121303h(this);
            }

            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: l */
            public /* synthetic */ void mo122492l() {
                AbstractC28154a.m168071d(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: m */
            public /* synthetic */ void mo122493m(Exception exc) {
                AbstractC28134b.m168064a(this, exc);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: n */
            public /* synthetic */ void mo122494n() {
                AbstractC28134b.m168067d(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: o */
            public /* synthetic */ void mo122495o() {
                AbstractC28133a.m168063c(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: p */
            public /* synthetic */ void mo121226p() {
                AbstractC18923a.m121301f(this);
            }

            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: q */
            public /* synthetic */ void mo122496q() {
                AbstractC28154a.m168069b(this);
            }

            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: r */
            public /* synthetic */ void mo122497r(RebindTask.UnsupportedElementException unsupportedElementException) {
                AbstractC28154a.m168073f(this, unsupportedElementException);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: s */
            public /* synthetic */ void mo121227s() {
                AbstractC18923a.m121300e(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: t */
            public /* synthetic */ void mo121228t() {
                AbstractC18923a.m121296a(this);
            }

            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: u */
            public /* synthetic */ void mo122498u() {
                AbstractC28154a.m168070c(this);
            }

            @Override // com.yandex.div.core.view2.animations.DivComparatorReporter
            /* JADX INFO: renamed from: v */
            public /* synthetic */ void mo121229v() {
                AbstractC18923a.m121298c(this);
            }

            @Override // com.yandex.div.core.view2.reuse.ComplexRebindReporter
            /* JADX INFO: renamed from: w */
            public /* synthetic */ void mo122499w() {
                AbstractC28154a.m168068a(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.BindingEventReporter
            /* JADX INFO: renamed from: x */
            public void mo122485x() {
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final BindingEventReporter m122486a() {
            return STUB;
        }
    }

    /* JADX INFO: renamed from: g */
    void mo122484g();

    /* JADX INFO: renamed from: x */
    void mo122485x();
}
