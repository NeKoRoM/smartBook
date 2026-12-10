package kotlin;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlin/Lazy;", "c", "(Ljava/lang/Object;)Lkotlin/Lazy;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/LazyKt")
public class LazyKt__LazyKt extends LazyKt__LazyJVMKt {
    /* JADX INFO: renamed from: c */
    public static Lazy m150667c(Object obj) {
        return new InitializedLazyImpl(obj);
    }
}
