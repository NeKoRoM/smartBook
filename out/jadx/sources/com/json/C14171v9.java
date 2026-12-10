package com.json;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.v9 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/v9;", "Lcom/ironsource/o8;", "", "url", "Ljava/io/InputStream;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
final class C14171v9 implements InterfaceC13866o8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C14171v9 f104285a = new C14171v9();

    private C14171v9() {
    }

    @Override // com.json.InterfaceC13866o8
    @NotNull
    /* JADX INFO: renamed from: a */
    public InputStream mo97205a(@NotNull String url) throws IOException {
        Intrinsics.m151744j(url, "url");
        InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(new URL(url));
        Intrinsics.m151743i(inputStreamOpenStream, "URL(url).openStream()");
        return inputStreamOpenStream;
    }
}
