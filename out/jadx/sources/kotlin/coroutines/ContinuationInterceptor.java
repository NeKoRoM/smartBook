package kotlin.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/CoroutineContext$Element;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/coroutines/Continuation;", "continuation", "Z", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "", "g", "(Lkotlin/coroutines/Continuation;)V", "z8", "Key", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ContinuationInterceptor extends CoroutineContext.Element {

    /* JADX INFO: renamed from: z8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f175694b;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static CoroutineContext.Element m151415a(ContinuationInterceptor continuationInterceptor, CoroutineContext.Key key) {
            Intrinsics.m151744j(key, "key");
            if (!(key instanceof AbstractCoroutineContextKey)) {
                if (ContinuationInterceptor.INSTANCE != key) {
                    return null;
                }
                Intrinsics.m151742h(continuationInterceptor, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return continuationInterceptor;
            }
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) key;
            if (!abstractCoroutineContextKey.m151406a(continuationInterceptor.getKey())) {
                return null;
            }
            CoroutineContext.Element elementM151407b = abstractCoroutineContextKey.m151407b(continuationInterceptor);
            if (elementM151407b instanceof CoroutineContext.Element) {
                return elementM151407b;
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static CoroutineContext m151416b(ContinuationInterceptor continuationInterceptor, CoroutineContext.Key key) {
            Intrinsics.m151744j(key, "key");
            if (!(key instanceof AbstractCoroutineContextKey)) {
                return ContinuationInterceptor.INSTANCE == key ? EmptyCoroutineContext.f175698b : continuationInterceptor;
            }
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) key;
            return (!abstractCoroutineContextKey.m151406a(continuationInterceptor.getKey()) || abstractCoroutineContextKey.m151407b(continuationInterceptor) == null) ? continuationInterceptor : EmptyCoroutineContext.f175698b;
        }
    }

    /* JADX INFO: renamed from: kotlin.coroutines.ContinuationInterceptor$Key, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lkotlin/coroutines/ContinuationInterceptor$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlin/coroutines/ContinuationInterceptor;", "()V", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion implements CoroutineContext.Key<ContinuationInterceptor> {

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ Companion f175694b = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Z */
    Continuation mo151413Z(Continuation continuation);

    /* JADX INFO: renamed from: g */
    void mo151414g(Continuation continuation);
}
