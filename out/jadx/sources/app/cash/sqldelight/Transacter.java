package app.cash.sqldelight;

import app.cash.sqldelight.internal.CurrentThreadIdKt;
import app.cash.sqldelight.p011db.QueryResult;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m150671d2 = {"Lapp/cash/sqldelight/Transacter;", "Lapp/cash/sqldelight/TransacterBase;", "Transaction", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Transacter extends TransacterBase {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R&\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR&\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R \u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b%\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010.\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R$\u00106\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00107\u001a\u0004\u0018\u00010\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005¨\u00068"}, m150671d2 = {"Lapp/cash/sqldelight/Transacter$Transaction;", "Lapp/cash/sqldelight/TransactionCallbacks;", "<init>", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lapp/cash/sqldelight/Transacter$Transaction;", "", "successful", "Lapp/cash/sqldelight/db/QueryResult;", "", "e", "(Z)Lapp/cash/sqldelight/db/QueryResult;", "f", "()Lapp/cash/sqldelight/db/QueryResult;", "Lkotlin/Function0;", "function", "a", "(Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "J", "ownerThreadId", "", "Ljava/util/List;", "j", "()Ljava/util/List;", "postCommitHooks", CampaignEx.JSON_KEY_AD_K, "postRollbackHooks", "", "", "Ljava/util/Set;", "l", "()Ljava/util/Set;", "registeredQueries", "", "i", "pendingTables", "Z", "m", "()Z", "o", "(Z)V", "g", C13832nb.f102296q, "childrenSuccessful", "Lapp/cash/sqldelight/TransacterBase;", "h", "Lapp/cash/sqldelight/TransacterBase;", "getTransacter$runtime", "()Lapp/cash/sqldelight/TransacterBase;", TtmlNode.TAG_P, "(Lapp/cash/sqldelight/TransacterBase;)V", "transacter", "enclosingTransaction", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static abstract class Transaction implements TransactionCallbacks {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean successful;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private TransacterBase transacter;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long ownerThreadId = CurrentThreadIdKt.m42679a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List postCommitHooks = new ArrayList();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List postRollbackHooks = new ArrayList();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Set registeredQueries = new LinkedHashSet();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Set pendingTables = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private boolean childrenSuccessful = true;

        /* JADX INFO: renamed from: a */
        public void m42595a(Function0 function) {
            Intrinsics.m151744j(function, "function");
            m42597c();
            this.postCommitHooks.add(function);
        }

        /* JADX INFO: renamed from: b */
        public void m42596b(Function0 function) {
            Intrinsics.m151744j(function, "function");
            m42597c();
            this.postRollbackHooks.add(function);
        }

        /* JADX INFO: renamed from: c */
        public final void m42597c() {
            if (this.ownerThreadId != CurrentThreadIdKt.m42679a()) {
                throw new IllegalStateException("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            }
        }

        /* JADX INFO: renamed from: d */
        public final Transaction m42598d() {
            return mo42602h();
        }

        /* JADX INFO: renamed from: e */
        protected abstract QueryResult mo42599e(boolean successful);

        /* JADX INFO: renamed from: f */
        public final QueryResult m42600f() {
            m42597c();
            return mo42599e(this.successful && this.childrenSuccessful);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getChildrenSuccessful() {
            return this.childrenSuccessful;
        }

        /* JADX INFO: renamed from: h */
        protected abstract Transaction mo42602h();

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Set getPendingTables() {
            return this.pendingTables;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final List getPostCommitHooks() {
            return this.postCommitHooks;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final List getPostRollbackHooks() {
            return this.postRollbackHooks;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Set getRegisteredQueries() {
            return this.registeredQueries;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getSuccessful() {
            return this.successful;
        }

        /* JADX INFO: renamed from: n */
        public final void m42608n(boolean z2) {
            this.childrenSuccessful = z2;
        }

        /* JADX INFO: renamed from: o */
        public final void m42609o(boolean z2) {
            this.successful = z2;
        }

        /* JADX INFO: renamed from: p */
        public final void m42610p(TransacterBase transacterBase) {
            this.transacter = transacterBase;
        }
    }
}
