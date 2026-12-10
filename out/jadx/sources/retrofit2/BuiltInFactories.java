package retrofit2;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class BuiltInFactories {

    /* JADX INFO: loaded from: classes10.dex */
    @TargetApi(24)
    static final class Java8 extends BuiltInFactories {
        Java8() {
        }

        @Override // retrofit2.BuiltInFactories
        /* JADX INFO: renamed from: a */
        List mo165436a(Executor executor) {
            return Arrays.asList(new CompletableFutureCallAdapterFactory(), new DefaultCallAdapterFactory(executor));
        }

        @Override // retrofit2.BuiltInFactories
        /* JADX INFO: renamed from: b */
        List mo165437b() {
            return Collections.singletonList(new OptionalConverterFactory());
        }
    }

    BuiltInFactories() {
    }

    /* JADX INFO: renamed from: a */
    List mo165436a(Executor executor) {
        return Collections.singletonList(new DefaultCallAdapterFactory(executor));
    }

    /* JADX INFO: renamed from: b */
    List mo165437b() {
        return Collections.emptyList();
    }
}
