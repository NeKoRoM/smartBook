package sberid.sdk.auth.repo.config;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "run"}, m150672k = 3, m150673mv = {1, 4, 0})
final class ConfigRepository$checkConfig$1 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ConfigRepository f194646b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f194647c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function0 f194648d;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f194646b.m167403d(this.f194647c)) {
                this.f194648d.invoke();
            }
        } catch (Throwable th) {
            ConfigRepository.Companion unused = ConfigRepository.f194641e;
            Log.e("ConfigRepository", "Failed to check partner by config", th);
        }
    }
}
