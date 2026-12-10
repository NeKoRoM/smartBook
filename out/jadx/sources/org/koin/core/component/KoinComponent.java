package org.koin.core.component;

import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lorg/koin/core/component/KoinComponent;", "", "Lorg/koin/core/Koin;", "m", "()Lorg/koin/core/Koin;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface KoinComponent {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Koin m164996a(KoinComponent koinComponent) {
            return KoinPlatformTools.f187486a.m165215a().get();
        }
    }

    /* JADX INFO: renamed from: m */
    Koin mo101244m();
}
