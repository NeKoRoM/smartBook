package com.json;

import android.os.Handler;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.testSuite.TestSuiteActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ns */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0004\u0007\u0003\u0005\u0010B!\b\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/ns;", "", "Lcom/ironsource/ns$c;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/ns$d;", "c", "Lcom/ironsource/ns$b;", "a", "Lcom/ironsource/ns$c;", "isManager", "Lcom/ironsource/ns$d;", "rvManager", "Lcom/ironsource/ns$b;", "bnManager", "<init>", "(Lcom/ironsource/ns$c;Lcom/ironsource/ns$d;Lcom/ironsource/ns$b;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13849ns {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c isManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d rvManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b bnManager;

    /* JADX INFO: renamed from: com.ironsource.ns$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u0011²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/ironsource/ns$a;", "", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "maduEnabledAdUnits", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "activity", "Landroid/os/Handler;", "handler", "Lcom/ironsource/ns;", "a", "<init>", "()V", "Lcom/ironsource/ws;", "maduManger", "Lcom/ironsource/ct;", "nonMaduManger", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.ns$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/ws;", "a", "()Lcom/ironsource/ws;"}, m150672k = 3, m150673mv = {1, 8, 0})
        static final class C28353a extends Lambda implements Function0<C14227ws> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ TestSuiteActivity f102350a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Handler f102351b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C28353a(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.f102350a = testSuiteActivity;
                this.f102351b = handler;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C14227ws invoke() {
                return new C14227ws(this.f102350a, this.f102351b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.ns$a$b */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/ct;", "a", "()Lcom/ironsource/ct;"}, m150672k = 3, m150673mv = {1, 8, 0})
        static final class b extends Lambda implements Function0<C13373ct> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ TestSuiteActivity f102352a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Handler f102353b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.f102352a = testSuiteActivity;
                this.f102353b = handler;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C13373ct invoke() {
                return new C13373ct(this.f102352a, this.f102353b);
            }
        }

        /* JADX INFO: renamed from: a */
        private static final C14227ws m97159a(Lazy<C14227ws> lazy) {
            return (C14227ws) lazy.getValue();
        }

        /* JADX INFO: renamed from: b */
        private static final C13373ct m97160b(Lazy<C13373ct> lazy) {
            return (C13373ct) lazy.getValue();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13849ns m97161a(@NotNull List<? extends IronSource.AD_UNIT> maduEnabledAdUnits, @NotNull TestSuiteActivity activity, @NotNull Handler handler) {
            Intrinsics.m151744j(maduEnabledAdUnits, "maduEnabledAdUnits");
            Intrinsics.m151744j(activity, "activity");
            Intrinsics.m151744j(handler, "handler");
            Lazy lazyB = LazyKt.m150666b(new C28353a(activity, handler));
            Lazy lazyB2 = LazyKt.m150666b(new b(activity, handler));
            return new C13849ns(maduEnabledAdUnits.contains(IronSource.AD_UNIT.INTERSTITIAL) ? m97159a(lazyB) : m97160b(lazyB2), maduEnabledAdUnits.contains(IronSource.AD_UNIT.REWARDED_VIDEO) ? m97159a(lazyB) : m97160b(lazyB2), maduEnabledAdUnits.contains(IronSource.AD_UNIT.BANNER) ? m97159a(lazyB) : m97160b(lazyB2), null);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ns$b */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ns$b;", "", "Lcom/ironsource/ts;", "loadAdConfig", "", "description", "", "width", "height", "", "a", "", "marginPercentageFromTop", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo94135a(double marginPercentageFromTop);

        /* JADX INFO: renamed from: a */
        void mo94137a(@NotNull C14116ts loadAdConfig, @NotNull String description, int width, int height);

        /* JADX INFO: renamed from: b */
        void mo94139b();
    }

    /* JADX INFO: renamed from: com.ironsource.ns$c */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ns$c;", "", "Lcom/ironsource/ts;", "loadAdConfig", "", "a", "", "e", "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo94136a(@NotNull C14116ts loadAdConfig);

        /* JADX INFO: renamed from: c */
        void mo94141c();

        /* JADX INFO: renamed from: e */
        boolean mo94143e();
    }

    /* JADX INFO: renamed from: com.ironsource.ns$d */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ns$d;", "", "Lcom/ironsource/ts;", "loadAdConfig", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface d {
        /* JADX INFO: renamed from: a */
        boolean mo94138a();

        /* JADX INFO: renamed from: b */
        void mo94140b(@NotNull C14116ts loadAdConfig);

        /* JADX INFO: renamed from: d */
        void mo94142d();
    }

    private C13849ns(c cVar, d dVar, b bVar) {
        this.isManager = cVar;
        this.rvManager = dVar;
        this.bnManager = bVar;
    }

    public /* synthetic */ C13849ns(c cVar, d dVar, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, dVar, bVar);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getBnManager() {
        return this.bnManager;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getIsManager() {
        return this.isManager;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getRvManager() {
        return this.rvManager;
    }
}
