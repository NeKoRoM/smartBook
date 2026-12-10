package ru.yoomoney.sdk.yoopinning;

import android.content.Context;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljavax/net/ssl/X509TrustManager;", "a", "Ljavax/net/ssl/X509TrustManager;", "getTrustManager", "()Ljavax/net/ssl/X509TrustManager;", "trustManager", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PinningHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final X509TrustManager trustManager;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningHelper$Companion;", "Lru/yoomoney/sdk/yoopinning/SingletonHolder;", "Lru/yoomoney/sdk/yoopinning/PinningHelper;", "Landroid/content/Context;", "()V", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion extends SingletonHolder<PinningHelper, Context> {

        /* JADX INFO: renamed from: ru.yoomoney.sdk.yoopinning.PinningHelper$Companion$1 */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        /* synthetic */ class C278911 extends FunctionReferenceImpl implements Function1<Context, PinningHelper> {

            /* JADX INFO: renamed from: b */
            public static final C278911 f194335b = new C278911();

            C278911() {
                super(1, PinningHelper.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public final PinningHelper invoke(Context p2) {
                Intrinsics.m151744j(p2, "p0");
                return new PinningHelper(p2, null);
            }
        }

        private Companion() {
            super(C278911.f194335b);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private PinningHelper(Context context) {
        this.trustManager = YooTrustManager.INSTANCE.getYooTrustManager$yoopinning_release(new CertRepositoryImpl(context, Dispatchers.m158454b()));
    }

    public /* synthetic */ PinningHelper(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @NotNull
    public final X509TrustManager getTrustManager() {
        return this.trustManager;
    }
}
