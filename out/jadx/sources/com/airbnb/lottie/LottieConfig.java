package com.airbnb.lottie;

import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class LottieConfig {

    public static final class Builder {

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieConfig$Builder$1 */
        /* JADX INFO: loaded from: classes.dex */
        class C38321 implements LottieNetworkCacheProvider {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ File f50930a;

            @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
            /* JADX INFO: renamed from: a */
            public File mo43573a() {
                if (this.f50930a.isDirectory()) {
                    return this.f50930a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieConfig$Builder$2 */
        /* JADX INFO: loaded from: classes2.dex */
        class C38332 implements LottieNetworkCacheProvider {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ LottieNetworkCacheProvider f50931a;

            @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
            /* JADX INFO: renamed from: a */
            public File mo43573a() {
                File fileMo43573a = this.f50931a.mo43573a();
                if (fileMo43573a.isDirectory()) {
                    return fileMo43573a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }
    }
}
